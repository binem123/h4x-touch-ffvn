package com.h4x.touch;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;

/** One-tap competitive mode: boost pointer speed, DND, long screen timeout and HUD. */
public final class CompetitiveMode {
    private static final String PREFS = "h4x_touch";
    private static final String KEY_ACTIVE = "competitive_mode";
    private static final String KEY_ORIG_SPEED = "competitive_orig_speed";
    private static final String KEY_ORIG_TIMEOUT = "competitive_orig_timeout";
    private static final String KEY_ORIG_DND = "competitive_orig_dnd";
    public static final int BOOST_SPEED = 4;
    public static final int SCREEN_TIMEOUT_MS = 30 * 60 * 1000;

    private CompetitiveMode() {}

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean isActive(Context c) {
        return prefs(c).getBoolean(KEY_ACTIVE, false);
    }

    public static boolean canEnable(Context c) {
        return Settings.canDrawOverlays(c) && Settings.System.canWrite(c);
    }

    public static boolean enable(Context c) {
        if (!Settings.System.canWrite(c)) return false;
        SharedPreferences p = prefs(c);
        if (!p.getBoolean(KEY_ACTIVE, false)) {
            int origTimeout = 30000;
            try {
                origTimeout = Settings.System.getInt(c.getContentResolver(), Settings.System.SCREEN_OFF_TIMEOUT, 30000);
            } catch (Exception ignored) {}
            p.edit()
                    .putInt(KEY_ORIG_SPEED, Ui.getPointerSpeed(c))
                    .putInt(KEY_ORIG_TIMEOUT, origTimeout)
                    .apply();
        }
        Ui.setPointerSpeed(c, BOOST_SPEED);
        try {
            Settings.System.putInt(c.getContentResolver(), Settings.System.SCREEN_OFF_TIMEOUT, SCREEN_TIMEOUT_MS);
        } catch (Exception ignored) {}
        applyDnd(c, true);
        startHud(c);
        p.edit().putBoolean(KEY_ACTIVE, true).apply();
        return true;
    }

    public static void disable(Context c) {
        SharedPreferences p = prefs(c);
        if (Settings.System.canWrite(c)) {
            if (p.contains(KEY_ORIG_SPEED)) Ui.setPointerSpeed(c, p.getInt(KEY_ORIG_SPEED, 0));
            if (p.contains(KEY_ORIG_TIMEOUT)) {
                try {
                    Settings.System.putInt(c.getContentResolver(), Settings.System.SCREEN_OFF_TIMEOUT,
                            p.getInt(KEY_ORIG_TIMEOUT, 30000));
                } catch (Exception ignored) {}
            }
        }
        applyDnd(c, false);
        try {
            c.startService(new Intent(c, HudService.class).setAction(HudService.ACTION_STOP));
        } catch (Exception ignored) {}
        p.edit().putBoolean(KEY_ACTIVE, false)
                .remove(KEY_ORIG_SPEED).remove(KEY_ORIG_TIMEOUT).remove(KEY_ORIG_DND).apply();
    }

    public static boolean toggle(Context c) {
        if (isActive(c)) {
            disable(c);
            return false;
        }
        return enable(c);
    }

    private static void applyDnd(Context c, boolean enable) {
        try {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm == null || !nm.isNotificationPolicyAccessGranted()) return;
            SharedPreferences p = prefs(c);
            if (enable) {
                if (!p.contains(KEY_ORIG_DND)) {
                    p.edit().putInt(KEY_ORIG_DND, nm.getCurrentInterruptionFilter()).apply();
                }
                nm.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_PRIORITY);
            } else {
                int orig = p.getInt(KEY_ORIG_DND, NotificationManager.INTERRUPTION_FILTER_ALL);
                nm.setInterruptionFilter(orig);
            }
        } catch (Exception ignored) {}
    }

    public static void startHud(Context c) {
        if (!Settings.canDrawOverlays(c)) return;
        try {
            Intent i = new Intent(c, HudService.class);
            if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(i);
            else c.startService(i);
        } catch (Exception ignored) {}
    }
}
