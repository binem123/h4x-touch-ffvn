package com.h4x.touch;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;

/**
 * AutoClick Macro cho Free Fire VN: bấm lặp tại một điểm (nút Keo / Gloo Wall) bằng
 * AccessibilityService.dispatchGesture. Nút AUTO nổi: giữ để spam (hoặc chạm bật/tắt),
 * kéo để dời nút; ngón khác vẫn kéo tâm bình thường.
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

    private double intervalMs = 10.0;
    private double durationMs = 1.0;
    private boolean toggleMode = false;
    private boolean spamming = false;
    private boolean fingerDown = false;
    private boolean touchTracking = false;
    private long tapStartNanos = 0L;
    private int tapDone = 0;
    private int tapCancel = 0;
    private Runnable pendingHold;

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
        enableTouchTracking();
        Log.d(TAG, "service connected");
        if (prefs.getBoolean(KEY_PICKER, false)) showPicker();
        if (prefs.getBoolean(KEY_BUBBLE, false)) showBubble();
    }

    /**
     * Bật touch exploration + vùng passthrough toàn màn hình để mọi cú chạm vẫn đi thẳng
     * xuống game như bình thường, đồng thời service nhận được TYPE_TOUCH_INTERACTION_*
     * để biết lúc người dùng nhấc ngón tay khỏi nút AUTO (dispatchGesture sẽ hủy touch
     * stream của nút AUTO ngay ở cú tap đầu tiên).
     */
    private void enableTouchTracking() {
        if (Build.VERSION.SDK_INT < 30) {
            Log.d(TAG, "touch tracking unavailable sdk=" + Build.VERSION.SDK_INT);
            return;
        }
        try {
            AccessibilityServiceInfo info = getServiceInfo();
            if (info == null) return;
            info.flags |= AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
            info.eventTypes |= AccessibilityEvent.TYPE_TOUCH_INTERACTION_START
                    | AccessibilityEvent.TYPE_TOUCH_INTERACTION_END;
            setServiceInfo(info);
            applyPassthroughRegion();
            touchTracking = true;
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (touchTracking) applyPassthroughRegion();
                }
            }, 600L);
            Log.d(TAG, "touch tracking enabled");
        } catch (Exception e) {
            Log.d(TAG, "touch tracking error " + e);
        }
    }

    private void applyPassthroughRegion() {
        if (Build.VERSION.SDK_INT < 30) return;
        try {
            setTouchExplorationPassthroughRegion(Display.DEFAULT_DISPLAY,
                    new Region(-100000, -100000, 100000, 100000));
        } catch (Exception e) {
            Log.d(TAG, "passthrough error " + e);
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        int type = event.getEventType();
        if (type == AccessibilityEvent.TYPE_TOUCH_INTERACTION_START) {
            Log.d(TAG, "touch start");
        } else if (type == AccessibilityEvent.TYPE_TOUCH_INTERACTION_END) {
            Log.d(TAG, "touch end spamming=" + spamming + " fingerDown=" + fingerDown);
            if (!toggleMode && (spamming || fingerDown)) {
                fingerDown = false;
                cancelPendingHold();
                stopSpam();
            }
        }
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public boolean onUnbind(android.content.Intent intent) {
        removePicker();
        removeBubble();
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        removePicker();
        removeBubble();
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

    public void reloadPrefs() {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        intervalMs = clampMs(prefs.getFloat(KEY_INTERVAL, 10f));
        durationMs = clampMs(prefs.getFloat(KEY_DURATION, 1f));
        toggleMode = prefs.getInt(KEY_MODE, 0) == 1;
    }

    public void refreshConfig() {
        reloadPrefs();
        updateBubbleStyle();
    }

    public void setPickerVisible(boolean visible) {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_PICKER, visible).apply();
        if (visible) showPicker(); else removePicker();
    }

    public void setBubbleVisible(boolean visible) {
        if (prefs == null) prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_BUBBLE, visible).apply();
        if (visible) showBubble(); else removeBubble();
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
                        Log.d(TAG, "bubble down raw=" + e.getRawX() + "," + e.getRawY());
                        // Android cũ: dispatchGesture cắt stream nên không có ACTION_UP;
                        // chạm lại nút AUTO để tắt.
                        if (!toggleMode && spamming && !touchTracking) {
                            fingerDown = false;
                            cancelPendingHold();
                            stopSpam();
                            updateBubbleStyle();
                            return true;
                        }
                        downRawX = e.getRawX();
                        downRawY = e.getRawY();
                        startX = bubbleLp.x;
                        startY = bubbleLp.y;
                        moved = false;
                        fingerDown = true;
                        if (!toggleMode) {
                            cancelPendingHold();
                            pendingHold = new Runnable() {
                                @Override
                                public void run() {
                                    if (!fingerDown || moved || spamming) return;
                                    startSpam();
                                }
                            };
                            handler.postDelayed(pendingHold, 60L);
                        }
                        updateBubbleStyle();
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        float dx = e.getRawX() - downRawX;
                        float dy = e.getRawY() - downRawY;
                        if (!moved && (Math.abs(dx) > dp(6) || Math.abs(dy) > dp(6))) {
                            moved = true;
                            cancelPendingHold();
                            if (!toggleMode) stopSpam();
                        }
                        if (moved) {
                            bubbleLp.x = startX + (int) dx;
                            bubbleLp.y = startY + (int) dy;
                            try { wm.updateViewLayout(bubble, bubbleLp); } catch (Exception ignored) {}
                        }
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        Log.d(TAG, "bubble up moved=" + moved + " action=" + e.getActionMasked());
                        cancelPendingHold();
                        if (moved) {
                            fingerDown = false;
                            prefs.edit().putInt(KEY_BX, bubbleLp.x).putInt(KEY_BY, bubbleLp.y).apply();
                            if (!toggleMode) stopSpam();
                        } else if (e.getActionMasked() == MotionEvent.ACTION_UP) {
                            fingerDown = false;
                            if (toggleMode) {
                                if (spamming) stopSpam(); else startSpam();
                            } else {
                                stopSpam();
                            }
                        } else {
                            if (!toggleMode && touchTracking) {
                                // Cú tap đầu của dispatchGesture hủy stream của nút AUTO;
                                // vẫn đang giữ — nhả tay sẽ báo qua touch interaction end.
                                Log.d(TAG, "hold cancel ignored");
                            } else if (!toggleMode && spamming) {
                                Log.d(TAG, "hold cancel ignored (fallback)");
                                fingerDown = false;
                            } else {
                                fingerDown = false;
                                stopSpam();
                            }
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
        fingerDown = false;
        cancelPendingHold();
        stopSpam();
        if (bubble != null && wm != null) {
            try { wm.removeView(bubble); } catch (Exception ignored) {}
        }
        bubble = null;
        bubbleLp = null;
    }

    private void updateBubbleStyle() {
        if (bubble == null) return;
        boolean active = spamming || (fingerDown && !toggleMode);
        bubble.setBackground(Ui.rounded(this, active ? Ui.ORANGE : Ui.CYAN, 22, Ui.ORANGE));
        bubble.setTextColor(Ui.BG);
    }

    private void cancelPendingHold() {
        if (pendingHold != null) {
            handler.removeCallbacks(pendingHold);
            pendingHold = null;
        }
    }

    // ---------------- auto click engine ----------------

    private void startSpam() {
        if (spamming) return;
        reloadPrefs();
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
        long dur = Math.max(1L, Math.round(durationMs));
        try {
            Path path = new Path();
            path.moveTo((float) tx, (float) ty);
            GestureDescription.StrokeDescription stroke =
                    new GestureDescription.StrokeDescription(path, 0L, dur);
            GestureDescription gd = new GestureDescription.Builder()
                    .addStroke(stroke)
                    .build();
            tapStartNanos = System.nanoTime();
            boolean ok = dispatchGesture(gd, tapCallback, handler);
            if (!ok) {
                Log.d(TAG, "dispatch failed");
                stopSpam();
            }
        } catch (Exception e) {
            Log.d(TAG, "dispatch error " + e);
            stopSpam();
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
