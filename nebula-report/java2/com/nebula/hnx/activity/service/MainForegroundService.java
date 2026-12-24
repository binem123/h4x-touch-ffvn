package com.nebula.hnx.activity.service;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import defpackage.a92;
import defpackage.ac1;
import defpackage.bc;
import defpackage.e4;
import defpackage.fd0;
import defpackage.g40;
import defpackage.gd0;
import defpackage.h50;
import defpackage.ih0;
import defpackage.k50;
import defpackage.l40;
import defpackage.l50;
import defpackage.m40;
import defpackage.n40;
import defpackage.o50;
import defpackage.ow;
import defpackage.p40;
import defpackage.q50;
import defpackage.r40;
import defpackage.rq0;
import defpackage.s40;
import defpackage.s42;
import defpackage.t12;
import defpackage.t40;
import defpackage.t5;
import defpackage.te2;
import defpackage.tq0;
import defpackage.w40;
import defpackage.y40;
import defpackage.yq0;
import defpackage.yr0;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class MainForegroundService extends Service {
    public static final /* synthetic */ int n = 0;
    public yq0 b;
    public gd0 c;
    public w40 d;
    public p40 e;
    public t40 f;
    public o50 g;
    public l50 h;
    public m40 i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public boolean j = false;
    public int k = 2;
    public boolean l = false;
    public final tq0 m = new tq0(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, o40] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, o40] */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, o40] */
    public final void a() {
        q50 q50Var;
        final p40 p40Var = this.e;
        MainForegroundService mainForegroundService = p40Var.a;
        final int i = 0;
        if (p40Var.q) {
            ImageView imageView = p40Var.d;
            if (imageView != null) {
                imageView.animate().cancel();
            }
            try {
                View view = p40Var.c;
                if (view != null && view.isAttachedToWindow()) {
                    p40Var.b.removeViewImmediate(p40Var.c);
                }
            } catch (Exception unused) {
            }
            p40Var.n = -1;
            p40Var.o = -1;
            p40Var.d = null;
            p40Var.c = null;
            p40Var.q = false;
        }
        View view2 = p40Var.c;
        if (view2 == null || !view2.isAttachedToWindow()) {
            final int i2 = 1;
            p40.s = true;
            y40 y40Var = p40.t;
            if (y40Var != null && (q50Var = y40Var.b.E) != null) {
                q50Var.b(true);
            }
            p40Var.b = (WindowManager) mainForegroundService.getSystemService("window");
            View viewInflate = LayoutInflater.from(mainForegroundService).inflate(R.layout.floating_crosshair, (ViewGroup) null);
            p40Var.c = viewInflate;
            p40Var.d = (ImageView) viewInflate.findViewById(R.id.imageCommonCrosshair);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 520, -3);
            p40Var.e = layoutParams;
            layoutParams.gravity = 17;
            p40Var.b.addView(p40Var.c, layoutParams);
            final int i3 = 2;
            p40Var.p = mainForegroundService.getResources().getConfiguration().orientation == 2;
            p40Var.f = mainForegroundService.getSharedPreferences("paramsX", 0);
            p40Var.g = mainForegroundService.getSharedPreferences("paramsY", 0);
            SharedPreferences sharedPreferences = mainForegroundService.getSharedPreferences("setCrosshairSize", 0);
            p40Var.h = sharedPreferences;
            p40Var.c(sharedPreferences.getInt("size", 40));
            p40Var.b(p40Var.p);
            ?? r4 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o40
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                    int i4 = i;
                    p40 p40Var2 = p40Var;
                    p40Var2.getClass();
                    switch (i4) {
                        case 0:
                            if (!"size".equals(str)) {
                                p40Var2.b(p40Var2.p);
                            } else {
                                p40Var2.c(p40Var2.h.getInt("size", 40));
                            }
                            break;
                        case 1:
                            if ("active_crosshair".equals(str) || "crosshair_color".equals(str)) {
                                p40Var2.a();
                            }
                            break;
                        default:
                            if ("crosshair_color".equals(str)) {
                                int i5 = sharedPreferences2.getInt(str, -1);
                                ImageView imageView2 = p40Var2.d;
                                if (imageView2 != null) {
                                    imageView2.setColorFilter(i5);
                                }
                            }
                            break;
                    }
                }
            };
            p40Var.k = r4;
            p40Var.f.registerOnSharedPreferenceChangeListener(r4);
            p40Var.g.registerOnSharedPreferenceChangeListener(p40Var.k);
            p40Var.h.registerOnSharedPreferenceChangeListener(p40Var.k);
            SharedPreferences sharedPreferences2 = mainForegroundService.getSharedPreferences("ui_config", 0);
            p40Var.i = sharedPreferences2;
            int i4 = sharedPreferences2.getInt("crosshair_color", Color.parseColor("#FF0000"));
            ImageView imageView2 = p40Var.d;
            if (imageView2 != null) {
                imageView2.setColorFilter(i4);
            }
            ?? r6 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o40
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str) {
                    int i5 = i3;
                    p40 p40Var2 = p40Var;
                    p40Var2.getClass();
                    switch (i5) {
                        case 0:
                            if (!"size".equals(str)) {
                                p40Var2.b(p40Var2.p);
                            } else {
                                p40Var2.c(p40Var2.h.getInt("size", 40));
                            }
                            break;
                        case 1:
                            if ("active_crosshair".equals(str) || "crosshair_color".equals(str)) {
                                p40Var2.a();
                            }
                            break;
                        default:
                            if ("crosshair_color".equals(str)) {
                                int i6 = sharedPreferences3.getInt(str, -1);
                                ImageView imageView3 = p40Var2.d;
                                if (imageView3 != null) {
                                    imageView3.setColorFilter(i6);
                                }
                            }
                            break;
                    }
                }
            };
            p40Var.m = r6;
            p40Var.i.registerOnSharedPreferenceChangeListener(r6);
            p40Var.j = mainForegroundService.getSharedPreferences("ui_config", 0);
            p40Var.a();
            ?? r0 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o40
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str) {
                    int i5 = i2;
                    p40 p40Var2 = p40Var;
                    p40Var2.getClass();
                    switch (i5) {
                        case 0:
                            if (!"size".equals(str)) {
                                p40Var2.b(p40Var2.p);
                            } else {
                                p40Var2.c(p40Var2.h.getInt("size", 40));
                            }
                            break;
                        case 1:
                            if ("active_crosshair".equals(str) || "crosshair_color".equals(str)) {
                                p40Var2.a();
                            }
                            break;
                        default:
                            if ("crosshair_color".equals(str)) {
                                int i6 = sharedPreferences3.getInt(str, -1);
                                ImageView imageView3 = p40Var2.d;
                                if (imageView3 != null) {
                                    imageView3.setColorFilter(i6);
                                }
                            }
                            break;
                    }
                }
            };
            p40Var.l = r0;
            p40Var.j.registerOnSharedPreferenceChangeListener(r0);
            ImageView imageView3 = p40Var.d;
            if (imageView3 == null) {
                return;
            }
            imageView3.setLayerType(2, null);
            p40Var.d.setAlpha(0.0f);
            p40Var.d.animate().alpha(1.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator()).withEndAction(new n40(p40Var, 1)).start();
        }
    }

    public final void b() {
        q50 q50Var;
        l50 l50Var = this.h;
        synchronized (l50Var.d) {
            try {
                if (l50Var.h != null) {
                    return;
                }
                l50Var.h = LayoutInflater.from(l50Var.b).inflate(R.layout.floating_monitoring_info, (ViewGroup) null);
                SharedPreferences sharedPreferences = l50Var.b.getSharedPreferences("monitor_state", 0);
                l50Var.w = sharedPreferences;
                sharedPreferences.registerOnSharedPreferenceChangeListener(l50Var.C);
                l50Var.j = (TextView) l50Var.h.findViewById(R.id.txtFps);
                l50Var.k = (TextView) l50Var.h.findViewById(R.id.txtCpu);
                l50Var.l = (TextView) l50Var.h.findViewById(R.id.txtRam);
                l50Var.m = (TextView) l50Var.h.findViewById(R.id.txtTemp);
                l50Var.o = (TextView) l50Var.h.findViewById(R.id.txtClock);
                l50Var.n = (TextView) l50Var.h.findViewById(R.id.txtBattery);
                l50Var.p = (LinearLayout) l50Var.h.findViewById(R.id.layoutInfoCPU);
                l50Var.q = (LinearLayout) l50Var.h.findViewById(R.id.layoutInfoRAM);
                l50Var.r = (LinearLayout) l50Var.h.findViewById(R.id.layoutInfoBattery);
                l50Var.s = (LinearLayout) l50Var.h.findViewById(R.id.layoutInfoTemp);
                l50Var.t = (LinearLayout) l50Var.h.findViewById(R.id.layoutInfoFPS);
                l50Var.u = (LinearLayout) l50Var.h.findViewById(R.id.layoutInfoClock);
                l50Var.v = (LinearLayout) l50Var.h.findViewById(R.id.swipe_monitoring);
                l50Var.a();
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
                l50Var.i = layoutParams;
                layoutParams.gravity = 17;
                WindowManager windowManager = (WindowManager) l50Var.b.getSystemService("window");
                l50Var.g = windowManager;
                windowManager.addView(l50Var.h, l50Var.i);
                if (l50Var.h != null) {
                    l50Var.v.setOnTouchListener(new k50(l50Var));
                }
                Drawable drawable = ((ImageView) l50Var.h.findViewById(R.id.imgBatteryFill)).getDrawable();
                if (drawable instanceof ClipDrawable) {
                    l50Var.x = (ClipDrawable) drawable;
                } else if (drawable instanceof LayerDrawable) {
                    Drawable drawableFindDrawableByLayerId = ((LayerDrawable) drawable).findDrawableByLayerId(R.id.battery_level);
                    if (drawableFindDrawableByLayerId instanceof ClipDrawable) {
                        l50Var.x = (ClipDrawable) drawableFindDrawableByLayerId;
                    }
                }
                Intent intentRegisterReceiver = l50Var.b.registerReceiver(l50Var.D, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver != null) {
                    l50Var.D.onReceive(l50Var.b, intentRegisterReceiver);
                }
                if (l50Var.w.getBoolean("ram", true)) {
                    l50Var.c.post(l50Var.A);
                }
                if (l50Var.w.getBoolean("clock", true)) {
                    l50Var.c.post(l50Var.B);
                }
                l50.F = true;
                y40 y40Var = l50.E;
                if (y40Var != null && (q50Var = y40Var.b.F) != null) {
                    q50Var.b(true);
                }
                l50Var.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        if (this.j) {
            return;
        }
        this.j = true;
        getSharedPreferences("fgs_state", 0).edit().clear().apply();
        NebulaUserService.stopGameObserver();
        NebulaUserService.stopNativeGrab();
        gd0 gd0Var = this.c;
        if (gd0Var != null && !gd0Var.e) {
            gd0Var.b.c();
            gd0Var.h = false;
            gd0Var.b();
            gd0Var.k = null;
            gd0Var.e = true;
            gd0Var.d.shutdown();
        }
        t40 t40Var = this.f;
        if (t40Var != null) {
            t40Var.a();
            this.f = null;
        }
        p40 p40Var = this.e;
        if (p40Var != null) {
            p40Var.d();
            this.e = null;
        }
        l50 l50Var = this.h;
        if (l50Var != null) {
            l50Var.b();
            this.h = null;
        }
        m40 m40Var = this.i;
        if (m40Var != null) {
            m40Var.a();
            this.i = null;
        }
        t40 t40Var2 = this.f;
        if (t40Var2 != null) {
            t40Var2.a();
            this.f = null;
        }
        o50 o50Var = this.g;
        if (o50Var != null) {
            o50Var.c();
            this.g = null;
        }
        p40 p40Var2 = this.e;
        if (p40Var2 != null) {
            p40Var2.d();
        }
        l50 l50Var2 = this.h;
        if (l50Var2 != null) {
            l50Var2.b();
        }
        this.e = null;
        this.h = null;
        p40.t = null;
        l50.E = null;
        w40 w40Var = this.d;
        if (w40Var != null) {
            w40Var.f = false;
            w40Var.b.removeCallbacks(w40Var.j);
            w40Var.i = false;
            g40 g40Var = w40Var.c;
            if (g40Var != null) {
                g40Var.g();
                w40Var.c = null;
            }
            h50 h50Var = w40Var.d;
            if (h50Var != null) {
                h50Var.e(true);
                w40Var.d = null;
            }
            w40Var.g = false;
            w40Var.h = true;
            this.d = null;
        }
        yq0 yq0Var = this.b;
        if (yq0Var != null) {
            yq0Var.c();
            yq0Var.d();
        }
        stopForeground(true);
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            startForeground(1, a92.s(this));
            this.e = new p40(this);
            yq0 yq0Var = new yq0(this);
            this.b = yq0Var;
            this.d = new w40(this, yq0Var);
            this.h = new l50(this);
            this.c = new gd0(this.a, this.b, this.d);
        } catch (Exception unused) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        c();
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Intent intentPutExtra;
        boolean z;
        boolean z2;
        boolean z3;
        int iSessionMode;
        final int i3 = 2;
        if (this.c == null) {
            stopSelf();
            return 2;
        }
        final int i4 = 1;
        try {
            startForeground(1, a92.s(this));
        } catch (Exception unused) {
        }
        final int i5 = 0;
        if (intent != null) {
            intentPutExtra = intent;
        } else {
            SharedPreferences sharedPreferences = getSharedPreferences("fgs_state", 0);
            String string = sharedPreferences.getString("package", null);
            intentPutExtra = string == null ? null : new Intent(this, (Class<?>) MainForegroundService.class).putExtra("com.nebula.hnx.extra.PACKAGE_NAME", string).putExtra("com.nebula.hnx.extra.GAME_MODE", sharedPreferences.getInt("mode", 2));
        }
        if (intentPutExtra == null) {
            stopSelf();
            return 2;
        }
        String action = intentPutExtra.getAction();
        String stringExtra = intentPutExtra.getStringExtra("com.nebula.hnx.extra.PACKAGE_NAME");
        gd0 gd0Var = this.c;
        if (!gd0Var.e && stringExtra != null && !stringExtra.isEmpty() && !stringExtra.equals(gd0Var.j)) {
            gd0Var.j = stringExtra;
            gd0Var.k = null;
            if (!gd0Var.h) {
                gd0Var.b();
            }
            NebulaUserService.startGameObserver(this.c.j, this.m);
        }
        if (intentPutExtra.hasExtra("com.nebula.hnx.extra.GAME_MODE")) {
            int intExtra = intentPutExtra.getIntExtra("com.nebula.hnx.extra.GAME_MODE", 2);
            if (stringExtra == null) {
                z3 = false;
            } else {
                INebulaBinder binder = NebulaUserService.getBinder();
                if (binder == null) {
                    iSessionMode = -1;
                } else {
                    try {
                        iSessionMode = binder.sessionMode(stringExtra);
                    } catch (Exception unused2) {
                        iSessionMode = -1;
                    }
                }
                if (iSessionMode == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            int i6 = (intExtra == 1 && z3) ? 1 : 2;
            this.k = i6;
            gd0 gd0Var2 = this.c;
            String str = gd0Var2 != null ? gd0Var2.j : null;
            if (i6 == 1 && str != null) {
                INebulaBinder binder2 = NebulaUserService.getBinder();
                if (binder2 != null) {
                    try {
                        binder2.sessionMode(str);
                    } catch (Exception unused3) {
                    }
                }
            }
            this.l = action == null && this.k == 1;
        }
        if ("com.nebula.hnx.action.STOP_SERVICE".equals(action)) {
            c();
            return 2;
        }
        if (stringExtra != null) {
            getSharedPreferences("fgs_state", 0).edit().putString("package", stringExtra).putInt("mode", this.k).apply();
        }
        try {
            if ("com.nebula.hnx.action.ENTER_EDIT".equals(action)) {
                gd0 gd0Var3 = this.c;
                yq0 yq0Var = gd0Var3.b;
                w40 w40Var = gd0Var3.c;
                if (!gd0Var3.e && !gd0Var3.h) {
                    gd0Var3.b();
                    gd0Var3.h = true;
                    w40Var.a(false);
                    t5 t5Var = new t5(11, gd0Var3);
                    yr0 yr0Var = yq0Var.e;
                    MainForegroundService mainForegroundService = yq0Var.a;
                    if (yr0Var == null && yq0Var.k != null && Settings.canDrawOverlays(mainForegroundService)) {
                        yq0Var.d();
                        yq0Var.f = t5Var;
                        String str2 = yq0Var.k;
                        ArrayList arrayListI = te2.I(mainForegroundService, str2);
                        ih0.m(mainForegroundService, yq0Var.k, arrayListI);
                        ArrayList arrayListI2 = t12.I(mainForegroundService, yq0Var.k);
                        String str3 = yq0Var.k;
                        yq0Var.e = new yr0(mainForegroundService, str2, arrayListI, arrayListI2, str3 == null ? new ac1() : s42.x(mainForegroundService, str3), new bc(29, yq0Var, t5Var));
                    }
                    if (yq0Var.e == null) {
                        gd0Var3.h = false;
                        w40Var.a(true);
                        if (gd0Var3.k != null && !(z2 = gd0Var3.e)) {
                            gd0Var3.g = true;
                            int i7 = gd0Var3.i + 1;
                            gd0Var3.i = i7;
                            if (!z2) {
                                fd0 fd0Var = new fd0(gd0Var3, i7, i5, i5);
                                ExecutorService executorService = gd0Var3.d;
                                if (!executorService.isShutdown()) {
                                    executorService.execute(fd0Var);
                                }
                            }
                        }
                    }
                }
            } else if ("com.nebula.hnx.action.EXIT_EDIT".equals(action)) {
                gd0 gd0Var4 = this.c;
                if (!gd0Var4.e && gd0Var4.h) {
                    gd0Var4.b.c();
                    gd0Var4.h = false;
                    gd0Var4.c.a(true);
                    if (gd0Var4.k != null && !(z = gd0Var4.e)) {
                        gd0Var4.g = true;
                        int i8 = gd0Var4.i + 1;
                        gd0Var4.i = i8;
                        if (!z) {
                            fd0 fd0Var2 = new fd0(gd0Var4, i8, i5, i5);
                            ExecutorService executorService2 = gd0Var4.d;
                            if (!executorService2.isShutdown()) {
                                executorService2.execute(fd0Var2);
                            }
                        }
                    }
                }
            } else if (!"com.nebula.hnx.action.TOGGLE_CROSSHAIR".equals(action)) {
                final int i9 = 3;
                if ("com.nebula.hnx.action.SETTINGS_CROSSHAIR".equals(action)) {
                    if (this.f == null && !t40.E) {
                        if (!p40.s) {
                            a();
                        }
                        w40 w40Var2 = this.d;
                        if (w40Var2 != null) {
                            w40Var2.a(false);
                        }
                        final t40 t40Var = new t40(this, new rq0(this));
                        this.f = t40Var;
                        if (t40Var.d == null) {
                            t40.E = true;
                            MainForegroundService mainForegroundService2 = t40Var.a;
                            t40Var.d = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService2, R.style.Theme_NebulaX)).inflate(R.layout.overlay_settings_crosshair, (ViewGroup) null);
                            t40Var.o = mainForegroundService2.getSharedPreferences("paramsX", 0);
                            t40Var.p = mainForegroundService2.getSharedPreferences("paramsY", 0);
                            t40Var.q = mainForegroundService2.getSharedPreferences("setCrosshairSize", 0);
                            SharedPreferences sharedPreferences2 = mainForegroundService2.getSharedPreferences("ui_config", 0);
                            t40Var.e = (LinearLayout) t40Var.d.findViewById(R.id.btnColorRed);
                            t40Var.f = (LinearLayout) t40Var.d.findViewById(R.id.btnColorTiffany);
                            t40Var.g = (LinearLayout) t40Var.d.findViewById(R.id.btnColorGreen);
                            t40Var.h = (LinearLayout) t40Var.d.findViewById(R.id.btnColorYellow);
                            t40Var.i = (LinearLayout) t40Var.d.findViewById(R.id.btnColorWhite);
                            t40Var.j = (LinearLayout) t40Var.d.findViewById(R.id.btnColorBlack);
                            t40Var.r = (TextView) t40Var.d.findViewById(R.id.txtValueX);
                            t40Var.s = (TextView) t40Var.d.findViewById(R.id.txtValueY);
                            t40Var.k = (ImageView) t40Var.d.findViewById(R.id.btnUpY);
                            t40Var.l = (ImageView) t40Var.d.findViewById(R.id.btnDownY);
                            t40Var.m = (ImageView) t40Var.d.findViewById(R.id.btnLeftX);
                            t40Var.n = (ImageView) t40Var.d.findViewById(R.id.btnRightX);
                            t40Var.u = (Button) t40Var.d.findViewById(R.id.buttonResetX);
                            t40Var.v = (Button) t40Var.d.findViewById(R.id.buttonResetY);
                            t40Var.t = (TextView) t40Var.d.findViewById(R.id.txtPercentSize);
                            t40Var.x = (SeekBar) t40Var.d.findViewById(R.id.barSizeCrosshair);
                            t40Var.w = (Button) t40Var.d.findViewById(R.id.buttonResetSize);
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
                            layoutParams.layoutInDisplayCutoutMode = 1;
                            WindowManager windowManager = (WindowManager) mainForegroundService2.getSystemService("window");
                            t40Var.c = windowManager;
                            windowManager.addView(t40Var.d, layoutParams);
                            boolean zB = t40Var.b();
                            t40Var.r.setText(String.valueOf(t40Var.o.getInt(zB ? "x_land" : "x_port", zB ? -50 : 0)));
                            t40Var.s.setText(String.valueOf(t40Var.p.getInt(zB ? "y_land" : "y_port", zB ? 0 : -50)));
                            int i10 = t40Var.q.getInt("size", 40);
                            int i11 = sharedPreferences2.getInt("active_crosshair", 0);
                            t40Var.x.setProgress(i10);
                            t40Var.t.setText(t40Var.q.getString("percent", "40%"));
                            t40Var.k.setOnTouchListener(new s40(t40Var, 0, -1));
                            t40Var.l.setOnTouchListener(new s40(t40Var, 0, 1));
                            t40Var.m.setOnTouchListener(new s40(t40Var, -1, 0));
                            t40Var.n.setOnTouchListener(new s40(t40Var, 1, 0));
                            t40Var.u.setOnClickListener(new View.OnClickListener() { // from class: q40
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i12 = i5;
                                    t40 t40Var2 = t40Var;
                                    switch (i12) {
                                        case 0:
                                            boolean zB2 = t40Var2.b();
                                            t40Var2.o.edit().putInt(zB2 ? "x_land" : "x_port", zB2 ? -50 : 0).apply();
                                            t40Var2.r.setText(String.valueOf(zB2 ? -50 : 0));
                                            break;
                                        case 1:
                                            boolean zB3 = t40Var2.b();
                                            t40Var2.p.edit().putInt(zB3 ? "y_land" : "y_port", zB3 ? 0 : -50).apply();
                                            t40Var2.s.setText(String.valueOf(zB3 ? 0 : -50));
                                            break;
                                        case 2:
                                            t40Var2.a();
                                            break;
                                        case 3:
                                            t40Var2.a();
                                            break;
                                        case 4:
                                            Drawable background = view.getBackground();
                                            if (background instanceof StateListDrawable) {
                                                background = background.getCurrent();
                                            }
                                            t40Var2.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1).apply();
                                            ArrayList arrayList = t40Var2.C;
                                            int size = arrayList.size();
                                            int i13 = 0;
                                            while (i13 < size) {
                                                Object obj = arrayList.get(i13);
                                                i13++;
                                                View view2 = (View) obj;
                                                view2.setSelected(view2 == view);
                                            }
                                            break;
                                        default:
                                            t40Var2.q.edit().putInt("size", 40).apply();
                                            t40Var2.x.setProgress(40);
                                            break;
                                    }
                                }
                            });
                            t40Var.v.setOnClickListener(new View.OnClickListener() { // from class: q40
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i12 = i4;
                                    t40 t40Var2 = t40Var;
                                    switch (i12) {
                                        case 0:
                                            boolean zB2 = t40Var2.b();
                                            t40Var2.o.edit().putInt(zB2 ? "x_land" : "x_port", zB2 ? -50 : 0).apply();
                                            t40Var2.r.setText(String.valueOf(zB2 ? -50 : 0));
                                            break;
                                        case 1:
                                            boolean zB3 = t40Var2.b();
                                            t40Var2.p.edit().putInt(zB3 ? "y_land" : "y_port", zB3 ? 0 : -50).apply();
                                            t40Var2.s.setText(String.valueOf(zB3 ? 0 : -50));
                                            break;
                                        case 2:
                                            t40Var2.a();
                                            break;
                                        case 3:
                                            t40Var2.a();
                                            break;
                                        case 4:
                                            Drawable background = view.getBackground();
                                            if (background instanceof StateListDrawable) {
                                                background = background.getCurrent();
                                            }
                                            t40Var2.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1).apply();
                                            ArrayList arrayList = t40Var2.C;
                                            int size = arrayList.size();
                                            int i13 = 0;
                                            while (i13 < size) {
                                                Object obj = arrayList.get(i13);
                                                i13++;
                                                View view2 = (View) obj;
                                                view2.setSelected(view2 == view);
                                            }
                                            break;
                                        default:
                                            t40Var2.q.edit().putInt("size", 40).apply();
                                            t40Var2.x.setProgress(40);
                                            break;
                                    }
                                }
                            });
                            t40Var.d.findViewById(R.id.bg_dismiss).setOnClickListener(new View.OnClickListener() { // from class: q40
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i12 = i3;
                                    t40 t40Var2 = t40Var;
                                    switch (i12) {
                                        case 0:
                                            boolean zB2 = t40Var2.b();
                                            t40Var2.o.edit().putInt(zB2 ? "x_land" : "x_port", zB2 ? -50 : 0).apply();
                                            t40Var2.r.setText(String.valueOf(zB2 ? -50 : 0));
                                            break;
                                        case 1:
                                            boolean zB3 = t40Var2.b();
                                            t40Var2.p.edit().putInt(zB3 ? "y_land" : "y_port", zB3 ? 0 : -50).apply();
                                            t40Var2.s.setText(String.valueOf(zB3 ? 0 : -50));
                                            break;
                                        case 2:
                                            t40Var2.a();
                                            break;
                                        case 3:
                                            t40Var2.a();
                                            break;
                                        case 4:
                                            Drawable background = view.getBackground();
                                            if (background instanceof StateListDrawable) {
                                                background = background.getCurrent();
                                            }
                                            t40Var2.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1).apply();
                                            ArrayList arrayList = t40Var2.C;
                                            int size = arrayList.size();
                                            int i13 = 0;
                                            while (i13 < size) {
                                                Object obj = arrayList.get(i13);
                                                i13++;
                                                View view2 = (View) obj;
                                                view2.setSelected(view2 == view);
                                            }
                                            break;
                                        default:
                                            t40Var2.q.edit().putInt("size", 40).apply();
                                            t40Var2.x.setProgress(40);
                                            break;
                                    }
                                }
                            });
                            t40Var.d.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: q40
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i12 = i9;
                                    t40 t40Var2 = t40Var;
                                    switch (i12) {
                                        case 0:
                                            boolean zB2 = t40Var2.b();
                                            t40Var2.o.edit().putInt(zB2 ? "x_land" : "x_port", zB2 ? -50 : 0).apply();
                                            t40Var2.r.setText(String.valueOf(zB2 ? -50 : 0));
                                            break;
                                        case 1:
                                            boolean zB3 = t40Var2.b();
                                            t40Var2.p.edit().putInt(zB3 ? "y_land" : "y_port", zB3 ? 0 : -50).apply();
                                            t40Var2.s.setText(String.valueOf(zB3 ? 0 : -50));
                                            break;
                                        case 2:
                                            t40Var2.a();
                                            break;
                                        case 3:
                                            t40Var2.a();
                                            break;
                                        case 4:
                                            Drawable background = view.getBackground();
                                            if (background instanceof StateListDrawable) {
                                                background = background.getCurrent();
                                            }
                                            t40Var2.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1).apply();
                                            ArrayList arrayList = t40Var2.C;
                                            int size = arrayList.size();
                                            int i13 = 0;
                                            while (i13 < size) {
                                                Object obj = arrayList.get(i13);
                                                i13++;
                                                View view2 = (View) obj;
                                                view2.setSelected(view2 == view);
                                            }
                                            break;
                                        default:
                                            t40Var2.q.edit().putInt("size", 40).apply();
                                            t40Var2.x.setProgress(40);
                                            break;
                                    }
                                }
                            });
                            LinearLayout linearLayout = t40Var.e;
                            ArrayList arrayList = t40Var.C;
                            arrayList.add(linearLayout);
                            arrayList.add(t40Var.f);
                            arrayList.add(t40Var.g);
                            arrayList.add(t40Var.h);
                            arrayList.add(t40Var.i);
                            arrayList.add(t40Var.j);
                            int size = arrayList.size();
                            int i12 = 0;
                            while (i12 < size) {
                                Object obj = arrayList.get(i12);
                                i12++;
                                final int i13 = 4;
                                ((View) obj).setOnClickListener(new View.OnClickListener() { // from class: q40
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        int i14 = i13;
                                        t40 t40Var2 = t40Var;
                                        switch (i14) {
                                            case 0:
                                                boolean zB2 = t40Var2.b();
                                                t40Var2.o.edit().putInt(zB2 ? "x_land" : "x_port", zB2 ? -50 : 0).apply();
                                                t40Var2.r.setText(String.valueOf(zB2 ? -50 : 0));
                                                break;
                                            case 1:
                                                boolean zB3 = t40Var2.b();
                                                t40Var2.p.edit().putInt(zB3 ? "y_land" : "y_port", zB3 ? 0 : -50).apply();
                                                t40Var2.s.setText(String.valueOf(zB3 ? 0 : -50));
                                                break;
                                            case 2:
                                                t40Var2.a();
                                                break;
                                            case 3:
                                                t40Var2.a();
                                                break;
                                            case 4:
                                                Drawable background = view.getBackground();
                                                if (background instanceof StateListDrawable) {
                                                    background = background.getCurrent();
                                                }
                                                t40Var2.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1).apply();
                                                ArrayList arrayList2 = t40Var2.C;
                                                int size2 = arrayList2.size();
                                                int i15 = 0;
                                                while (i15 < size2) {
                                                    Object obj2 = arrayList2.get(i15);
                                                    i15++;
                                                    View view2 = (View) obj2;
                                                    view2.setSelected(view2 == view);
                                                }
                                                break;
                                            default:
                                                t40Var2.q.edit().putInt("size", 40).apply();
                                                t40Var2.x.setProgress(40);
                                                break;
                                        }
                                    }
                                });
                            }
                            t40Var.D = new LinearLayout[]{(LinearLayout) t40Var.d.findViewById(R.id.crosshairDefault), (LinearLayout) t40Var.d.findViewById(R.id.crosshair2), (LinearLayout) t40Var.d.findViewById(R.id.crosshair3), (LinearLayout) t40Var.d.findViewById(R.id.crosshair4), (LinearLayout) t40Var.d.findViewById(R.id.crosshair5), (LinearLayout) t40Var.d.findViewById(R.id.crosshair6), (LinearLayout) t40Var.d.findViewById(R.id.crosshair7)};
                            int i14 = 0;
                            while (true) {
                                LinearLayout[] linearLayoutArr = t40Var.D;
                                if (i14 >= linearLayoutArr.length) {
                                    break;
                                }
                                linearLayoutArr[i14].setOnClickListener(new ow(i14, i4, t40Var));
                                i14++;
                            }
                            t40Var.x.setOnSeekBarChangeListener(new r40(i5, t40Var));
                            final int i15 = 5;
                            t40Var.w.setOnClickListener(new View.OnClickListener() { // from class: q40
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i16 = i15;
                                    t40 t40Var2 = t40Var;
                                    switch (i16) {
                                        case 0:
                                            boolean zB2 = t40Var2.b();
                                            t40Var2.o.edit().putInt(zB2 ? "x_land" : "x_port", zB2 ? -50 : 0).apply();
                                            t40Var2.r.setText(String.valueOf(zB2 ? -50 : 0));
                                            break;
                                        case 1:
                                            boolean zB3 = t40Var2.b();
                                            t40Var2.p.edit().putInt(zB3 ? "y_land" : "y_port", zB3 ? 0 : -50).apply();
                                            t40Var2.s.setText(String.valueOf(zB3 ? 0 : -50));
                                            break;
                                        case 2:
                                            t40Var2.a();
                                            break;
                                        case 3:
                                            t40Var2.a();
                                            break;
                                        case 4:
                                            Drawable background = view.getBackground();
                                            if (background instanceof StateListDrawable) {
                                                background = background.getCurrent();
                                            }
                                            t40Var2.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1).apply();
                                            ArrayList arrayList2 = t40Var2.C;
                                            int size2 = arrayList2.size();
                                            int i17 = 0;
                                            while (i17 < size2) {
                                                Object obj2 = arrayList2.get(i17);
                                                i17++;
                                                View view2 = (View) obj2;
                                                view2.setSelected(view2 == view);
                                            }
                                            break;
                                        default:
                                            t40Var2.q.edit().putInt("size", 40).apply();
                                            t40Var2.x.setProgress(40);
                                            break;
                                    }
                                }
                            });
                            int i16 = mainForegroundService2.getSharedPreferences("ui_config", 0).getInt("crosshair_color", 0);
                            int size2 = arrayList.size();
                            int i17 = 0;
                            while (i17 < size2) {
                                Object obj2 = arrayList.get(i17);
                                i17++;
                                View view = (View) obj2;
                                Drawable background = view.getBackground();
                                if (background instanceof StateListDrawable) {
                                    background = background.getCurrent();
                                }
                                if ((background instanceof GradientDrawable ? ((GradientDrawable) background).getColor().getDefaultColor() : -1) == i16) {
                                    int size3 = arrayList.size();
                                    int i18 = 0;
                                    while (i18 < size3) {
                                        Object obj3 = arrayList.get(i18);
                                        i18++;
                                        View view2 = (View) obj3;
                                        view2.setSelected(view2 == view);
                                    }
                                    break;
                                }
                            }
                            t40Var.c(i11);
                        }
                    }
                } else if ("com.nebula.hnx.action.TOGGLE_MONITORING".equals(action)) {
                    if (l50.F) {
                        o50 o50Var = this.g;
                        if (o50Var != null) {
                            o50Var.c();
                            this.g = null;
                        }
                        this.h.b();
                    } else {
                        b();
                    }
                } else if ("com.nebula.hnx.action.SETTINGS_MONITORING".equals(action)) {
                    if (this.g == null && !o50.o) {
                        if (!l50.F) {
                            b();
                        }
                        w40 w40Var3 = this.d;
                        if (w40Var3 != null) {
                            w40Var3.a(false);
                        }
                        final o50 o50Var2 = new o50(this, new rq0(this));
                        this.g = o50Var2;
                        if (o50Var2.d == null) {
                            o50.o = true;
                            o50Var2.d = LayoutInflater.from(new ContextThemeWrapper(this, R.style.Theme_NebulaX)).inflate(R.layout.overlay_settings_monitoring, (ViewGroup) null);
                            o50Var2.e = getSharedPreferences("monitor_state", 0);
                            o50Var2.f = (SwitchCompat) o50Var2.d.findViewById(R.id.switch_cpu);
                            o50Var2.g = (SwitchCompat) o50Var2.d.findViewById(R.id.switch_ram);
                            o50Var2.h = (SwitchCompat) o50Var2.d.findViewById(R.id.switch_battery);
                            o50Var2.i = (SwitchCompat) o50Var2.d.findViewById(R.id.switch_temp);
                            o50Var2.j = (SwitchCompat) o50Var2.d.findViewById(R.id.switch_fps);
                            o50Var2.k = (SwitchCompat) o50Var2.d.findViewById(R.id.switch_time);
                            o50Var2.l = new TextView[]{(TextView) o50Var2.d.findViewById(R.id.tab_refresh_low), (TextView) o50Var2.d.findViewById(R.id.tab_refresh_balanced), (TextView) o50Var2.d.findViewById(R.id.tab_refresh_high)};
                            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
                            layoutParams2.layoutInDisplayCutoutMode = 1;
                            WindowManager windowManager2 = (WindowManager) getSystemService("window");
                            o50Var2.c = windowManager2;
                            windowManager2.addView(o50Var2.d, layoutParams2);
                            o50Var2.b(o50Var2.f, "cpu");
                            o50Var2.b(o50Var2.g, "ram");
                            o50Var2.b(o50Var2.h, "battery");
                            o50Var2.b(o50Var2.i, "temp");
                            o50Var2.b(o50Var2.j, "fps");
                            o50Var2.b(o50Var2.k, "clock");
                            int i19 = 0;
                            while (true) {
                                TextView[] textViewArr = o50Var2.l;
                                if (i19 >= textViewArr.length) {
                                    break;
                                }
                                textViewArr[i19].setOnClickListener(new ow(i19, i9, o50Var2));
                                i19++;
                            }
                            int i20 = o50Var2.e.getInt("refresh_level", 0);
                            if (i20 < 0 || i20 >= o50Var2.l.length) {
                                i20 = 0;
                            }
                            o50Var2.a(i20);
                            o50Var2.m = i20;
                            o50Var2.d.findViewById(R.id.bg_dismiss).setOnClickListener(new View.OnClickListener() { // from class: m50
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    int i21 = i5;
                                    o50 o50Var3 = o50Var2;
                                    switch (i21) {
                                        case 0:
                                            o50Var3.c();
                                            break;
                                        default:
                                            o50Var3.c();
                                            break;
                                    }
                                }
                            });
                            o50Var2.d.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: m50
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    int i21 = i4;
                                    o50 o50Var3 = o50Var2;
                                    switch (i21) {
                                        case 0:
                                            o50Var3.c();
                                            break;
                                        default:
                                            o50Var3.c();
                                            break;
                                    }
                                }
                            });
                        }
                    }
                } else if ("com.nebula.hnx.action.CLEAR_RAM".equals(action) && !m40.n) {
                    gd0 gd0Var5 = this.c;
                    m40 m40Var = new m40(this, gd0Var5 != null ? gd0Var5.j : null, new e4(23, this));
                    this.i = m40Var;
                    if (!m40.n) {
                        m40.n = true;
                        MainForegroundService mainForegroundService3 = m40Var.a;
                        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService3, R.style.Theme_NebulaX)).inflate(R.layout.floating_clear_ram, (ViewGroup) null);
                        m40Var.f = viewInflate;
                        m40Var.g = viewInflate.findViewById(R.id.card_clear_ram);
                        m40Var.h = (TextView) m40Var.f.findViewById(R.id.txt_clear_ram_title);
                        m40Var.i = (TextView) m40Var.f.findViewById(R.id.txt_clear_ram_status);
                        m40Var.j = (TextView) m40Var.f.findViewById(R.id.txt_clear_ram_value);
                        m40Var.k = (LinearProgressIndicator) m40Var.f.findViewById(R.id.progress_clear_ram);
                        try {
                            WindowManager windowManager3 = m40Var.e;
                            View view3 = m40Var.f;
                            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(-2, -2, 2038, 792, -3);
                            layoutParams3.gravity = 81;
                            if (Build.VERSION.SDK_INT >= 31) {
                                layoutParams3.alpha = 0.8f;
                            }
                            windowManager3.addView(view3, layoutParams3);
                            m40Var.l = true;
                            View view4 = m40Var.g;
                            if (view4 != null) {
                                view4.setAlpha(0.0f);
                                m40Var.g.setTranslationY(40.0f);
                                m40Var.g.animate().alpha(1.0f).translationY(0.0f).setDuration(180L).start();
                            }
                            ActivityManager activityManager = (ActivityManager) mainForegroundService3.getSystemService("activity");
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            m40Var.m = memoryInfo.availMem;
                            m40Var.h.setText(R.string.clean);
                            m40Var.i.setText(R.string.prepare);
                            m40Var.j.setVisibility(8);
                            NebulaUserService.memoryBoost(m40Var.b, new l40(m40Var));
                        } catch (Exception unused4) {
                            m40.n = false;
                        }
                    }
                }
            } else if (p40.s) {
                t40 t40Var2 = this.f;
                if (t40Var2 != null) {
                    t40Var2.a();
                    this.f = null;
                }
                this.e.d();
            } else {
                a();
            }
        } catch (RejectedExecutionException unused5) {
        }
        return 1;
    }
}
