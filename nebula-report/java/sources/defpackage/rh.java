package defpackage;

import ads_mobile_sdk.ci;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class rh {
    public volatile sh A;
    public final ArrayList B;
    public ExecutorService C;
    public final Long D;
    public volatile b22 E;
    public final a92 F;
    public final k72 G;
    public volatile int H;
    public final String c;
    public final String d;
    public volatile cw f;
    public final Context g;
    public final th2 h;
    public volatile f12 i;
    public volatile rh2 j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final ed0 y;
    public qc2 z;
    public final Object a = new Object();
    public volatile int b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public rh(ed0 ed0Var, Context context, vh vhVar, qh qhVar) {
        this.H = 1;
        int i = qc2.c;
        this.z = i72.j;
        this.B = new ArrayList();
        long jNextLong = new Random().nextLong();
        this.D = Long.valueOf(jNextLong);
        this.E = wg2.i;
        a92 a92Var = b02.a;
        this.F = a92Var;
        this.G = new k72(a92Var);
        this.c = "9.2.1";
        String strB = B();
        this.d = strB;
        this.g = context.getApplicationContext();
        this.H = qhVar.d;
        ah2 ah2VarK = sh2.K();
        ah2VarK.b();
        sh2.p((sh2) ah2VarK.b);
        if (strB != null) {
            ah2VarK.b();
            sh2.y((sh2) ah2VarK.b, strB);
        }
        String packageName = this.g.getPackageName();
        ah2VarK.b();
        sh2.B((sh2) ah2VarK.b, packageName);
        ah2VarK.b();
        sh2.r((sh2) ah2VarK.b, jNextLong);
        int iS = s();
        boolean zQ = q(iS);
        ah2VarK.b();
        sh2.s((sh2) ah2VarK.b, zQ);
        ah2VarK.b();
        sh2.u((sh2) ah2VarK.b, iS);
        int i2 = Build.VERSION.SDK_INT;
        ah2VarK.b();
        sh2.w((sh2) ah2VarK.b, i2);
        ah2VarK.b();
        sh2.t((sh2) ah2VarK.b);
        p(ah2VarK, context);
        try {
            int i3 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            ah2VarK.b();
            sh2.A((sh2) ah2VarK.b, i3);
        } catch (Throwable unused) {
            int i4 = z72.a;
        }
        th2 th2Var = new th2(this.g, (sh2) ah2VarK.a());
        this.h = th2Var;
        if (vhVar == null) {
            int i5 = z72.a;
        }
        this.f = new cw(this.g, vhVar, th2Var);
        this.y = ed0Var;
        b22 b22Var = this.E;
        this.g.getPackageName();
        b22Var.getClass();
    }

    public static String B() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList c(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        if (arrayList3 == null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k31 k31Var = (k31) obj;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        arrayList4.add(new ko1(new JSONObject().put("productId", k31Var.a).put("type", "subs").put("statusCode", 0).toString()));
                        break;
                    }
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    i21 i21Var = (i21) obj2;
                    if (k31Var.a.equals(i21Var.c) && "subs".equals(i21Var.d)) {
                        break;
                    }
                }
            }
        } else {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ko1 ko1Var = new ko1((String) obj3);
                z72.g("BillingClient", "Got unfetchedProduct: " + ko1Var);
                arrayList4.add(ko1Var);
            }
        }
        return arrayList4;
    }

    public static void p(ah2 ah2Var, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i = (int) (memoryInfo.totalMem / 1048576);
                ah2Var.b();
                sh2.D((sh2) ah2Var.b, i);
                String str = Build.BRAND;
                ah2Var.b();
                sh2.v((sh2) ah2Var.b);
                String str2 = Build.MODEL;
                ah2Var.b();
                sh2.z((sh2) ah2Var.b);
                String str3 = Build.MANUFACTURER;
                ah2Var.b();
                sh2.C((sh2) ah2Var.b);
                String str4 = Build.FINGERPRINT;
                ah2Var.b();
                sh2.E((sh2) ah2Var.b);
            }
        } catch (RuntimeException unused) {
            int i2 = z72.a;
        }
    }

    public static boolean q(int i) {
        return i == 2 || i == 4;
    }

    public static void u(rh rhVar, int i) {
        rhVar.l = i;
        rhVar.x = i >= 28;
        rhVar.w = i >= 26;
        rhVar.v = i >= 24;
        rhVar.u = i >= 21;
        rhVar.t = i >= 20;
        rhVar.s = i >= 19;
        rhVar.r = i >= 17;
        rhVar.q = i >= 16;
        rhVar.p = i >= 15;
        rhVar.o = i >= 14;
        rhVar.n = i >= 9;
        rhVar.m = i >= 6;
    }

    public static void w(rh rhVar, int i) {
        if (i != 0) {
            rhVar.f(0);
            return;
        }
        synchronized (rhVar.a) {
            try {
                if (rhVar.b == 3) {
                    return;
                }
                rhVar.f(2);
                k72 k72Var = rhVar.G;
                k72Var.c = 0L;
                k72Var.b = true;
                k72Var.d = k72Var.a.e();
                cw cwVar = rhVar.f != null ? rhVar.f : null;
                if (cwVar != null) {
                    boolean z = rhVar.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    cwVar.a = z;
                    ((fw1) cwVar.f).a((Context) cwVar.b, intentFilter2);
                    boolean z2 = cwVar.a;
                    fw1 fw1Var = (fw1) cwVar.e;
                    Context context = (Context) cwVar.b;
                    if (!z2) {
                        fw1Var.a(context, intentFilter);
                        return;
                    }
                    synchronized (fw1Var) {
                        try {
                            if (fw1Var.a) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(fw1Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, fw1Var.b ? 2 : 4);
                            } else {
                                context.registerReceiver(fw1Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            fw1Var.a = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final od2 A() {
        lc2 lc2Var = new lc2();
        lc2Var.b = this.c;
        lc2Var.c = this.d;
        lc2Var.a = this.D.longValue();
        return new od2(lc2Var);
    }

    public final boolean C() {
        boolean z;
        synchronized (this.a) {
            try {
                z = (this.b != 2 || this.i == null || this.j == null) ? false : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean D() {
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return false;
                }
                if (q(s())) {
                    return true;
                }
                return C();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Long E() {
        k72 k72Var = this.G;
        try {
            if (!k72Var.b) {
                return null;
            }
            long jE = k72Var.a.e();
            if (!k72Var.b) {
                throw new IllegalStateException("This stopwatch is already stopped.");
            }
            k72Var.b = false;
            k72Var.c = (jE - k72Var.d) + k72Var.c;
            return Long.valueOf(k72Var.a() / 1000000);
        } catch (Throwable unused) {
            int i = z72.a;
            return null;
        }
    }

    public final void F() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    try {
                        this.g.unbindService(this.j);
                        this.i = null;
                    } catch (Throwable unused) {
                        int i = z72.a;
                        this.i = null;
                    }
                    this.j = null;
                } catch (Throwable th) {
                    this.i = null;
                    this.j = null;
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0382 A[EDGE_INSN: B:161:0x0382->B:109:0x0212 BREAK  A[LOOP:7: B:111:0x0246->B:132:0x02c7]] */
    /* JADX WARN: Code duplicated, block: B:247:0x05db  */
    /* JADX WARN: Code duplicated, block: B:250:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:251:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:253:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:387:0x0608 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0190  */
    /* JADX WARN: Code duplicated, block: B:82:0x0194  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v19, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v10, types: [rh] */
    /* JADX WARN: Type inference failed for: r1v11, types: [rh] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r5v10, types: [long] */
    /* JADX WARN: Type inference failed for: r5v11, types: [long] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [f21] */
    /* JADX WARN: Type inference failed for: r5v6, types: [f21] */
    /* JADX WARN: Type inference failed for: r8v4, types: [c82, java.lang.Iterable, java.util.AbstractCollection, java.util.List] */
    public ci G(ra raVar, final uh uhVar) {
        boolean z;
        String str;
        String str2;
        long j;
        boolean z2;
        String str3;
        ci ciVarC;
        ?? r5;
        long j2;
        boolean z3;
        Future futureD;
        Handler handler;
        String str4;
        boolean z4;
        ?? r4;
        ?? r1;
        boolean z5;
        ?? r6;
        ?? r2;
        String string;
        String str5;
        th thVar;
        String str6;
        th thVar2;
        ArrayList<String> arrayList;
        String str7;
        int i;
        boolean z6;
        int i2;
        Future v22Var;
        long jNextLong = new Random().nextLong();
        if (this.f == null || ((vh) this.f.c) == null) {
            ci ciVar = e62.r;
            j(12, ciVar, jNextLong);
            return ciVar;
        }
        long j3 = s42.l;
        String str8 = null;
        try {
            if (!q(s()) || C()) {
                z72.g("BillingClient", "Already connected or not opted into auto reconnection.");
                ci ciVar2 = e62.i;
                v22Var = ciVar2 == null ? v22.b : new v22(ciVar2);
            } else {
                ob2 ob2Var = new ob2();
                ak akVar = new ak(ob2Var);
                ob2Var.b = akVar;
                ob2Var.a = te2.class;
                try {
                    m(new se2(this, ob2Var), 1);
                    ob2Var.a = "reconnectIfNeeded";
                    v22Var = akVar;
                } catch (Exception e) {
                    qd2 qd2Var = (qd2) akVar.c;
                    qd2Var.getClass();
                    v22Var = akVar;
                    if (dw1.f.g(qd2Var, null, new qf2(e))) {
                        dw1.d(qd2Var);
                        v22Var = akVar;
                    }
                }
            }
            ci ciVar3 = (ci) v22Var.get(j3, TimeUnit.MILLISECONDS);
            if (ciVar3.a == 0) {
                z72.g("BillingClient", "Reconnection succeeded with result: " + ciVar3.a);
            } else {
                int i3 = z72.a;
            }
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            int i4 = z72.a;
        }
        if (!C()) {
            ci ciVar4 = e62.j;
            j(2, ciVar4, jNextLong);
            n(ciVar4);
            return ciVar4;
        }
        synchronized (this.a) {
            try {
                z = false;
                if (this.j != null && this.j.d > 0) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll((ArrayList) uhVar.e);
        ?? r8 = (c82) uhVar.d;
        Iterator it = arrayList2.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            cw1.s();
            return null;
        }
        Iterator it2 = r8.iterator();
        th thVar3 = (th) (it2.hasNext() ? it2.next() : null);
        i21 i21Var = thVar3.a;
        String str9 = i21Var.c;
        String str10 = i21Var.d;
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            throw yw1.i(it3);
        }
        int size = r8.size();
        ?? r15 = z;
        while (true) {
            if (r15 >= size) {
                str = str8;
                break;
            }
            Object obj = r8.get(r15);
            int i5 = r15 + 1;
            str = str8;
            if (((th) obj).a.d.equals("subs")) {
                if (this.k) {
                    break;
                }
                int i6 = z72.a;
                ci ciVar5 = e62.l;
                k(9, ciVar5, jNextLong, z);
                n(ciVar5);
                return ciVar5;
            }
            str8 = str;
            r15 = i5;
        }
        if (((String) uhVar.b) == null) {
            ((ed0) uhVar.c).getClass();
            ((ed0) uhVar.c).getClass();
            ((ed0) uhVar.c).getClass();
            ((ed0) uhVar.c).getClass();
            if (!uhVar.a) {
                c82 c82Var = (c82) uhVar.d;
                if (c82Var != null) {
                    j62 j62VarListIterator = c82Var.listIterator(0);
                    while (j62VarListIterator.hasNext()) {
                        ((th) j62VarListIterator.next()).getClass();
                    }
                }
            } else if (!this.m) {
                int i7 = z72.a;
                ci ciVar6 = e62.f;
                k(18, ciVar6, jNextLong, z);
                n(ciVar6);
                return ciVar6;
            }
        } else if (!this.m) {
            int i8 = z72.a;
            ci ciVar7 = e62.f;
            k(18, ciVar7, jNextLong, z);
            n(ciVar7);
            return ciVar7;
        }
        if (arrayList2.size() > 1 && !this.q) {
            int i9 = z72.a;
            ci ciVar8 = e62.m;
            k(19, ciVar8, jNextLong, z);
            n(ciVar8);
            return ciVar8;
        }
        if (!r8.isEmpty() && !this.r) {
            int i10 = z72.a;
            ci ciVar9 = e62.p;
            k(20, ciVar9, jNextLong, z);
            n(ciVar9);
            return ciVar9;
        }
        int size2 = r8.size();
        ?? r11 = z;
        while (r11 < size2) {
            Object obj2 = r8.get(r11);
            r11++;
            String str11 = ((th) obj2).b;
            if (str11 != null && str11.contains(":") && !this.x) {
                int i11 = z72.a;
                ci ciVar10 = e62.o;
                k(143, ciVar10, jNextLong, z);
                n(ciVar10);
                return ciVar10;
            }
        }
        if (!((c82) uhVar.d).isEmpty()) {
            th thVar4 = (th) ((c82) uhVar.d).get(z);
            i21 i21Var2 = thVar4.a;
            String strOptString = i21Var2.b.optString("packageName");
            HashMap map = new HashMap();
            HashSet hashSet = new HashSet();
            new HashSet();
            str2 = str9;
            j = jNextLong;
            j62 j62VarListIterator2 = ((c82) uhVar.d).listIterator(0);
            boolean z7 = false;
            while (true) {
                j62 j62Var = j62VarListIterator2;
                if (!j62VarListIterator2.hasNext()) {
                    boolean z8 = z7;
                    z2 = z;
                    Iterator it4 = hashSet.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            if (!z8) {
                                ArrayList arrayList3 = i21Var2.i;
                                str3 = thVar4.b;
                                if (str3 != null) {
                                    ciVarC = e62.i;
                                    break;
                                }
                                ciVarC = e62.i;
                                break;
                            }
                            ((ed0) uhVar.c).getClass();
                            if (TextUtils.isEmpty(str)) {
                                ((ed0) uhVar.c).getClass();
                                if (TextUtils.isEmpty(str)) {
                                    ((ed0) uhVar.c).getClass();
                                    if (TextUtils.isEmpty(str)) {
                                        ((ed0) uhVar.c).getClass();
                                        ((ed0) uhVar.c).getClass();
                                        ArrayList arrayList4 = i21Var2.i;
                                        str3 = thVar4.b;
                                        if (str3 != null && arrayList4 != null) {
                                            int size3 = arrayList4.size();
                                            int i12 = 0;
                                            do {
                                                if (i12 >= size3) {
                                                    r5 = str;
                                                    break;
                                                }
                                                Object obj3 = arrayList4.get(i12);
                                                i12++;
                                                r5 = (f21) obj3;
                                            } while (!str3.equals(r5.a));
                                            if (r5 != 0 && r5.d != null) {
                                                ci ciVar11 = e62.a;
                                                ciVarC = ti2.c(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                break;
                                            }
                                            ciVarC = e62.i;
                                            break;
                                        }
                                        ciVarC = e62.i;
                                        break;
                                    }
                                }
                            }
                            ci ciVar12 = e62.a;
                            ciVarC = ti2.c(5, "Subscription update parameters are not allowed with one-time products.");
                            break;
                        }
                        String str12 = (String) it4.next();
                        if (map.containsKey(str12)) {
                            ((th) map.get(str12)).getClass();
                            ci ciVar13 = e62.a;
                            ciVarC = ti2.c(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str12 + ".");
                            break;
                        }
                    }
                } else {
                    th thVar5 = (th) j62Var.next();
                    i21 i21Var3 = thVar5.a;
                    z2 = z;
                    boolean z9 = i21Var3.d.equals("inapp") ? true : z7;
                    if (i21Var3.h != null && thVar5.b == null) {
                        String strM = yw1.m("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: ", i21Var3.c);
                        ci ciVar14 = e62.a;
                        ciVarC = ti2.c(5, strM);
                        break;
                    }
                    boolean zContainsKey = map.containsKey(i21Var3.c);
                    boolean z10 = z9;
                    String str13 = i21Var3.c;
                    if (!zContainsKey) {
                        map.put(str13, thVar5);
                        if (!i21Var2.d.equals("play_pass_subs") && !i21Var3.d.equals("play_pass_subs") && !strOptString.equals(i21Var3.b.optString("packageName"))) {
                            ci ciVar15 = e62.a;
                            ciVarC = ti2.c(5, "All products must have the same package name.");
                            break;
                        }
                        j62VarListIterator2 = j62Var;
                        z7 = z10;
                        z = z2;
                    } else {
                        String strN = yw1.n("ProductId can not be duplicated. Invalid product id: ", str13, ".");
                        ci ciVar16 = e62.a;
                        ciVarC = ti2.c(5, strN);
                        break;
                    }
                }
            }
        } else {
            ciVarC = e62.i;
            str2 = str9;
            j = jNextLong;
            z2 = z;
        }
        ci ciVar17 = ciVarC;
        if (ciVar17 != e62.i) {
            k(ci.i1, ciVar17, j, z2);
            n(ciVar17);
            return ciVar17;
        }
        final rh rhVar = this;
        long j4 = j;
        boolean z11 = z2;
        if (rhVar.m) {
            od2 od2VarA = rhVar.A();
            boolean z12 = rhVar.n && rhVar.y != null;
            rhVar.g.getPackageName();
            int i13 = z72.a;
            final Bundle bundle = new Bundle();
            z72.f(bundle, od2VarA);
            bundle.putLong("billingClientTransactionId", j4);
            ((ed0) uhVar.c).getClass();
            ((ed0) uhVar.c).getClass();
            if (!TextUtils.isEmpty((String) uhVar.b)) {
                bundle.putString("accountId", (String) uhVar.b);
            }
            if (TextUtils.isEmpty(str)) {
                str5 = str;
            } else {
                str5 = str;
                bundle.putString("obfuscatedProfileId", str5);
            }
            if (!TextUtils.isEmpty(str5)) {
                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str5)));
            }
            ((ed0) uhVar.c).getClass();
            if (!TextUtils.isEmpty(str5)) {
                ((ed0) uhVar.c).getClass();
                bundle.putString("oldSkuPurchaseToken", str5);
            }
            ((ed0) uhVar.c).getClass();
            if (!TextUtils.isEmpty(str5)) {
                ((ed0) uhVar.c).getClass();
                bundle.putString("oldSkuPurchaseId", str5);
            }
            ((ed0) uhVar.c).getClass();
            if (!TextUtils.isEmpty(str5)) {
                ((ed0) uhVar.c).getClass();
                bundle.putString("originalExternalTransactionId", str5);
            }
            if (!TextUtils.isEmpty(str5)) {
                bundle.putString("paymentsPurchaseParams", str5);
            }
            if (z12) {
                bundle.putBoolean("enablePendingPurchases", true);
            }
            ArrayList arrayList5 = new ArrayList();
            c82 c82Var2 = (c82) uhVar.d;
            int size4 = c82Var2.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj4 = c82Var2.get(i14);
                i14++;
                ((th) obj4).getClass();
            }
            if (!arrayList5.isEmpty()) {
                tc2 tc2VarQ = ae2.q();
                tc2VarQ.b();
                ae2.p((ae2) tc2VarQ.b, arrayList5);
                bundle.putByteArray("subscriptionProductReplacementParamsList", ((ae2) tc2VarQ.a()).b());
            }
            c82 c82Var3 = (c82) uhVar.d;
            int size5 = c82Var3.size();
            int i15 = 0;
            while (i15 < size5) {
                Object obj5 = c82Var3.get(i15);
                i15++;
                ((th) obj5).getClass();
            }
            if (arrayList2.isEmpty()) {
                ArrayList<String> arrayList6 = new ArrayList<>(r8.size() - 1);
                ArrayList<String> arrayList7 = new ArrayList<>(r8.size() - 1);
                ArrayList<String> arrayList8 = new ArrayList<>();
                ArrayList<String> arrayList9 = new ArrayList<>();
                ArrayList<String> arrayList10 = new ArrayList<>();
                ArrayList<Integer> arrayList11 = new ArrayList<>();
                ArrayList<Integer> arrayList12 = new ArrayList<>();
                ArrayList arrayList13 = new ArrayList();
                j2 = j4;
                int i16 = 0;
                while (i16 < r8.size()) {
                    th thVar6 = (th) r8.get(i16);
                    String str14 = str10;
                    i21 i21Var4 = thVar6.a;
                    if (!i21Var4.f.isEmpty()) {
                        arrayList8.add(i21Var4.f);
                    }
                    String str15 = thVar6.b;
                    arrayList9.add(str15);
                    ArrayList arrayList14 = i21Var4.i;
                    if (TextUtils.isEmpty(str15) || arrayList14 == null || arrayList14.isEmpty()) {
                        thVar2 = thVar3;
                        arrayList = arrayList8;
                    } else {
                        thVar2 = thVar3;
                        int size6 = arrayList14.size();
                        arrayList = arrayList8;
                        int i17 = 0;
                        while (true) {
                            if (i17 < size6) {
                                Object obj6 = arrayList14.get(i17);
                                i17++;
                                ArrayList arrayList15 = arrayList14;
                                f21 f21Var = (f21) obj6;
                                int i18 = size6;
                                if (!TextUtils.isEmpty(f21Var.c) && Objects.equals(f21Var.a, str15)) {
                                    str7 = f21Var.c;
                                    break;
                                }
                                size6 = i18;
                                arrayList14 = arrayList15;
                            }
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            arrayList10.add(str7);
                        }
                        if (rhVar.x) {
                            i = 1;
                            arrayList13.add(1);
                        } else {
                            i = 1;
                        }
                        if (i16 >= i) {
                            arrayList6.add(((th) r8.get(i16)).a.c);
                            arrayList7.add(((th) r8.get(i16)).a.d);
                        }
                        i16++;
                        str10 = str14;
                        thVar3 = thVar2;
                        arrayList8 = arrayList;
                    }
                    str7 = i21Var4.g;
                    if (!TextUtils.isEmpty(str7)) {
                        arrayList10.add(str7);
                    }
                    if (rhVar.x) {
                        i = 1;
                        arrayList13.add(1);
                    } else {
                        i = 1;
                    }
                    if (i16 >= i) {
                        arrayList6.add(((th) r8.get(i16)).a.c);
                        arrayList7.add(((th) r8.get(i16)).a.d);
                    }
                    i16++;
                    str10 = str14;
                    thVar3 = thVar2;
                    arrayList8 = arrayList;
                }
                thVar = thVar3;
                ArrayList<String> arrayList16 = arrayList8;
                str6 = str10;
                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList9);
                if (!arrayList11.isEmpty()) {
                    bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList11);
                }
                if (!arrayList12.isEmpty()) {
                    bundle.putIntegerArrayList("autoPayBalanceThresholdDisplayUnitList", arrayList12);
                }
                if (!arrayList16.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList16);
                }
                if (!arrayList10.isEmpty()) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList10);
                }
                if (!arrayList6.isEmpty()) {
                    bundle.putStringArrayList("additionalSkus", arrayList6);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList7);
                }
            } else {
                ArrayList<String> arrayList17 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it5 = arrayList2.iterator();
                if (it5.hasNext()) {
                    throw yw1.i(it5);
                }
                if (!arrayList17.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList17);
                }
                if (arrayList2.size() > 1) {
                    ArrayList<String> arrayList18 = new ArrayList<>(arrayList2.size() - 1);
                    ArrayList<String> arrayList19 = new ArrayList<>(arrayList2.size() - 1);
                    if (1 < arrayList2.size()) {
                        throw i82.r(1, arrayList2);
                    }
                    bundle.putStringArrayList("additionalSkus", arrayList18);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList19);
                }
                j2 = j4;
                thVar = thVar3;
                str6 = str10;
            }
            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !rhVar.o) {
                ci ciVar18 = e62.n;
                rhVar.k(21, ciVar18, j2, z11);
                rhVar.n(ciVar18);
                return ciVar18;
            }
            z3 = z11;
            th thVar7 = thVar;
            if (TextUtils.isEmpty(thVar7.a.b.optString("packageName"))) {
                z6 = false;
            } else {
                bundle.putString("skuPackageName", thVar7.a.b.optString("packageName"));
                z6 = true;
            }
            Intent intent = raVar.getIntent();
            if (intent == null) {
                int i19 = z72.a;
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundle.putString("proxyPackage", stringExtra);
                try {
                    bundle.putString("proxyPackageVersion", rhVar.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle.putString("proxyPackageVersion", "package not found");
                }
            }
            if (rhVar.x) {
                i2 = 28;
            } else if (rhVar.r && !r8.isEmpty()) {
                i2 = 17;
            } else if (rhVar.p && z6) {
                i2 = 15;
            } else {
                i2 = rhVar.n ? 9 : 6;
            }
            final int i20 = i2;
            final String str16 = str6;
            final String str17 = str2;
            Callable callable = new Callable(i20, str17, str16, uhVar, bundle) { // from class: c22
                public final /* synthetic */ int b;
                public final /* synthetic */ String c;
                public final /* synthetic */ String d;
                public final /* synthetic */ Bundle e;

                {
                    this.e = bundle;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    f12 f12Var;
                    rh rhVar2 = this.a;
                    int i21 = this.b;
                    String str18 = this.c;
                    String str19 = this.d;
                    Bundle bundle2 = this.e;
                    try {
                        synchronized (rhVar2.a) {
                            f12Var = rhVar2.i;
                        }
                        if (f12Var == null) {
                            return z72.c(e62.j, ci.h1);
                        }
                        return ((jz1) f12Var).m(i21, rhVar2.g.getPackageName(), str18, str19, bundle2);
                    } catch (DeadObjectException e3) {
                        ci ciVar19 = e62.j;
                        String strA = s82.a(e3);
                        bundleC = z72.c(ciVar19, 5);
                        if (strA != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                        }
                        return bundleC;
                    } catch (Exception e4) {
                        ci ciVar20 = e62.h;
                        String strA2 = s82.a(e4);
                        bundleC = z72.c(ciVar20, 5);
                        if (strA2 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                        }
                        return bundleC;
                    }
                }
            };
            Handler handler2 = rhVar.e;
            futureD = rhVar.d(callable, 5000L, null, handler2);
            str4 = str16;
            handler = handler2;
        } else {
            j2 = j4;
            z3 = z11;
            String str18 = str10;
            p22 p22Var = new p22(rhVar, str2, str18, 1);
            Handler handler3 = rhVar.e;
            futureD = rhVar.d(p22Var, 5000L, null, handler3);
            str4 = str18;
            handler = handler3;
        }
        try {
            try {
                if (futureD == null) {
                    try {
                        ci ciVar19 = e62.c;
                        k(25, ciVar19, j2, z3);
                        n(ciVar19);
                        return ciVar19;
                    } catch (CancellationException | TimeoutException e3) {
                        e = e3;
                        r2 = this;
                        z5 = z3;
                        r6 = j2;
                        int i21 = z72.a;
                        ci ciVar20 = e62.k;
                        r2.l(4, ciVar20, s82.a(e), r6, z5);
                        r2.n(ciVar20);
                        return ciVar20;
                    } catch (Exception e4) {
                        e = e4;
                        r1 = this;
                        z4 = z3;
                        r4 = j2;
                        int i22 = z72.a;
                        ci ciVar21 = e62.j;
                        r1.l(5, ciVar21, s82.a(e), r4, z4);
                        r1.n(ciVar21);
                        return ciVar21;
                    }
                }
                rh rhVar2 = this;
                boolean z13 = z3;
                long j5 = j2;
                Bundle bundle2 = (Bundle) futureD.get(5000L, TimeUnit.MILLISECONDS);
                int i23 = z72.i(bundle2, "BillingClient");
                String strE = z72.e(bundle2, "BillingClient");
                if (i23 == 0) {
                    Intent intent2 = new Intent(raVar, (Class<?>) ProxyBillingActivity.class);
                    intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                    intent2.putExtra("billingClientTransactionId", j5);
                    rhVar2.E.getClass();
                    intent2.putExtra("wasServiceAutoReconnected", z13);
                    raVar.startActivity(intent2);
                    return e62.i;
                }
                bi biVarA = ci.a();
                biVarA.a = i23;
                biVarA.c = strE;
                ci ciVarA = biVarA.a();
                int iH = z72.h(bundle2);
                if (iH == 1) {
                    iH = 23;
                }
                if (bundle2 == null) {
                    string = null;
                } else {
                    try {
                        string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                    } catch (Throwable th2) {
                        th2.getMessage();
                        string = null;
                    }
                }
                try {
                    rhVar2.l(iH, ciVarA, string, j5, z13);
                    rhVar2.n(ciVarA);
                    return ciVarA;
                } catch (CancellationException | TimeoutException e5) {
                    e = e5;
                    r6 = j5;
                    z5 = z13;
                    r2 = rhVar2;
                    int i24 = z72.a;
                    ci ciVar22 = e62.k;
                    r2.l(4, ciVar22, s82.a(e), r6, z5);
                    r2.n(ciVar22);
                    return ciVar22;
                } catch (Exception e6) {
                    e = e6;
                    r4 = j5;
                    z4 = z13;
                    r1 = rhVar2;
                    int i25 = z72.a;
                    ci ciVar23 = e62.j;
                    r1.l(5, ciVar23, s82.a(e), r4, z4);
                    r1.n(ciVar23);
                    return ciVar23;
                }
            } catch (CancellationException | TimeoutException e7) {
                e = e7;
                r2 = rhVar;
                r6 = str4;
                z5 = handler;
            }
        } catch (Exception e8) {
            e = e8;
            r1 = rhVar;
            r4 = str4;
            z4 = handler;
        }
    }

    public void H(j31 j31Var, vh vhVar) {
        int i = 0;
        if (d(new p22(this, vhVar, j31Var, i), 30000L, new oa0(14, this, vhVar), y()) == null) {
            ci ciVarX = x();
            g(25, 7, ciVarX);
            int i2 = c82.b;
            z12 z12Var = z12.e;
            ai aiVar = vhVar.a;
            if (ciVarX.a != 0) {
                return;
            }
            j62 j62VarListIterator = z12Var.listIterator(0);
            while (j62VarListIterator.hasNext()) {
                i21 i21Var = (i21) j62VarListIterator.next();
                aiVar.e.put(i21Var.c, i21Var);
            }
            aiVar.c.post(new xh(aiVar, i));
        }
    }

    public void I(zh zhVar) {
        m(zhVar, 0);
    }

    public final yb a(ci ciVar, int i, Exception exc) {
        int i2 = z72.a;
        h(i, 7, ciVar, s82.a(exc));
        return new yb(ciVar.a, ciVar.c, new ArrayList(), new ArrayList());
    }

    public final ci b(int i, int i2) {
        z72.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        f62 f62VarU = z62.u();
        f62VarU.b();
        z62.p((z62) f62VarU.b, 6);
        b32 b32VarV = r52.v();
        b32VarV.b();
        r52.p((r52) b32VarV.b);
        boolean z = i > 0;
        b32VarV.b();
        r52.s((r52) b32VarV.b, z);
        b32VarV.b();
        r52.u((r52) b32VarV.b, i);
        b32VarV.b();
        r52.t((r52) b32VarV.b, i2);
        f62VarU.b();
        z62.r((z62) f62VarU.b, (r52) b32VarV.a());
        try {
            this.h.i((z62) f62VarU.a(), new sa2(e()));
        } catch (Throwable unused) {
            int i3 = z72.a;
        }
        return e62.i;
    }

    public final Future d(Callable callable, long j, Runnable runnable, Handler handler) {
        long j2 = (long) (j * 0.95d);
        try {
            Future futureSubmit = z().submit(callable);
            handler.postDelayed(new d02(17, futureSubmit, runnable), j2);
            return futureSubmit;
        } catch (Exception unused) {
            int i = z72.a;
            return null;
        }
    }

    public final s92 e() {
        int iS = s();
        s92 s92Var = new s92();
        s92Var.b = Integer.valueOf(this.l);
        s92Var.e = Boolean.valueOf(q(iS));
        s92Var.a = iS;
        return s92Var;
    }

    public final void f(int i) {
        String str;
        String str2;
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                StringBuilder sb = new StringBuilder("Setting clientState from ");
                int i2 = this.b;
                if (i2 == 0) {
                    str = "DISCONNECTED";
                } else if (i2 == 1) {
                    str = "CONNECTING";
                } else if (i2 != 2) {
                    str = i2 != 3 ? "UNKNOWN" : "CLOSED";
                } else {
                    str = "CONNECTED";
                }
                sb.append(str);
                sb.append(" to ");
                if (i == 0) {
                    str2 = "DISCONNECTED";
                } else if (i == 1) {
                    str2 = "CONNECTING";
                } else if (i != 2) {
                    str2 = i != 3 ? "UNKNOWN" : "CLOSED";
                } else {
                    str2 = "CONNECTED";
                }
                sb.append(str2);
                z72.g("BillingClient", sb.toString());
                this.b = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(int i, int i2, ci ciVar) {
        try {
            o(s82.b(i, i2, ciVar, null, hz1.b));
        } catch (Throwable unused) {
            int i3 = z72.a;
        }
    }

    public final void h(int i, int i2, ci ciVar, String str) {
        try {
            o(s82.b(i, i2, ciVar, str, hz1.b));
        } catch (Throwable unused) {
            int i3 = z72.a;
        }
    }

    public final void i(int i, ci ciVar, int i2, int i3) {
        try {
            q22 q22Var = (q22) s82.b(i, 6, ciVar, null, hz1.b).o();
            b32 b32VarV = r52.v();
            boolean z = i2 > 0;
            b32VarV.b();
            r52.s((r52) b32VarV.b, z);
            b32VarV.b();
            r52.u((r52) b32VarV.b, i2);
            b32VarV.b();
            r52.t((r52) b32VarV.b, i3);
            q22Var.b();
            r32.s((r32) q22Var.b, (r52) b32VarV.a());
            o((r32) q22Var.a());
        } catch (Throwable unused) {
            int i4 = z72.a;
        }
    }

    public final void j(int i, ci ciVar, long j) {
        try {
            r32 r32VarB = s82.b(i, 2, ciVar, null, hz1.b);
            s92 s92VarE = e();
            s92VarE.c = Long.valueOf(j);
            try {
                this.h.g(r32VarB, new sa2(s92VarE));
            } catch (Throwable unused) {
                int i2 = z72.a;
            }
        } catch (Throwable unused2) {
            int i3 = z72.a;
        }
    }

    public final void k(int i, ci ciVar, long j, boolean z) {
        try {
            r32 r32VarB = s82.b(i, 2, ciVar, null, hz1.b);
            s92 s92VarE = e();
            s92VarE.c = Long.valueOf(j);
            s92VarE.d = Boolean.valueOf(z);
            try {
                this.h.g(r32VarB, new sa2(s92VarE));
            } catch (Throwable unused) {
                int i2 = z72.a;
            }
        } catch (Throwable unused2) {
            int i3 = z72.a;
        }
    }

    public final void l(int i, ci ciVar, String str, long j, boolean z) {
        try {
            r32 r32VarB = s82.b(i, 2, ciVar, str, hz1.b);
            s92 s92VarE = e();
            s92VarE.c = Long.valueOf(j);
            s92VarE.d = Boolean.valueOf(z);
            try {
                this.h.g(r32VarB, new sa2(s92VarE));
            } catch (Throwable unused) {
                int i2 = z72.a;
            }
        } catch (Throwable unused2) {
            int i3 = z72.a;
        }
    }

    public final void m(sh shVar, int i) {
        ci ciVar;
        ci ciVarB;
        int i2;
        int i3 = i > 0 ? 3 : 2;
        synchronized (this.a) {
            try {
                if (C()) {
                    ciVarB = b(i, i3);
                } else {
                    if (s42.p) {
                        synchronized (this.a) {
                            if (this.b == 1) {
                                int i4 = z72.a;
                                this.B.add(shVar);
                            }
                        }
                        ciVarB = null;
                    } else {
                        if (this.b == 1) {
                            int i5 = z72.a;
                            ciVar = e62.d;
                            i(37, ciVar, i, i3);
                        }
                        ciVarB = ciVar;
                    }
                    if (this.b == 3) {
                        int i6 = z72.a;
                        ciVar = e62.j;
                        i(38, ciVar, i, i3);
                    } else {
                        f(1);
                        if (i == 0) {
                            this.A = shVar;
                        }
                        F();
                        z72.g("BillingClient", "Starting in-app billing setup.");
                        this.j = new rh2(this, shVar, i, i3);
                        rh2 rh2Var = this.j;
                        synchronized (rh2Var.f.a) {
                            k72 k72Var = rh2Var.b;
                            k72Var.c = 0L;
                            k72Var.b = true;
                            k72Var.d = k72Var.a.e();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            i2 = 40;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (Objects.equals(str, "com.android.vending") && str2 != null) {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                ciVarB = b(i, i3);
                                            } else if (this.b != 1) {
                                                ciVar = e62.j;
                                                i(ci.W0, ciVar, i, i3);
                                            } else {
                                                rh2 rh2Var2 = this.j;
                                                Context context = this.g;
                                                if (i > 0 ? context.bindService(intent2, 1, z(), rh2Var2) : context.bindService(intent2, rh2Var2, 1)) {
                                                    z72.g("BillingClient", "Service was bonded successfully.");
                                                    ciVarB = null;
                                                } else {
                                                    i2 = 39;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                        }
                        f(0);
                        z72.g("BillingClient", "Billing service unavailable on device.");
                        ciVar = e62.b;
                        i(i2, ciVar, i, i3);
                    }
                    ciVarB = ciVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (ciVarB != null) {
            shVar.a(ciVarB);
        }
    }

    public final void n(ci ciVar) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new d02(16, this, ciVar));
    }

    public final void o(r32 r32Var) {
        try {
            this.h.g(r32Var, new sa2(e()));
        } catch (Throwable unused) {
            int i = z72.a;
        }
    }

    public void r(c7 c7Var, s8 s8Var) {
        if (d(new m52(this, s8Var, c7Var), 30000L, new g4(this, s8Var), y()) == null) {
            ci ciVarX = x();
            g(25, 3, ciVarX);
            int i = ciVarX.a;
        }
    }

    public final int s() {
        int i = this.H;
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 3;
        }
        this.E.getClass();
        return 5;
    }

    public final xq0 t(ci ciVar, int i, Exception exc) {
        h(i, 9, ciVar, s82.a(exc));
        int i2 = z72.a;
        return new xq0(22, ciVar, null);
    }

    public final boolean v(long j) {
        Future v22Var;
        a92 a92Var = this.F;
        if (a92Var == null) {
            cw1.o("ticker");
            return false;
        }
        long jE = a92Var.e();
        int i = s42.n;
        long jE2 = j;
        for (int i2 = 1; i2 <= i; i2++) {
            try {
                long jMax = Math.max(0L, jE2);
                if (jMax <= 0) {
                    int i3 = z72.a;
                    return C();
                }
                if (!q(s()) || C()) {
                    z72.g("BillingClient", "Already connected or not opted into auto reconnection.");
                    ci ciVar = e62.i;
                    v22Var = ciVar == null ? v22.b : new v22(ciVar);
                } else {
                    ob2 ob2Var = new ob2();
                    ak akVar = new ak(ob2Var);
                    ob2Var.b = akVar;
                    ob2Var.a = te2.class;
                    try {
                        m(new se2(this, ob2Var), i2);
                        ob2Var.a = "reconnectIfNeeded";
                        v22Var = akVar;
                    } catch (Exception e) {
                        qd2 qd2Var = (qd2) akVar.c;
                        qd2Var.getClass();
                        v22Var = akVar;
                        if (dw1.f.g(qd2Var, null, new qf2(e))) {
                            dw1.d(qd2Var);
                            v22Var = akVar;
                        }
                    }
                }
                ci ciVar2 = (ci) v22Var.get(jMax, TimeUnit.MILLISECONDS);
                if (ciVar2.a == 0) {
                    z72.g("BillingClient", "Reconnection succeeded with result: " + ciVar2.a);
                    return C();
                }
                int i4 = z72.a;
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                int i5 = z72.a;
            }
            jE2 = j - ((a92Var.e() - jE) / 1000000);
            long jPow = ((long) Math.pow(2.0d, i2 - 1)) * 1000;
            if (jE2 < jPow) {
                return C();
            }
            if (i2 < i && jPow > 0) {
                try {
                    Thread.sleep(jPow);
                    jE2 = j - ((a92Var.e() - jE) / 1000000);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    int i6 = z72.a;
                }
            }
        }
        int i7 = z72.a;
        return C();
    }

    public final ci x() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return e62.j;
                }
            }
            return e62.h;
        }
    }

    public final Handler y() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final synchronized ExecutorService z() {
        ExecutorService executorServiceNewFixedThreadPool;
        executorServiceNewFixedThreadPool = this.C;
        if (executorServiceNewFixedThreadPool == null) {
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(z72.a, new ui0());
            this.C = executorServiceNewFixedThreadPool;
        }
        return executorServiceNewFixedThreadPool;
    }

    public rh(ed0 ed0Var, Context context, qh qhVar) {
        this.H = 1;
        int i = qc2.c;
        this.z = i72.j;
        this.B = new ArrayList();
        long jNextLong = new Random().nextLong();
        this.D = Long.valueOf(jNextLong);
        this.E = wg2.i;
        a92 a92Var = b02.a;
        this.F = a92Var;
        this.G = new k72(a92Var);
        this.c = "9.2.1";
        String strB = B();
        this.d = strB;
        this.g = context.getApplicationContext();
        this.H = qhVar.d;
        ah2 ah2VarK = sh2.K();
        ah2VarK.b();
        sh2.p((sh2) ah2VarK.b);
        if (strB != null) {
            ah2VarK.b();
            sh2.y((sh2) ah2VarK.b, strB);
        }
        String packageName = this.g.getPackageName();
        ah2VarK.b();
        sh2.B((sh2) ah2VarK.b, packageName);
        ah2VarK.b();
        sh2.r((sh2) ah2VarK.b, jNextLong);
        int iS = s();
        boolean zQ = q(iS);
        ah2VarK.b();
        sh2.s((sh2) ah2VarK.b, zQ);
        ah2VarK.b();
        sh2.u((sh2) ah2VarK.b, iS);
        int i2 = Build.VERSION.SDK_INT;
        ah2VarK.b();
        sh2.w((sh2) ah2VarK.b, i2);
        ah2VarK.b();
        sh2.t((sh2) ah2VarK.b);
        p(ah2VarK, context);
        try {
            int i3 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            ah2VarK.b();
            sh2.A((sh2) ah2VarK.b, i3);
        } catch (Throwable unused) {
            int i4 = z72.a;
        }
        th2 th2Var = new th2(this.g, (sh2) ah2VarK.a());
        this.h = th2Var;
        int i5 = z72.a;
        this.f = new cw(this.g, null, th2Var);
        this.y = ed0Var;
        b22 b22Var = this.E;
        this.g.getPackageName();
        b22Var.getClass();
    }
}
