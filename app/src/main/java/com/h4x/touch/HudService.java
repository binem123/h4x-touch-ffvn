package com.h4x.touch;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ServiceInfo;
import android.graphics.PixelFormat;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

public class HudService extends Service {
    private static final String CHANNEL_ID = "h4x_hud";
    private static final int NOTIFICATION_ID = 4201;
    public static final String ACTION_STOP = "com.h4x.touch.action.STOP_HUD";

    private WindowManager wm;
    private LinearLayout overlay;
    private WindowManager.LayoutParams params;
    private LinearLayout panel;
    private TextView fpsView;
    private TextView tempView;
    private TextView ramView;
    private TextView pointerView;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int frames = 0;
    private long lastFpsTime = 0;
    private boolean destroyed = false;

    private final Choreographer.FrameCallback frameCallback = new Choreographer.FrameCallback() {
        @Override
        public void doFrame(long frameTimeNanos) {
            if (destroyed) return;
            frames++;
            long now = SystemClock.uptimeMillis();
            if (lastFpsTime == 0L) lastFpsTime = now;
            else if (now - lastFpsTime >= 1000L) {
                final int fps = frames;
                frames = 0;
                lastFpsTime = now;
                if (fpsView != null) fpsView.setText("FPS HUD (ước lượng): " + fps);
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    };

    private final Runnable refreshRunnable = new Runnable() {
        @Override
        public void run() {
            if (destroyed) return;
            refreshReadings();
            handler.postDelayed(this, 1000L);
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        createChannelAndForeground();
        if (!Settings.canDrawOverlays(this)) {
            stopSelf();
            return;
        }
        if (!addOverlay()) stopSelf();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && ACTION_STOP.equals(intent.getAction())) {
            stopSelf();
            return START_NOT_STICKY;
        }
        if (overlay == null && Settings.canDrawOverlays(this)) addOverlay();
        return START_NOT_STICKY;
    }

    private void createChannelAndForeground() {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (nm == null) return;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel ch = new NotificationChannel(
                    CHANNEL_ID, "H4X Touch FF VN HUD", NotificationManager.IMPORTANCE_LOW);
            ch.setDescription("HUD nổi cho Free Fire VN");
            nm.createNotificationChannel(ch);
        }
        PendingIntent stop = PendingIntent.getService(this, 2,
                new Intent(this, HudService.class).setAction(ACTION_STOP),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder b = Build.VERSION.SDK_INT >= 26
                ? new Notification.Builder(this, CHANNEL_ID)
                : new Notification.Builder(this);
        b.setSmallIcon(R.drawable.ic_stat_hud)
                .setContentTitle("H4X Touch FF VN HUD")
                .setContentText("HUD đang chạy cho Free Fire VN")
                .setOngoing(true)
                .setContentIntent(PendingIntent.getActivity(this, 1,
                        new Intent(this, MainActivity.class),
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE))
                .addAction(new Notification.Action.Builder(
                        android.R.drawable.ic_menu_close_clear_cancel, "Dừng", stop).build());
        Notification notif = b.build();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(NOTIFICATION_ID, notif, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        } else {
            startForeground(NOTIFICATION_ID, notif);
        }
    }

    private boolean addOverlay() {
        try {
            wm = (WindowManager) getSystemService(WINDOW_SERVICE);
            if (wm == null) return false;

            overlay = new LinearLayout(this);
            overlay.setOrientation(LinearLayout.VERTICAL);
            overlay.setPadding(0, 0, 0, 0);

            final TextView bubble = new TextView(this);
            bubble.setText("H4X");
            bubble.setTextSize(14);
            bubble.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            bubble.setTextColor(Ui.BG);
            bubble.setGravity(Gravity.CENTER);
            bubble.setPadding(Ui.dp(this, 12), Ui.dp(this, 10), Ui.dp(this, 12), Ui.dp(this, 10));
            bubble.setBackground(Ui.rounded(this, Ui.CYAN, 22, Ui.ORANGE));
            overlay.addView(bubble, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            panel = new LinearLayout(this);
            panel.setOrientation(LinearLayout.VERTICAL);
            panel.setBackground(Ui.rounded(this, Ui.CARD, 16, Ui.CYAN));
            panel.setPadding(Ui.dp(this, 12), Ui.dp(this, 12), Ui.dp(this, 12), Ui.dp(this, 12));
            panel.setVisibility(View.GONE);
            LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(
                    Ui.dp(this, 230), ViewGroup.LayoutParams.WRAP_CONTENT);
            plp.setMargins(0, Ui.dp(this, 8), 0, 0);
            overlay.addView(panel, plp);

            panel.addView(Ui.text(this, "HUD Free Fire VN", 15, Ui.TEXT, true));
            fpsView = Ui.text(this, "FPS HUD (ước lượng): --", 12, Ui.CYAN, false);
            tempView = Ui.text(this, "Nhiệt độ pin: --", 12, Ui.TEXT, false);
            ramView = Ui.text(this, "RAM trống: --", 12, Ui.TEXT, false);
            pointerView = Ui.text(this, "Con trỏ: --", 12, Ui.TEXT, false);
            panel.addView(fpsView);
            panel.addView(tempView);
            panel.addView(ramView);
            panel.addView(pointerView);
            Ui.addButton(this, panel, "Dừng HUD", true, v -> stopSelf());
            Ui.addButton(this, panel, "Đóng", false, v -> panel.setVisibility(View.GONE));

            params = new WindowManager.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    Build.VERSION.SDK_INT >= 26
                            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                            : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                            | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
                            | (CompetitiveMode.isActive(this)
                                    ? WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON : 0),
                    PixelFormat.TRANSLUCENT);
            params.gravity = Gravity.TOP | Gravity.START;
            params.x = Ui.dp(this, 16);
            params.y = Ui.dp(this, 140);

            bubble.setOnTouchListener(new View.OnTouchListener() {
                float downX, downY;
                int startX, startY;
                boolean moved;
                @Override public boolean onTouch(View v, MotionEvent e) {
                    switch (e.getActionMasked()) {
                        case MotionEvent.ACTION_DOWN:
                            downX = e.getRawX();
                            downY = e.getRawY();
                            startX = params.x;
                            startY = params.y;
                            moved = false;
                            return true;
                        case MotionEvent.ACTION_MOVE:
                            float dx = e.getRawX() - downX;
                            float dy = e.getRawY() - downY;
                            if (!moved && (Math.abs(dx) > Ui.dp(getApplicationContext(), 6)
                                    || Math.abs(dy) > Ui.dp(getApplicationContext(), 6))) moved = true;
                            if (moved) {
                                params.x = startX + (int) dx;
                                params.y = startY + (int) dy;
                                try { wm.updateViewLayout(overlay, params); } catch (Exception ignored) {}
                            }
                            return true;
                        case MotionEvent.ACTION_UP:
                            if (!moved) {
                                panel.setVisibility(panel.getVisibility() == View.VISIBLE
                                        ? View.GONE : View.VISIBLE);
                                refreshReadings();
                            }
                            return true;
                        default:
                            return false;
                    }
                }
            });

            wm.addView(overlay, params);
            Choreographer.getInstance().postFrameCallback(frameCallback);
            handler.post(refreshRunnable);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void refreshReadings() {
        if (destroyed) return;
        try {
            Intent battery = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            int tenths = battery == null ? Integer.MIN_VALUE
                    : battery.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, Integer.MIN_VALUE);
            int level = battery == null ? Integer.MIN_VALUE : battery.getIntExtra(BatteryManager.EXTRA_LEVEL, Integer.MIN_VALUE);
            int scale = battery == null ? Integer.MIN_VALUE : battery.getIntExtra(BatteryManager.EXTRA_SCALE, Integer.MIN_VALUE);
            if (tempView != null) {
                StringBuilder sb = new StringBuilder();
                if (level != Integer.MIN_VALUE && scale > 0) {
                    sb.append("Pin: ").append(Math.round(level * 100f / scale)).append("%");
                } else {
                    sb.append("Pin: --");
                }
                sb.append(tenths == Integer.MIN_VALUE
                        ? " • Nhiệt độ: --"
                        : String.format(" • Nhiệt độ: %.1f°C", tenths / 10f));
                tempView.setText(sb.toString());
            }
        } catch (Exception e) {
            if (tempView != null) tempView.setText("Pin: -- • Nhiệt độ: --");
        }
        try {
            ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
            if (am != null && ramView != null) {
                ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
                am.getMemoryInfo(mi);
                ramView.setText("RAM trống: " + (mi.availMem / 1048576L) + " MB");
            }
        } catch (Exception ignored) {}
        if (pointerView != null) {
            pointerView.setText("Con trỏ: " + Ui.getPointerSpeed(this));
        }
    }

    @Override
    public void onDestroy() {
        destroyed = true;
        handler.removeCallbacks(refreshRunnable);
        try { Choreographer.getInstance().removeFrameCallback(frameCallback); } catch (Exception ignored) {}
        if (wm != null && overlay != null) {
            try { wm.removeView(overlay); } catch (Exception ignored) {}
        }
        overlay = null;
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
