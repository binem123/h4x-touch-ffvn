package com.h4x.touch;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * AutoClick Macro cho Free Fire VN: bấm lặp tại một điểm (nút Keo / Gloo Wall) bằng
 * AccessibilityService.dispatchGesture. Nút AUTO nổi: chạm để bật/tắt spam (không cần
 * giữ tay nên ngón tay không nằm trên màn hình khi macro bấm), kéo để dời nút; ngón
 * khác vẫn kéo tâm bình thường.
 */
public class AutoClickService extends AccessibilityService {
    public static final String PREFS = "h4x_autoclick";
    public static final String KEY_X = "target_x";
    public static final String KEY_Y = "target_y";
    public static final String KEY_INTERVAL = "interval_ms";
    public static final String KEY_DURATION = "duration_ms";
    public static final String KEY_MODE = "mode"; // 0 = giữ để spam, 1 = bật/tắt
    public static final String KEY_BUBBLE = "bubble_enabled";
    public static final String KEY_PICKER = "picker_enabled";
    public static final String KEY_BX = "bubble_x";
    public static final String KEY_BY = "bubble_y";

    public static final double MIN_MS = 0.001;
    public static final double MAX_MS = 100.0;
    private static final String TAG = "H4XAutoClick";

    private static volatile AutoClickService instance;

    private SharedPreferences prefs;
    private WindowManager wm;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private View picker;
    private WindowManager.LayoutParams pickerLp;
    private TextView bubble;
    private WindowManager.LayoutParams bubbleLp;
    private View panel;
    private WindowManager.LayoutParams panelLp;
    private TextView panelStatus;
    private TextView panelIntervalBtn;
    private TextView panelDurationBtn;
    private TextView panelBubbleBtn;

    private double intervalMs = 10.0;
    private double durationMs = 1.0;
    private boolean toggleMode = false;
    private boolean spamming = false;
    private boolean pendingStart = false;
    private long tapStartNanos = 0L;
    private int tapDone = 0;
    private int tapCancel = 0;
    private int dispatchFails = 0;
    private Runnable startRunnable;
    private static final int MIN_GAME_DURATION_MS = 15;
    private static final String KEY_DEFAULTS_V2 = "defaults_v2";
    private static final String KEY_DEFAULTS_V3 = "defaults_v3";

    private final Runnable spamRunnable = new Runnable() {
        @Override
        public void run() {
            performTap();
        }
    };

    private final GestureResultCallback tapCallback = new GestureResultCallback() {
        @Override
        public void onCompleted(GestureDescription gestureDescription) {
            tapDone++;
            afterTap(false);
        }

        @Override
        public void onCancelled(GestureDescription gestureDescription) {
            tapCancel++;
            afterTap(true);
        }
    };

    public static AutoClickService get() {
        return instance;
    }

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        reloadPrefs();
        Log.d(TAG, "service connected");
        if (prefs.getBoolean(KEY_PICKER, false)) showPicker();
        if (prefs.getBoolean(KEY_BUBBLE, false)) showBubble();
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public boolean onUnbind(android.content.Intent intent) {
        removePicker();
        removeBubble();
        removePanel();
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        removePicker();
        removeBubble();
        removePanel();
        if (instance == this) instance = null;
        super.onDestroy();
    }

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    private static double clampMs(double v) {
        if (Double.isNaN(v) || Double.isInfinite(v)) return 1.0;
        return Math.max(MIN_MS, Math.min(MAX_MS, v));
    }

    public static void migrateDefaults(SharedPreferences prefs) {
        if (prefs == null) return;
        SharedPreferences.Editor e = prefs.edit();
        boolean changed = false;
        if (!prefs.getBoolean(KEY_DEFAULTS_V2, false)) {
            float dur = prefs.getFloat(KEY_DURATION, 1f);
            float inter = prefs.getFloat(KEY_INTERVAL, 10f);
            if (dur < 5f) {
                dur = 10f;
                changed = true;
            }
            if (inter < 5f) {
                inter = 15f;
                changed = true;
            }
            if (changed) e.putFloat(KEY_DURATION, dur).putFloat(KEY_INTERVAL, inter);
            e.putBoolean(KEY_DEFAULTS_V2, true);
            changed = true;
        }
        if (!prefs.getBoolean(KEY_DEFAULTS_V3, false)) {
            float dur = prefs.getFloat(KEY_DURATION, 10f);
            float inter = prefs.getFloat(KEY_INTERVAL, 15f);
            if (dur < 20f) {
                dur = 20f;
                changed = true;
            }
            if (inter < 10f) {
                inter = 15f;
                changed = true;
            }
            if (changed) e.putFloat(KEY_DURATION, dur).putFloat(KEY_INTERVAL, inter);
            e.putBoolean(KEY_DEFAULTS_V3, true);
            changed = true;
        }
        if (changed) e.apply();
    }

