package defpackage;

import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.activity.service.MainForegroundService;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class sq0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ tq0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sq0(tq0 tq0Var, String str, int i) {
        this.a = i;
        this.b = tq0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str = null;
        switch (this.a) {
            case 0:
                tq0 tq0Var = this.b;
                String str2 = this.c;
                MainForegroundService mainForegroundService = tq0Var.a;
                int i = MainForegroundService.n;
                t40 t40Var = mainForegroundService.f;
                if (t40Var != null) {
                    t40Var.a();
                    mainForegroundService.f = null;
                }
                o50 o50Var = mainForegroundService.g;
                if (o50Var != null) {
                    o50Var.c();
                    mainForegroundService.g = null;
                }
                p40 p40Var = mainForegroundService.e;
                if (p40Var != null) {
                    p40Var.d();
                }
                l50 l50Var = mainForegroundService.h;
                if (l50Var != null) {
                    l50Var.b();
                }
                gd0 gd0Var = tq0Var.a.c;
                if (gd0Var != null && !gd0Var.e && str2 != null && str2.equals(gd0Var.k)) {
                    gd0Var.k = null;
                    gd0Var.b();
                }
                w40 w40Var = tq0Var.a.d;
                if (w40Var != null) {
                    w40Var.f = false;
                    w40Var.b.removeCallbacks(w40Var.j);
                    w40Var.i = false;
                    w40Var.b.post(new v40(w40Var, 1));
                    return;
                }
                return;
            default:
                tq0 tq0Var2 = this.b;
                String str3 = this.c;
                gd0 gd0Var2 = tq0Var2.a.c;
                if (gd0Var2 != null && !gd0Var2.e && str3 != null && str3.equals(gd0Var2.j) && !str3.equals(gd0Var2.k)) {
                    gd0Var2.k = str3;
                    gd0Var2.b.k = str3;
                    if (!gd0Var2.h && !(z = gd0Var2.e)) {
                        gd0Var2.g = true;
                        int i2 = gd0Var2.i + 1;
                        gd0Var2.i = i2;
                        if (!z) {
                            fd0 fd0Var = new fd0(gd0Var2, i2, 0, 0);
                            ExecutorService executorService = gd0Var2.d;
                            if (!executorService.isShutdown()) {
                                try {
                                    executorService.execute(fd0Var);
                                } catch (RejectedExecutionException unused) {
                                }
                            }
                        }
                    }
                }
                w40 w40Var2 = tq0Var2.a.d;
                if (w40Var2 != null) {
                    w40Var2.f = true;
                    w40Var2.b.removeCallbacks(w40Var2.j);
                    w40Var2.i = true;
                    w40Var2.b.postDelayed(w40Var2.j, 1000L);
                }
                MainForegroundService mainForegroundService2 = tq0Var2.a;
                if (mainForegroundService2.l) {
                    gd0 gd0Var3 = mainForegroundService2.c;
                    if (gd0Var3 != null) {
                        str = gd0Var3.j;
                    }
                    if (mainForegroundService2.k == 1 && str != null) {
                        INebulaBinder binder = NebulaUserService.getBinder();
                        int i3 = -1;
                        if (binder != null) {
                            try {
                                i3 = binder.sessionMode(str);
                            } catch (Exception unused2) {
                            }
                        }
                        if (i3 == 1) {
                            tq0Var2.a.l = false;
                            ib0.a.execute(new w5(4));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
