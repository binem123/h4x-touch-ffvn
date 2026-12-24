package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import internal.J.N;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.chromium.net.impl.CronetUrlRequestContext;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class d02 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public d02(jv jvVar, ArrayList arrayList, tf1 tf1Var) {
        this.a = 6;
        this.b = arrayList;
        this.c = tf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thB;
        xe0 qu2Var;
        int i = 0;
        switch (this.a) {
            case 0:
                u32 u32Var = (u32) this.c;
                cp0 cp0Var = (cp0) this.b;
                if ((cp0Var instanceof h82) && (thB = ((h82) cp0Var).b()) != null) {
                    u32Var.a(thB);
                    return;
                }
                try {
                    Integer num = (Integer) te2.d(cp0Var);
                    if (num.intValue() <= 0) {
                        ((Runnable) u32Var.c).run();
                        return;
                    }
                    l52 l52Var = (l52) u32Var.d;
                    int i2 = u32Var.a;
                    int iIntValue = num.intValue();
                    ci ciVar = e62.a;
                    ci ciVarC = ti2.c(iIntValue, "Billing override value was set by a license tester.");
                    l52Var.K(93, i2, ciVarC);
                    ((rp) u32Var.b).accept(ciVarC);
                    return;
                } catch (ExecutionException e) {
                    u32Var.a(e.getCause());
                    return;
                } catch (Throwable th) {
                    u32Var.a(th);
                    return;
                }
            case 1:
                rc0 rc0Var = (rc0) this.b;
                Typeface typeface = (Typeface) this.c;
                cg0 cg0Var = (cg0) rc0Var.b;
                if (cg0Var != null) {
                    cg0Var.u(typeface);
                    return;
                }
                return;
            case 2:
                synchronized (((ConstraintTrackingWorker) this.c).g) {
                    boolean z = ((ConstraintTrackingWorker) this.c).h;
                    yc1 yc1Var = ((ConstraintTrackingWorker) this.c).i;
                    if (z) {
                        yc1Var.i(new ep0());
                    } else {
                        yc1Var.k((cp0) this.b);
                    }
                    break;
                }
                return;
            case 3:
                ((ls) this.c).b.onPostMessage((String) this.b);
                return;
            case 4:
                ((ls) this.c).b.onActivityResized((Bundle) this.b);
                return;
            case 5:
                vu vuVar = (vu) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tu tuVar = (tu) obj;
                    ArrayList arrayList2 = vuVar.r;
                    long j = vuVar.f;
                    e51 e51Var = tuVar.a;
                    View view = e51Var == null ? null : e51Var.a;
                    e51 e51Var2 = tuVar.b;
                    View view2 = e51Var2 != null ? e51Var2.a : null;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(j);
                        arrayList2.add(tuVar.a);
                        duration.translationX(tuVar.e - tuVar.c);
                        duration.translationY(tuVar.f - tuVar.d);
                        duration.alpha(0.0f).setListener(new su(vuVar, tuVar, duration, view, 0)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList2.add(tuVar.b);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new su(vuVar, tuVar, viewPropertyAnimatorAnimate, view2, 1)).start();
                    }
                }
                arrayList.clear();
                vuVar.n.remove(arrayList);
                return;
            case 6:
                ArrayList arrayList3 = (ArrayList) this.b;
                tf1 tf1Var = (tf1) this.c;
                if (arrayList3.contains(tf1Var)) {
                    arrayList3.remove(tf1Var);
                    i82.b(tf1Var.c.E, tf1Var.a);
                    return;
                }
                return;
            case 7:
                ((iv) this.b).k();
                if (c80.F(2)) {
                    Objects.toString((tf1) this.c);
                    return;
                }
                return;
            case 8:
                ((kk) this.b).C((sd0) this.c);
                return;
            case 9:
                ((nb1) this.b).g((oz0) this.c, mo1.a);
                return;
            case 10:
                ((kk) this.c).C((d30) this.b);
                return;
            case 11:
                qc1 qc1Var = (qc1) this.b;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    qc1Var.a();
                }
            case 12:
                jv jvVar = (jv) this.c;
                ArrayList arrayList4 = jvVar.b;
                tf1 tf1Var2 = (tf1) this.b;
                arrayList4.remove(tf1Var2);
                jvVar.c.remove(tf1Var2);
                return;
            case 13:
                pl1 pl1Var = (pl1) this.c;
                try {
                    ((Runnable) this.b).run();
                    return;
                } finally {
                    pl1Var.a();
                }
            case 14:
                ju1 ju1Var = (ju1) this.c;
                yc1 yc1Var2 = ju1Var.a;
                tu1 tu1Var = ju1Var.c;
                try {
                    b70 b70Var = (b70) ((yc1) this.b).get();
                    if (b70Var == null) {
                        throw new IllegalStateException("Worker was marked important (" + tu1Var.c + ") but did not provide ForegroundInfo");
                    }
                    gq0 gq0VarE = gq0.e();
                    int i3 = ju1.g;
                    String str = tu1Var.c;
                    gq0VarE.a(new Throwable[0]);
                    ListenableWorker listenableWorker = ju1Var.d;
                    listenableWorker.e = true;
                    lu1 lu1Var = ju1Var.e;
                    Context context = ju1Var.b;
                    UUID uuid = listenableWorker.b.a;
                    yc1 yc1Var3 = new yc1();
                    lu1Var.a.c(new ku1(lu1Var, yc1Var3, uuid, b70Var, context));
                    yc1Var2.k(yc1Var3);
                    return;
                } catch (Throwable th2) {
                    yc1Var2.j(th2);
                    return;
                }
            case 15:
                rh rhVar = (rh) this.b;
                vh vhVar = (vh) this.c;
                rhVar.getClass();
                ci ciVar2 = e62.k;
                rhVar.g(24, 9, ciVar2);
                int i4 = c82.b;
                vhVar.b(ciVar2, z12.e);
                return;
            case 16:
                rh rhVar2 = (rh) this.b;
                ci ciVar3 = (ci) this.c;
                vh vhVar2 = (vh) rhVar2.f.c;
                cw cwVar = rhVar2.f;
                if (vhVar2 != null) {
                    ((vh) cwVar.c).a(ciVar3, null);
                    return;
                } else {
                    cwVar.getClass();
                    int i5 = z72.a;
                    return;
                }
            case 17:
                Future future = (Future) this.b;
                Runnable runnable = (Runnable) this.c;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                future.cancel(true);
                int i6 = z72.a;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                jj2 jj2Var = (jj2) this.c;
                uj2 uj2Var = (uj2) this.b;
                dp dpVar = uj2Var.e;
                if (dpVar.e == 0) {
                    ck2 ck2Var = uj2Var.f;
                    a92.q(ck2Var);
                    dp dpVar2 = ck2Var.f;
                    if (dpVar2.e != 0) {
                        String strValueOf = String.valueOf(dpVar2);
                        new Exception();
                        "Sign-in succeeded with resolve account failure: ".concat(strValueOf);
                        jj2Var.p.a(dpVar2);
                        jj2Var.o.disconnect();
                        return;
                    }
                    aj2 aj2Var = jj2Var.p;
                    IBinder iBinder = ck2Var.e;
                    if (iBinder == null) {
                        qu2Var = null;
                    } else {
                        int i7 = a3.j;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        qu2Var = iInterfaceQueryLocalInterface instanceof xe0 ? (xe0) iInterfaceQueryLocalInterface : new qu2(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                    }
                    Set set = jj2Var.m;
                    aj2Var.getClass();
                    if (qu2Var == null || set == null) {
                        new Exception();
                        aj2Var.a(new dp(4, null, null));
                    } else {
                        aj2Var.c = qu2Var;
                        aj2Var.d = set;
                        if (aj2Var.e) {
                            aj2Var.a.getRemoteService(qu2Var, set);
                        }
                    }
                } else {
                    jj2Var.p.a(dpVar);
                }
                jj2Var.o.disconnect();
                return;
            case 19:
                ((mp2) this.b).f((Runnable) this.c);
                return;
            case 20:
                CronetUrlRequestContext cronetUrlRequestContext = (CronetUrlRequestContext) this.c;
                synchronized (cronetUrlRequestContext.a) {
                    dq2.a("CronetUrlRequestContext#CronetUrlRequestContext initializing request context");
                    try {
                        N.M6Dz0nZ5(cronetUrlRequestContext.e, cronetUrlRequestContext);
                        Trace.endSection();
                    } catch (Throwable th3) {
                        try {
                            Trace.endSection();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                }
                lc2 lc2Var = (lc2) this.b;
                if (lc2Var != null) {
                    yr yrVar = (yr) lc2Var.c;
                    int iUptimeMillis = (int) (SystemClock.uptimeMillis() - lc2Var.a);
                    synchronized (yrVar) {
                        yrVar.c = iUptimeMillis;
                        yr yrVar2 = (yr) lc2Var.c;
                        if (yrVar2.b >= 0 && yrVar2.c >= 0) {
                            ((iw1) lc2Var.b).y(yrVar2);
                        }
                        break;
                    }
                    return;
                }
                return;
            case 21:
                er2 er2Var = (er2) this.b;
                try {
                    ((fr2) this.c).mo25b();
                    return;
                } catch (Throwable th5) {
                    er2Var.a(new bn2("System error", th5));
                    return;
                }
            case 22:
                er2 er2Var2 = (er2) this.b;
                qr2 qr2Var = (qr2) this.c;
                String str2 = er2Var2.p;
                uq2 uq2Var = er2Var2.a;
                uq2Var.a(new va1(20, uq2Var, qr2Var, str2), "onRedirectReceived");
                return;
            case 23:
                try {
                    ((xr2) this.b).onRequestFinished((kt2) this.c);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                it2 it2Var = (it2) this.b;
                xu2 xu2Var = ((vj1) this.c).a;
                Context context2 = (Context) it2Var.b;
                String string = it2.b(context2).getString("app_set_id", null);
                long j2 = it2.b(context2).getLong("app_set_id_last_used_time", -1L);
                long j3 = j2 != -1 ? j2 + 33696000000L : -1L;
                if (string != null && System.currentTimeMillis() <= j3) {
                    try {
                        it2.c(context2);
                    } catch (dt2 e2) {
                        xu2Var.e(e2);
                        return;
                    }
                    break;
                } else {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String strValueOf2 = String.valueOf(context2.getPackageName());
                            if (strValueOf2.length() != 0) {
                                "Failed to store app set ID generated for App ".concat(strValueOf2);
                            }
                            throw new dt2("Failed to store the app set ID.");
                        }
                        it2.c(context2);
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String strValueOf3 = String.valueOf(context2.getPackageName());
                            if (strValueOf3.length() != 0) {
                                "Failed to store app set ID creation time for App ".concat(strValueOf3);
                            }
                            throw new dt2("Failed to store the app set ID creation time.");
                        }
                    } catch (dt2 e3) {
                        xu2Var.e(e3);
                        return;
                    }
                }
                xu2Var.f(new md(string, 1));
                return;
            case 25:
                au2 au2Var = (au2) this.b;
                Bundle bundle = (Bundle) this.c;
                try {
                    mp2 mp2Var = au2Var.a;
                    if (mp2Var == null) {
                        throw null;
                    }
                    cp2 cp2Var = (cp2) mp2Var.l;
                    if (cp2Var == null) {
                        return;
                    }
                    tk2 tk2Var = (tk2) cp2Var;
                    Parcel parcelG = tk2Var.g();
                    int i8 = ap2.a;
                    parcelG.writeInt(1);
                    bundle.writeToParcel(parcelG, 0);
                    tk2Var.i(3, parcelG);
                    return;
                } catch (RemoteException unused2) {
                    return;
                }
            default:
                synchronized (((ts2) this.c).c) {
                    ((xu2) ((ts2) this.c).d.d).f(((xu2) this.b).c());
                    break;
                }
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                String simpleName = d02.class.getSimpleName();
                u32 u32Var = (u32) this.c;
                ws1 ws1Var = new ws1(9);
                ws1Var.b = u32Var;
                StringBuilder sb = new StringBuilder(32);
                sb.append(simpleName);
                sb.append('{');
                String str = "";
                while (ws1Var != null) {
                    u32 u32Var2 = (u32) ws1Var.b;
                    sb.append(str);
                    if (u32Var2 == null || !u32.class.isArray()) {
                        sb.append(u32Var2);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{u32Var2});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                    ws1Var = null;
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d02(Object obj, Object obj2, int i, boolean z) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ d02(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public d02(ls lsVar, String str, Bundle bundle) {
        this.a = 3;
        this.c = lsVar;
        this.b = str;
    }

    public d02(ls lsVar, int i, int i2, Bundle bundle) {
        this.a = 4;
        this.c = lsVar;
        this.b = bundle;
    }
}