    private void migrateDefaults() {
        migrateDefaults(prefs);
    }

    public void reloadPrefs() {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        migrateDefaults();
        intervalMs = clampMs(prefs.getFloat(KEY_INTERVAL, 15f));
        durationMs = clampMs(prefs.getFloat(KEY_DURATION, 20f));
        toggleMode = prefs.getInt(KEY_MODE, 0) == 1;
    }

    public void refreshConfig() {
        reloadPrefs();
        updateBubbleStyle();
        updatePanel();
    }

    public void setPickerVisible(boolean visible) {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_PICKER, visible).apply();
        if (visible) showPicker(); else removePicker();
        updatePanel();
    }

    public void setBubbleVisible(boolean visible) {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_BUBBLE, visible).apply();
        if (visible) showBubble(); else removeBubble();
        updatePanel();
    }

    public boolean isPickerVisible() {
        return picker != null;
    }

    public boolean isBubbleVisible() {
        return bubble != null;
    }

    // ---------------- target picker overlay (draggable crosshair) ----------------

    private void showPicker() {
        if (picker != null || wm == null) return;
        final int size = dp(64);
        PickerView view = new PickerView(this);
        pickerLp = new WindowManager.LayoutParams(
                size, size,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
        pickerLp.gravity = Gravity.TOP | Gravity.START;
        int tx = prefs.getInt(KEY_X, -1);
        int ty = prefs.getInt(KEY_Y, -1);
        DisplayMetrics dm = getResources().getDisplayMetrics();
        final int wantX = (tx >= 0 && ty >= 0) ? tx : dm.widthPixels / 2;
        final int wantY = (tx >= 0 && ty >= 0) ? ty : dm.heightPixels / 2;
        pickerLp.x = wantX - size / 2;
        pickerLp.y = wantY - size / 2;
        view.setOnTouchListener(new View.OnTouchListener() {
            float downRawX, downRawY;
            int startX, startY;
            boolean moved;
            @Override
            public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        downRawX = e.getRawX();
                        downRawY = e.getRawY();
                        startX = pickerLp.x;
                        startY = pickerLp.y;
                        moved = false;
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        float dx = e.getRawX() - downRawX;
                        float dy = e.getRawY() - downRawY;
                        if (!moved && (Math.abs(dx) > dp(4) || Math.abs(dy) > dp(4))) moved = true;
                        if (moved) {
                            pickerLp.x = startX + (int) dx;
                            pickerLp.y = startY + (int) dy;
                            try { wm.updateViewLayout(picker, pickerLp); } catch (Exception ignored) {}
                        }
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        if (moved && prefs != null) {
                            int[] loc = new int[2];
                            v.getLocationOnScreen(loc);
                            int cx = loc[0] + v.getWidth() / 2;
                            int cy = loc[1] + v.getHeight() / 2;
                            prefs.edit().putInt(KEY_X, cx).putInt(KEY_Y, cy).apply();
                            Log.d(TAG, "picker saved x=" + cx + " y=" + cy);
                            Ui.toast(AutoClickService.this, "Đã lưu vị trí bấm (" + cx + ", " + cy + ")");
                        }
                        return true;
                }
                return false;
            }
        });
        try {
            wm.addView(view, pickerLp);
            picker = view;
            Log.d(TAG, "picker shown x=" + pickerLp.x + " y=" + pickerLp.y);
            view.post(new Runnable() {
                @Override
                public void run() {
                    if (picker == null || picker.getParent() == null) return;
                    int[] loc = new int[2];
                    picker.getLocationOnScreen(loc);
                    int dx = wantX - (loc[0] + picker.getWidth() / 2);
                    int dy = wantY - (loc[1] + picker.getHeight() / 2);
                    if (dx != 0 || dy != 0) {
                        pickerLp.x += dx;
                        pickerLp.y += dy;
                        try { wm.updateViewLayout(picker, pickerLp); } catch (Exception ignored) {}
                    }
                    Log.d(TAG, "picker aligned x=" + pickerLp.x + " y=" + pickerLp.y);
                }
            });
        } catch (Exception e) {
            picker = null;
            Log.d(TAG, "picker error " + e);
        }
    }

    private void removePicker() {
        if (picker != null && wm != null) {
            try { wm.removeView(picker); } catch (Exception ignored) {}
        }
        picker = null;
        pickerLp = null;
    }

    private static class PickerView extends View {
        private final Paint ring = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint dot = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint line = new Paint(Paint.ANTI_ALIAS_FLAG);

        PickerView(Context c) {
            super(c);
            float d = c.getResources().getDisplayMetrics().density;
            ring.setStyle(Paint.Style.STROKE);
            ring.setStrokeWidth(3f * d);
            ring.setColor(Ui.CYAN);
            dot.setStyle(Paint.Style.FILL);
            dot.setColor(Ui.ORANGE);
            line.setStyle(Paint.Style.STROKE);
            line.setStrokeWidth(2f * d);
            line.setColor(Ui.CYAN);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;
            float d = getResources().getDisplayMetrics().density;
            float r = Math.min(cx, cy) - 5f * d;
            canvas.drawCircle(cx, cy, r, ring);
            canvas.drawCircle(cx, cy, 4.5f * d, dot);
            canvas.drawLine(cx - r - 4f * d, cy, cx - r + 5f * d, cy, line);
            canvas.drawLine(cx + r - 5f * d, cy, cx + r + 4f * d, cy, line);
            canvas.drawLine(cx, cy - r - 4f * d, cx, cy - r + 5f * d, line);
            canvas.drawLine(cx, cy + r - 5f * d, cx, cy + r + 4f * d, line);
        }
    }

    // ---------------- floating AUTO trigger bubble ----------------

    private void showBubble() {
        if (bubble != null || wm == null) return;
        bubble = new TextView(this);
        bubble.setText("AUTO");
        bubble.setTextSize(13);
        bubble.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        bubble.setTextColor(Ui.BG);
        bubble.setGravity(Gravity.CENTER);
        bubble.setPadding(dp(12), dp(9), dp(12), dp(9));
        bubble.setElevation(dp(4));
        bubbleLp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
        bubbleLp.gravity = Gravity.TOP | Gravity.START;
        bubbleLp.x = prefs.getInt(KEY_BX, dp(16));
        bubbleLp.y = prefs.getInt(KEY_BY, dp(140));
        bubble.setOnTouchListener(new View.OnTouchListener() {
            float downRawX, downRawY;
            int startX, startY;
            boolean moved;
            @Override
            public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        downRawX = e.getRawX();
                        downRawY = e.getRawY();
                        startX = bubbleLp.x;
                        startY = bubbleLp.y;
                        moved = false;
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        float dx = e.getRawX() - downRawX;
                        float dy = e.getRawY() - downRawY;
                        if (!moved && (Math.abs(dx) > dp(6) || Math.abs(dy) > dp(6))) {
                            moved = true;
                            cancelPendingStart();
                            stopSpam();
                        }
                        if (moved) {
                            bubbleLp.x = startX + (int) dx;
                            bubbleLp.y = startY + (int) dy;
                            try { wm.updateViewLayout(bubble, bubbleLp); } catch (Exception ignored) {}
                        }
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        if (moved) {
                            prefs.edit().putInt(KEY_BX, bubbleLp.x).putInt(KEY_BY, bubbleLp.y).apply();
                        } else if (e.getActionMasked() == MotionEvent.ACTION_UP) {
                            if (spamming) {
                                stopSpam();
                            } else {
                                // Chạm để bật/tắt spam: nhả tay hẳn rồi mới bấm, để ngón tay không
                                // nằm trên màn hình lúc dispatchGesture (game nhận như cú chạm thật).
                                cancelPendingStart();
                                pendingStart = true;
                                startRunnable = new Runnable() {
                                    @Override
                                    public void run() {
                                        pendingStart = false;
                                        startRunnable = null;
                                        startSpam();
                                    }
                                };
                                handler.postDelayed(startRunnable, 120L);
                            }
                        } else if (spamming) {
                            // Đang bấm mà chạm nút AUTO: dispatchGesture làm hệ thống hủy cảm ứng
                            // thật trên nút nên sự kiện tới là ACTION_CANCEL — coi như chạm để dừng.
                            Log.d(TAG, "bubble cancel while spamming -> stop");
                            stopSpam();
                        }
                        updateBubbleStyle();
                        return true;
                }
                return false;
            }
        });
        try {
            wm.addView(bubble, bubbleLp);
            Log.d(TAG, "bubble shown x=" + bubbleLp.x + " y=" + bubbleLp.y);
        } catch (Exception e) {
            bubble = null;
            Log.d(TAG, "bubble error " + e);
            return;
        }
        updateBubbleStyle();
        bubble.post(new Runnable() {
            @Override
            public void run() {
                if (bubble == null || bubble.getParent() == null) return;
                int[] loc = new int[2];
                bubble.getLocationOnScreen(loc);
                Log.d(TAG, "bubble rect x=" + loc[0] + " y=" + loc[1]
                        + " w=" + bubble.getWidth() + " h=" + bubble.getHeight());
            }
        });
    }

    private void removeBubble() {
        cancelPendingStart();
        stopSpam();
        if (bubble != null && wm != null) {
            try { wm.removeView(bubble); } catch (Exception ignored) {}
        }
        bubble = null;
        bubbleLp = null;
    }

    private void updateBubbleStyle() {
        if (bubble == null) return;
        boolean active = spamming || pendingStart;
        bubble.setBackground(Ui.rounded(this, active ? Ui.ORANGE : Ui.CYAN, 22, Ui.ORANGE));
        bubble.setTextColor(Ui.BG);
    }

    private void cancelPendingStart() {
        if (startRunnable != null) {
            handler.removeCallbacks(startRunnable);
            startRunnable = null;
        }
        pendingStart = false;
    }

    // ---------------- in-game control panel (mở từ menu trong game của Nebula) ----------------

    private static final double[] INTERVAL_PRESETS =
            {0.001, 0.01, 0.1, 0.5, 1, 5, 10, 25, 50, 100};
    private static final double[] DURATION_PRESETS = {1, 2, 5, 10, 25, 50, 100};

    public void togglePanel() {
        if (panel != null) removePanel(); else showPanel();
    }

    private static String fmtMs(double v) {
        String s = String.format(java.util.Locale.US, "%.3f", v);
        int end = s.length();
        while (end > 0 && s.charAt(end - 1) == '0') end--;
        if (end > 0 && s.charAt(end - 1) == '.') end--;
        return s.substring(0, end);
    }

    private static double nextPreset(double[] arr, double cur) {
        for (double v : arr) {
            if (v > cur + 1e-9) return v;
        }
        return arr[0];
    }

    private LinearLayout.LayoutParams panelBtnLp() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                0, android.view.ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(2), dp(2), dp(2), dp(2));
        return lp;
    }

    private TextView panelButton(String label, View.OnClickListener click) {
        TextView tv = new TextView(this);
        tv.setText(label);
        tv.setTextSize(12);
        tv.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        tv.setTextColor(Ui.CYAN);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(dp(6), dp(9), dp(6), dp(9));
        tv.setBackground(Ui.rounded(this, Ui.CARD2, 10, Ui.CYAN));
        tv.setOnClickListener(click);
        return tv;
    }

    public void showPanel() {
        if (panel != null || wm == null) return;
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(10), dp(8), dp(10), dp(10));
        root.setBackground(Ui.rounded(this, 0xF2111827, 16, Ui.CYAN));

        TextView title = Ui.text(this, "AutoClick Macro", 14, Ui.TEXT, true);
        root.addView(title);
        panelStatus = Ui.text(this, "", 11, Ui.CYAN, false);
        panelStatus.setPadding(0, dp(3), 0, dp(6));
        root.addView(panelStatus);

        LinearLayout row1 = Ui.row(this);
        root.addView(row1);
        row1.addView(panelButton("Đặt vị trí", new View.OnClickListener() {
            @Override public void onClick(View v) {
                boolean show = picker == null;
                setPickerVisible(show);
                if (show) Ui.toast(AutoClickService.this, "Kéo vòng ngắm vào nút Keo rồi thả tay");
            }
        }), panelBtnLp());
        panelBubbleBtn = panelButton("Nút AUTO", new View.OnClickListener() {
            @Override public void onClick(View v) {
                setBubbleVisible(bubble == null);
            }
        });
        row1.addView(panelBubbleBtn, panelBtnLp());

        LinearLayout row2 = Ui.row(this);
        root.addView(row2);
        panelIntervalBtn = panelButton("Nhịp", new View.OnClickListener() {
            @Override public void onClick(View v) {
                reloadPrefs();
                double next = nextPreset(INTERVAL_PRESETS, intervalMs);
                prefs.edit().putFloat(KEY_INTERVAL, (float) next).apply();
                reloadPrefs();
                updatePanel();
                Ui.toast(AutoClickService.this, "Nhịp bấm: " + fmtMs(next) + " ms");
            }
        });
        row2.addView(panelIntervalBtn, panelBtnLp());
        panelDurationBtn = panelButton("Chạm", new View.OnClickListener() {
            @Override public void onClick(View v) {
                reloadPrefs();
                double next = nextPreset(DURATION_PRESETS, durationMs);
                prefs.edit().putFloat(KEY_DURATION, (float) next).apply();
                reloadPrefs();
                updatePanel();
                Ui.toast(AutoClickService.this, "Thời gian chạm: " + fmtMs(next) + " ms");
            }
        });
        row2.addView(panelDurationBtn, panelBtnLp());

        LinearLayout row3 = Ui.row(this);
        root.addView(row3);
        row3.addView(panelButton("Cài đặt", new View.OnClickListener() {
            @Override public void onClick(View v) {
                removePanel();
                try {
                    android.content.Intent i = new android.content.Intent();
                    i.setClassName(getPackageName(), "com.h4x.touch.AutoClickActivity");
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(i);
                } catch (Exception ignored) {}
            }
        }), panelBtnLp());
        row3.addView(panelButton("Đóng", new View.OnClickListener() {
            @Override public void onClick(View v) {
                removePanel();
            }
        }), panelBtnLp());

        panelLp = new WindowManager.LayoutParams(
                dp(268), WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT);
        panelLp.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
        panelLp.y = dp(56);
        try {
            wm.addView(root, panelLp);
            panel = root;
        } catch (Exception e) {
            panel = null;
            Log.d(TAG, "panel error " + e);
        }
        updatePanel();
    }

    private void updatePanel() {
        if (panel == null) return;
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        int tx = prefs.getInt(KEY_X, -1);
        int ty = prefs.getInt(KEY_Y, -1);
        if (panelStatus != null) {
            panelStatus.setText("Vị trí: " + (tx >= 0 && ty >= 0 ? tx + ", " + ty : "chưa đặt")
                    + " · Nhịp " + fmtMs(intervalMs) + " ms · Chạm " + fmtMs(durationMs) + " ms");
        }
        if (panelIntervalBtn != null) panelIntervalBtn.setText("Nhịp " + fmtMs(intervalMs) + " ms");
        if (panelDurationBtn != null) panelDurationBtn.setText("Chạm " + fmtMs(durationMs) + " ms");
        if (panelBubbleBtn != null) {
            panelBubbleBtn.setText(bubble != null ? "Ẩn nút AUTO" : "Nút AUTO");
        }
    }

    private void removePanel() {
        if (panel != null && wm != null) {
            try { wm.removeView(panel); } catch (Exception ignored) {}
        }
        panel = null;
        panelLp = null;
        panelStatus = null;
        panelIntervalBtn = null;
        panelDurationBtn = null;
        panelBubbleBtn = null;
    }

    // ---------------- auto click engine ----------------

    private void startSpam() {
        if (spamming) return;
        pendingStart = false;
        reloadPrefs();
        removePanel();
        int tx = prefs.getInt(KEY_X, -1);
        int ty = prefs.getInt(KEY_Y, -1);
        if (tx < 0 || ty < 0) {
            Log.d(TAG, "start blocked: no target");
            Ui.toast(this, "Chưa chọn vị trí bấm — mở H4X AutoClick để đặt vị trí");
            return;
        }
        if (picker != null) setPickerVisible(false);
        spamming = true;
        tapDone = 0;
        tapCancel = 0;
        dispatchFails = 0;
        Log.d(TAG, "start target=" + tx + "," + ty + " duration=" + durationMs
                + " interval=" + intervalMs + " toggle=" + toggleMode);
        handler.removeCallbacks(spamRunnable);
        handler.post(spamRunnable);
        updateBubbleStyle();
    }

    private void stopSpam() {
        boolean was = spamming;
        spamming = false;
        handler.removeCallbacks(spamRunnable);
        if (was) Log.d(TAG, "stop done=" + tapDone + " cancel=" + tapCancel);
        updateBubbleStyle();
    }

    private void performTap() {
        if (!spamming) return;
        int tx = prefs.getInt(KEY_X, -1);
        int ty = prefs.getInt(KEY_Y, -1);
        if (tx < 0 || ty < 0) {
            stopSpam();
            return;
        }
        DisplayMetrics dm = getResources().getDisplayMetrics();
        tx = Math.max(1, Math.min(Math.max(dm.widthPixels, dm.heightPixels) - 1, tx));
        ty = Math.max(1, Math.min(Math.max(dm.widthPixels, dm.heightPixels) - 1, ty));
        long dur = Math.max(MIN_GAME_DURATION_MS, Math.round(durationMs));
        try {
            Path path = new Path();
            path.moveTo((float) tx, (float) ty);
            // Dịch nhẹ 0.75px để game/engine nhận đây là cú chạm (một số game bỏ qua stroke đứng yên).
            path.lineTo(tx + 0.75f, ty + 0.75f);
            GestureDescription.StrokeDescription stroke =
                    new GestureDescription.StrokeDescription(path, 0L, dur);
            GestureDescription gd = new GestureDescription.Builder()
                    .addStroke(stroke)
                    .build();
            tapStartNanos = System.nanoTime();
            boolean ok = dispatchGesture(gd, tapCallback, handler);
            if (!ok) {
                dispatchFails++;
                Log.d(TAG, "dispatch failed #" + dispatchFails);
                if (dispatchFails >= 15) {
                    stopSpam();
                } else {
                    handler.removeCallbacks(spamRunnable);
                    handler.postDelayed(spamRunnable, 25L);
                }
            } else {
                dispatchFails = 0;
            }
        } catch (Exception e) {
            Log.d(TAG, "dispatch error " + e);
            stopSpam();
        }
    }

    /** Bấm thử 1 lần tại vị trí đã đặt (hoặc giữa màn hình) để kiểm tra macro. */
    public boolean testTap() {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        reloadPrefs();
        int tx = prefs.getInt(KEY_X, -1);
        int ty = prefs.getInt(KEY_Y, -1);
        if (tx < 0 || ty < 0) {
            DisplayMetrics dm = getResources().getDisplayMetrics();
            tx = dm.widthPixels / 2;
            ty = dm.heightPixels / 2;
        }
        try {
            final int fx = tx;
            final int fy = ty;
            Path path = new Path();
            path.moveTo((float) tx, (float) ty);
            path.lineTo(tx + 0.75f, ty + 0.75f);
            long dur = Math.max(40L, Math.round(durationMs));
            GestureDescription gd = new GestureDescription.Builder()
                    .addStroke(new GestureDescription.StrokeDescription(path, 0L, dur))
                    .build();
            boolean ok = dispatchGesture(gd, new GestureResultCallback() {
                @Override
                public void onCompleted(GestureDescription gestureDescription) {
                    Ui.toast(AutoClickService.this, "Bấm thử OK tại (" + fx + ", " + fy + ")");
                }
                @Override
                public void onCancelled(GestureDescription gestureDescription) {
                    Ui.toast(AutoClickService.this, "Bấm thử bị hủy (có cảm ứng khác đang chạm?)");
                }
            }, handler);
            Log.d(TAG, "test tap x=" + tx + " y=" + ty + " ok=" + ok);
            return ok;
        } catch (Exception e) {
            Log.d(TAG, "test tap error " + e);
            return false;
        }
    }

    private void afterTap(boolean cancelled) {
        if (!spamming) return;
        long intervalNanos = Math.max(0L, (long) (intervalMs * 1_000_000.0));
        long nextStart = tapStartNanos + intervalNanos;
        long delayNanos = nextStart - System.nanoTime();
        long delayMs = delayNanos > 0L ? delayNanos / 1_000_000L : 0L;
        if (cancelled && delayMs < 1L) delayMs = 1L;
        handler.removeCallbacks(spamRunnable);
        handler.postDelayed(spamRunnable, Math.max(0L, delayMs));
    }
}
