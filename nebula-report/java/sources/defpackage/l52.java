package defpackage;

import ads_mobile_sdk.ci;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class l52 extends rh {
    public final Context I;
    public volatile int J;
    public volatile sd2 K;
    public volatile q42 L;
    public volatile ScheduledExecutorService M;

    public l52(ed0 ed0Var, Context context, vh vhVar, qh qhVar) {
        super(ed0Var, context, vhVar, qhVar);
        this.J = 0;
        this.I = context;
    }

    @Override // defpackage.rh
    public final ci G(ra raVar, uh uhVar) {
        Future v22Var;
        int iIntValue = 0;
        if (N()) {
            c12 c12Var = new c12(2, this);
            ob2 ob2Var = new ob2();
            ak akVar = new ak(ob2Var);
            ob2Var.b = akVar;
            ob2Var.a = c12.class;
            try {
                c12Var.a(ob2Var);
                ob2Var.a = "billingOverrideService.getBillingOverride";
            } catch (Exception e) {
                qd2 qd2Var = (qd2) akVar.c;
                qd2Var.getClass();
                if (dw1.f.g(qd2Var, null, new qf2(e))) {
                    dw1.d(qd2Var);
                }
            }
            v22Var = akVar;
        } else {
            int i = z72.a;
            ci ciVar = e62.a;
            bi biVarA = ci.a();
            biVarA.a = -1;
            biVarA.c = "Billing Override Service connection is disconnected.";
            K(94, 22, biVarA.a());
            v22Var = new v22(0);
        }
        try {
            iIntValue = ((Integer) v22Var.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException unused) {
            K(ci.U0, 22, e62.s);
            int i2 = z72.a;
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            K(95, 22, e62.s);
            int i3 = z72.a;
        }
        if (iIntValue > 0) {
            ci ciVar2 = e62.a;
            ci ciVarC = ti2.c(iIntValue, "Billing override value was set by a license tester.");
            K(93, 2, ciVarC);
            n(ciVarC);
            return ciVarC;
        }
        try {
            return super.G(raVar, uhVar);
        } catch (Exception unused2) {
            ci ciVar3 = e62.h;
            K(ci.K0, 2, ciVar3);
            int i4 = z72.a;
            return ciVar3;
        }
    }

    @Override // defpackage.rh
    public final void H(j31 j31Var, vh vhVar) {
        J(7, new s60(2, vhVar), new ip(6, this, j31Var, vhVar));
    }

    @Override // defpackage.rh
    public final void I(zh zhVar) {
        synchronized (this) {
            try {
                if (N()) {
                    z72.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                    z62 z62VarC = s82.c(20, hz1.b);
                    Objects.requireNonNull(z62VarC, "ApiSuccess should not be null");
                    th2 th2Var = this.h;
                    th2Var.getClass();
                    try {
                        th2Var.j(z62VarC, th2Var.b);
                    } catch (Throwable unused) {
                        int i = z72.a;
                    }
                } else {
                    int i2 = 1;
                    if (this.J == 1) {
                        int i3 = z72.a;
                    } else if (this.J == 3) {
                        int i4 = z72.a;
                        ci ciVar = e62.a;
                        bi biVarA = ci.a();
                        biVarA.a = -1;
                        biVarA.c = "Billing Override Service connection is disconnected.";
                        K(38, 20, biVarA.a());
                    } else {
                        this.J = 1;
                        z72.g("BillingClientTesting", "Starting Billing Override Service setup.");
                        this.L = new q42(this);
                        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                        List<ResolveInfo> listQueryIntentServices = this.I.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") && str2 != null) {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    if (this.I.bindService(intent2, this.L, 1)) {
                                        z72.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                    }
                                }
                                i2 = 39;
                            }
                        }
                        this.J = 0;
                        z72.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                        ci ciVar2 = e62.a;
                        bi biVarA2 = ci.a();
                        biVarA2.a = 2;
                        biVarA2.c = "Billing Override Service unavailable on device.";
                        K(i2, 20, biVarA2.a());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m(zhVar, 0);
    }

    public final void J(int i, rp rpVar, Runnable runnable) {
        cp0 v22Var;
        ScheduledExecutorService scheduledExecutorService;
        int i2 = 0;
        if (N()) {
            c12 c12Var = new c12(i, this);
            ob2 ob2Var = new ob2();
            ak akVar = new ak(ob2Var);
            ob2Var.b = akVar;
            ob2Var.a = c12.class;
            try {
                c12Var.a(ob2Var);
                ob2Var.a = "billingOverrideService.getBillingOverride";
            } catch (Exception e) {
                qd2 qd2Var = (qd2) akVar.c;
                qd2Var.getClass();
                if (dw1.f.g(qd2Var, null, new qf2(e))) {
                    dw1.d(qd2Var);
                }
            }
            v22Var = akVar;
        } else {
            int i3 = z72.a;
            ci ciVar = e62.a;
            bi biVarA = ci.a();
            biVarA.a = -1;
            biVarA.c = "Billing Override Service connection is disconnected.";
            K(94, 22, biVarA.a());
            v22Var = new v22(0);
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.M == null) {
                    this.M = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.M;
            } catch (Throwable th) {
                throw th;
            }
        }
        timeUnit.getClass();
        scheduledExecutorService.getClass();
        if (!v22Var.isDone()) {
            rw1 rw1Var = new rw1();
            rw1Var.h = v22Var;
            g4 g4Var = new g4();
            g4Var.b = rw1Var;
            rw1Var.i = scheduledExecutorService.schedule(g4Var, 28500L, timeUnit);
            v22Var.a(g4Var, u82.a);
            v22Var = rw1Var;
        }
        u32 u32Var = new u32();
        u32Var.d = this;
        u32Var.a = i;
        u32Var.b = rpVar;
        u32Var.c = runnable;
        v22Var.a(new d02(i2, v22Var, u32Var), z());
    }

    public final void K(int i, int i2, ci ciVar) {
        r32 r32VarB = s82.b(i, i2, ciVar, null, hz1.b);
        Objects.requireNonNull(r32VarB, "ApiFailure should not be null");
        th2 th2Var = this.h;
        th2Var.getClass();
        try {
            th2Var.h(r32VarB, th2Var.b);
        } catch (Throwable unused) {
            int i3 = z72.a;
        }
    }

    public final /* synthetic */ void L(c7 c7Var, s8 s8Var) {
        super.r(c7Var, s8Var);
    }

    public final /* synthetic */ void M(j31 j31Var, vh vhVar) {
        super.H(j31Var, vhVar);
    }

    public final synchronized boolean N() {
        return (this.J != 2 || this.K == null || this.L == null) ? false : true;
    }

    @Override // defpackage.rh
    public final void r(c7 c7Var, s8 s8Var) {
        J(3, new s12(), new ip(7, this, c7Var, s8Var));
    }

    public l52(ed0 ed0Var, Context context, qh qhVar) {
        super(ed0Var, context, qhVar);
        this.J = 0;
        this.I = context;
    }
}
