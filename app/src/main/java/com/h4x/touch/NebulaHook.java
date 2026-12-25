package com.h4x.touch;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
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
