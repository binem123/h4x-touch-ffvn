package defpackage;

import ads_mobile_sdk.ci;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class rh2 implements ServiceConnection {
    public final sh a;
    public final k72 b;
    public final k72 c;
    public final int d;
    public final int e;
    public final /* synthetic */ rh f;

    public rh2(rh rhVar, sh shVar, int i, int i2) {
        this.f = rhVar;
        a92 a92Var = rhVar.F;
        this.b = new k72(a92Var);
        this.c = new k72(a92Var);
        this.a = shVar;
        this.d = i;
        this.e = i2;
    }

    public final Long a(boolean z) {
        Object obj = this.f.a;
        try {
            if (z) {
                synchronized (obj) {
                    try {
                        k72 k72Var = this.b;
                        if (!k72Var.b) {
                            return null;
                        }
                        long jE = k72Var.a.e();
                        if (!k72Var.b) {
                            throw new IllegalStateException("This stopwatch is already stopped.");
                        }
                        k72Var.b = false;
                        k72Var.c = (jE - k72Var.d) + k72Var.c;
                        return Long.valueOf(this.b.a() / 1000000);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            synchronized (obj) {
                try {
                    k72 k72Var2 = this.c;
                    if (!k72Var2.b) {
                        return null;
                    }
                    long jE2 = k72Var2.a.e();
                    if (!k72Var2.b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    k72Var2.b = false;
                    k72Var2.c = (jE2 - k72Var2.d) + k72Var2.c;
                    return Long.valueOf(this.c.a() / 1000000);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            int i = z72.a;
            return null;
        }
        int i2 = z72.a;
        return null;
    }

    public final void b(int i, boolean z) {
        try {
            Long lA = a(z);
            rh rhVar = this.f;
            if (!z) {
                ub2 ub2VarR = sc2.r();
                ue2 ue2VarV = zg2.v();
                ue2VarV.b();
                zg2.p((zg2) ue2VarV.b, 0);
                ue2VarV.b();
                zg2.u((zg2) ue2VarV.b, i);
                ub2VarR.b();
                sc2.q((sc2) ub2VarR.b, (zg2) ue2VarV.a());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    ub2VarR.b();
                    sc2.p((sc2) ub2VarR.b, jLongValue);
                }
                rhVar.h.k((sc2) ub2VarR.a());
                return;
            }
            f62 f62VarU = z62.u();
            f62VarU.b();
            z62.p((z62) f62VarU.b, 6);
            b32 b32VarV = r52.v();
            int i2 = this.d;
            boolean z2 = i2 > 0;
            b32VarV.b();
            r52.s((r52) b32VarV.b, z2);
            b32VarV.b();
            r52.u((r52) b32VarV.b, i2);
            b32VarV.b();
            r52.q((r52) b32VarV.b, i);
            int i3 = this.e;
            b32VarV.b();
            r52.t((r52) b32VarV.b, i3);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                b32VarV.b();
                r52.r((r52) b32VarV.b, jLongValue2);
            }
            f62VarU.b();
            z62.r((z62) f62VarU.b, (r52) b32VarV.a());
            try {
                rhVar.h.i((z62) f62VarU.a(), new sa2(rhVar.e()));
            } catch (Throwable unused) {
                int i4 = z72.a;
            }
        } catch (Throwable unused2) {
            int i5 = z72.a;
        }
    }

    public final void c(ci ciVar) {
        ArrayList arrayList;
        synchronized (this.f.a) {
            try {
                if (this.f.b == 3) {
                    return;
                }
                try {
                    this.a.a(ciVar);
                } catch (Throwable unused) {
                    int i = z72.a;
                }
                synchronized (this.f.a) {
                    try {
                        if (this.f.B.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(this.f.B);
                            this.f.B.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        try {
                            ((sh) obj).a(ciVar);
                        } catch (Throwable unused2) {
                            int i3 = z72.a;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(ci ciVar, int i, String str, boolean z, int i2) {
        try {
            ue2 ue2VarV = zg2.v();
            int i3 = ciVar.a;
            ue2VarV.b();
            zg2.p((zg2) ue2VarV.b, i3);
            String str2 = ciVar.c;
            ue2VarV.b();
            zg2.q((zg2) ue2VarV.b, str2);
            ue2VarV.b();
            zg2.r((zg2) ue2VarV.b, i);
            ue2VarV.b();
            zg2.u((zg2) ue2VarV.b, i2);
            if (str != null) {
                ue2VarV.b();
                zg2.t((zg2) ue2VarV.b, str);
            }
            Long lA = a(z);
            rh rhVar = this.f;
            if (!z) {
                ub2 ub2VarR = sc2.r();
                ub2VarR.b();
                sc2.q((sc2) ub2VarR.b, (zg2) ue2VarV.a());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    ub2VarR.b();
                    sc2.p((sc2) ub2VarR.b, jLongValue);
                }
                rhVar.h.k((sc2) ub2VarR.a());
                return;
            }
            b32 b32VarV = r52.v();
            int i4 = this.d;
            boolean z2 = i4 > 0;
            b32VarV.b();
            r52.s((r52) b32VarV.b, z2);
            b32VarV.b();
            r52.u((r52) b32VarV.b, i4);
            b32VarV.b();
            r52.q((r52) b32VarV.b, i2);
            int i5 = this.e;
            b32VarV.b();
            r52.t((r52) b32VarV.b, i5);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                b32VarV.b();
                r52.r((r52) b32VarV.b, jLongValue2);
            }
            q22 q22VarW = r32.w();
            q22VarW.c(ue2VarV);
            q22VarW.b();
            r32.q((r32) q22VarW.b, 6);
            q22VarW.b();
            r32.s((r32) q22VarW.b, (r52) b32VarV.a());
            rhVar.o((r32) q22VarW.a());
        } catch (Throwable unused) {
            int i6 = z72.a;
        }
    }

    public final void e(f12 f12Var, Boolean bool, int i) {
        Bundle bundle = new Bundle();
        rh rhVar = this.f;
        bundle.putString("callingPackage", rhVar.g.getPackageName());
        z72.f(bundle, rhVar.A());
        if (rhVar.y != null) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String packageName = rhVar.g.getPackageName();
        y02 y02Var = new y02(rhVar, this, bool, i);
        jz1 jz1Var = (jz1) f12Var;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(jz1Var.c);
        parcelObtain.writeInt(25);
        parcelObtain.writeString(packageName);
        int i2 = hi2.a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(y02Var);
        try {
            jz1Var.b.transact(2101, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    public final void f(Exception exc, boolean z) {
        int i;
        int i2;
        String strA;
        ci ciVar;
        ci ciVar2;
        int i3 = z72.a;
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 91;
        } else {
            if (!(exc instanceof RemoteException)) {
                if (exc instanceof SecurityException) {
                    i2 = 92;
                } else {
                    i = 42;
                }
                if (i82.m(i, 42)) {
                    strA = s82.a(exc);
                } else {
                    strA = null;
                }
                String str = strA;
                this.f.f(0);
                if (z2) {
                    ciVar = e62.j;
                } else {
                    ciVar = e62.h;
                }
                d(ciVar, i, str, z, 0);
                if (z2) {
                    ciVar2 = e62.j;
                } else {
                    ciVar2 = e62.h;
                }
                c(ciVar2);
            }
            i2 = 90;
        }
        i = i2;
        if (i82.m(i, 42)) {
            strA = s82.a(exc);
        } else {
            strA = null;
        }
        String str2 = strA;
        this.f.f(0);
        if (z2) {
            ciVar = e62.j;
        } else {
            ciVar = e62.h;
        }
        d(ciVar, i, str2, z, 0);
        if (z2) {
            ciVar2 = e62.j;
        } else {
            ciVar2 = e62.h;
        }
        c(ciVar2);
    }

    public final void g(Exception exc, boolean z, int i) {
        int i2;
        int i3 = z72.a;
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 132;
        } else if (exc instanceof RemoteException) {
            i2 = 134;
        } else {
            i2 = exc instanceof SecurityException ? 133 : 131;
        }
        int i4 = i2;
        String strA = s82.a(exc);
        this.f.f(0);
        d(z2 ? e62.j : e62.h, i4, strA, z, i);
        c(z2 ? e62.j : e62.h);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        int i = z72.a;
        int i2 = 0;
        try {
            rh rhVar = this.f;
            synchronized (rhVar.a) {
                z = true;
                z2 = rhVar.b == 1;
            }
            th2 th2Var = this.f.h;
            if (z2) {
                q22 q22VarW = r32.w();
                q22VarW.b();
                r32.q((r32) q22VarW.b, 6);
                ue2 ue2VarV = zg2.v();
                ue2VarV.b();
                zg2.r((zg2) ue2VarV.b, ci.k1);
                q22VarW.c(ue2VarV);
                b32 b32VarV = r52.v();
                if (this.d <= 0) {
                    z = false;
                }
                b32VarV.b();
                r52.s((r52) b32VarV.b, z);
                int i3 = this.d;
                b32VarV.b();
                r52.u((r52) b32VarV.b, i3);
                int i4 = this.e;
                b32VarV.b();
                r52.t((r52) b32VarV.b, i4);
                q22VarW.b();
                r32.s((r32) q22VarW.b, (r52) b32VarV.a());
                r32 r32Var = (r32) q22VarW.a();
                th2Var.getClass();
                try {
                    th2Var.h(r32Var, th2Var.b);
                } catch (Throwable unused) {
                    int i5 = z72.a;
                }
            } else {
                th2Var.m(gi2.p());
            }
        } catch (Throwable unused2) {
            int i6 = z72.a;
        }
        synchronized (this.f.a) {
            if (this.f.b != 3 && this.f.b != 0) {
                this.f.E();
                this.f.f(0);
                this.f.F();
                synchronized (this.f.a) {
                    try {
                        if (this.f.B.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(this.f.B);
                            this.f.B.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        try {
                            ((sh) obj).a(e62.j);
                        } catch (Throwable unused3) {
                            int i7 = z72.a;
                        }
                    }
                }
                try {
                    this.a.b();
                } catch (Throwable unused4) {
                    int i8 = z72.a;
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f12 jz1Var;
        z72.g("BillingClient", "Billing service connected.");
        synchronized (this.f.a) {
            try {
                if (this.f.b == 3) {
                    return;
                }
                rh rhVar = this.f;
                int i = f02.j;
                if (iBinder == null) {
                    jz1Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    jz1Var = iInterfaceQueryLocalInterface instanceof f12 ? (f12) iInterfaceQueryLocalInterface : new jz1(iBinder, "com.android.vending.billing.IInAppBillingService", 0);
                }
                rhVar.i = jz1Var;
                rh rhVar2 = this.f;
                if (rhVar2.d(new Callable() { // from class: gg2
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundle;
                        f12 f12Var;
                        int i2;
                        int i3;
                        int i4;
                        rh2 rh2Var = this.a;
                        synchronized (rh2Var.f.a) {
                            try {
                                if (rh2Var.f.b == 3) {
                                    return null;
                                }
                                int i5 = 0;
                                boolean z = rh2Var.f.b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundle = null;
                                } else {
                                    bundle = new Bundle();
                                    z72.f(bundle, rh2Var.f.A());
                                }
                                synchronized (rh2Var.f.a) {
                                    f12Var = rh2Var.f.i;
                                }
                                rh rhVar3 = rh2Var.f;
                                if (f12Var == null) {
                                    rhVar3.f(0);
                                    rh rhVar4 = rh2Var.f;
                                    ci ciVar = e62.j;
                                    rhVar4.i(ci.h1, ciVar, rh2Var.d, rh2Var.e);
                                    rh2Var.c(ciVar);
                                    return null;
                                }
                                String packageName = rhVar3.g.getPackageName();
                                try {
                                    jz1 jz1Var2 = (jz1) f12Var;
                                    Parcel parcelObtain = Parcel.obtain();
                                    parcelObtain.writeInterfaceToken(jz1Var2.c);
                                    parcelObtain.writeInt(25);
                                    parcelObtain.writeString(packageName);
                                    parcelObtain.writeString("inapp");
                                    Parcel parcelE = jz1Var2.e(1, parcelObtain);
                                    int i6 = parcelE.readInt();
                                    parcelE.recycle();
                                    if (i6 != 0) {
                                        int i7 = 3;
                                        int i8 = 30;
                                        while (true) {
                                            if (i8 < 3) {
                                                i8 = 0;
                                                break;
                                            }
                                            try {
                                                z72.g("BillingClient", "trying subs apiVersion: " + i8);
                                                if (bundle == null) {
                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                    parcelObtain2.writeInterfaceToken(jz1Var2.c);
                                                    parcelObtain2.writeInt(i8);
                                                    parcelObtain2.writeString(packageName);
                                                    parcelObtain2.writeString("subs");
                                                    Parcel parcelE2 = jz1Var2.e(1, parcelObtain2);
                                                    i4 = parcelE2.readInt();
                                                    parcelE2.recycle();
                                                } else {
                                                    Parcel parcelObtain3 = Parcel.obtain();
                                                    parcelObtain3.writeInterfaceToken(jz1Var2.c);
                                                    parcelObtain3.writeInt(i8);
                                                    parcelObtain3.writeString(packageName);
                                                    parcelObtain3.writeString("subs");
                                                    int i9 = hi2.a;
                                                    parcelObtain3.writeInt(1);
                                                    bundle.writeToParcel(parcelObtain3, 0);
                                                    Parcel parcelE3 = jz1Var2.e(10, parcelObtain3);
                                                    i4 = parcelE3.readInt();
                                                    parcelE3.recycle();
                                                }
                                                i7 = i4;
                                                if (i7 == 0) {
                                                    z72.g("BillingClient", "highestLevelSupportedForSubs: " + i8);
                                                    break;
                                                }
                                                i8--;
                                            } catch (Exception e) {
                                                rh2Var.f(e, z);
                                            }
                                        }
                                        rh2Var.f.k = i8 >= 3;
                                        if (i8 < 3) {
                                            z72.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                            i2 = 9;
                                        } else {
                                            i2 = 1;
                                        }
                                        for (int i10 = 30; i10 >= 3; i10--) {
                                            z72.g("BillingClient", "trying inapp apiVersion: " + i10);
                                            if (bundle == null) {
                                                Parcel parcelObtain4 = Parcel.obtain();
                                                parcelObtain4.writeInterfaceToken(jz1Var2.c);
                                                parcelObtain4.writeInt(i10);
                                                parcelObtain4.writeString(packageName);
                                                parcelObtain4.writeString("inapp");
                                                Parcel parcelE4 = jz1Var2.e(1, parcelObtain4);
                                                i3 = parcelE4.readInt();
                                                parcelE4.recycle();
                                            } else {
                                                Parcel parcelObtain5 = Parcel.obtain();
                                                parcelObtain5.writeInterfaceToken(jz1Var2.c);
                                                parcelObtain5.writeInt(i10);
                                                parcelObtain5.writeString(packageName);
                                                parcelObtain5.writeString("inapp");
                                                int i11 = hi2.a;
                                                parcelObtain5.writeInt(1);
                                                bundle.writeToParcel(parcelObtain5, 0);
                                                Parcel parcelE5 = jz1Var2.e(10, parcelObtain5);
                                                i3 = parcelE5.readInt();
                                                parcelE5.recycle();
                                            }
                                            i7 = i3;
                                            if (i7 == 0) {
                                                rh2Var.f.l = i10;
                                                z72.g("BillingClient", "mHighestLevelSupportedForInApp: " + rh2Var.f.l);
                                                break;
                                            }
                                        }
                                        rh rhVar5 = rh2Var.f;
                                        rh.u(rhVar5, rhVar5.l);
                                        rh rhVar6 = rh2Var.f;
                                        if (rhVar6.l < 3) {
                                            int i12 = z72.a;
                                            i2 = 36;
                                        }
                                        rh.w(rhVar6, i7);
                                        if (i7 == 0) {
                                            rh2Var.b(0, z);
                                            rh2Var.c(e62.i);
                                            return null;
                                        }
                                        ci ciVar2 = e62.b;
                                        rh2Var.d(ciVar2, i2, null, z, 0);
                                        rh2Var.c(ciVar2);
                                        return null;
                                    }
                                    synchronized (a92.class) {
                                    }
                                    synchronized (a92.class) {
                                    }
                                    synchronized (a92.class) {
                                    }
                                    synchronized (a92.class) {
                                    }
                                    long jMin = 100;
                                    Exception exc = null;
                                    while (true) {
                                        long j = i5;
                                        if (j > 3) {
                                            break;
                                        }
                                        try {
                                            rh2Var.e(f12Var, Boolean.valueOf(z), i5);
                                        } catch (SecurityException e2) {
                                            rh2Var.g(e2, z, i5);
                                        } catch (Exception e3) {
                                            exc = e3;
                                            if (j == 3) {
                                                rh2Var.g(exc, z, i5);
                                            } else {
                                                int i13 = z72.a;
                                                try {
                                                    Thread.sleep(jMin);
                                                    jMin = (long) Math.min(jMin * 2.0d, 60000.0d);
                                                    i5++;
                                                } catch (InterruptedException e4) {
                                                    Thread.currentThread().interrupt();
                                                    rh2Var.g(e4, z, i5);
                                                }
                                            }
                                        }
                                    }
                                    rh2Var.g(exc, z, i5);
                                } catch (Exception e5) {
                                    rh2Var.f(e5, z);
                                }
                                return null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }, 30000L, new g4(25, this), rhVar2.y()) == null) {
                    ci ciVarX = this.f.x();
                    this.f.i(25, ciVarX, this.d, this.e);
                    c(ciVarX);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ArrayList arrayList;
        int i = z72.a;
        synchronized (this.f.a) {
            try {
                boolean z = true;
                if (s42.o) {
                    if (this.f.b != 3 && this.f.b != 0) {
                        k72 k72Var = this.c;
                        k72Var.c = 0L;
                        k72Var.b = true;
                        k72Var.d = k72Var.a.e();
                    }
                    return;
                }
                k72 k72Var2 = this.c;
                k72Var2.c = 0L;
                k72Var2.b = true;
                k72Var2.d = k72Var2.a.e();
                if (this.f.b == 3) {
                    return;
                }
                int i2 = 0;
                boolean z2 = this.f.b == 1;
                Long lE = this.f.E();
                this.f.f(0);
                try {
                    if (z2) {
                        th2 th2Var = this.f.h;
                        q22 q22VarW = r32.w();
                        q22VarW.b();
                        r32.q((r32) q22VarW.b, 6);
                        ue2 ue2VarV = zg2.v();
                        ue2VarV.b();
                        zg2.r((zg2) ue2VarV.b, ci.j1);
                        q22VarW.c(ue2VarV);
                        b32 b32VarV = r52.v();
                        if (this.d <= 0) {
                            z = false;
                        }
                        b32VarV.b();
                        r52.s((r52) b32VarV.b, z);
                        int i3 = this.d;
                        b32VarV.b();
                        r52.u((r52) b32VarV.b, i3);
                        int i4 = this.e;
                        b32VarV.b();
                        r52.t((r52) b32VarV.b, i4);
                        q22VarW.b();
                        r32.s((r32) q22VarW.b, (r52) b32VarV.a());
                        r32 r32Var = (r32) q22VarW.a();
                        th2Var.getClass();
                        try {
                            th2Var.h(r32Var, th2Var.b);
                        } catch (Throwable unused) {
                            int i5 = z72.a;
                        }
                    } else {
                        xd2 xd2VarR = og2.r();
                        xd2VarR.b();
                        og2.p((og2) xd2VarR.b);
                        if (lE != null) {
                            long jLongValue = lE.longValue();
                            xd2VarR.b();
                            og2.q((og2) xd2VarR.b, jLongValue);
                        }
                        this.f.h.l((og2) xd2VarR.a());
                    }
                } catch (Throwable unused2) {
                    int i6 = z72.a;
                }
                synchronized (this.f.a) {
                    try {
                        if (this.f.B.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(this.f.B);
                            this.f.B.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        try {
                            ((sh) obj).a(e62.j);
                        } catch (Throwable unused3) {
                            int i7 = z72.a;
                        }
                    }
                }
                try {
                    this.a.b();
                } catch (Throwable unused4) {
                    int i8 = z72.a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
