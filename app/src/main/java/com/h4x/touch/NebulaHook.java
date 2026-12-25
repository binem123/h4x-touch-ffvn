package com.h4x.touch;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.reflect.Method;

/**
 * Cầu nối được Nebula Touch (bản patch) gọi vào: gắn hàng AutoClick Macro trong Cài đặt
 * và gắn nút AutoClick / Siêu Max vào menu nổi trong game của Nebula.
 */
public final class NebulaHook {
    private NebulaHook() {}

    public static void attachSettings(View root) {
        if (root == null) return;
        try {
            final Context ctx = root.getContext();
            int id = root.getResources().getIdentifier(
                    "btn_h4x_autoclick", "id", ctx.getPackageName());
            if (id == 0) return;
            View row = root.findViewById(id);
            if (row == null) return;
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openAutoClickActivity(ctx);
                }
            });
        } catch (Throwable ignored) {}
    }

    public static void attachMenu(View root) {
        if (root == null) return;
        try {
            final Context ctx = root.getContext();
            int idAuto = root.getResources().getIdentifier(
                    "button_h4x_autoclick", "id", ctx.getPackageName());
            if (idAuto != 0) {
                View v = root.findViewById(idAuto);
                if (v != null) {
                    v.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            onMenuMacro(ctx);
                        }
                    });
                }
            }
            int idMax = root.getResources().getIdentifier(
                    "button_h4x_maxfixlag", "id", ctx.getPackageName());
            if (idMax != 0) {
                View v = root.findViewById(idMax);
                if (v != null) {
                    v.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            onMenuMaxFixLag(ctx);
                        }
                    });
                }
            }
        } catch (Throwable ignored) {}
    }

    // ---------------- Game Space: khoá FPS / khoá Hz ----------------

    private static final int[] LOCK_FPS_VALUES = {0, 30, 45, 60, 90, 120};
    private static final int[] LOCK_HZ_VALUES = {0, 60, 90, 120, 144};
    private static Context gsCtx;
    private static SeekBar gsFpsSeek;
    private static SeekBar gsHzSeek;
    private static TextView gsFpsVal;
    private static TextView gsHzVal;
    private static String gsPackage;

    private static View findView(View root, Context ctx, String name) {
        int id = root.getResources().getIdentifier(name, "id", ctx.getPackageName());
        return id == 0 ? null : root.findViewById(id);
    }

    private static String lockLabel(int value, String unit) {
        return value <= 0 ? "Tắt" : value + " " + unit;
    }

    private static final String[] LOCK_DOWNSCALE = {"disable", "0.85", "0.75", "0.65", "0.5", "0.3"};

    private static String downscaleFor(Context ctx, String pkg) {
        int tier = 0;
        try {
            tier = ctx.getSharedPreferences("grafis_prefs", 0).getInt(pkg + "_texture", 0);
        } catch (Throwable ignored) {}
        if (tier < 0) tier = 0;
        if (tier >= LOCK_DOWNSCALE.length) tier = LOCK_DOWNSCALE.length - 1;
        return LOCK_DOWNSCALE[tier];
    }

    /** Áp mức downscale theo tầng đồ họa + lock FPS cho game hiện tại (GameManager). */
    private static void applyGameTuning(final Context ctx, final String pkg) {
        if (ctx == null || pkg == null) return;
        try {
            int fps = ctx.getSharedPreferences("grafis_prefs", 0).getInt(pkg + "_lock_fps", 0);
            final String cmd = "cmd game set --downscale " + downscaleFor(ctx, pkg)
                    + " --fps " + fps + " " + pkg;
            new Thread(new Runnable() {
                @Override public void run() {
                    try { nebulaExec(cmd); } catch (Throwable ignored) {}
                }
            }, "h4x-game-tuning").start();
        } catch (Throwable ignored) {}
    }

    private static void hookPostTouch(View v, final long delayMs) {
        if (v == null) return;
        v.setOnTouchListener(new View.OnTouchListener() {
            @Override public boolean onTouch(final View view, MotionEvent e) {
                if (e.getActionMasked() == MotionEvent.ACTION_UP
                        || e.getActionMasked() == MotionEvent.ACTION_CANCEL) {
                    view.postDelayed(new Runnable() {
                        @Override public void run() {
                            applyGameTuning(gsCtx, gsPackage);
                        }
                    }, delayMs);
                }
                return false;
            }
        });
    }

    public static void attachGameSpace(View root) {
        if (root == null) return;
        try {
            Context ctx = root.getContext();
            gsCtx = ctx.getApplicationContext();
            gsFpsSeek = (SeekBar) findView(root, ctx, "spaceLockFpsSeek");
            gsHzSeek = (SeekBar) findView(root, ctx, "spaceLockHzSeek");
            gsFpsVal = (TextView) findView(root, ctx, "spaceLockFpsValue");
            gsHzVal = (TextView) findView(root, ctx, "spaceLockHzValue");
            if (gsFpsSeek == null || gsHzSeek == null) return;
            hookPostTouch(findView(root, ctx, "spaceTextureSeek"), 450L);
            hookPostTouch(findView(root, ctx, "spaceSharpSwitch"), 450L);
            hookPostTouch(findView(root, ctx, "btn_space_graphics_reset"), 550L);
            gsFpsSeek.setMax(LOCK_FPS_VALUES.length - 1);
            gsHzSeek.setMax(LOCK_HZ_VALUES.length - 1);
            gsFpsSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (progress >= 0 && progress < LOCK_FPS_VALUES.length && gsFpsVal != null) {
                        gsFpsVal.setText(lockLabel(LOCK_FPS_VALUES[progress], "FPS"));
                    }
                }
                @Override public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override public void onStopTrackingTouch(SeekBar seekBar) {
                    saveLock(seekBar.getProgress(), true);
                }
            });
            gsHzSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (progress >= 0 && progress < LOCK_HZ_VALUES.length && gsHzVal != null) {
                        gsHzVal.setText(lockLabel(LOCK_HZ_VALUES[progress], "Hz"));
                    }
                }
                @Override public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override public void onStopTrackingTouch(SeekBar seekBar) {
                    saveLock(seekBar.getProgress(), false);
                }
            });
            refreshGameSpaceLocks();
        } catch (Throwable ignored) {}
    }

    public static void setGamePackage(String pkg) {
        if (pkg == null || pkg.equals(gsPackage)) return;
        gsPackage = pkg;
        refreshGameSpaceLocks();
        final Context ctx = gsCtx;
        if (ctx != null) {
            new Thread(new Runnable() {
                @Override public void run() {
                    applyGameTuning(ctx, pkg);
                    try {
                        int hz = ctx.getSharedPreferences("grafis_prefs", 0).getInt(pkg + "_lock_hz", 0);
                        if (hz <= 0) {
                            nebulaExec("settings delete system min_refresh_rate; settings delete system peak_refresh_rate");
                        } else {
                            nebulaExec("settings put system min_refresh_rate " + hz
                                    + "; settings put system peak_refresh_rate " + hz);
                        }
                    } catch (Throwable ignored) {}
                }
            }, "h4x-lock-restore").start();
        }
    }

    private static int indexOf(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) if (arr[i] == value) return i;
        return 0;
    }

    private static void refreshGameSpaceLocks() {
        if (gsCtx == null || gsPackage == null) return;
        try {
            SharedPreferences sp = gsCtx.getSharedPreferences("grafis_prefs", 0);
            int fi = indexOf(LOCK_FPS_VALUES, sp.getInt(gsPackage + "_lock_fps", 0));
            int hi = indexOf(LOCK_HZ_VALUES, sp.getInt(gsPackage + "_lock_hz", 0));
            if (gsFpsSeek != null) gsFpsSeek.setProgress(fi);
            if (gsHzSeek != null) gsHzSeek.setProgress(hi);
            if (gsFpsVal != null) gsFpsVal.setText(lockLabel(LOCK_FPS_VALUES[fi], "FPS"));
            if (gsHzVal != null) gsHzVal.setText(lockLabel(LOCK_HZ_VALUES[hi], "Hz"));
        } catch (Throwable ignored) {}
    }

    private static void saveLock(int index, final boolean isFps) {
        final Context ctx = gsCtx;
        final String pkg = gsPackage;
        if (ctx == null || pkg == null) return;
        final int[] values = isFps ? LOCK_FPS_VALUES : LOCK_HZ_VALUES;
        final int value = values[Math.max(0, Math.min(index, values.length - 1))];
        ctx.getSharedPreferences("grafis_prefs", 0).edit()
                .putInt(pkg + (isFps ? "_lock_fps" : "_lock_hz"), value).apply();
        new Thread(new Runnable() {
            @Override public void run() {
                try {
                    if (isFps) {
                        nebulaExec("cmd game set --downscale " + downscaleFor(ctx, pkg)
                                + " --fps " + value + " " + pkg);
                    } else if (value <= 0) {
                        nebulaExec("settings delete system min_refresh_rate; settings delete system peak_refresh_rate");
                    } else {
                        nebulaExec("settings put system min_refresh_rate " + value
                                + "; settings put system peak_refresh_rate " + value);
                    }
                } catch (Throwable ignored) {}
            }
        }, isFps ? "h4x-lock-fps" : "h4x-lock-hz").start();
    }

    private static void openAutoClickActivity(Context ctx) {
        try {
            Intent i = new Intent();
            i.setClassName(ctx.getPackageName(), "com.h4x.touch.AutoClickActivity");
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(i);
        } catch (Throwable t) {
            Toast.makeText(ctx, "Không mở được AutoClick", Toast.LENGTH_SHORT).show();
        }
    }

    private static void onMenuMacro(Context ctx) {
        AutoClickService s = AutoClickService.get();
        if (s != null) {
            s.togglePanel();
        } else {
            Toast.makeText(ctx, "Bật Trợ năng H4X AutoClick rồi thử lại", Toast.LENGTH_SHORT).show();
            openAutoClickActivity(ctx);
        }
    }

    // ---------------- Siêu Max FixLag (ANGLE texture filtering) ----------------

    private static String nebulaExec(String cmd) {
        try {
            Class<?> c = Class.forName("com.nebula.hnx.adb.server.service.NebulaUserService");
            Method m = c.getMethod("exec", String.class);
            Object r = m.invoke(null, cmd);
            return r == null ? null : String.valueOf(r);
        } catch (Throwable t) {
            return null;
        }
    }

    private static boolean nebulaConnected() {
        try {
            Class<?> c = Class.forName("com.nebula.hnx.adb.server.service.NebulaUserService");
            Method m = c.getMethod("isConnected");
            Object r = m.invoke(null);
            return Boolean.TRUE.equals(r);
        } catch (Throwable t) {
            return false;
        }
    }

    private static boolean applyGraphics(Context app, String pkg) {
        try {
            Class<?> c = Class.forName("defpackage.gb0");
            Method m = c.getMethod("a", Context.class, String.class);
            Object r = m.invoke(null, app, pkg);
            return Boolean.TRUE.equals(r);
        } catch (Throwable t) {
            return false;
        }
    }

    private static String packageFromDump(String dump) {
        if (dump == null) return null;
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("([A-Za-z][A-Za-z0-9_]*(?:\\.[A-Za-z0-9_]+)+)/[A-Za-z0-9_.$]+")
                .matcher(dump);
        while (m.find()) {
            String pkg = m.group(1);
            if (!pkg.equals("com.nebula.hnx") && !pkg.startsWith("android")
                    && !pkg.startsWith("com.android")) {
                return pkg;
            }
        }
        return null;
    }

    private static String currentGamePackage() {
        String pkg = packageFromDump(nebulaExec(
                "dumpsys window windows | grep -m 3 -E 'mCurrentFocus|mFocusedApp'"));
        if (pkg == null) {
            pkg = packageFromDump(nebulaExec(
                    "dumpsys activity activities | grep -m 2 -E 'mResumedActivity|topResumedActivity'"));
        }
        if (pkg != null) return pkg;
        return "com.garena.ffvn";
    }

    private static void onMenuMaxFixLag(final Context ctx) {
        final Context app = ctx.getApplicationContext();
        new Thread(new Runnable() {
            @Override
            public void run() {
                String msg;
                try {
                    String pkg = currentGamePackage();
                    SharedPreferences sp = app.getSharedPreferences("grafis_prefs", 0);
                    boolean on = sp.getInt(pkg + "_texture", 0) >= 5;
                    SharedPreferences.Editor ed = sp.edit();
                    if (on) {
                        ed.putInt(pkg + "_texture", sp.getInt("h4x_max_prev_texture", 0));
                        ed.putBoolean(pkg + "_sharp_pixel", sp.getBoolean("h4x_max_prev_sharp", false));
                    } else {
                        ed.putInt("h4x_max_prev_texture", sp.getInt(pkg + "_texture", 0));
                        ed.putBoolean("h4x_max_prev_sharp", sp.getBoolean(pkg + "_sharp_pixel", false));
                        ed.putInt(pkg + "_texture", 5);
                        ed.putBoolean(pkg + "_sharp_pixel", true);
                    }
                    ed.apply();
                    applyGameTuning(app, pkg);
                    boolean connected = nebulaConnected();
                    if (connected) applyGraphics(app, pkg);
                    if (!connected) {
                        msg = (on ? "Đã tắt" : "Đã lưu") + " Siêu Max cho " + pkg
                                + " — chưa kết nối ADB Nebula nên chưa áp dụng";
                    } else {
                        msg = (on ? "Đã tắt Siêu Max FixLag" : "Đã bật Siêu Max FixLag")
                                + " (" + pkg + ")";
                    }
                } catch (Throwable t) {
                    msg = "Lỗi Siêu Max: " + t;
                }
                final String out = msg;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(app, out, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }, "h4x-maxfixlag").start();
    }
}
