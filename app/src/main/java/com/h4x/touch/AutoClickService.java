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

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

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
    public static final String KEY_MACRO = "macro_json";
    public static final String KEY_MACRO_LOOP_GAP = "macro_loop_gap";
    public static final String KEY_MACRO_BUBBLE = "macro_bubble_enabled";
    public static final String KEY_MACRO_BX = "macro_bubble_x";
    public static final String KEY_MACRO_BY = "macro_bubble_y";

    public static final double MIN_MS = 0.001;
    public static final double MAX_MS = 100.0;
    private static final String TAG = "H4XAutoClick";
    private static final int MAX_RECORD_MS = 30000;
    private static final long MAX_GESTURE_MS = 55000L;
    private static final int MAX_POINTS_PER_STROKE = 96;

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
    private TextView panelMacroBtn;

    private TextView macroBubble;
    private WindowManager.LayoutParams macroBubbleLp;
    private boolean macroPlaying = false;
    private boolean macroPending = false;
    private Runnable macroStartRunnable;
    private final Runnable macroNextRunnable = new Runnable() {
        @Override
        public void run() {
            dispatchMacroNext();
        }
    };
    private GestureDescription macroGesture;
    private long macroGestureDuration = 0L;
    private int macroGestureStrokes = 0;
    private int macroIter = 0;
    private int macroDone = 0;
    private int macroCancel = 0;
    private int macroFails = 0;
    private final GestureResultCallback macroCallback = new GestureResultCallback() {
        @Override
        public void onCompleted(GestureDescription gestureDescription) {
            macroDone++;
            if (!macroPlaying) return;
            macroIter++;
            handler.removeCallbacks(macroNextRunnable);
            handler.postDelayed(macroNextRunnable, macroLoopGapMs());
        }

        @Override
        public void onCancelled(GestureDescription gestureDescription) {
            macroCancel++;
            if (!macroPlaying) return;
            handler.removeCallbacks(macroNextRunnable);
            handler.postDelayed(macroNextRunnable, 30L);
        }
    };

    private LinearLayout recordBar;
    private WindowManager.LayoutParams recordBarLp;
    private TextView recordBarStatus;
    private TextView recordBarMainBtn;
    private TextView recordBarCancelBtn;
    private View recordCapture;
    private WindowManager.LayoutParams recordCaptureLp;
    private boolean captureDetached = false;
    private boolean recording = false;
    private long recordStartNs = 0L;
    private int recordFlushIdx = 0;
    private boolean recordPassPending = false;
    private final ArrayList<MacroStroke> recordStrokes = new ArrayList<>();
    private final ArrayList<MacroStroke> recordActive = new ArrayList<>();
    private final ArrayList<Integer> recordActiveIds = new ArrayList<>();
    private final Runnable recordTick = new Runnable() {
        @Override
        public void run() {
            if (!recording) return;
            long elapsed = (System.nanoTime() - recordStartNs) / 1000000L;
            if (elapsed >= MAX_RECORD_MS) {
                saveMacroRecording();
                return;
            }
            if (recordBarStatus != null) {
                recordBarStatus.setText("Ghi " + fmtSec(elapsed) + " · "
                        + (recordStrokes.size()) + " thao tác");
            }
            handler.postDelayed(this, 100L);
        }
    };

    /** Một thao tác trong macro: bắt đầu ở startMs, giữ/kéo durationMs theo danh sách điểm. */
    public static class MacroStroke {
        public long startMs;
        public long durationMs;
        public final ArrayList<float[]> points = new ArrayList<>();
    }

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
        if (prefs.getBoolean(KEY_MACRO_BUBBLE, false)) showMacroBubble();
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
        removeMacroBubble();
        removeRecordBar();
        removePanel();
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        removePicker();
        removeBubble();
        removeMacroBubble();
        removeRecordBar();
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

    // ---------------- macro nhiều bước (ghi thao tác thật rồi phát lại) ----------------

    public static String fmtSec(long ms) {
        return String.format(java.util.Locale.US, "%.2fs", Math.max(0L, ms) / 1000.0);
    }

    private static String macroToJson(List<MacroStroke> strokes) {
        try {
            JSONArray arr = new JSONArray();
            for (MacroStroke s : strokes) {
                JSONObject o = new JSONObject();
                o.put("s", s.startMs);
                o.put("d", s.durationMs);
                JSONArray pts = new JSONArray();
                for (float[] p : s.points) {
                    JSONArray pt = new JSONArray();
                    pt.put(Math.round(p[0] * 10.0) / 10.0);
                    pt.put(Math.round(p[1] * 10.0) / 10.0);
                    pts.put(pt);
                }
                o.put("p", pts);
                arr.put(o);
            }
            return arr.toString();
        } catch (Exception e) {
            return "[]";
        }
    }

    private static ArrayList<MacroStroke> macroFromJson(String json) {
        ArrayList<MacroStroke> list = new ArrayList<>();
        if (json == null || json.isEmpty()) return list;
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o == null) continue;
                MacroStroke s = new MacroStroke();
                s.startMs = Math.max(0L, o.optLong("s", 0L));
                s.durationMs = Math.max(15L, Math.min(10000L, o.optLong("d", 40L)));
                JSONArray pts = o.optJSONArray("p");
                if (pts == null) continue;
                for (int j = 0; j < pts.length(); j++) {
                    JSONArray pt = pts.optJSONArray(j);
                    if (pt == null || pt.length() < 2) continue;
                    s.points.add(new float[]{(float) pt.optDouble(0, 0), (float) pt.optDouble(1, 0)});
                }
                if (!s.points.isEmpty()) list.add(s);
            }
        } catch (Exception ignored) {}
        return list;
    }

    private static long macroDurationOf(List<MacroStroke> strokes) {
        long max = 0L;
        for (MacroStroke s : strokes) max = Math.max(max, s.startMs + s.durationMs);
        return max;
    }

    public static int macroCount(SharedPreferences p) {
        return p == null ? 0 : macroFromJson(p.getString(KEY_MACRO, "")).size();
    }

    public static long macroDurationMs(SharedPreferences p) {
        return p == null ? 0L : macroDurationOf(macroFromJson(p.getString(KEY_MACRO, "")));
    }

    public boolean isMacroPlaying() {
        return macroPlaying;
    }

    public boolean isMacroBubbleVisible() {
        return macroBubble != null;
    }

    public int getMacroLoopGap() {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        return Math.max(0, Math.min(5000, prefs.getInt(KEY_MACRO_LOOP_GAP, 10)));
    }

    public void setMacroLoopGap(int ms) {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit().putInt(KEY_MACRO_LOOP_GAP, Math.max(0, Math.min(5000, ms))).apply();
    }

    public void setMacroBubbleVisible(boolean visible) {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_MACRO_BUBBLE, visible).apply();
        if (visible) showMacroBubble(); else removeMacroBubble();
        updatePanel();
    }

    public void toggleMacro() {
        if (macroPlaying) stopMacroPlayback(); else startMacroPlayback();
    }

    // ----- ghi macro: thanh điều khiển nổi + lớp bắt cảm ứng toàn màn hình -----

    private LinearLayout.LayoutParams barBtnLp() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(4), 0, dp(2), 0);
        return lp;
    }

    public void showRecordBar() {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        if (wm == null) wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        if (recordBar != null) {
            Ui.toast(this, "Thanh ghi macro đang mở trên màn hình");
            return;
        }
        if (wm == null) return;
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(10), dp(7), dp(8), dp(7));
        bar.setBackground(Ui.rounded(this, 0xF2111827, 16, Ui.ORANGE));
        recordBarStatus = Ui.text(this, "Macro nhiều bước", 12, Ui.TEXT, true);
        bar.addView(recordBarStatus);
        recordBarMainBtn = panelButton("● Ghi", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (recording) saveMacroRecording(); else beginMacroRecording();
            }
        });
        bar.addView(recordBarMainBtn, barBtnLp());
        recordBarCancelBtn = panelButton("Đóng", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removeRecordBar();
            }
        });
        bar.addView(recordBarCancelBtn, barBtnLp());
        recordBarLp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT);
        recordBarLp.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
        recordBarLp.y = dp(36);
        try {
            wm.addView(bar, recordBarLp);
            recordBar = bar;
        } catch (Exception e) {
            recordBar = null;
            Log.d(TAG, "record bar error " + e);
            Ui.toast(this, "Không mở được thanh ghi macro");
            return;
        }
        Log.d(TAG, "record bar shown");
        logRecordBarRects();
        Ui.toast(this, "Bấm ● Ghi rồi thao tác như bình thường trong game (game vẫn phản hồi), xong bấm ■ Lưu");
    }

    private void logRecordBarRects() {
        if (recordBar == null) return;
        recordBar.post(new Runnable() {
            @Override
            public void run() {
                if (recordBar == null || recordBar.getParent() == null) return;
                int[] loc = new int[2];
                recordBar.getLocationOnScreen(loc);
                Log.d(TAG, "record bar rect x=" + loc[0] + " y=" + loc[1]
                        + " w=" + recordBar.getWidth() + " h=" + recordBar.getHeight());
                logViewRect("record main rect", recordBarMainBtn);
                logViewRect("record cancel rect", recordBarCancelBtn);
            }
        });
    }

    private void logViewRect(String label, View v) {
        if (v == null || v.getParent() == null) return;
        int[] loc = new int[2];
        v.getLocationOnScreen(loc);
        Log.d(TAG, label + " x=" + loc[0] + " y=" + loc[1]
                + " w=" + v.getWidth() + " h=" + v.getHeight());
    }

    private void beginMacroRecording() {
        if (recordBar == null || recording || wm == null) return;
        if (picker != null) setPickerVisible(false);
        if (autoSpamming()) stopSpam();
        if (macroPlaying) stopMacroPlayback();
        recordStrokes.clear();
        recordActive.clear();
        recordActiveIds.clear();
        recording = true;
        recordStartNs = System.nanoTime();
        recordFlushIdx = 0;
        recordPassPending = false;
        captureDetached = false;
        RecordView rv = new RecordView(this);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START;
        recordCaptureLp = lp;
        // Cho lớp bắt cảm ứng nằm dưới thanh điều khiển.
        try { wm.removeView(recordBar); } catch (Exception ignored) {}
        try {
            wm.addView(rv, lp);
            recordCapture = rv;
        } catch (Exception e) {
            recordCapture = null;
            recordCaptureLp = null;
            Log.d(TAG, "capture error " + e);
        }
        try { wm.addView(recordBar, recordBarLp); } catch (Exception ignored) {}
        if (recordBarMainBtn != null) recordBarMainBtn.setText("■ Lưu");
        if (recordBarCancelBtn != null) recordBarCancelBtn.setText("Hủy");
        if (recordBarStatus != null) recordBarStatus.setText("Ghi 0.00s · 0 thao tác");
        handler.removeCallbacks(recordTick);
        handler.post(recordTick);
        Log.d(TAG, "macro rec start");
    }

    private void stopCapture() {
        handler.removeCallbacks(recordTick);
        recordPassPending = false;
        if (recordCapture != null && wm != null && !captureDetached) {
            try { wm.removeView(recordCapture); } catch (Exception ignored) {}
        }
        captureDetached = false;
        recordCapture = null;
        recordCaptureLp = null;
        recording = false;
    }

    private void detachCapture() {
        if (recordCapture == null || recordCaptureLp == null || wm == null || captureDetached) return;
        try {
            wm.removeView(recordCapture);
            captureDetached = true;
        } catch (Exception e) {
            Log.d(TAG, "capture detach error " + e);
        }
    }

    private void reattachCapture() {
        if (!recording || recordCapture == null || recordCaptureLp == null || wm == null
                || !captureDetached) return;
        boolean barAttached = recordBar != null && recordBar.getParent() != null;
        if (barAttached) {
            try { wm.removeView(recordBar); } catch (Exception ignored) {}
        }
        try {
            wm.addView(recordCapture, recordCaptureLp);
            captureDetached = false;
        } catch (Exception e) {
            captureDetached = false;
            Log.d(TAG, "capture reattach error " + e);
        }
        if (barAttached) {
            try { wm.addView(recordBar, recordBarLp); } catch (Exception ignored) {}
        }
    }

    /**
     * Ghi xuyên game: ngay khi anh nhấc hết ngón tay, thao tác vừa làm được bắn lại vào game
     * (cùng vị trí, cùng thời gian giữ/kéo) để game phản hồi như lúc chơi thật. Lớp ghi được
     * gỡ hẳn khỏi cửa sổ trong lúc bắn để cú chạm đi thẳng vào game, không bị lớp ghi chặn.
     */
    private void flushRecordPassthrough() {
        if (!recording || recordPassPending) return;
        if (recordFlushIdx >= recordStrokes.size()) return;
        ArrayList<MacroStroke> session = new ArrayList<>(
                recordStrokes.subList(recordFlushIdx, recordStrokes.size()));
        recordFlushIdx = recordStrokes.size();
        if (session.isEmpty()) return;
        long base = Long.MAX_VALUE;
        for (MacroStroke s : session) base = Math.min(base, s.startMs);
        GestureDescription.Builder b = new GestureDescription.Builder();
        int added = 0;
        long total = 0L;
        for (MacroStroke s : session) {
            if (s.points.isEmpty()) continue;
            long start = Math.max(0L, s.startMs - base);
            if (start > 4000L) continue;
            boolean quickTap = s.points.size() == 1 && s.durationMs < 350L;
            long dur = quickTap
                    ? Math.max(15L, Math.min(35L, s.durationMs))
                    : Math.max(15L, Math.min(10000L, s.durationMs));
            Path path = new Path();
            float[] p0 = s.points.get(0);
            path.moveTo(p0[0], p0[1]);
            if (s.points.size() == 1) {
                path.lineTo(p0[0] + 0.75f, p0[1] + 0.75f);
            } else {
                for (int i = 1; i < s.points.size(); i++) {
                    float[] p = s.points.get(i);
                    path.lineTo(p[0], p[1]);
                }
            }
            try {
                b.addStroke(new GestureDescription.StrokeDescription(path, start, dur));
                added++;
                total = Math.max(total, start + dur);
            } catch (Exception e) {
                Log.d(TAG, "macro pass stroke skipped " + e);
            }
        }
        if (added == 0) return;
        final GestureDescription gd = b.build();
        final int n = added;
        Log.d(TAG, "macro pass strokes=" + n + " dur=" + total);
        recordPassPending = true;
        detachCapture();
        final Runnable fire = new Runnable() {
            @Override
            public void run() {
                if (!recording) {
                    recordPassPending = false;
                    return;
                }
                boolean ok = dispatchGesture(gd, new GestureResultCallback() {
                    @Override
                    public void onCompleted(GestureDescription gestureDescription) {
                        recordPassDone();
                    }

                    @Override
                    public void onCancelled(GestureDescription gestureDescription) {
                        recordPassDone();
                    }
                }, handler);
                if (!ok) recordPassDone();
            }
        };
        // Gỡ lớp ghi xong mới bắn để cú chạm chắc chắn vào game.
        handler.postDelayed(fire, 12L);
    }

    private void recordPassDone() {
        recordPassPending = false;
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                reattachCapture();
            }
        }, 10L);
    }

    private void finishRecordPointer(int id, long now) {
        int i = recordActiveIds.indexOf(id);
        if (i < 0) return;
        MacroStroke s = recordActive.remove(i);
        recordActiveIds.remove(i);
        long endMs = (now - recordStartNs) / 1000000L;
        s.durationMs = Math.max(15L, Math.min(10000L, endMs - s.startMs));
    }

    private void finishAllRecordPointers() {
        long now = System.nanoTime();
        while (!recordActiveIds.isEmpty()) {
            finishRecordPointer(recordActiveIds.get(recordActiveIds.size() - 1), now);
        }
    }

    private void saveMacroRecording() {
        if (!recording) return;
        finishAllRecordPointers();
        stopCapture();
        if (recordStrokes.isEmpty()) {
            Log.d(TAG, "macro save empty");
            Ui.toast(this, "Chưa ghi được thao tác nào — bấm ● Ghi rồi chạm lên màn hình");
            resetRecordBarIdle();
            return;
        }
        if (recordStrokes.size() > 80) {
            // Giữ 80 thao tác đầu để không vượt giới hạn 60s của GestureDescription.
            while (recordStrokes.size() > 80) recordStrokes.remove(recordStrokes.size() - 1);
        }
        long dur = macroDurationOf(recordStrokes);
        if (dur > MAX_GESTURE_MS) {
            // Bỏ các thao tác bắt đầu quá muộn để vừa 1 lần phát.
            ArrayList<MacroStroke> kept = new ArrayList<>();
            for (MacroStroke s : recordStrokes) {
                if (s.startMs + s.durationMs <= MAX_GESTURE_MS) kept.add(s);
            }
            recordStrokes.clear();
            recordStrokes.addAll(kept);
            dur = macroDurationOf(recordStrokes);
        }
        prefs.edit().putString(KEY_MACRO, macroToJson(recordStrokes)).apply();
        Log.d(TAG, "macro saved strokes=" + recordStrokes.size() + " dur=" + dur);
        Ui.toast(this, "Đã lưu macro: " + recordStrokes.size() + " thao tác · " + fmtSec(dur)
                + " — chạm nút MACRO nổi để chạy/dừng");
        removeRecordBar();
        setMacroBubbleVisible(true);
    }

    private void resetRecordBarIdle() {
        if (recordBarMainBtn != null) recordBarMainBtn.setText("● Ghi");
        if (recordBarCancelBtn != null) recordBarCancelBtn.setText("Đóng");
        if (recordBarStatus != null) recordBarStatus.setText("Macro nhiều bước");
        logRecordBarRects();
    }

    public void removeRecordBar() {
        boolean wasRecording = recording;
        stopCapture();
        recordStrokes.clear();
        recordActive.clear();
        recordActiveIds.clear();
        if (recordBar != null && wm != null) {
            try { wm.removeView(recordBar); } catch (Exception ignored) {}
        }
        recordBar = null;
        recordBarLp = null;
        recordBarStatus = null;
        recordBarMainBtn = null;
        recordBarCancelBtn = null;
        if (wasRecording) Ui.toast(this, "Đã hủy ghi macro");
    }

    private class RecordView extends View {
        private final Paint frame = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint dot = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final ArrayList<float[]> dots = new ArrayList<>();

        RecordView(Context c) {
            super(c);
            float d = c.getResources().getDisplayMetrics().density;
            frame.setStyle(Paint.Style.STROKE);
            frame.setStrokeWidth(3f * d);
            frame.setColor(Ui.ORANGE);
            dot.setStyle(Paint.Style.FILL);
            dot.setColor(Ui.CYAN);
            setBackgroundColor(0x14000000);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float d = getResources().getDisplayMetrics().density;
            frame.setStrokeWidth(2f * d);
            canvas.drawRect(2f * d, 2f * d, getWidth() - 2f * d, getHeight() - 2f * d, frame);
            for (float[] p : dots) canvas.drawCircle(p[0], p[1], 10f * d, dot);
        }

        private float[] screenPoint(MotionEvent e, int index) {
            int[] loc = new int[2];
            getLocationOnScreen(loc);
            return new float[]{e.getX(index) + loc[0], e.getY(index) + loc[1]};
        }

        private void addDot(float[] p) {
            dots.add(p);
            if (dots.size() > 48) dots.remove(0);
            invalidate();
        }

        @Override
        public boolean onTouchEvent(MotionEvent e) {
            if (!recording) return true;
            long now = System.nanoTime();
            int action = e.getActionMasked();
            if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_POINTER_DOWN) {
                int idx = e.getActionIndex();
                int id = e.getPointerId(idx);
                float[] p = screenPoint(e, idx);
                MacroStroke s = new MacroStroke();
                s.startMs = Math.max(0L, (now - recordStartNs) / 1000000L);
                s.points.add(p);
                recordStrokes.add(s);
                recordActive.add(s);
                recordActiveIds.add(id);
                addDot(p);
                return true;
            }
            if (action == MotionEvent.ACTION_MOVE) {
                for (int i = 0; i < e.getPointerCount(); i++) {
                    int ai = recordActiveIds.indexOf(e.getPointerId(i));
                    if (ai < 0) continue;
                    MacroStroke s = recordActive.get(ai);
                    if (s.points.size() >= MAX_POINTS_PER_STROKE) continue;
                    float[] p = screenPoint(e, i);
                    float[] last = s.points.get(s.points.size() - 1);
                    if (Math.hypot(p[0] - last[0], p[1] - last[1]) >= 4f) {
                        s.points.add(p);
                        addDot(p);
                    }
                }
                return true;
            }
            if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_POINTER_UP) {
                finishRecordPointer(e.getPointerId(e.getActionIndex()), now);
                if (recordActiveIds.isEmpty()) flushRecordPassthrough();
                return true;
            }
            if (action == MotionEvent.ACTION_CANCEL) {
                finishAllRecordPointers();
                flushRecordPassthrough();
                return true;
            }
            return true;
        }
    }

    // ----- phát lại macro -----

    private boolean autoSpamming() {
        return spamming;
    }

    private int macroLoopGapMs() {
        return getMacroLoopGap();
    }

    private GestureDescription buildMacroGesture(List<MacroStroke> strokes) {
        if (strokes.isEmpty()) return null;
        GestureDescription.Builder b = new GestureDescription.Builder();
        long maxDur = 0L;
        int added = 0;
        for (MacroStroke s : strokes) {
            if (s.points.isEmpty()) continue;
            long start = s.startMs;
            if (start >= MAX_GESTURE_MS) continue;
            long dur = Math.max(15L, s.durationMs);
            if (start + dur > MAX_GESTURE_MS) dur = MAX_GESTURE_MS - start;
            if (dur < 1L) continue;
            Path path = new Path();
            float[] p0 = s.points.get(0);
            path.moveTo(p0[0], p0[1]);
            if (s.points.size() == 1) {
                // Dịch nhẹ để game nhận là cú chạm thật (giống AutoClick).
                path.lineTo(p0[0] + 0.75f, p0[1] + 0.75f);
            } else {
                for (int i = 1; i < s.points.size(); i++) {
                    float[] p = s.points.get(i);
                    path.lineTo(p[0], p[1]);
                }
            }
            try {
                b.addStroke(new GestureDescription.StrokeDescription(path, start, dur));
                added++;
                maxDur = Math.max(maxDur, start + dur);
            } catch (Exception e) {
                Log.d(TAG, "macro stroke skipped " + e);
            }
        }
        if (added == 0) return null;
        macroGestureStrokes = added;
        macroGestureDuration = maxDur;
        return b.build();
    }

    public void startMacroPlayback() {
        if (macroPlaying) return;
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        ArrayList<MacroStroke> list = macroFromJson(prefs.getString(KEY_MACRO, ""));
        GestureDescription gd = buildMacroGesture(list);
        if (gd == null) {
            Log.d(TAG, "macro start blocked: empty");
            Ui.toast(this, "Chưa có macro — mở AutoClick & Macro → Ghi macro trong game");
            return;
        }
        if (spamming) stopSpam();
        macroPlaying = true;
        macroPending = false;
        macroFails = 0;
        macroIter = 0;
        macroDone = 0;
        macroCancel = 0;
        macroGesture = gd;
        Log.d(TAG, "macro start strokes=" + macroGestureStrokes + " dur=" + macroGestureDuration
                + " gap=" + macroLoopGapMs());
        handler.removeCallbacks(macroNextRunnable);
        dispatchMacroNext();
        updateMacroBubbleStyle();
        updatePanel();
    }

    private void dispatchMacroNext() {
        if (!macroPlaying || macroGesture == null) return;
        boolean ok = dispatchGesture(macroGesture, macroCallback, handler);
        if (!ok) {
            macroFails++;
            Log.d(TAG, "macro dispatch failed #" + macroFails);
            if (macroFails >= 20) {
                stopMacroPlayback();
            } else {
                handler.removeCallbacks(macroNextRunnable);
                handler.postDelayed(macroNextRunnable, 30L);
            }
        } else {
            macroFails = 0;
        }
    }

    public void stopMacroPlayback() {
        if (!macroPlaying) {
            updateMacroBubbleStyle();
            return;
        }
        macroPlaying = false;
        handler.removeCallbacks(macroNextRunnable);
        Log.d(TAG, "macro stop iter=" + macroIter + " done=" + macroDone + " cancel=" + macroCancel);
        updateMacroBubbleStyle();
        updatePanel();
    }

    // ----- nút MACRO nổi -----

    private void showMacroBubble() {
        if (macroBubble != null || wm == null) return;
        macroBubble = new TextView(this);
        macroBubble.setText("MACRO");
        macroBubble.setTextSize(13);
        macroBubble.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        macroBubble.setTextColor(Ui.BG);
        macroBubble.setGravity(Gravity.CENTER);
        macroBubble.setPadding(dp(10), dp(9), dp(10), dp(9));
        macroBubble.setElevation(dp(4));
        macroBubbleLp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
        macroBubbleLp.gravity = Gravity.TOP | Gravity.START;
        macroBubbleLp.x = prefs.getInt(KEY_MACRO_BX, dp(16));
        macroBubbleLp.y = prefs.getInt(KEY_MACRO_BY, dp(240));
        macroBubble.setOnTouchListener(new View.OnTouchListener() {
            float downRawX, downRawY;
            int startX, startY;
            boolean moved;
            @Override
            public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        downRawX = e.getRawX();
                        downRawY = e.getRawY();
                        startX = macroBubbleLp.x;
                        startY = macroBubbleLp.y;
                        moved = false;
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        float dx = e.getRawX() - downRawX;
                        float dy = e.getRawY() - downRawY;
                        if (!moved && (Math.abs(dx) > dp(6) || Math.abs(dy) > dp(6))) {
                            moved = true;
                            cancelMacroPending();
                            stopMacroPlayback();
                        }
                        if (moved) {
                            macroBubbleLp.x = startX + (int) dx;
                            macroBubbleLp.y = startY + (int) dy;
                            try { wm.updateViewLayout(macroBubble, macroBubbleLp); } catch (Exception ignored) {}
                        }
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        if (moved) {
                            prefs.edit().putInt(KEY_MACRO_BX, macroBubbleLp.x)
                                    .putInt(KEY_MACRO_BY, macroBubbleLp.y).apply();
                        } else if (e.getActionMasked() == MotionEvent.ACTION_UP) {
                            if (macroPlaying) {
                                stopMacroPlayback();
                            } else {
                                cancelMacroPending();
                                macroPending = true;
                                macroStartRunnable = new Runnable() {
                                    @Override
                                    public void run() {
                                        macroPending = false;
                                        macroStartRunnable = null;
                                        startMacroPlayback();
                                    }
                                };
                                handler.postDelayed(macroStartRunnable, 120L);
                            }
                        } else if (macroPlaying) {
                            Log.d(TAG, "macro bubble cancel while playing -> stop");
                            stopMacroPlayback();
                        }
                        updateMacroBubbleStyle();
                        return true;
                }
                return false;
            }
        });
        try {
            wm.addView(macroBubble, macroBubbleLp);
            Log.d(TAG, "macro bubble shown x=" + macroBubbleLp.x + " y=" + macroBubbleLp.y);
        } catch (Exception e) {
            macroBubble = null;
            Log.d(TAG, "macro bubble error " + e);
            return;
        }
        updateMacroBubbleStyle();
        macroBubble.post(new Runnable() {
            @Override
            public void run() {
                if (macroBubble == null || macroBubble.getParent() == null) return;
                int[] loc = new int[2];
                macroBubble.getLocationOnScreen(loc);
                Log.d(TAG, "macro bubble rect x=" + loc[0] + " y=" + loc[1]
                        + " w=" + macroBubble.getWidth() + " h=" + macroBubble.getHeight());
            }
        });
    }

    private void removeMacroBubble() {
        cancelMacroPending();
        stopMacroPlayback();
        if (macroBubble != null && wm != null) {
            try { wm.removeView(macroBubble); } catch (Exception ignored) {}
        }
        macroBubble = null;
        macroBubbleLp = null;
    }

    private void updateMacroBubbleStyle() {
        if (macroBubble == null) return;
        boolean active = macroPlaying || macroPending;
        macroBubble.setBackground(Ui.rounded(this, active ? Ui.ORANGE : 0xFFA855F7, 22, 0));
        macroBubble.setTextColor(Ui.BG);
    }

    private void cancelMacroPending() {
        if (macroStartRunnable != null) {
            handler.removeCallbacks(macroStartRunnable);
            macroStartRunnable = null;
        }
        macroPending = false;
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

        LinearLayout row4 = Ui.row(this);
        root.addView(row4);
        row4.addView(panelButton("Ghi macro", new View.OnClickListener() {
            @Override public void onClick(View v) {
                removePanel();
                showRecordBar();
            }
        }), panelBtnLp());
        panelMacroBtn = panelButton("Macro ▶", new View.OnClickListener() {
            @Override public void onClick(View v) {
                toggleMacro();
                updatePanel();
            }
        });
        row4.addView(panelMacroBtn, panelBtnLp());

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
        if (panelMacroBtn != null) {
            panelMacroBtn.setText(macroPlaying ? "Macro ■" : "Macro ▶");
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
        panelMacroBtn = null;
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
