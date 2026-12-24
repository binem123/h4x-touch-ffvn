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
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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
        boolean z;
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
            View inflate = LayoutInflater.from(mainForegroundService).inflate(R.layout.floating_crosshair, (ViewGroup) null);
            p40Var.c = inflate;
            p40Var.d = (ImageView) inflate.findViewById(R.id.imageCommonCrosshair);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 520, -3);
            p40Var.e = layoutParams;
            layoutParams.gravity = 17;
            p40Var.b.addView(p40Var.c, layoutParams);
            final int i3 = 2;
            if (mainForegroundService.getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            p40Var.p = z;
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
                            if ("size".equals(str)) {
                                p40Var2.c(p40Var2.h.getInt("size", 40));
                                return;
                            } else {
                                p40Var2.b(p40Var2.p);
                                return;
                            }
                        case 1:
                            if ("active_crosshair".equals(str) || "crosshair_color".equals(str)) {
                                p40Var2.a();
                                return;
                            }
                            return;
                        default:
                            if ("crosshair_color".equals(str)) {
                                int i5 = sharedPreferences2.getInt(str, -1);
                                ImageView imageView2 = p40Var2.d;
                                if (imageView2 != null) {
                                    imageView2.setColorFilter(i5);
                                    return;
                                }
                                return;
                            }
                            return;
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
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences22, String str) {
                    int i42 = i3;
                    p40 p40Var2 = p40Var;
                    p40Var2.getClass();
                    switch (i42) {
                        case 0:
                            if ("size".equals(str)) {
                                p40Var2.c(p40Var2.h.getInt("size", 40));
                                return;
                            } else {
                                p40Var2.b(p40Var2.p);
                                return;
                            }
                        case 1:
                            if ("active_crosshair".equals(str) || "crosshair_color".equals(str)) {
                                p40Var2.a();
                                return;
                            }
                            return;
                        default:
                            if ("crosshair_color".equals(str)) {
                                int i5 = sharedPreferences22.getInt(str, -1);
                                ImageView imageView22 = p40Var2.d;
                                if (imageView22 != null) {
                                    imageView22.setColorFilter(i5);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            p40Var.m = r6;
            p40Var.i.registerOnSharedPreferenceChangeListener(r6);
            p40Var.j = mainForegroundService.getSharedPreferences("ui_config", 0);
            p40Var.a();
            ?? r0 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o40
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences22, String str) {
                    int i42 = i2;
                    p40 p40Var2 = p40Var;
                    p40Var2.getClass();
                    switch (i42) {
                        case 0:
                            if ("size".equals(str)) {
                                p40Var2.c(p40Var2.h.getInt("size", 40));
                                return;
                            } else {
                                p40Var2.b(p40Var2.p);
                                return;
                            }
                        case 1:
                            if ("active_crosshair".equals(str) || "crosshair_color".equals(str)) {
                                p40Var2.a();
                                return;
                            }
                            return;
                        default:
                            if ("crosshair_color".equals(str)) {
                                int i5 = sharedPreferences22.getInt(str, -1);
                                ImageView imageView22 = p40Var2.d;
                                if (imageView22 != null) {
                                    imageView22.setColorFilter(i5);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            };
            p40Var.l = r0;
            p40Var.j.registerOnSharedPreferenceChangeListener(r0);
            ImageView imageView3 = p40Var.d;
            if (imageView3 != null) {
                imageView3.setLayerType(2, null);
                p40Var.d.setAlpha(0.0f);
                p40Var.d.animate().alpha(1.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator()).withEndAction(new n40(p40Var, 1)).start();
            }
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
                    Drawable findDrawableByLayerId = ((LayerDrawable) drawable).findDrawableByLayerId(R.id.battery_level);
                    if (findDrawableByLayerId instanceof ClipDrawable) {
                        l50Var.x = (ClipDrawable) findDrawableByLayerId;
                    }
                }
                Intent registerReceiver = l50Var.b.registerReceiver(l50Var.D, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver != null) {
                    l50Var.D.onReceive(l50Var.b, registerReceiver);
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

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int onStartCommand(Intent intent, int i, int i2) {
        Intent putExtra;
        String str;
        String str2;
        int i3;
        String str3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        ac1 x;
        boolean z4;
        int i5;
        gd0 gd0Var;
        String str4;
        boolean z5;
        INebulaBinder binder;
        int sessionMode;
        final int i6 = 2;
        if (this.c == null) {
            stopSelf();
            return 2;
        }
        final int i7 = 1;
        try {
            startForeground(1, a92.s(this));
        } catch (Exception unused) {
        }
        final int i8 = 0;
        if (intent != null) {
            putExtra = intent;
        } else {
            SharedPreferences sharedPreferences = getSharedPreferences("fgs_state", 0);
            String string = sharedPreferences.getString("package", null);
            if (string == null) {
                putExtra = null;
            } else {
                putExtra = new Intent(this, (Class<?>) MainForegroundService.class).putExtra("com.nebula.hnx.extra.PACKAGE_NAME", string).putExtra("com.nebula.hnx.extra.GAME_MODE", sharedPreferences.getInt("mode", 2));
            }
        }
        if (putExtra == null) {
            stopSelf();
            return 2;
        }
        String action = putExtra.getAction();
        String stringExtra = putExtra.getStringExtra("com.nebula.hnx.extra.PACKAGE_NAME");
        gd0 gd0Var2 = this.c;
        if (!gd0Var2.e && stringExtra != null && !stringExtra.isEmpty() && !stringExtra.equals(gd0Var2.j)) {
            gd0Var2.j = stringExtra;
            gd0Var2.k = null;
            if (!gd0Var2.h) {
                gd0Var2.b();
            }
            NebulaUserService.startGameObserver(this.c.j, this.m);
        }
        if (putExtra.hasExtra("com.nebula.hnx.extra.GAME_MODE")) {
            int intExtra = putExtra.getIntExtra("com.nebula.hnx.extra.GAME_MODE", 2);
            if (stringExtra != null) {
                INebulaBinder binder2 = NebulaUserService.getBinder();
                if (binder2 != null) {
                    try {
                        sessionMode = binder2.sessionMode(stringExtra);
                    } catch (Exception unused2) {
                    }
                    if (sessionMode == 1) {
                        z4 = true;
                        if (intExtra != 1 && z4) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                        this.k = i5;
                        gd0Var = this.c;
                        if (gd0Var == null) {
                            str4 = gd0Var.j;
                        } else {
                            str4 = null;
                        }
                        if (i5 == 1 && str4 != null) {
                            binder = NebulaUserService.getBinder();
                            if (binder != null) {
                                try {
                                    binder.sessionMode(str4);
                                } catch (Exception unused3) {
                                }
                            }
                        }
                        if (action != null && this.k == 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        this.l = z5;
                    }
                }
                sessionMode = -1;
                if (sessionMode == 1) {
                }
            }
            z4 = false;
            if (intExtra != 1) {
            }
            i5 = 2;
            this.k = i5;
            gd0Var = this.c;
            if (gd0Var == null) {
            }
            if (i5 == 1) {
                binder = NebulaUserService.getBinder();
                if (binder != null) {
                }
            }
            if (action != null) {
            }
            z5 = false;
            this.l = z5;
        }
        if ("com.nebula.hnx.action.STOP_SERVICE".equals(action)) {
            c();
            return 2;
        }
        if (stringExtra != null) {
            getSharedPreferences("fgs_state", 0).edit().putString("package", stringExtra).putInt("mode", this.k).apply();
        }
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
                    String str5 = yq0Var.k;
                    ArrayList I = te2.I(mainForegroundService, str5);
                    ih0.m(mainForegroundService, yq0Var.k, I);
                    ArrayList I2 = t12.I(mainForegroundService, yq0Var.k);
                    String str6 = yq0Var.k;
                    if (str6 == null) {
                        x = new ac1();
                    } else {
                        x = s42.x(mainForegroundService, str6);
                    }
                    yq0Var.e = new yr0(mainForegroundService, str5, I, I2, x, new bc(29, yq0Var, t5Var));
                }
                if (yq0Var.e == null) {
                    gd0Var3.h = false;
                    w40Var.a(true);
                    if (gd0Var3.k != null && !(z3 = gd0Var3.e)) {
                        gd0Var3.g = true;
                        int i9 = gd0Var3.i + 1;
                        gd0Var3.i = i9;
                        if (!z3) {
                            fd0 fd0Var = new fd0(gd0Var3, i9, i8, i8);
                            ExecutorService executorService = gd0Var3.d;
                            if (!executorService.isShutdown()) {
                                executorService.execute(fd0Var);
                            }
                        }
                    }
                }
            }
            return 1;
        }
        if ("com.nebula.hnx.action.EXIT_EDIT".equals(action)) {
            gd0 gd0Var4 = this.c;
            if (!gd0Var4.e && gd0Var4.h) {
                gd0Var4.b.c();
                gd0Var4.h = false;
                gd0Var4.c.a(true);
                if (gd0Var4.k != null && !(z2 = gd0Var4.e)) {
                    gd0Var4.g = true;
                    int i10 = gd0Var4.i + 1;
                    gd0Var4.i = i10;
                    if (!z2) {
                        fd0 fd0Var2 = new fd0(gd0Var4, i10, i8, i8);
                        ExecutorService executorService2 = gd0Var4.d;
                        if (!executorService2.isShutdown()) {
                            executorService2.execute(fd0Var2);
                        }
                    }
                }
            }
        } else if ("com.nebula.hnx.action.TOGGLE_CROSSHAIR".equals(action)) {
            if (p40.s) {
                t40 t40Var = this.f;
                if (t40Var != null) {
                    t40Var.a();
                    this.f = null;
                }
                this.e.d();
            } else {
                a();
            }
        } else {
            final int i11 = 3;
            if ("com.nebula.hnx.action.SETTINGS_CROSSHAIR".equals(action)) {
                if (this.f == null && !t40.E) {
                    if (!p40.s) {
                        a();
                    }
                    w40 w40Var2 = this.d;
                    if (w40Var2 != null) {
                        w40Var2.a(false);
                    }
                    final t40 t40Var2 = new t40(this, new rq0(this));
                    this.f = t40Var2;
                    if (t40Var2.d == null) {
                        t40.E = true;
                        MainForegroundService mainForegroundService2 = t40Var2.a;
                        t40Var2.d = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService2, R.style.Theme_NebulaX)).inflate(R.layout.overlay_settings_crosshair, (ViewGroup) null);
                        t40Var2.o = mainForegroundService2.getSharedPreferences("paramsX", 0);
                        t40Var2.p = mainForegroundService2.getSharedPreferences("paramsY", 0);
                        t40Var2.q = mainForegroundService2.getSharedPreferences("setCrosshairSize", 0);
                        SharedPreferences sharedPreferences2 = mainForegroundService2.getSharedPreferences("ui_config", 0);
                        t40Var2.e = (LinearLayout) t40Var2.d.findViewById(R.id.btnColorRed);
                        t40Var2.f = (LinearLayout) t40Var2.d.findViewById(R.id.btnColorTiffany);
                        t40Var2.g = (LinearLayout) t40Var2.d.findViewById(R.id.btnColorGreen);
                        t40Var2.h = (LinearLayout) t40Var2.d.findViewById(R.id.btnColorYellow);
                        t40Var2.i = (LinearLayout) t40Var2.d.findViewById(R.id.btnColorWhite);
                        t40Var2.j = (LinearLayout) t40Var2.d.findViewById(R.id.btnColorBlack);
                        t40Var2.r = (TextView) t40Var2.d.findViewById(R.id.txtValueX);
                        t40Var2.s = (TextView) t40Var2.d.findViewById(R.id.txtValueY);
                        t40Var2.k = (ImageView) t40Var2.d.findViewById(R.id.btnUpY);
                        t40Var2.l = (ImageView) t40Var2.d.findViewById(R.id.btnDownY);
                        t40Var2.m = (ImageView) t40Var2.d.findViewById(R.id.btnLeftX);
                        t40Var2.n = (ImageView) t40Var2.d.findViewById(R.id.btnRightX);
                        t40Var2.u = (Button) t40Var2.d.findViewById(R.id.buttonResetX);
                        t40Var2.v = (Button) t40Var2.d.findViewById(R.id.buttonResetY);
                        t40Var2.t = (TextView) t40Var2.d.findViewById(R.id.txtPercentSize);
                        t40Var2.x = (SeekBar) t40Var2.d.findViewById(R.id.barSizeCrosshair);
                        t40Var2.w = (Button) t40Var2.d.findViewById(R.id.buttonResetSize);
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
                        layoutParams.layoutInDisplayCutoutMode = 1;
                        WindowManager windowManager = (WindowManager) mainForegroundService2.getSystemService("window");
                        t40Var2.c = windowManager;
                        windowManager.addView(t40Var2.d, layoutParams);
                        boolean b = t40Var2.b();
                        SharedPreferences sharedPreferences3 = t40Var2.o;
                        if (b) {
                            str2 = "x_land";
                        } else {
                            str2 = "x_port";
                        }
                        int i12 = -50;
                        if (b) {
                            i3 = -50;
                        } else {
                            i3 = 0;
                        }
                        t40Var2.r.setText(String.valueOf(sharedPreferences3.getInt(str2, i3)));
                        SharedPreferences sharedPreferences4 = t40Var2.p;
                        if (b) {
                            str3 = "y_land";
                        } else {
                            str3 = "y_port";
                        }
                        if (b) {
                            i12 = 0;
                        }
                        t40Var2.s.setText(String.valueOf(sharedPreferences4.getInt(str3, i12)));
                        int i13 = t40Var2.q.getInt("size", 40);
                        int i14 = sharedPreferences2.getInt("active_crosshair", 0);
                        t40Var2.x.setProgress(i13);
                        t40Var2.t.setText(t40Var2.q.getString("percent", "40%"));
                        t40Var2.k.setOnTouchListener(new s40(t40Var2, 0, -1));
                        t40Var2.l.setOnTouchListener(new s40(t40Var2, 0, 1));
                        t40Var2.m.setOnTouchListener(new s40(t40Var2, -1, 0));
                        t40Var2.n.setOnTouchListener(new s40(t40Var2, 1, 0));
                        t40Var2.u.setOnClickListener(new View.OnClickListener() { // from class: q40
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String str7;
                                int i15;
                                String str8;
                                int i16;
                                int i17;
                                boolean z6;
                                int i18 = i8;
                                int i19 = -50;
                                t40 t40Var3 = t40Var2;
                                switch (i18) {
                                    case 0:
                                        boolean b2 = t40Var3.b();
                                        SharedPreferences.Editor edit = t40Var3.o.edit();
                                        if (b2) {
                                            str7 = "x_land";
                                        } else {
                                            str7 = "x_port";
                                        }
                                        if (b2) {
                                            i15 = -50;
                                        } else {
                                            i15 = 0;
                                        }
                                        edit.putInt(str7, i15).apply();
                                        if (!b2) {
                                            i19 = 0;
                                        }
                                        t40Var3.r.setText(String.valueOf(i19));
                                        return;
                                    case 1:
                                        boolean b3 = t40Var3.b();
                                        SharedPreferences.Editor edit2 = t40Var3.p.edit();
                                        if (b3) {
                                            str8 = "y_land";
                                        } else {
                                            str8 = "y_port";
                                        }
                                        if (b3) {
                                            i16 = 0;
                                        } else {
                                            i16 = -50;
                                        }
                                        edit2.putInt(str8, i16).apply();
                                        if (b3) {
                                            i19 = 0;
                                        }
                                        t40Var3.s.setText(String.valueOf(i19));
                                        return;
                                    case 2:
                                        t40Var3.a();
                                        return;
                                    case 3:
                                        t40Var3.a();
                                        return;
                                    case 4:
                                        Drawable background = view.getBackground();
                                        if (background instanceof StateListDrawable) {
                                            background = background.getCurrent();
                                        }
                                        if (background instanceof GradientDrawable) {
                                            i17 = ((GradientDrawable) background).getColor().getDefaultColor();
                                        } else {
                                            i17 = -1;
                                        }
                                        t40Var3.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", i17).apply();
                                        ArrayList arrayList = t40Var3.C;
                                        int size = arrayList.size();
                                        int i20 = 0;
                                        while (i20 < size) {
                                            Object obj = arrayList.get(i20);
                                            i20++;
                                            View view2 = (View) obj;
                                            if (view2 == view) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            view2.setSelected(z6);
                                        }
                                        return;
                                    default:
                                        t40Var3.q.edit().putInt("size", 40).apply();
                                        t40Var3.x.setProgress(40);
                                        return;
                                }
                            }
                        });
                        t40Var2.v.setOnClickListener(new View.OnClickListener() { // from class: q40
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String str7;
                                int i15;
                                String str8;
                                int i16;
                                int i17;
                                boolean z6;
                                int i18 = i7;
                                int i19 = -50;
                                t40 t40Var3 = t40Var2;
                                switch (i18) {
                                    case 0:
                                        boolean b2 = t40Var3.b();
                                        SharedPreferences.Editor edit = t40Var3.o.edit();
                                        if (b2) {
                                            str7 = "x_land";
                                        } else {
                                            str7 = "x_port";
                                        }
                                        if (b2) {
                                            i15 = -50;
                                        } else {
                                            i15 = 0;
                                        }
                                        edit.putInt(str7, i15).apply();
                                        if (!b2) {
                                            i19 = 0;
                                        }
                                        t40Var3.r.setText(String.valueOf(i19));
                                        return;
                                    case 1:
                                        boolean b3 = t40Var3.b();
                                        SharedPreferences.Editor edit2 = t40Var3.p.edit();
                                        if (b3) {
                                            str8 = "y_land";
                                        } else {
                                            str8 = "y_port";
                                        }
                                        if (b3) {
                                            i16 = 0;
                                        } else {
                                            i16 = -50;
                                        }
                                        edit2.putInt(str8, i16).apply();
                                        if (b3) {
                                            i19 = 0;
                                        }
                                        t40Var3.s.setText(String.valueOf(i19));
                                        return;
                                    case 2:
                                        t40Var3.a();
                                        return;
                                    case 3:
                                        t40Var3.a();
                                        return;
                                    case 4:
                                        Drawable background = view.getBackground();
                                        if (background instanceof StateListDrawable) {
                                            background = background.getCurrent();
                                        }
                                        if (background instanceof GradientDrawable) {
                                            i17 = ((GradientDrawable) background).getColor().getDefaultColor();
                                        } else {
                                            i17 = -1;
                                        }
                                        t40Var3.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", i17).apply();
                                        ArrayList arrayList = t40Var3.C;
                                        int size = arrayList.size();
                                        int i20 = 0;
                                        while (i20 < size) {
                                            Object obj = arrayList.get(i20);
                                            i20++;
                                            View view2 = (View) obj;
                                            if (view2 == view) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            view2.setSelected(z6);
                                        }
                                        return;
                                    default:
                                        t40Var3.q.edit().putInt("size", 40).apply();
                                        t40Var3.x.setProgress(40);
                                        return;
                                }
                            }
                        });
                        t40Var2.d.findViewById(R.id.bg_dismiss).setOnClickListener(new View.OnClickListener() { // from class: q40
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String str7;
                                int i15;
                                String str8;
                                int i16;
                                int i17;
                                boolean z6;
                                int i18 = i6;
                                int i19 = -50;
                                t40 t40Var3 = t40Var2;
                                switch (i18) {
                                    case 0:
                                        boolean b2 = t40Var3.b();
                                        SharedPreferences.Editor edit = t40Var3.o.edit();
                                        if (b2) {
                                            str7 = "x_land";
                                        } else {
                                            str7 = "x_port";
                                        }
                                        if (b2) {
                                            i15 = -50;
                                        } else {
                                            i15 = 0;
                                        }
                                        edit.putInt(str7, i15).apply();
                                        if (!b2) {
                                            i19 = 0;
                                        }
                                        t40Var3.r.setText(String.valueOf(i19));
                                        return;
                                    case 1:
                                        boolean b3 = t40Var3.b();
                                        SharedPreferences.Editor edit2 = t40Var3.p.edit();
                                        if (b3) {
                                            str8 = "y_land";
                                        } else {
                                            str8 = "y_port";
                                        }
                                        if (b3) {
                                            i16 = 0;
                                        } else {
                                            i16 = -50;
                                        }
                                        edit2.putInt(str8, i16).apply();
                                        if (b3) {
                                            i19 = 0;
                                        }
                                        t40Var3.s.setText(String.valueOf(i19));
                                        return;
                                    case 2:
                                        t40Var3.a();
                                        return;
                                    case 3:
                                        t40Var3.a();
                                        return;
                                    case 4:
                                        Drawable background = view.getBackground();
                                        if (background instanceof StateListDrawable) {
                                            background = background.getCurrent();
                                        }
                                        if (background instanceof GradientDrawable) {
                                            i17 = ((GradientDrawable) background).getColor().getDefaultColor();
                                        } else {
                                            i17 = -1;
                                        }
                                        t40Var3.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", i17).apply();
                                        ArrayList arrayList = t40Var3.C;
                                        int size = arrayList.size();
                                        int i20 = 0;
                                        while (i20 < size) {
                                            Object obj = arrayList.get(i20);
                                            i20++;
                                            View view2 = (View) obj;
                                            if (view2 == view) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            view2.setSelected(z6);
                                        }
                                        return;
                                    default:
                                        t40Var3.q.edit().putInt("size", 40).apply();
                                        t40Var3.x.setProgress(40);
                                        return;
                                }
                            }
                        });
                        t40Var2.d.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: q40
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String str7;
                                int i15;
                                String str8;
                                int i16;
                                int i17;
                                boolean z6;
                                int i18 = i11;
                                int i19 = -50;
                                t40 t40Var3 = t40Var2;
                                switch (i18) {
                                    case 0:
                                        boolean b2 = t40Var3.b();
                                        SharedPreferences.Editor edit = t40Var3.o.edit();
                                        if (b2) {
                                            str7 = "x_land";
                                        } else {
                                            str7 = "x_port";
                                        }
                                        if (b2) {
                                            i15 = -50;
                                        } else {
                                            i15 = 0;
                                        }
                                        edit.putInt(str7, i15).apply();
                                        if (!b2) {
                                            i19 = 0;
                                        }
                                        t40Var3.r.setText(String.valueOf(i19));
                                        return;
                                    case 1:
                                        boolean b3 = t40Var3.b();
                                        SharedPreferences.Editor edit2 = t40Var3.p.edit();
                                        if (b3) {
                                            str8 = "y_land";
                                        } else {
                                            str8 = "y_port";
                                        }
                                        if (b3) {
                                            i16 = 0;
                                        } else {
                                            i16 = -50;
                                        }
                                        edit2.putInt(str8, i16).apply();
                                        if (b3) {
                                            i19 = 0;
                                        }
                                        t40Var3.s.setText(String.valueOf(i19));
                                        return;
                                    case 2:
                                        t40Var3.a();
                                        return;
                                    case 3:
                                        t40Var3.a();
                                        return;
                                    case 4:
                                        Drawable background = view.getBackground();
                                        if (background instanceof StateListDrawable) {
                                            background = background.getCurrent();
                                        }
                                        if (background instanceof GradientDrawable) {
                                            i17 = ((GradientDrawable) background).getColor().getDefaultColor();
                                        } else {
                                            i17 = -1;
                                        }
                                        t40Var3.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", i17).apply();
                                        ArrayList arrayList = t40Var3.C;
                                        int size = arrayList.size();
                                        int i20 = 0;
                                        while (i20 < size) {
                                            Object obj = arrayList.get(i20);
                                            i20++;
                                            View view2 = (View) obj;
                                            if (view2 == view) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            view2.setSelected(z6);
                                        }
                                        return;
                                    default:
                                        t40Var3.q.edit().putInt("size", 40).apply();
                                        t40Var3.x.setProgress(40);
                                        return;
                                }
                            }
                        });
                        LinearLayout linearLayout = t40Var2.e;
                        ArrayList arrayList = t40Var2.C;
                        arrayList.add(linearLayout);
                        arrayList.add(t40Var2.f);
                        arrayList.add(t40Var2.g);
                        arrayList.add(t40Var2.h);
                        arrayList.add(t40Var2.i);
                        arrayList.add(t40Var2.j);
                        int size = arrayList.size();
                        int i15 = 0;
                        while (i15 < size) {
                            Object obj = arrayList.get(i15);
                            i15++;
                            final int i16 = 4;
                            ((View) obj).setOnClickListener(new View.OnClickListener() { // from class: q40
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    String str7;
                                    int i152;
                                    String str8;
                                    int i162;
                                    int i17;
                                    boolean z6;
                                    int i18 = i16;
                                    int i19 = -50;
                                    t40 t40Var3 = t40Var2;
                                    switch (i18) {
                                        case 0:
                                            boolean b2 = t40Var3.b();
                                            SharedPreferences.Editor edit = t40Var3.o.edit();
                                            if (b2) {
                                                str7 = "x_land";
                                            } else {
                                                str7 = "x_port";
                                            }
                                            if (b2) {
                                                i152 = -50;
                                            } else {
                                                i152 = 0;
                                            }
                                            edit.putInt(str7, i152).apply();
                                            if (!b2) {
                                                i19 = 0;
                                            }
                                            t40Var3.r.setText(String.valueOf(i19));
                                            return;
                                        case 1:
                                            boolean b3 = t40Var3.b();
                                            SharedPreferences.Editor edit2 = t40Var3.p.edit();
                                            if (b3) {
                                                str8 = "y_land";
                                            } else {
                                                str8 = "y_port";
                                            }
                                            if (b3) {
                                                i162 = 0;
                                            } else {
                                                i162 = -50;
                                            }
                                            edit2.putInt(str8, i162).apply();
                                            if (b3) {
                                                i19 = 0;
                                            }
                                            t40Var3.s.setText(String.valueOf(i19));
                                            return;
                                        case 2:
                                            t40Var3.a();
                                            return;
                                        case 3:
                                            t40Var3.a();
                                            return;
                                        case 4:
                                            Drawable background = view.getBackground();
                                            if (background instanceof StateListDrawable) {
                                                background = background.getCurrent();
                                            }
                                            if (background instanceof GradientDrawable) {
                                                i17 = ((GradientDrawable) background).getColor().getDefaultColor();
                                            } else {
                                                i17 = -1;
                                            }
                                            t40Var3.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", i17).apply();
                                            ArrayList arrayList2 = t40Var3.C;
                                            int size2 = arrayList2.size();
                                            int i20 = 0;
                                            while (i20 < size2) {
                                                Object obj2 = arrayList2.get(i20);
                                                i20++;
                                                View view2 = (View) obj2;
                                                if (view2 == view) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                view2.setSelected(z6);
                                            }
                                            return;
                                        default:
                                            t40Var3.q.edit().putInt("size", 40).apply();
                                            t40Var3.x.setProgress(40);
                                            return;
                                    }
                                }
                            });
                        }
                        t40Var2.D = new LinearLayout[]{(LinearLayout) t40Var2.d.findViewById(R.id.crosshairDefault), (LinearLayout) t40Var2.d.findViewById(R.id.crosshair2), (LinearLayout) t40Var2.d.findViewById(R.id.crosshair3), (LinearLayout) t40Var2.d.findViewById(R.id.crosshair4), (LinearLayout) t40Var2.d.findViewById(R.id.crosshair5), (LinearLayout) t40Var2.d.findViewById(R.id.crosshair6), (LinearLayout) t40Var2.d.findViewById(R.id.crosshair7)};
                        int i17 = 0;
                        while (true) {
                            LinearLayout[] linearLayoutArr = t40Var2.D;
                            if (i17 >= linearLayoutArr.length) {
                                break;
                            }
                            linearLayoutArr[i17].setOnClickListener(new ow(i17, i7, t40Var2));
                            i17++;
                        }
                        t40Var2.x.setOnSeekBarChangeListener(new r40(i8, t40Var2));
                        final int i18 = 5;
                        t40Var2.w.setOnClickListener(new View.OnClickListener() { // from class: q40
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String str7;
                                int i152;
                                String str8;
                                int i162;
                                int i172;
                                boolean z6;
                                int i182 = i18;
                                int i19 = -50;
                                t40 t40Var3 = t40Var2;
                                switch (i182) {
                                    case 0:
                                        boolean b2 = t40Var3.b();
                                        SharedPreferences.Editor edit = t40Var3.o.edit();
                                        if (b2) {
                                            str7 = "x_land";
                                        } else {
                                            str7 = "x_port";
                                        }
                                        if (b2) {
                                            i152 = -50;
                                        } else {
                                            i152 = 0;
                                        }
                                        edit.putInt(str7, i152).apply();
                                        if (!b2) {
                                            i19 = 0;
                                        }
                                        t40Var3.r.setText(String.valueOf(i19));
                                        return;
                                    case 1:
                                        boolean b3 = t40Var3.b();
                                        SharedPreferences.Editor edit2 = t40Var3.p.edit();
                                        if (b3) {
                                            str8 = "y_land";
                                        } else {
                                            str8 = "y_port";
                                        }
                                        if (b3) {
                                            i162 = 0;
                                        } else {
                                            i162 = -50;
                                        }
                                        edit2.putInt(str8, i162).apply();
                                        if (b3) {
                                            i19 = 0;
                                        }
                                        t40Var3.s.setText(String.valueOf(i19));
                                        return;
                                    case 2:
                                        t40Var3.a();
                                        return;
                                    case 3:
                                        t40Var3.a();
                                        return;
                                    case 4:
                                        Drawable background = view.getBackground();
                                        if (background instanceof StateListDrawable) {
                                            background = background.getCurrent();
                                        }
                                        if (background instanceof GradientDrawable) {
                                            i172 = ((GradientDrawable) background).getColor().getDefaultColor();
                                        } else {
                                            i172 = -1;
                                        }
                                        t40Var3.a.getSharedPreferences("ui_config", 0).edit().putInt("crosshair_color", i172).apply();
                                        ArrayList arrayList2 = t40Var3.C;
                                        int size2 = arrayList2.size();
                                        int i20 = 0;
                                        while (i20 < size2) {
                                            Object obj2 = arrayList2.get(i20);
                                            i20++;
                                            View view2 = (View) obj2;
                                            if (view2 == view) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            view2.setSelected(z6);
                                        }
                                        return;
                                    default:
                                        t40Var3.q.edit().putInt("size", 40).apply();
                                        t40Var3.x.setProgress(40);
                                        return;
                                }
                            }
                        });
                        int i19 = mainForegroundService2.getSharedPreferences("ui_config", 0).getInt("crosshair_color", 0);
                        int size2 = arrayList.size();
                        int i20 = 0;
                        while (true) {
                            if (i20 >= size2) {
                                break;
                            }
                            Object obj2 = arrayList.get(i20);
                            i20++;
                            View view = (View) obj2;
                            Drawable background = view.getBackground();
                            if (background instanceof StateListDrawable) {
                                background = background.getCurrent();
                            }
                            if (background instanceof GradientDrawable) {
                                i4 = ((GradientDrawable) background).getColor().getDefaultColor();
                            } else {
                                i4 = -1;
                            }
                            if (i4 == i19) {
                                int size3 = arrayList.size();
                                int i21 = 0;
                                while (i21 < size3) {
                                    Object obj3 = arrayList.get(i21);
                                    i21++;
                                    View view2 = (View) obj3;
                                    if (view2 == view) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    view2.setSelected(z);
                                }
                            }
                        }
                        t40Var2.c(i14);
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
                        int i22 = 0;
                        while (true) {
                            TextView[] textViewArr = o50Var2.l;
                            if (i22 >= textViewArr.length) {
                                break;
                            }
                            textViewArr[i22].setOnClickListener(new ow(i22, i11, o50Var2));
                            i22++;
                        }
                        int i23 = o50Var2.e.getInt("refresh_level", 0);
                        if (i23 < 0 || i23 >= o50Var2.l.length) {
                            i23 = 0;
                        }
                        o50Var2.a(i23);
                        o50Var2.m = i23;
                        o50Var2.d.findViewById(R.id.bg_dismiss).setOnClickListener(new View.OnClickListener() { // from class: m50
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                int i24 = i8;
                                o50 o50Var3 = o50Var2;
                                switch (i24) {
                                    case 0:
                                        o50Var3.c();
                                        return;
                                    default:
                                        o50Var3.c();
                                        return;
                                }
                            }
                        });
                        o50Var2.d.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: m50
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                int i24 = i7;
                                o50 o50Var3 = o50Var2;
                                switch (i24) {
                                    case 0:
                                        o50Var3.c();
                                        return;
                                    default:
                                        o50Var3.c();
                                        return;
                                }
                            }
                        });
                    }
                }
            } else if ("com.nebula.hnx.action.CLEAR_RAM".equals(action) && !m40.n) {
                gd0 gd0Var5 = this.c;
                if (gd0Var5 != null) {
                    str = gd0Var5.j;
                } else {
                    str = null;
                }
                m40 m40Var = new m40(this, str, new e4(23, this));
                this.i = m40Var;
                if (!m40.n) {
                    m40.n = true;
                    MainForegroundService mainForegroundService3 = m40Var.a;
                    View inflate = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService3, R.style.Theme_NebulaX)).inflate(R.layout.floating_clear_ram, (ViewGroup) null);
                    m40Var.f = inflate;
                    m40Var.g = inflate.findViewById(R.id.card_clear_ram);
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
        }
        return 1;
        return 1;
    }
}
