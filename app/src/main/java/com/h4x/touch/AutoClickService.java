package com.h4x.touch;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.accessibilityservice.GestureDescription.StrokeDescription;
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
    private static final long SETUP_DURATION_MS = 30000L;
    private static final long SETUP_RENEW_MS = 12000L;
    private static final int SINK_SIZE = 4;

    private static volatile AutoClickService instance;

    private SharedPreferences prefs;
    private WindowManager wm;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private View picker;
    private WindowManager.LayoutParams pickerLp;
    private TextView bubble;
    private WindowManager.LayoutParams bubbleLp;
    private View sink;
    private WindowManager.LayoutParams sinkLp;
    private int sinkX = SINK_SIZE / 2;
    private int sinkY = SINK_SIZE / 2;
    private StrokeDescription setupStroke;
    private boolean setupBusy = false;
    private boolean setupEnding = false;
    private boolean tapInFlight = false;
    private boolean setupAfterTap = false;

    private double intervalMs = 10.0;
    private double durationMs = 1.0;
    private boolean toggleMode = false;
    private boolean spamming = false;
    private boolean fingerDown = false;
    private long tapStartNanos = 0L;
    private int tapDone = 0;
    private int tapCancel = 0;
    private Runnable pendingHold;

    private final Runnable setupRenewRunnable = new Runnable() {
        @Override
        public void run() {
            renewSetupStroke();
        }
    };

    private final Runnable setupRetryRunnable = new Runnable() {
        @Override
        public void run() {
            ensureSetupStroke();
        }
    };

    private final Runnable spamRunnable = new Runnable() {
        @Override
        public void run() {
            performTap();
        }
    };

    private final GestureResultCallback tapCallback = new GestureResultCallback() {
        @Override
        public void onCompleted(GestureDescription gestureDescription) {
            tapInFlight = false;
            tapDone++;
            afterTap(false);
        }

        @Override
        public void onCancelled(GestureDescription gestureDescription) {
            tapInFlight = false;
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
        boolean wasToggle = toggleMode;
        reloadPrefs();
        if (toggleMode != wasToggle) {
            if (toggleMode) {
                stopSpam(false);
                teardownSetup(true);
            } else if (bubble != null) {
                createSinkIfNeeded();
            }
        }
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
                                    if (toggleMode) startSpam(); else startHoldSpam();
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
                        fingerDown = false;
                        cancelPendingHold();
                        if (moved) {
                            prefs.edit().putInt(KEY_BX, bubbleLp.x).putInt(KEY_BY, bubbleLp.y).apply();
                            if (!toggleMode) stopSpam();
                        } else if (e.getActionMasked() == MotionEvent.ACTION_UP) {
                            if (toggleMode) {
                                if (spamming) stopSpam(); else startSpam();
                            } else {
                                stopSpam();
                            }
                        } else {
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
        if (!toggleMode) createSinkIfNeeded();
    }

    private void removeBubble() {
        fingerDown = false;
        cancelPendingHold();
        stopSpam(false);
        if (bubble != null && wm != null) {
            try { wm.removeView(bubble); } catch (Exception ignored) {}
        }
        bubble = null;
        bubbleLp = null;
        teardownSetup(true);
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

    // ---------------- setup stroke: keeps user touch streams alive ----------------

    private void createSinkIfNeeded() {
        if (wm == null || toggleMode) return;
        if (sink != null) {
            ensureSetupStroke();
            return;
        }
        View v = new View(this);
        v.setClickable(true);
        sinkLp = new WindowManager.LayoutParams(
                SINK_SIZE, SINK_SIZE,
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
        sinkLp.gravity = Gravity.TOP | Gravity.START;
        sinkLp.x = 0;
        sinkLp.y = 0;
        try {
            wm.addView(v, sinkLp);
            sink = v;
            v.post(new Runnable() {
                @Override
                public void run() {
                    if (sink == null || sink.getParent() == null) return;
                    int[] loc = new int[2];
                    sink.getLocationOnScreen(loc);
                    sinkX = loc[0] + sink.getWidth() / 2;
                    sinkY = loc[1] + sink.getHeight() / 2;
                    Log.d(TAG, "sink rect x=" + loc[0] + " y=" + loc[1]
                            + " w=" + sink.getWidth() + " h=" + sink.getHeight());
                    ensureSetupStroke();
                }
            });
        } catch (Exception e) {
            sink = null;
            Log.d(TAG, "sink error " + e);
        }
    }

    private void removeSinkNow() {
        if (sink != null && wm != null) {
            try { wm.removeView(sink); } catch (Exception ignored) {}
        }
        sink = null;
        sinkLp = null;
    }

    private void ensureSetupStroke() {
        if (toggleMode || bubble == null || sink == null) return;
        if (setupStroke != null || setupBusy || setupEnding || spamming) return;
        if (tapInFlight) {
            setupAfterTap = true;
            return;
        }
        final int[] loc = new int[2];
        sink.getLocationOnScreen(loc);
        sinkX = loc[0] + sink.getWidth() / 2;
        sinkY = loc[1] + sink.getHeight() / 2;
        Path p = new Path();
        p.moveTo(sinkX, sinkY);
        final StrokeDescription sd = new StrokeDescription(p, 0L, SETUP_DURATION_MS, true);
        GestureDescription gd = new GestureDescription.Builder().addStroke(sd).build();
        setupBusy = true;
        boolean ok = dispatchGesture(gd, new GestureResultCallback() {
            @Override
            public void onCompleted(GestureDescription gestureDescription) {
                setupBusy = false;
                setupStroke = sd;
                Log.d(TAG, "setup open");
                scheduleSetupRenew();
            }

            @Override
            public void onCancelled(GestureDescription gestureDescription) {
                setupBusy = false;
                setupStroke = null;
                Log.d(TAG, "setup cancelled");
                scheduleSetupRetry();
            }
        }, handler);
        if (!ok) {
            setupBusy = false;
            setupStroke = null;
            scheduleSetupRetry();
        }
    }

    private void renewSetupStroke() {
        if (setupStroke == null || toggleMode || sink == null || bubble == null) return;
        if (setupBusy || setupEnding || spamming || tapInFlight) {
            handler.postDelayed(setupRenewRunnable, 500L);
            return;
        }
        Path p = new Path();
        p.moveTo(sinkX, sinkY);
        final StrokeDescription next = setupStroke.continueStroke(p, 0L, SETUP_DURATION_MS, true);
        if (next == null) return;
        GestureDescription gd = new GestureDescription.Builder().addStroke(next).build();
        setupBusy = true;
        boolean ok = dispatchGesture(gd, new GestureResultCallback() {
            @Override
            public void onCompleted(GestureDescription gestureDescription) {
                setupBusy = false;
                setupStroke = next;
                Log.d(TAG, "setup renewed");
                scheduleSetupRenew();
            }

            @Override
            public void onCancelled(GestureDescription gestureDescription) {
                setupBusy = false;
                setupStroke = null;
                Log.d(TAG, "setup renew cancelled");
                scheduleSetupRetry();
            }
        }, handler);
        if (!ok) {
            setupBusy = false;
            setupStroke = null;
            scheduleSetupRetry();
        }
    }

    private void scheduleSetupRenew() {
        handler.removeCallbacks(setupRenewRunnable);
        if (!toggleMode && setupStroke != null && sink != null && bubble != null) {
            handler.postDelayed(setupRenewRunnable, SETUP_RENEW_MS);
        }
    }

    private void scheduleSetupRetry() {
        handler.removeCallbacks(setupRetryRunnable);
        if (!toggleMode && sink != null && bubble != null) {
            handler.postDelayed(setupRetryRunnable, 300L);
        }
    }

    private void teardownSetup(final boolean removeSinkAfter) {
        handler.removeCallbacks(setupRenewRunnable);
        handler.removeCallbacks(setupRetryRunnable);
        if (setupBusy || setupEnding) {
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    teardownSetup(removeSinkAfter);
                }
            }, 30L);
            return;
        }
        if (setupStroke != null) {
            final StrokeDescription old = setupStroke;
            setupStroke = null;
            Path p = new Path();
            p.moveTo(sinkX, sinkY);
            StrokeDescription end = old.continueStroke(p, 0L, 1L, false);
            if (end != null) {
                setupEnding = true;
                boolean ok = dispatchGesture(
                        new GestureDescription.Builder().addStroke(end).build(),
                        new GestureResultCallback() {
                            @Override
                            public void onCompleted(GestureDescription gestureDescription) {
                                setupEnding = false;
                                Log.d(TAG, "setup closed");
                                if (removeSinkAfter) removeSinkNow();
                            }

                            @Override
                            public void onCancelled(GestureDescription gestureDescription) {
                                setupEnding = false;
                                Log.d(TAG, "setup end cancelled");
                                if (removeSinkAfter) removeSinkNow();
                            }
                        }, handler);
                if (!ok) {
                    setupEnding = false;
                    if (removeSinkAfter) removeSinkNow();
                    return;
                }
                if (removeSinkAfter) {
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            removeSinkNow();
                        }
                    }, 300L);
                }
                return;
            }
        }
        if (removeSinkAfter) removeSinkNow();
    }

    // ---------------- auto click engine ----------------

    private void startHoldSpam() {
        if (!fingerDown || spamming) return;
        if (toggleMode) {
            startSpam();
            return;
        }
        if (setupBusy || setupEnding) {
            cancelPendingHold();
            pendingHold = new Runnable() {
                @Override
                public void run() {
                    if (!fingerDown || spamming) return;
                    if (toggleMode) startSpam(); else startHoldSpam();
                }
            };
            handler.postDelayed(pendingHold, 10L);
            return;
        }
        if (setupStroke == null) {
            Log.d(TAG, "hold spam without setup");
            startSpam();
            return;
        }
        final StrokeDescription old = setupStroke;
        setupStroke = null;
        handler.removeCallbacks(setupRenewRunnable);
        Path p = new Path();
        p.moveTo(sinkX, sinkY);
        final StrokeDescription end = old.continueStroke(p, 0L, 1L, false);
        if (end == null) {
            startSpam();
            return;
        }
        setupEnding = true;
        boolean ok = dispatchGesture(
                new GestureDescription.Builder().addStroke(end).build(),
                new GestureResultCallback() {
                    @Override
                    public void onCompleted(GestureDescription gestureDescription) {
                        setupEnding = false;
                        Log.d(TAG, "setup closed");
                        if (fingerDown && !spamming) startSpam(); else ensureSetupStroke();
                    }

                    @Override
                    public void onCancelled(GestureDescription gestureDescription) {
                        setupEnding = false;
                        Log.d(TAG, "setup end cancelled");
                        if (fingerDown && !spamming) startSpam(); else ensureSetupStroke();
                    }
                }, handler);
        if (!ok) {
            setupEnding = false;
            Log.d(TAG, "setup end dispatch failed");
            if (fingerDown && !spamming) startSpam(); else ensureSetupStroke();
        }
    }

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
        setupAfterTap = false;
        tapDone = 0;
        tapCancel = 0;
        Log.d(TAG, "start target=" + tx + "," + ty + " duration=" + durationMs
                + " interval=" + intervalMs + " toggle=" + toggleMode);
        handler.removeCallbacks(spamRunnable);
        handler.post(spamRunnable);
        updateBubbleStyle();
    }

    private void stopSpam() {
        stopSpam(true);
    }

    private void stopSpam(boolean reschedule) {
        boolean was = spamming;
        spamming = false;
        handler.removeCallbacks(spamRunnable);
        if (was) Log.d(TAG, "stop done=" + tapDone + " cancel=" + tapCancel);
        updateBubbleStyle();
        if (reschedule && !toggleMode && bubble != null) {
            if (tapInFlight) setupAfterTap = true; else ensureSetupStroke();
        }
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
            tapInFlight = true;
            boolean ok = dispatchGesture(gd, tapCallback, handler);
            if (!ok) {
                tapInFlight = false;
                Log.d(TAG, "dispatch failed");
                stopSpam();
            }
        } catch (Exception e) {
            tapInFlight = false;
            Log.d(TAG, "dispatch error " + e);
            stopSpam();
        }
    }

    private void afterTap(boolean cancelled) {
        if (!spamming) {
            if (setupAfterTap) {
                setupAfterTap = false;
                ensureSetupStroke();
            }
            return;
        }
        long intervalNanos = Math.max(0L, (long) (intervalMs * 1_000_000.0));
        long nextStart = tapStartNanos + intervalNanos;
        long delayNanos = nextStart - System.nanoTime();
        long delayMs = delayNanos > 0L ? delayNanos / 1_000_000L : 0L;
        if (cancelled && delayMs < 1L) delayMs = 1L;
        handler.removeCallbacks(spamRunnable);
        handler.postDelayed(spamRunnable, Math.max(0L, delayMs));
    }
}
