package com.h4x.touch;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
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
    private static View gsDeepRow;
    private static TextView gsDeepVal;
    private static View gsStyleRow;
    private static TextView gsStyleVal;
    private static String gsPackage;

    private static View findView(View root, Context ctx, String name) {
        int id = root.getResources().getIdentifier(name, "id", ctx.getPackageName());
        return id == 0 ? null : root.findViewById(id);
    }

    private static String lockLabel(int value, String unit) {
        return value <= 0 ? "Tắt" : value + " " + unit;
    }

    // Giữ nguyên độ phân giải gốc (không downscale) để fixlag không làm mờ hình, kể cả rank/solo rank.
    private static final String[] LOCK_DOWNSCALE = {"disable", "disable", "disable", "disable", "disable", "disable"};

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
            gsDeepRow = findView(root, ctx, "spaceDeepFixlagRow");
            gsDeepVal = (TextView) findView(root, ctx, "spaceDeepFixlagValue");
            gsStyleRow = findView(root, ctx, "spaceGfxStyleRow");
            gsStyleVal = (TextView) findView(root, ctx, "spaceGfxStyleValue");
            if (gsStyleRow != null) {
                gsStyleRow.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        showStyleDialog(v.getContext());
                    }
                });
            }
            if (gsDeepRow != null) {
                gsDeepRow.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        confirmDeepFixlag(v.getContext());
                    }
                });
            }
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
            refreshDeepLabel();
            refreshStyleLabel();
        } catch (Throwable ignored) {}
    }

    // ---------------- Kiểu đồ họa: 6 preset (Pixel Minecraft / FixLag / Siêu Max...) ----------------

    private static final String[] STYLE_NAMES = {
            "Tắt (mặc định)", "Pixel Minecraft", "FixLag nhẹ (nét)",
            "FixLag vừa", "FixLag mạnh (mờ tịt)", "Siêu Max"};
    private static final int[] STYLE_TIER = {0, 0, 2, 4, 4, 5};
    private static final boolean[] STYLE_SHARP = {false, true, true, false, true, true};

    private static int currentStyleIndex(Context ctx, String pkg) {
        int tier = ctx.getSharedPreferences("grafis_prefs", 0).getInt(pkg + "_texture", 0);
        boolean sharp = ctx.getSharedPreferences("grafis_prefs", 0).getBoolean(pkg + "_sharp_pixel", false);
        if (tier == 5) return 5;
        for (int i = 0; i < STYLE_NAMES.length; i++) {
            if (STYLE_TIER[i] == tier && STYLE_SHARP[i] == sharp) return i;
        }
        return -1;
    }

    private static void refreshStyleLabel() {
        if (gsStyleVal == null || gsCtx == null || gsPackage == null) return;
        try {
            int idx = currentStyleIndex(gsCtx, gsPackage);
            gsStyleVal.setText(idx >= 0 ? STYLE_NAMES[idx] : "Tùy chỉnh");
        } catch (Throwable ignored) {}
    }

    private static void showStyleDialog(final Context ctx) {
        try {
            final String pkg = gsPackage != null ? gsPackage : "com.garena.ffvn";
            final Context app = ctx.getApplicationContext();
            int cur = currentStyleIndex(app, pkg);
            new AlertDialog.Builder(ctx)
                    .setTitle("Kiểu đồ họa — " + pkg)
                    .setSingleChoiceItems(STYLE_NAMES, cur, new DialogInterface.OnClickListener() {
                        @Override public void onClick(DialogInterface d, int which) {
                            applyStyle(app, pkg, which);
                            d.dismiss();
                        }
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        } catch (Throwable t) {
            Toast.makeText(ctx, "Không mở được bảng kiểu đồ họa", Toast.LENGTH_SHORT).show();
        }
    }

    private static void applyStyle(final Context app, final String pkg, final int idx) {
        if (idx < 0 || idx >= STYLE_NAMES.length) return;
        app.getSharedPreferences("grafis_prefs", 0).edit()
                .putInt(pkg + "_texture", STYLE_TIER[idx])
                .putBoolean(pkg + "_sharp_pixel", STYLE_SHARP[idx])
                .apply();
        refreshStyleLabel();
        new Thread(new Runnable() {
            @Override public void run() {
                String msg;
                try {
                    boolean connected = nebulaConnected();
                    if (connected) applyGraphics(app, pkg);
                    msg = connected ? ("Đã áp kiểu: " + STYLE_NAMES[idx])
                            : "Đã lưu kiểu " + STYLE_NAMES[idx] + " — chưa kết nối ADB Nebula";
                } catch (Throwable t) {
                    msg = "Lỗi áp kiểu đồ họa: " + t;
                }
                final String out = msg;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override public void run() {
                        Toast.makeText(app, out, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }, "h4x-gfx-style").start();
    }

    // ---------------- Deep FixLag: xoá shader/cấu hình hiệu ứng trong data game ----------------

    private static void refreshDeepLabel() {
        if (gsDeepVal == null || gsCtx == null || gsPackage == null) return;
        try {
            boolean on = gsCtx.getSharedPreferences("grafis_prefs", 0)
                    .getBoolean(gsPackage + "_deep_fixlag", false);
            gsDeepVal.setText(on ? "Bật" : "Tắt");
            gsDeepVal.setTextColor(on ? 0xFF22C55E : 0xFFF8FAFC);
        } catch (Throwable ignored) {}
    }

    private static void confirmDeepFixlag(final Context ctx) {
        try {
            final String pkg = gsPackage != null ? gsPackage : "com.garena.ffvn";
            final Context app = ctx.getApplicationContext();
            final boolean on = app.getSharedPreferences("grafis_prefs", 0)
                    .getBoolean(pkg + "_deep_fixlag", false);
            String msg = "Sẽ đụng file dữ liệu game trong 0/Android/data/" + pkg
                    + ": tạm dời shader cache (UnityShaderCache), ShaderStripSettings và file có chữ shader"
                    + " để game bỏ hiệu ứng — KHÔNG giảm độ phân giải, hình vẫn nét (Full HD).\n\n"
                    + "CẢNH BÁO: can thiệp file game có thể gây lỗi hình hoặc BỊ BAN tài khoản — tự chịu rủi ro,"
                    + " nên thử phòng huấn luyện trước. Nên tắt game khi bật/tắt. Có backup để hoàn tác.";
            new AlertDialog.Builder(ctx)
                    .setTitle("Deep FixLag (data game)")
                    .setMessage(msg)
                    .setPositiveButton(on ? "Tắt & khôi phục" : "Bật", new DialogInterface.OnClickListener() {
                        @Override public void onClick(DialogInterface d, int which) {
                            applyDeepFixlag(app, pkg, !on);
                        }
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        } catch (Throwable t) {
            Toast.makeText(ctx, "Không mở được hộp thoại Deep FixLag", Toast.LENGTH_SHORT).show();
        }
    }

    private static void applyDeepFixlag(final Context app, final String pkg, final boolean enable) {
        new Thread(new Runnable() {
            @Override public void run() {
                String msg;
                try {
                    boolean ok = false;
                    for (String p : new String[]{"com.garena.ffvn", "com.dts.freefirevn"}) {
                        String base = "/sdcard/Android/data/" + p;
                        String bak = "/sdcard/.h4x_deepfixlag/" + p;
                        String out;
                        if (enable) {
                            out = nebulaExec(
                                    "base=" + base + "; bak=" + bak + "; "
                                    + "[ -d \"$base\" ] || exit 0; "
                                    + "mkdir -p \"$bak\"; : > \"$bak/moved.txt\"; "
                                    + "if [ -e \"$base/cache/UnityShaderCache\" ]; then mkdir -p \"$bak/cache\"; rm -rf \"$bak/cache/UnityShaderCache\"; mv \"$base/cache/UnityShaderCache\" \"$bak/cache/\" && echo \"cache/UnityShaderCache\" >> \"$bak/moved.txt\"; fi; "
                                    + "if [ -e \"$base/files/ShaderStripSettings\" ]; then mkdir -p \"$bak/files\"; rm -f \"$bak/files/ShaderStripSettings\"; mv \"$base/files/ShaderStripSettings\" \"$bak/files/\" && echo \"files/ShaderStripSettings\" >> \"$bak/moved.txt\"; fi; "
                                    + "find \"$base\" -maxdepth 4 -type f -iname \"*shader*\" 2>/dev/null | while IFS= read -r f; do rel=\"${f#$base/}\"; mkdir -p \"$bak/$(dirname \"$rel\")\"; rm -rf \"$bak/$rel\"; mv \"$f\" \"$bak/$rel\" && echo \"$rel\" >> \"$bak/moved.txt\"; done; "
                                    + "echo H4X_DEEP_ON $(wc -l < \"$bak/moved.txt\")");
                        } else {
                            out = nebulaExec(
                                    "base=" + base + "; bak=" + bak + "; "
                                    + "if [ -f \"$bak/moved.txt\" ]; then while IFS= read -r rel; do if [ -e \"$bak/$rel\" ]; then mkdir -p \"$base/$(dirname \"$rel\")\"; rm -rf \"$base/$rel\"; mv \"$bak/$rel\" \"$base/$rel\"; fi; done < \"$bak/moved.txt\"; fi; "
                                    + "rm -rf \"$bak\"; echo H4X_DEEP_OFF");
                        }
                        if (out != null && out.contains(enable ? "H4X_DEEP_ON" : "H4X_DEEP_OFF")) {
                            ok = true;
                        }
                    }
                    if (ok) {
                        app.getSharedPreferences("grafis_prefs", 0).edit()
                                .putBoolean(pkg + "_deep_fixlag", enable).apply();
                    }
                    if (enable) {
                        msg = ok ? "Đã bật Deep FixLag: đã dời shader/cấu hình hiệu ứng (có backup)"
                                : "Không tìm thấy data game hoặc Nebula chưa kết nối ADB";
                    } else {
                        msg = ok ? "Đã tắt Deep FixLag và khôi phục file game"
                                : "Không khôi phục được — Nebula chưa kết nối ADB";
                    }
                } catch (Throwable t) {
                    msg = "Lỗi Deep FixLag: " + t;
                }
                final String outMsg = msg;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override public void run() {
                        refreshDeepLabel();
                        Toast.makeText(app, outMsg, Toast.LENGTH_LONG).show();
                    }
                });
            }
        }, "h4x-deepfixlag").start();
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
