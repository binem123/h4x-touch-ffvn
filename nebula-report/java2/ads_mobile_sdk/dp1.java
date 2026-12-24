package ads_mobile_sdk;

import ads_mobile_sdk.i24;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import defpackage.b5;
import defpackage.bc;
import defpackage.bw1;
import defpackage.c52;
import defpackage.cg0;
import defpackage.cj0;
import defpackage.cw1;
import defpackage.de2;
import defpackage.dq;
import defpackage.ih0;
import defpackage.k92;
import defpackage.ku2;
import defpackage.mn;
import defpackage.nw0;
import defpackage.o5;
import defpackage.o71;
import defpackage.p10;
import defpackage.pq;
import defpackage.qy;
import defpackage.s32;
import defpackage.sy;
import defpackage.th0;
import defpackage.tk1;
import defpackage.vg2;
import defpackage.w02;
import defpackage.yn1;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class dp1 {
    public final cj0 A;
    public final AtomicBoolean B;
    public final nw0 C;
    public boolean D;
    public long E;
    public final Context a;
    public final defpackage.zq b;
    public final pq c;
    public final Set d;
    public final vg2 e;
    public final Set f;
    public final jd3 g;
    public final g10 h;
    public final eg i;
    public final i24 j;
    public final s32 k;
    public final iz0 l;
    public final w02 m;
    public final o93 p;
    public final cj3 r;
    public final yc1 s;
    public final vg2 t;
    public final ko u;
    public final defpackage.y72 v;
    public final vg2 w;
    public final nw0 x;
    public int y;
    public final cj0 z;

    public dp1(Context context, defpackage.zq zqVar, pq pqVar, Set set, vg2 vg2Var, Set set2, jd3 jd3Var, g10 g10Var, eg egVar, i24 i24Var, s32 s32Var, iz0 iz0Var, w02 w02Var, vg2 vg2Var2, i0 i0Var, o93 o93Var, vg2 vg2Var3, cj3 cj3Var, yc1 yc1Var, vg2 vg2Var4, ko koVar, defpackage.y72 y72Var, vg2 vg2Var5) {
        context.getClass();
        zqVar.getClass();
        pqVar.getClass();
        set.getClass();
        vg2Var.getClass();
        set2.getClass();
        jd3Var.getClass();
        g10Var.getClass();
        egVar.getClass();
        i24Var.getClass();
        s32Var.getClass();
        iz0Var.getClass();
        w02Var.getClass();
        vg2Var2.getClass();
        i0Var.getClass();
        o93Var.getClass();
        vg2Var3.getClass();
        cj3Var.getClass();
        yc1Var.getClass();
        vg2Var4.getClass();
        koVar.getClass();
        y72Var.getClass();
        vg2Var5.getClass();
        this.a = context;
        this.b = zqVar;
        this.c = pqVar;
        this.d = set;
        this.e = vg2Var;
        this.f = set2;
        this.g = jd3Var;
        this.h = g10Var;
        this.i = egVar;
        this.j = i24Var;
        this.k = s32Var;
        this.l = iz0Var;
        this.m = w02Var;
        this.p = o93Var;
        this.r = cj3Var;
        this.s = yc1Var;
        this.t = vg2Var4;
        this.u = koVar;
        this.v = y72Var;
        this.w = vg2Var5;
        this.x = new nw0();
        this.y = 1;
        this.z = new cj0();
        this.A = new cj0();
        this.B = new AtomicBoolean(false);
        this.C = new nw0();
        int i = qy.d;
        this.E = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x007e, code lost:
    
        if (r1.k(r4) == r5) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x008a, code lost:
    
        if (r0.a$1(r4) == r5) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0068, code lost:
    
        if (r0.b(r4) == r5) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0330, code lost:
    
        if (r0.b(r9, r4) != r5) goto L111;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0311 A[LOOP:0: B:20:0x030b->B:22:0x0311, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.eq eqVar) {
        oo1 oo1Var;
        int i;
        String str;
        int i2;
        int i3;
        boolean z;
        dp1 dp1Var;
        ArrayList arrayList;
        Iterable iterable;
        Iterator it;
        dp1 dp1Var2;
        Iterator it2;
        Iterable iterable2;
        Iterator it3;
        dp1 dp1Var3 = this;
        is isVar = is.a$11;
        if (eqVar instanceof oo1) {
            oo1Var = (oo1) eqVar;
            int i4 = oo1Var.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oo1Var.e = i4 - Integer.MIN_VALUE;
                Object obj = oo1Var.c;
                defpackage.ar arVar = defpackage.ar.a;
                boolean z2 = true;
                z2 = true;
                int i5 = 0;
                dq dqVar = null;
                switch (oo1Var.e) {
                    case 0:
                        ih0.E(obj);
                        oo1Var.a = dp1Var3;
                        oo1Var.e = 1;
                        break;
                    case 1:
                        dp1Var3 = oo1Var.a;
                        ih0.E(obj);
                        if (!dp1Var3.B.compareAndSet(false, true)) {
                            cj0 cj0Var = dp1Var3.A;
                            oo1Var.a = dp1Var3;
                            oo1Var.e = 2;
                            break;
                        } else {
                            oo1Var.a = dp1Var3;
                            oo1Var.e = 3;
                            break;
                        }
                        it2 = dp1Var2.f.iterator();
                        while (it2.hasNext()) {
                            f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                        }
                        oo1Var.a = null;
                        oo1Var.b = null;
                        oo1Var.e = 6;
                        break;
                    case 2:
                    case 3:
                        dp1Var3 = oo1Var.a;
                        ih0.E(obj);
                        final i24 i24Var = dp1Var3.j;
                        bc a = i24Var.f.a();
                        u24 u24Var = i24Var.d;
                        z11 z11Var = u24Var.h;
                        if (z11Var != null) {
                            defpackage.pd2 pd2Var = (defpackage.pd2) ((f41) z11Var).u();
                            String str2 = "";
                            if (a != null) {
                                i = 5;
                                str = (String) a.b;
                            } else {
                                i = 5;
                                str = "";
                            }
                            pd2Var.d$4();
                            ((f41) pd2Var.b).d(str);
                            u24Var.h = (f41) pd2Var.b();
                            os0 os0Var = i24Var.e;
                            z11 z11Var2 = os0Var.h;
                            if (z11Var2 != null) {
                                p pVar = (p) ((i31) z11Var2).u();
                                if (a != null) {
                                    str2 = (String) a.b;
                                }
                                pVar.d$4();
                                ((i31) pVar.b).e(str2);
                                os0Var.h = (i31) pVar.b();
                                iz0 iz0Var = i24Var.b;
                                iz0Var.getClass();
                                Boolean bool = Boolean.TRUE;
                                is isVar2 = is.a;
                                i24Var.p = ((Boolean) iz0Var.a("gads:uncaught_exception_handler", bool, isVar2)).booleanValue();
                                if (i24Var.p) {
                                    final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                                    Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t32
                                        @Override // java.lang.Thread.UncaughtExceptionHandler
                                        public final void uncaughtException(Thread thread, Throwable th) {
                                            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                                            i24 i24Var2 = i24.this;
                                            i24Var2.getClass();
                                            try {
                                                th.getClass();
                                                i24Var2.a(th);
                                                if (uncaughtExceptionHandler == null) {
                                                    return;
                                                }
                                            } catch (Throwable unused) {
                                                if (uncaughtExceptionHandler == null) {
                                                    return;
                                                }
                                            }
                                            uncaughtExceptionHandler.uncaughtException(thread, th);
                                        }
                                    });
                                    Thread thread = Looper.getMainLooper().getThread();
                                    thread.getClass();
                                    thread.setUncaughtExceptionHandler(new d24(i24Var, thread.getUncaughtExceptionHandler()));
                                }
                                g10 g10Var = dp1Var3.h;
                                iz0 iz0Var2 = dp1Var3.l;
                                g10Var.getClass();
                                iz0Var2.getClass();
                                bc a2 = g10Var.a.a();
                                if (a2 != null) {
                                    i2 = ((Bundle) a2.c).getInt("background_worker_threads", 0);
                                } else {
                                    i2 = 0;
                                }
                                bc a3 = g10Var.a.a();
                                if (a3 != null) {
                                    i3 = ((Bundle) a3.c).getInt("loader_worker_threads", 0);
                                } else {
                                    i3 = 0;
                                }
                                if (!((Boolean) iz0Var2.a("gad:enable_custom_thread_pool_configuration", bool, isVar2)).booleanValue() || i2 <= 0) {
                                    i2 = ((Number) iz0Var2.a("gad:min_background_worker_threads", 10, isVar)).intValue();
                                }
                                if (!((Boolean) iz0Var2.a("gad:enable_custom_thread_pool_configuration", bool, isVar2)).booleanValue() || i3 <= 0) {
                                    i3 = ((Number) iz0Var2.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar)).intValue();
                                }
                                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) g10Var.e.a;
                                int max = Math.max(2, Math.min(i3, Runtime.getRuntime().availableProcessors()));
                                int i6 = g10.l;
                                yn1.d(threadPoolExecutor, max, iz0Var2);
                                ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) g10Var.b.a;
                                int max2 = Math.max(2, Math.min(i2, Runtime.getRuntime().availableProcessors()));
                                int i7 = g10.l;
                                yn1.d(threadPoolExecutor2, max2, iz0Var2);
                                ThreadPoolExecutor threadPoolExecutor3 = (ThreadPoolExecutor) g10Var.h.a;
                                int max3 = Math.max(2, Math.min(((Number) iz0Var2.a("gad:min_background_worker_threads", 10, isVar)).intValue(), Runtime.getRuntime().availableProcessors()));
                                int i8 = g10.l;
                                yn1.d(threadPoolExecutor3, max3, iz0Var2);
                                ((m14) g10Var.h.b).b = Integer.valueOf(((Number) iz0Var2.a("gads:webview_initialization_thread_priority_offset", 0, isVar)).intValue());
                                Set set = dp1Var3.d;
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : set) {
                                    if (((hf1) obj2).b) {
                                        arrayList2.add(obj2);
                                    } else {
                                        arrayList3.add(obj2);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList(mn.l0(arrayList2));
                                int size = arrayList2.size();
                                int i9 = 0;
                                while (i9 < size) {
                                    Object obj3 = arrayList2.get(i9);
                                    i9++;
                                    arrayList4.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj3, dqVar, true ? 1 : 0), 3));
                                }
                                ArrayList arrayList5 = new ArrayList(mn.l0(arrayList3));
                                int size2 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size2) {
                                    Object obj4 = arrayList3.get(i10);
                                    i10++;
                                    arrayList5.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj4, dqVar, i5), 3));
                                }
                                z = false;
                                oo1Var.a = dp1Var3;
                                oo1Var.b = arrayList5;
                                oo1Var.e = 4;
                                obj = cg0.g(arrayList4, oo1Var);
                                if (obj != arVar) {
                                    dp1Var = dp1Var3;
                                    arrayList = arrayList5;
                                    iterable = (Iterable) obj;
                                    if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                        it = iterable.iterator();
                                        while (it.hasNext()) {
                                            if (((defpackage.fi2) it.next()) instanceof m21) {
                                                dp1Var2 = dp1Var;
                                                z2 = z;
                                                it2 = dp1Var2.f.iterator();
                                                while (it2.hasNext()) {
                                                }
                                                oo1Var.a = null;
                                                oo1Var.b = null;
                                                oo1Var.e = 6;
                                                break;
                                            }
                                        }
                                    }
                                    oo1Var.a = dp1Var;
                                    oo1Var.b = null;
                                    oo1Var.e = i;
                                    obj = cg0.g(arrayList, oo1Var);
                                    if (obj != arVar) {
                                        dp1Var2 = dp1Var;
                                        iterable2 = (Iterable) obj;
                                        if ((iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                            it3 = iterable2.iterator();
                                            while (it3.hasNext()) {
                                                if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                    dp1Var = dp1Var2;
                                                    dp1Var2 = dp1Var;
                                                    z2 = z;
                                                }
                                            }
                                        }
                                        it2 = dp1Var2.f.iterator();
                                        while (it2.hasNext()) {
                                        }
                                        oo1Var.a = null;
                                        oo1Var.b = null;
                                        oo1Var.e = 6;
                                    }
                                }
                                return arVar;
                            }
                            th0.U("baseMessage");
                            throw null;
                        }
                        th0.U("baseMessage");
                        throw null;
                    case 4:
                        arrayList = oo1Var.b;
                        dp1Var = oo1Var.a;
                        ih0.E(obj);
                        z = false;
                        i = 5;
                        iterable = (Iterable) obj;
                        if (iterable instanceof Collection) {
                            break;
                        }
                        it = iterable.iterator();
                        while (it.hasNext()) {
                        }
                        oo1Var.a = dp1Var;
                        oo1Var.b = null;
                        oo1Var.e = i;
                        obj = cg0.g(arrayList, oo1Var);
                        if (obj != arVar) {
                        }
                        return arVar;
                    case 5:
                        dp1Var2 = oo1Var.a;
                        ih0.E(obj);
                        z = false;
                        iterable2 = (Iterable) obj;
                        if (iterable2 instanceof Collection) {
                            break;
                        }
                        it3 = iterable2.iterator();
                        while (it3.hasNext()) {
                        }
                        it2 = dp1Var2.f.iterator();
                        while (it2.hasNext()) {
                        }
                        oo1Var.a = null;
                        oo1Var.b = null;
                        oo1Var.e = 6;
                        break;
                    case 6:
                        ih0.E(obj);
                        return defpackage.mo1.a;
                    default:
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        oo1Var = new oo1(dp1Var3, eqVar);
        Object obj5 = oo1Var.c;
        defpackage.ar arVar2 = defpackage.ar.a;
        boolean z22 = true;
        z22 = true;
        int i52 = 0;
        dq dqVar2 = null;
        switch (oo1Var.e) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(2:3|(11:5|6|(4:(2:85|(1:(1:(1:(9:90|91|92|30|(1:32)|69|70|71|72)(2:93|94))(6:95|96|97|27|(7:29|30|(0)|69|70|71|72)|17))(6:98|99|100|24|(3:26|27|(0))|17))(8:101|102|103|19|(2:21|(2:23|17))|24|(0)|17))(4:9|10|11|12)|36|37|(4:39|(1:43)|44|(2:46|(2:48|(1:50)(2:51|52))(2:53|54))(2:55|56))(1:57))(7:106|107|108|109|110|(1:112)|17)|13|14|(2:16|17)|19|(0)|24|(0)|17))|116|6|(0)(0)|13|14|(0)|19|(0)|24|(0)|17|(2:(0)|(1:62))) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00da, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00db, code lost:
    
        r1 = r1;
        r12 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6 A[Catch: all -> 0x00da, TryCatch #6 {all -> 0x00da, blocks: (B:24:0x00dc, B:19:0x00be, B:21:0x00c6, B:14:0x00af), top: B:13:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0125 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #8 {all -> 0x003b, blocks: (B:92:0x0036, B:30:0x011f, B:32:0x0125), top: B:91:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r12v0, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.Object, ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v27, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v8, types: [ads_mobile_sdk.z14] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a$1(defpackage.eq eqVar) {
        so1 so1Var;
        int i;
        defpackage.ar arVar;
        z14 a;
        ?? r1;
        z14 z14Var;
        ?? r12;
        ?? r122;
        dp1 dp1Var;
        z14 z14Var2;
        Throwable th;
        ?? r123;
        z14 z14Var3;
        dp1 dp1Var2;
        defpackage.fi2 fi2Var;
        s32 s32Var;
        dp1 dp1Var3;
        z14 z14Var4;
        boolean T;
        Object c;
        if (eqVar instanceof so1) {
            so1Var = (so1) eqVar;
            int i2 = so1Var.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                so1Var.g = i2 - Integer.MIN_VALUE;
                Object obj = so1Var.e;
                i = so1Var.g;
                dq dqVar = null;
                arVar = defpackage.ar.a;
                if (i == 0) {
                    if (i != 1) {
                        try {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            r123 = so1Var.c;
                                            z14Var3 = so1Var.b;
                                            dp1Var2 = so1Var.a;
                                            try {
                                                ih0.E(obj);
                                                z14Var3 = z14Var3;
                                                r123 = r123;
                                                fi2Var = (defpackage.fi2) obj;
                                                if (fi2Var instanceof m21) {
                                                    f34.a((m21) fi2Var, false);
                                                }
                                                try {
                                                    defpackage.lo2.g(r123, null);
                                                    dp1Var2.A.U();
                                                    return defpackage.mo1.a;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    this = dp1Var2;
                                                    this.A.U();
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                a = r123;
                                                this = dp1Var2;
                                                th = th3;
                                                r1 = z14Var3;
                                            }
                                        } else {
                                            cw1.t("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                    } else {
                                        r122 = so1Var.c;
                                        z14Var2 = so1Var.b;
                                        dp1Var = so1Var.a;
                                        try {
                                            ih0.E(obj);
                                            z14Var2 = z14Var2;
                                            r122 = r122;
                                            dp1Var.j.a(dp1Var.b);
                                            nk nkVar = (nk) dp1Var.w.get();
                                            so1Var.a = dp1Var;
                                            so1Var.b = z14Var2;
                                            so1Var.c = r122;
                                            so1Var.g = 5;
                                            obj = nkVar.v(so1Var);
                                            if (obj != arVar) {
                                                dp1Var2 = dp1Var;
                                                z14Var3 = z14Var2;
                                                r123 = r122;
                                                fi2Var = (defpackage.fi2) obj;
                                                if (fi2Var instanceof m21) {
                                                }
                                                defpackage.lo2.g(r123, null);
                                                dp1Var2.A.U();
                                                return defpackage.mo1.a;
                                            }
                                            return arVar;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            a = r122;
                                            this = dp1Var;
                                            r1 = z14Var2;
                                        }
                                    }
                                } else {
                                    ?? r124 = so1Var.c;
                                    z14 z14Var5 = so1Var.b;
                                    dp1 dp1Var4 = so1Var.a;
                                    ih0.E(obj);
                                    a = r124;
                                    r12 = dp1Var4;
                                    z14Var = z14Var5;
                                    f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                                    r12.l.getClass();
                                    s32Var = r12.k;
                                    so1Var.a = r12;
                                    so1Var.b = z14Var;
                                    so1Var.c = a;
                                    so1Var.g = 4;
                                    if (s32Var.a(so1Var) != arVar) {
                                        dp1Var = r12;
                                        r122 = a;
                                        z14Var2 = z14Var;
                                        dp1Var.j.a(dp1Var.b);
                                        nk nkVar2 = (nk) dp1Var.w.get();
                                        so1Var.a = dp1Var;
                                        so1Var.b = z14Var2;
                                        so1Var.c = r122;
                                        so1Var.g = 5;
                                        obj = nkVar2.v(so1Var);
                                        if (obj != arVar) {
                                        }
                                    }
                                    return arVar;
                                }
                            } else {
                                ?? r125 = so1Var.c;
                                z14 z14Var6 = so1Var.b;
                                dp1 dp1Var5 = so1Var.a;
                                ih0.E(obj);
                                a = r125;
                                dp1Var3 = dp1Var5;
                                z14Var4 = z14Var6;
                                T = dp1Var3.l.T();
                                z14Var = z14Var4;
                                r12 = dp1Var3;
                                if (T) {
                                    ko koVar = dp1Var3.u;
                                    so1Var.a = dp1Var3;
                                    so1Var.b = z14Var4;
                                    so1Var.c = a;
                                    so1Var.g = 3;
                                    koVar.getClass();
                                    z14Var = z14Var4;
                                    r12 = dp1Var3;
                                    if (ko.a(koVar, so1Var) == arVar) {
                                        return arVar;
                                    }
                                }
                                f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                                r12.l.getClass();
                                s32Var = r12.k;
                                so1Var.a = r12;
                                so1Var.b = z14Var;
                                so1Var.c = a;
                                so1Var.g = 4;
                                if (s32Var.a(so1Var) != arVar) {
                                }
                                return arVar;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            a = this;
                            this = 2;
                            r1 = i;
                        }
                    } else {
                        ?? r126 = so1Var.c;
                        z14 z14Var7 = so1Var.b;
                        dp1 dp1Var6 = so1Var.a;
                        try {
                            ih0.E(obj);
                            a = r126;
                            r12 = dp1Var6;
                            z14Var = z14Var7;
                        } catch (Throwable th6) {
                            th = th6;
                            a = r126;
                            this = dp1Var6;
                            r1 = z14Var7;
                        }
                    }
                    try {
                        r1.b(th);
                        if (!(th instanceof de2)) {
                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                r1.a(th);
                            }
                            if (!(th instanceof tk1)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                                throw new a21(th);
                            }
                            throw new n41(th);
                        }
                        throw th;
                    } finally {
                    }
                } else {
                    ih0.E(obj);
                    try {
                        a = p24.a(w31.d, p10.a, true);
                        try {
                            iz0 iz0Var = this.l;
                            pq pqVar = this.c;
                            defpackage.zq zqVar = this.b;
                            so1Var.a = this;
                            so1Var.b = a;
                            so1Var.c = a;
                            so1Var.g = 1;
                            iz0Var.getClass();
                            if (iz0.a(iz0Var, pqVar, zqVar, so1Var) != arVar) {
                                z14Var = a;
                                this = this;
                            }
                            return arVar;
                        } catch (Throwable th7) {
                            th = th7;
                            r1 = a;
                            this = this;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        this.A.U();
                        throw th;
                    }
                }
                so1Var.a = r12;
                so1Var.b = z14Var;
                so1Var.c = a;
                so1Var.g = 2;
                c = r12.c(so1Var);
                z14Var4 = z14Var;
                dp1Var3 = r12;
                if (c == arVar) {
                    return arVar;
                }
                T = dp1Var3.l.T();
                z14Var = z14Var4;
                r12 = dp1Var3;
                if (T) {
                }
                f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                r12.l.getClass();
                s32Var = r12.k;
                so1Var.a = r12;
                so1Var.b = z14Var;
                so1Var.c = a;
                so1Var.g = 4;
                if (s32Var.a(so1Var) != arVar) {
                }
                return arVar;
            }
        }
        so1Var = new so1(this, eqVar);
        Object obj2 = so1Var.e;
        i = so1Var.g;
        dq dqVar2 = null;
        arVar = defpackage.ar.a;
        if (i == 0) {
        }
        so1Var.a = r12;
        so1Var.b = z14Var;
        so1Var.c = a;
        so1Var.g = 2;
        c = r12.c(so1Var);
        z14Var4 = z14Var;
        dp1Var3 = r12;
        if (c == arVar) {
        }
        T = dp1Var3.l.T();
        z14Var = z14Var4;
        r12 = dp1Var3;
        if (T) {
        }
        f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar2, 23), 3);
        r12.l.getClass();
        s32Var = r12.k;
        so1Var.a = r12;
        so1Var.b = z14Var;
        so1Var.c = a;
        so1Var.g = 4;
        if (s32Var.a(so1Var) != arVar) {
        }
        return arVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0057, code lost:
    
        if (r13.c(r0) == r6) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[Catch: all -> 0x008c, TryCatch #1 {all -> 0x008c, blocks: (B:25:0x005a, B:27:0x0081, B:28:0x0099, B:33:0x008f), top: B:24:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f A[Catch: all -> 0x008c, TryCatch #1 {all -> 0x008c, blocks: (B:25:0x005a, B:27:0x0081, B:28:0x0099, B:33:0x008f), top: B:24:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, defpackage.eq eqVar) {
        wo1 wo1Var;
        int i;
        defpackage.ar arVar;
        nw0 nw0Var;
        nw0 nw0Var2;
        eg egVar;
        ff b;
        dp1 dp1Var;
        try {
            if (eqVar instanceof wo1) {
                wo1Var = (wo1) eqVar;
                int i2 = wo1Var.f;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    wo1Var.f = i2 - Integer.MIN_VALUE;
                    Object obj = wo1Var.d;
                    i = wo1Var.f;
                    dq dqVar = null;
                    arVar = defpackage.ar.a;
                    if (i == 0) {
                        if (i != 1) {
                            if (i == 2) {
                                nw0Var2 = wo1Var.b;
                                dp1Var = wo1Var.a;
                                try {
                                    ih0.E(obj);
                                    defpackage.mo1 mo1Var = defpackage.mo1.a;
                                    nw0Var2.e(null);
                                    f34.a(dp1Var.b, (defpackage.xh1) null, new ck(dp1Var, dqVar, 17), 3);
                                    dp1Var.m.getClass();
                                    defpackage.ui.q = System.currentTimeMillis();
                                    return mo1Var;
                                } catch (Throwable th) {
                                    th = th;
                                    nw0Var2.e(null);
                                    throw th;
                                }
                            }
                            cw1.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = wo1Var.c;
                        nw0 nw0Var3 = wo1Var.b;
                        dp1 dp1Var2 = wo1Var.a;
                        ih0.E(obj);
                        nw0Var = nw0Var3;
                        this = dp1Var2;
                    } else {
                        ih0.E(obj);
                        wo1Var.a = this;
                        nw0Var = this.x;
                        wo1Var.b = nw0Var;
                        wo1Var.c = z;
                        wo1Var.f = 1;
                    }
                    this.y = 3;
                    int i3 = qy.d;
                    this.m.getClass();
                    long h = qy.h(b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS), this.E);
                    this.z.U();
                    int e = (int) qy.e(h);
                    egVar = this.i;
                    if (!z) {
                        List list = eg.A;
                        b = ku2.b(o5.c, "The Google Mobile Ads SDK has successfully initialized.", e);
                    } else {
                        List list2 = eg.A;
                        b = ku2.b(o5.e, "The Google Mobile Ads SDK has failed to initialize. Ad loading may be impacted.", e);
                    }
                    wo1Var.a = this;
                    wo1Var.b = nw0Var;
                    wo1Var.f = 2;
                    egVar.getClass();
                    if (eg.a(egVar, b, wo1Var) != arVar) {
                        dp1Var = this;
                        nw0Var2 = nw0Var;
                        defpackage.mo1 mo1Var2 = defpackage.mo1.a;
                        nw0Var2.e(null);
                        f34.a(dp1Var.b, (defpackage.xh1) null, new ck(dp1Var, dqVar, 17), 3);
                        dp1Var.m.getClass();
                        defpackage.ui.q = System.currentTimeMillis();
                        return mo1Var2;
                    }
                    return arVar;
                }
            }
            this.y = 3;
            int i32 = qy.d;
            this.m.getClass();
            long h2 = qy.h(b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS), this.E);
            this.z.U();
            int e2 = (int) qy.e(h2);
            egVar = this.i;
            if (!z) {
            }
            wo1Var.a = this;
            wo1Var.b = nw0Var;
            wo1Var.f = 2;
            egVar.getClass();
            if (eg.a(egVar, b, wo1Var) != arVar) {
            }
            return arVar;
        } catch (Throwable th2) {
            th = th2;
            nw0Var2 = nw0Var;
            nw0Var2.e(null);
            throw th;
        }
        wo1Var = new wo1(this, eqVar);
        Object obj2 = wo1Var.d;
        i = wo1Var.f;
        dq dqVar2 = null;
        arVar = defpackage.ar.a;
        if (i == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
    
        if (r8 == r6) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(defpackage.eq eqVar) {
        ap1 ap1Var;
        Object obj;
        int i;
        if (eqVar instanceof ap1) {
            ap1Var = (ap1) eqVar;
            int i2 = ap1Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ap1Var.d = i2 - Integer.MIN_VALUE;
                obj = ap1Var.b;
                i = ap1Var.d;
                defpackage.mo1 mo1Var = defpackage.mo1.a;
                defpackage.ar arVar = defpackage.ar.a;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ih0.E(obj);
                            return mo1Var;
                        }
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = ap1Var.a;
                    ih0.E(obj);
                } else {
                    ih0.E(obj);
                    ap1Var.a = this;
                    ap1Var.d = 1;
                    ko koVar = this.u;
                    koVar.getClass();
                    obj = ko.c(koVar, ap1Var);
                }
                if (((Boolean) obj).booleanValue()) {
                    ((vs3) this.v.get()).b = false;
                    ((c52) this.t.get()).a(false);
                }
                if (this.l.T()) {
                    ko koVar2 = this.u;
                    ap1Var.a = null;
                    ap1Var.d = 2;
                    koVar2.getClass();
                    if (ko.a(koVar2, ap1Var) == arVar) {
                        return arVar;
                    }
                }
                return mo1Var;
            }
        }
        ap1Var = new ap1(this, eqVar);
        obj = ap1Var.b;
        i = ap1Var.d;
        defpackage.mo1 mo1Var2 = defpackage.mo1.a;
        defpackage.ar arVar2 = defpackage.ar.a;
        if (i == 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        if (this.l.T()) {
        }
        return mo1Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002f, B:14:0x006f, B:16:0x0075, B:23:0x0089, B:30:0x0059, B:34:0x0061), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002f, B:14:0x006f, B:16:0x0075, B:23:0x0089, B:30:0x0059, B:34:0x0061), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5, types: [nw0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(defpackage.eq eqVar) {
        vo1 vo1Var;
        nw0 nw0Var;
        nw0 nw0Var2;
        dp1 dp1Var;
        Iterator it;
        try {
            if (eqVar instanceof vo1) {
                vo1Var = (vo1) eqVar;
                int i = vo1Var.f;
                if ((i & Integer.MIN_VALUE) != 0) {
                    vo1Var.f = i - Integer.MIN_VALUE;
                    Object obj = vo1Var.d;
                    nw0Var = vo1Var.f;
                    defpackage.mo1 mo1Var = defpackage.mo1.a;
                    defpackage.ar arVar = defpackage.ar.a;
                    if (nw0Var != 0) {
                        ih0.E(obj);
                        vo1Var.a = this;
                        nw0 nw0Var3 = this.C;
                        vo1Var.b = nw0Var3;
                        vo1Var.f = 1;
                        if (nw0Var3.c(vo1Var) != arVar) {
                            nw0Var2 = nw0Var3;
                        }
                        return arVar;
                    }
                    if (nw0Var != 1) {
                        if (nw0Var != 2) {
                            cw1.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = vo1Var.c;
                        nw0 nw0Var4 = vo1Var.b;
                        dp1Var = vo1Var.a;
                        ih0.E(obj);
                        nw0Var = nw0Var4;
                        while (it.hasNext()) {
                            k92 k92Var = (k92) it.next();
                            vo1Var.a = dp1Var;
                            vo1Var.b = nw0Var;
                            vo1Var.c = it;
                            vo1Var.f = 2;
                            k92Var.a();
                            if (mo1Var == arVar) {
                                return arVar;
                            }
                        }
                        dp1Var.D = true;
                        return mo1Var;
                    }
                    nw0 nw0Var5 = vo1Var.b;
                    dp1 dp1Var2 = vo1Var.a;
                    ih0.E(obj);
                    nw0Var2 = nw0Var5;
                    this = dp1Var2;
                    if (!this.D) {
                        return mo1Var;
                    }
                    dp1Var = this;
                    it = ((Set) this.e.get()).iterator();
                    nw0Var = nw0Var2;
                    while (it.hasNext()) {
                    }
                    dp1Var.D = true;
                    return mo1Var;
                }
            }
            if (nw0Var != 0) {
            }
            if (!this.D) {
            }
        } finally {
            nw0Var.e(null);
        }
        vo1Var = new vo1(this, eqVar);
        Object obj2 = vo1Var.d;
        nw0Var = vo1Var.f;
        defpackage.mo1 mo1Var2 = defpackage.mo1.a;
        defpackage.ar arVar2 = defpackage.ar.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01b8 A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:27:0x01b1, B:29:0x01b8, B:31:0x01bc, B:33:0x01c0, B:34:0x01c7, B:36:0x01cb, B:38:0x01cf, B:40:0x01d3, B:41:0x01d4, B:42:0x01d9, B:43:0x01da, B:44:0x01e1, B:45:0x01e2, B:46:0x01e9, B:47:0x01ea), top: B:26:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ea A[Catch: all -> 0x01c4, TRY_LEAVE, TryCatch #3 {all -> 0x01c4, blocks: (B:27:0x01b1, B:29:0x01b8, B:31:0x01bc, B:33:0x01c0, B:34:0x01c7, B:36:0x01cb, B:38:0x01cf, B:40:0x01d3, B:41:0x01d4, B:42:0x01d9, B:43:0x01da, B:44:0x01e1, B:45:0x01e2, B:46:0x01e9, B:47:0x01ea), top: B:26:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:64:0x0153, B:66:0x015a, B:68:0x015e, B:70:0x0162, B:71:0x0169, B:73:0x016d, B:75:0x0171, B:77:0x0175, B:78:0x0176, B:79:0x017b, B:80:0x017c, B:81:0x0183, B:82:0x0184, B:83:0x018b, B:84:0x018c), top: B:63:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018c A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #5 {all -> 0x0166, blocks: (B:64:0x0153, B:66:0x015a, B:68:0x015e, B:70:0x0162, B:71:0x0169, B:73:0x016d, B:75:0x0171, B:77:0x0175, B:78:0x0176, B:79:0x017b, B:80:0x017c, B:81:0x0183, B:82:0x0184, B:83:0x018b, B:84:0x018c), top: B:63:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r1v2, types: [h51, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, nw0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(o71 o71Var, defpackage.eq eqVar) {
        mo1 mo1Var;
        defpackage.ar arVar;
        ?? r5;
        nw0 nw0Var;
        o71 o71Var2;
        dp1 dp1Var;
        defpackage.h51 h51Var;
        int i;
        eg egVar;
        ff g;
        z14 z14Var;
        Closeable closeable;
        z14 z14Var2;
        Closeable closeable2;
        defpackage.mo1 mo1Var2 = defpackage.mo1.a;
        try {
            if (eqVar instanceof mo1) {
                mo1Var = (mo1) eqVar;
                int i2 = mo1Var.g;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    mo1Var.g = i2 - Integer.MIN_VALUE;
                    Object obj = mo1Var.e;
                    arVar = defpackage.ar.a;
                    r5 = mo1Var.g;
                    int i3 = 0;
                    dq dqVar = null;
                    if (r5 != 0) {
                        ih0.E(obj);
                        ?? obj2 = new Object();
                        nw0Var = this.x;
                        mo1Var.a = this;
                        o71Var2 = o71Var;
                        mo1Var.b = o71Var2;
                        mo1Var.c = obj2;
                        mo1Var.d = nw0Var;
                        mo1Var.g = 1;
                        if (nw0Var.c(mo1Var) != arVar) {
                            dp1Var = this;
                            h51Var = obj2;
                        }
                        return arVar;
                    }
                    if (r5 == 1) {
                        nw0 nw0Var2 = mo1Var.d;
                        defpackage.h51 h51Var2 = mo1Var.c;
                        o71Var2 = (o71) mo1Var.b;
                        dp1Var = (dp1) mo1Var.a;
                        ih0.E(obj);
                        nw0Var = nw0Var2;
                        h51Var = h51Var2;
                    } else {
                        if (r5 == 2) {
                            nw0Var = mo1Var.d;
                            h51Var = mo1Var.c;
                            o71Var2 = (o71) mo1Var.b;
                            dp1Var = (dp1) mo1Var.a;
                            ih0.E(obj);
                            int i4 = qy.d;
                            dp1Var.m.getClass();
                            dp1Var.E = b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS);
                            dp1Var.m.getClass();
                            defpackage.ui.p = System.currentTimeMillis();
                            dp1Var.y = 2;
                            nw0Var.e(null);
                            f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i3), 3);
                            if (h51Var.a) {
                                jd3 jd3Var = dp1Var.g;
                                w31 w31Var = w31.c;
                                p10 p10Var = p10.a;
                                s24 s24Var = new s24(new a53(), new uq1(), new p83(0, null, false, 255), new mc());
                                if (p24.b().a == null) {
                                    dz2 a = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                                    try {
                                        mo1Var.a = a;
                                        mo1Var.b = a;
                                        mo1Var.c = null;
                                        mo1Var.d = null;
                                        mo1Var.g = 3;
                                        if (dp1Var.a(mo1Var) != arVar) {
                                            closeable2 = a;
                                            defpackage.lo2.g(closeable2, null);
                                            return mo1Var2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        z14Var2 = a;
                                        closeable2 = z14Var2;
                                        z14Var2.b(th);
                                        if (th instanceof de2) {
                                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                                z14Var2.a(th);
                                            }
                                            if (!(th instanceof tk1)) {
                                                if (!(th instanceof CancellationException)) {
                                                    if (th instanceof a31) {
                                                        throw th;
                                                    }
                                                    throw new f21(th);
                                                }
                                                throw new a21(th);
                                            }
                                            throw new n41(th);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z14 a2 = p24.a(w31Var, p10Var, true);
                                    try {
                                        mo1Var.a = a2;
                                        mo1Var.b = a2;
                                        mo1Var.c = null;
                                        mo1Var.d = null;
                                        mo1Var.g = 4;
                                        if (dp1Var.a(mo1Var) != arVar) {
                                            closeable = a2;
                                            defpackage.lo2.g(closeable, null);
                                            return mo1Var2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z14Var = a2;
                                        closeable = z14Var;
                                        z14Var.b(th);
                                        if (th instanceof de2) {
                                        }
                                    }
                                }
                            } else {
                                cj0 cj0Var = dp1Var.z;
                                mo1Var.a = null;
                                mo1Var.b = null;
                                mo1Var.c = null;
                                mo1Var.d = null;
                                mo1Var.g = 5;
                                if (cj0Var.k(mo1Var) != arVar) {
                                    return mo1Var2;
                                }
                            }
                            return arVar;
                        }
                        if (r5 != 3) {
                            if (r5 != 4) {
                                if (r5 == 5) {
                                    ih0.E(obj);
                                    return mo1Var2;
                                }
                                cw1.t("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            closeable = (Closeable) mo1Var.b;
                            z14Var = (z14) mo1Var.a;
                            try {
                                ih0.E(obj);
                                defpackage.lo2.g(closeable, null);
                                return mo1Var2;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    z14Var.b(th);
                                    if (th instanceof de2) {
                                        if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                            z14Var.a(th);
                                        }
                                        if (!(th instanceof tk1)) {
                                            if (!(th instanceof CancellationException)) {
                                                if (th instanceof a31) {
                                                    throw th;
                                                }
                                                throw new f21(th);
                                            }
                                            throw new a21(th);
                                        }
                                        throw new n41(th);
                                    }
                                    throw th;
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                        closeable2 = (Closeable) mo1Var.b;
                        z14Var2 = (z14) mo1Var.a;
                        try {
                            ih0.E(obj);
                            defpackage.lo2.g(closeable2, null);
                            return mo1Var2;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                z14Var2.b(th);
                                if (th instanceof de2) {
                                }
                            } finally {
                            }
                        }
                    }
                    i = dp1Var.y;
                    if (i != 2 && i != 3) {
                        h51Var.a = true;
                        egVar = dp1Var.i;
                        List list = eg.A;
                        g = ku2.g(4, "The Google Mobile Ads SDK is still initializing.");
                        mo1Var.a = dp1Var;
                        mo1Var.b = o71Var2;
                        mo1Var.c = h51Var;
                        mo1Var.d = nw0Var;
                        mo1Var.g = 2;
                        egVar.getClass();
                        if (eg.a(egVar, g, mo1Var) == arVar) {
                            return arVar;
                        }
                        int i42 = qy.d;
                        dp1Var.m.getClass();
                        dp1Var.E = b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS);
                        dp1Var.m.getClass();
                        defpackage.ui.p = System.currentTimeMillis();
                        dp1Var.y = 2;
                        nw0Var.e(null);
                        f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i3), 3);
                        if (h51Var.a) {
                        }
                        return arVar;
                    }
                    q.c("MobileAds.initialize was called already, any different settings will be ignored.", null);
                    nw0Var.e(null);
                    f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i3), 3);
                    if (h51Var.a) {
                    }
                    return arVar;
                }
            }
            if (r5 != 0) {
            }
            i = dp1Var.y;
            if (i != 2) {
                h51Var.a = true;
                egVar = dp1Var.i;
                List list2 = eg.A;
                g = ku2.g(4, "The Google Mobile Ads SDK is still initializing.");
                mo1Var.a = dp1Var;
                mo1Var.b = o71Var2;
                mo1Var.c = h51Var;
                mo1Var.d = nw0Var;
                mo1Var.g = 2;
                egVar.getClass();
                if (eg.a(egVar, g, mo1Var) == arVar) {
                }
                int i422 = qy.d;
                dp1Var.m.getClass();
                dp1Var.E = b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS);
                dp1Var.m.getClass();
                defpackage.ui.p = System.currentTimeMillis();
                dp1Var.y = 2;
                nw0Var.e(null);
                f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i3), 3);
                if (h51Var.a) {
                }
                return arVar;
            }
            q.c("MobileAds.initialize was called already, any different settings will be ignored.", null);
            nw0Var.e(null);
            f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i3), 3);
            if (h51Var.a) {
            }
            return arVar;
        } catch (Throwable th5) {
            r5.e(null);
            throw th5;
        }
        mo1Var = new mo1(this, eqVar);
        Object obj3 = mo1Var.e;
        arVar = defpackage.ar.a;
        r5 = mo1Var.g;
        int i32 = 0;
        dq dqVar2 = null;
    }
}
