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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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

    /* JADX WARN: Code duplicated, block: B:100:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:107:0x0311 A[LOOP:0: B:105:0x030b->B:107:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0336  */
    /* JADX WARN: Code duplicated, block: B:115:0x033a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:1: B:98:0x02f2->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0303 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[LOOP:2: B:83:0x02bd->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e A[PHI: r0
      0x008e: PHI (r0v3 ads_mobile_sdk.dp1) = (r0v1 ads_mobile_sdk.dp1), (r0v1 ads_mobile_sdk.dp1), (r0v5 ads_mobile_sdk.dp1) binds: [B:26:0x008a, B:23:0x007e, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x010c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0141  */
    /* JADX WARN: Code duplicated, block: B:45:0x014c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Code duplicated, block: B:49:0x0160  */
    /* JADX WARN: Code duplicated, block: B:52:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0176  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x018f  */
    /* JADX WARN: Code duplicated, block: B:63:0x022c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0250 A[LOOP:4: B:68:0x024e->B:69:0x0250, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0279 A[LOOP:5: B:71:0x0277->B:72:0x0279, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:79:0x02af  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:82:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:94:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ee  */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0330, code lost:
    
        if (r0.b(r9, r4) == r5) goto L110;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x009e, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.eq eqVar) throws Throwable {
        oo1 oo1Var;
        cj0 cj0Var;
        final i24 i24Var;
        bc bcVarA;
        u24 u24Var;
        z11 z11Var;
        int i;
        String str;
        os0 os0Var;
        z11 z11Var2;
        Boolean bool;
        is isVar;
        iz0 iz0Var;
        bc bcVarA2;
        int iIntValue;
        bc bcVarA3;
        int iIntValue2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i2;
        ArrayList arrayList4;
        int size2;
        int i3;
        boolean z;
        dp1 dp1Var;
        ArrayList arrayList5;
        Iterable iterable;
        Iterator it;
        dp1 dp1Var2;
        Iterator it2;
        Iterable iterable2;
        Iterator it3;
        dp1 dp1Var3 = this;
        is isVar2 = is.a$11;
        if (eqVar instanceof oo1) {
            oo1Var = (oo1) eqVar;
            int i4 = oo1Var.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oo1Var.e = i4 - Integer.MIN_VALUE;
            } else {
                oo1Var = new oo1(dp1Var3, eqVar);
            }
        } else {
            oo1Var = new oo1(dp1Var3, eqVar);
        }
        Object objG = oo1Var.c;
        defpackage.ar arVar = defpackage.ar.a;
        boolean z2 = true;
        z2 = true;
        int i5 = 0;
        dq dqVar = null;
        switch (oo1Var.e) {
            case 0:
                ih0.E(objG);
                oo1Var.a = dp1Var3;
                oo1Var.e = 1;
                if (dp1Var3.b(oo1Var) != arVar) {
                    if (!dp1Var3.B.compareAndSet(false, true)) {
                        cj0Var = dp1Var3.A;
                        oo1Var.a = dp1Var3;
                        oo1Var.e = 2;
                        if (cj0Var.k(oo1Var) != arVar) {
                            i24Var = dp1Var3.j;
                            bcVarA = i24Var.f.a();
                            u24Var = i24Var.d;
                            z11Var = u24Var.h;
                            if (z11Var == null) {
                                th0.U("baseMessage");
                                throw null;
                            }
                            defpackage.pd2 pd2Var = (defpackage.pd2) ((f41) z11Var).u();
                            if (bcVarA != null) {
                                i = 5;
                                str = (String) bcVarA.b;
                            } else {
                                i = 5;
                                str = "";
                            }
                            pd2Var.d$4();
                            ((f41) pd2Var.b).d(str);
                            u24Var.h = (f41) pd2Var.b();
                            os0Var = i24Var.e;
                            z11Var2 = os0Var.h;
                            if (z11Var2 == null) {
                                th0.U("baseMessage");
                                throw null;
                            }
                            p pVar = (p) ((i31) z11Var2).u();
                            String str2 = bcVarA != null ? (String) bcVarA.b : "";
                            pVar.d$4();
                            ((i31) pVar.b).e(str2);
                            os0Var.h = (i31) pVar.b();
                            iz0 iz0Var2 = i24Var.b;
                            iz0Var2.getClass();
                            bool = Boolean.TRUE;
                            isVar = is.a;
                            i24Var.p = ((Boolean) iz0Var2.a("gads:uncaught_exception_handler", bool, isVar)).booleanValue();
                            if (i24Var.p) {
                                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t32
                                    @Override // java.lang.Thread.UncaughtExceptionHandler
                                    public final void uncaughtException(Thread thread, Throwable th) {
                                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                                        i24 i24Var2 = i24Var;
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
                            iz0Var = dp1Var3.l;
                            g10Var.getClass();
                            iz0Var.getClass();
                            bcVarA2 = g10Var.a.a();
                            if (bcVarA2 != null) {
                                iIntValue = ((Bundle) bcVarA2.c).getInt("background_worker_threads", 0);
                            } else {
                                iIntValue = 0;
                            }
                            bcVarA3 = g10Var.a.a();
                            if (bcVarA3 != null) {
                                iIntValue2 = ((Bundle) bcVarA3.c).getInt("loader_worker_threads", 0);
                            } else {
                                iIntValue2 = 0;
                            }
                            if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue() || iIntValue <= 0) {
                                iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                            }
                            if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue() || iIntValue2 <= 0) {
                                iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                            }
                            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) g10Var.e.a;
                            int iMax = Math.max(2, Math.min(iIntValue2, Runtime.getRuntime().availableProcessors()));
                            int i6 = g10.l;
                            yn1.d(threadPoolExecutor, iMax, iz0Var);
                            ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) g10Var.b.a;
                            int iMax2 = Math.max(2, Math.min(iIntValue, Runtime.getRuntime().availableProcessors()));
                            int i7 = g10.l;
                            yn1.d(threadPoolExecutor2, iMax2, iz0Var);
                            ThreadPoolExecutor threadPoolExecutor3 = (ThreadPoolExecutor) g10Var.h.a;
                            int iMax3 = Math.max(2, Math.min(((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue(), Runtime.getRuntime().availableProcessors()));
                            int i8 = g10.l;
                            yn1.d(threadPoolExecutor3, iMax3, iz0Var);
                            ((m14) g10Var.h.b).b = Integer.valueOf(((Number) iz0Var.a("gads:webview_initialization_thread_priority_offset", 0, isVar2)).intValue());
                            Set set = dp1Var3.d;
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (((hf1) obj).b) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList2.add(obj);
                                }
                            }
                            arrayList3 = new ArrayList(mn.l0(arrayList));
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                arrayList3.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj, dqVar, true ? 1 : 0), 3));
                            }
                            arrayList4 = new ArrayList(mn.l0(arrayList2));
                            size2 = arrayList2.size();
                            i3 = 0;
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                arrayList4.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj2, dqVar, i5), 3));
                            }
                            z = false;
                            oo1Var.a = dp1Var3;
                            oo1Var.b = arrayList4;
                            oo1Var.e = 4;
                            objG = cg0.g(arrayList3, oo1Var);
                            if (objG != arVar) {
                                dp1Var = dp1Var3;
                                arrayList5 = arrayList4;
                                iterable = (Iterable) objG;
                                if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                    it = iterable.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((defpackage.fi2) it.next()) instanceof m21) {
                                            }
                                        }
                                        dp1Var2 = dp1Var;
                                        z2 = z;
                                        it2 = dp1Var2.f.iterator();
                                        while (it2.hasNext()) {
                                            f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                        }
                                        oo1Var.a = null;
                                        oo1Var.b = null;
                                        oo1Var.e = 6;
                                    }
                                }
                                oo1Var.a = dp1Var;
                                oo1Var.b = null;
                                oo1Var.e = i;
                                objG = cg0.g(arrayList5, oo1Var);
                                if (objG != arVar) {
                                    dp1Var2 = dp1Var;
                                    iterable2 = (Iterable) objG;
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
                                        f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                    }
                                    oo1Var.a = null;
                                    oo1Var.b = null;
                                    oo1Var.e = 6;
                                }
                            }
                        }
                    } else {
                        oo1Var.a = dp1Var3;
                        oo1Var.e = 3;
                        if (dp1Var3.a$1(oo1Var) != arVar) {
                            i24Var = dp1Var3.j;
                            bcVarA = i24Var.f.a();
                            u24Var = i24Var.d;
                            z11Var = u24Var.h;
                            if (z11Var == null) {
                                th0.U("baseMessage");
                                throw null;
                            }
                            defpackage.pd2 pd2Var2 = (defpackage.pd2) ((f41) z11Var).u();
                            if (bcVarA != null) {
                                i = 5;
                                str = (String) bcVarA.b;
                            } else {
                                i = 5;
                                str = "";
                            }
                            pd2Var2.d$4();
                            ((f41) pd2Var2.b).d(str);
                            u24Var.h = (f41) pd2Var2.b();
                            os0Var = i24Var.e;
                            z11Var2 = os0Var.h;
                            if (z11Var2 == null) {
                                th0.U("baseMessage");
                                throw null;
                            }
                            p pVar2 = (p) ((i31) z11Var2).u();
                            if (bcVarA != null) {
                            }
                            pVar2.d$4();
                            ((i31) pVar2.b).e(str2);
                            os0Var.h = (i31) pVar2.b();
                            iz0 iz0Var3 = i24Var.b;
                            iz0Var3.getClass();
                            bool = Boolean.TRUE;
                            isVar = is.a;
                            i24Var.p = ((Boolean) iz0Var3.a("gads:uncaught_exception_handler", bool, isVar)).booleanValue();
                            if (i24Var.p) {
                                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t32
                                    @Override // java.lang.Thread.UncaughtExceptionHandler
                                    public final void uncaughtException(Thread thread2, Throwable th) {
                                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler2;
                                        i24 i24Var2 = i24Var;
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
                                        uncaughtExceptionHandler.uncaughtException(thread2, th);
                                    }
                                });
                                Thread thread2 = Looper.getMainLooper().getThread();
                                thread2.getClass();
                                thread2.setUncaughtExceptionHandler(new d24(i24Var, thread2.getUncaughtExceptionHandler()));
                            }
                            g10 g10Var2 = dp1Var3.h;
                            iz0Var = dp1Var3.l;
                            g10Var2.getClass();
                            iz0Var.getClass();
                            bcVarA2 = g10Var2.a.a();
                            if (bcVarA2 != null) {
                                iIntValue = ((Bundle) bcVarA2.c).getInt("background_worker_threads", 0);
                            } else {
                                iIntValue = 0;
                            }
                            bcVarA3 = g10Var2.a.a();
                            if (bcVarA3 != null) {
                                iIntValue2 = ((Bundle) bcVarA3.c).getInt("loader_worker_threads", 0);
                            } else {
                                iIntValue2 = 0;
                            }
                            if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                                iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                            } else {
                                iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                            }
                            if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                                iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                            } else {
                                iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                            }
                            ThreadPoolExecutor threadPoolExecutor4 = (ThreadPoolExecutor) g10Var2.e.a;
                            int iMax4 = Math.max(2, Math.min(iIntValue2, Runtime.getRuntime().availableProcessors()));
                            int i9 = g10.l;
                            yn1.d(threadPoolExecutor4, iMax4, iz0Var);
                            ThreadPoolExecutor threadPoolExecutor5 = (ThreadPoolExecutor) g10Var2.b.a;
                            int iMax5 = Math.max(2, Math.min(iIntValue, Runtime.getRuntime().availableProcessors()));
                            int i10 = g10.l;
                            yn1.d(threadPoolExecutor5, iMax5, iz0Var);
                            ThreadPoolExecutor threadPoolExecutor6 = (ThreadPoolExecutor) g10Var2.h.a;
                            int iMax6 = Math.max(2, Math.min(((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue(), Runtime.getRuntime().availableProcessors()));
                            int i11 = g10.l;
                            yn1.d(threadPoolExecutor6, iMax6, iz0Var);
                            ((m14) g10Var2.h.b).b = Integer.valueOf(((Number) iz0Var.a("gads:webview_initialization_thread_priority_offset", 0, isVar2)).intValue());
                            Set set2 = dp1Var3.d;
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                            for (Object obj3 : set2) {
                                if (((hf1) obj3).b) {
                                    arrayList.add(obj3);
                                } else {
                                    arrayList2.add(obj3);
                                }
                            }
                            arrayList3 = new ArrayList(mn.l0(arrayList));
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj4 = arrayList.get(i2);
                                i2++;
                                arrayList3.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj4, dqVar, true ? 1 : 0), 3));
                            }
                            arrayList4 = new ArrayList(mn.l0(arrayList2));
                            size2 = arrayList2.size();
                            i3 = 0;
                            while (i3 < size2) {
                                Object obj5 = arrayList2.get(i3);
                                i3++;
                                arrayList4.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj5, dqVar, i5), 3));
                            }
                            z = false;
                            oo1Var.a = dp1Var3;
                            oo1Var.b = arrayList4;
                            oo1Var.e = 4;
                            objG = cg0.g(arrayList3, oo1Var);
                            if (objG != arVar) {
                                dp1Var = dp1Var3;
                                arrayList5 = arrayList4;
                                iterable = (Iterable) objG;
                                if (iterable instanceof Collection) {
                                    it = iterable.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            oo1Var.a = dp1Var;
                                            oo1Var.b = null;
                                            oo1Var.e = i;
                                            objG = cg0.g(arrayList5, oo1Var);
                                            if (objG != arVar) {
                                                dp1Var2 = dp1Var;
                                                iterable2 = (Iterable) objG;
                                                if (iterable2 instanceof Collection) {
                                                    it3 = iterable2.iterator();
                                                    while (it3.hasNext()) {
                                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                            dp1Var = dp1Var2;
                                                        }
                                                    }
                                                } else {
                                                    it3 = iterable2.iterator();
                                                    while (it3.hasNext()) {
                                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                            dp1Var = dp1Var2;
                                                        }
                                                    }
                                                }
                                                it2 = dp1Var2.f.iterator();
                                                while (it2.hasNext()) {
                                                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                                }
                                                oo1Var.a = null;
                                                oo1Var.b = null;
                                                oo1Var.e = 6;
                                            }
                                            break;
                                        } else if (((defpackage.fi2) it.next()) instanceof m21) {
                                        }
                                    }
                                } else {
                                    it = iterable.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            oo1Var.a = dp1Var;
                                            oo1Var.b = null;
                                            oo1Var.e = i;
                                            objG = cg0.g(arrayList5, oo1Var);
                                            if (objG != arVar) {
                                                dp1Var2 = dp1Var;
                                                iterable2 = (Iterable) objG;
                                                if (iterable2 instanceof Collection) {
                                                    it3 = iterable2.iterator();
                                                    while (it3.hasNext()) {
                                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                            dp1Var = dp1Var2;
                                                        }
                                                    }
                                                } else {
                                                    it3 = iterable2.iterator();
                                                    while (it3.hasNext()) {
                                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                            dp1Var = dp1Var2;
                                                        }
                                                    }
                                                }
                                                it2 = dp1Var2.f.iterator();
                                                while (it2.hasNext()) {
                                                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                                }
                                                oo1Var.a = null;
                                                oo1Var.b = null;
                                                oo1Var.e = 6;
                                            }
                                            break;
                                        } else if (((defpackage.fi2) it.next()) instanceof m21) {
                                        }
                                    }
                                }
                                dp1Var2 = dp1Var;
                                z2 = z;
                                it2 = dp1Var2.f.iterator();
                                while (it2.hasNext()) {
                                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                }
                                oo1Var.a = null;
                                oo1Var.b = null;
                                oo1Var.e = 6;
                            }
                        }
                    }
                    break;
                }
                return arVar;
            case 1:
                dp1Var3 = oo1Var.a;
                ih0.E(objG);
                if (!dp1Var3.B.compareAndSet(false, true)) {
                    cj0Var = dp1Var3.A;
                    oo1Var.a = dp1Var3;
                    oo1Var.e = 2;
                    if (cj0Var.k(oo1Var) != arVar) {
                        i24Var = dp1Var3.j;
                        bcVarA = i24Var.f.a();
                        u24Var = i24Var.d;
                        z11Var = u24Var.h;
                        if (z11Var == null) {
                            th0.U("baseMessage");
                            throw null;
                        }
                        defpackage.pd2 pd2Var3 = (defpackage.pd2) ((f41) z11Var).u();
                        if (bcVarA != null) {
                            i = 5;
                            str = (String) bcVarA.b;
                        } else {
                            i = 5;
                            str = "";
                        }
                        pd2Var3.d$4();
                        ((f41) pd2Var3.b).d(str);
                        u24Var.h = (f41) pd2Var3.b();
                        os0Var = i24Var.e;
                        z11Var2 = os0Var.h;
                        if (z11Var2 == null) {
                            th0.U("baseMessage");
                            throw null;
                        }
                        p pVar3 = (p) ((i31) z11Var2).u();
                        if (bcVarA != null) {
                        }
                        pVar3.d$4();
                        ((i31) pVar3.b).e(str2);
                        os0Var.h = (i31) pVar3.b();
                        iz0 iz0Var4 = i24Var.b;
                        iz0Var4.getClass();
                        bool = Boolean.TRUE;
                        isVar = is.a;
                        i24Var.p = ((Boolean) iz0Var4.a("gads:uncaught_exception_handler", bool, isVar)).booleanValue();
                        if (i24Var.p) {
                            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler3 = Thread.getDefaultUncaughtExceptionHandler();
                            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t32
                                @Override // java.lang.Thread.UncaughtExceptionHandler
                                public final void uncaughtException(Thread thread3, Throwable th) {
                                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler3;
                                    i24 i24Var2 = i24Var;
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
                                    uncaughtExceptionHandler.uncaughtException(thread3, th);
                                }
                            });
                            Thread thread3 = Looper.getMainLooper().getThread();
                            thread3.getClass();
                            thread3.setUncaughtExceptionHandler(new d24(i24Var, thread3.getUncaughtExceptionHandler()));
                        }
                        g10 g10Var3 = dp1Var3.h;
                        iz0Var = dp1Var3.l;
                        g10Var3.getClass();
                        iz0Var.getClass();
                        bcVarA2 = g10Var3.a.a();
                        if (bcVarA2 != null) {
                            iIntValue = ((Bundle) bcVarA2.c).getInt("background_worker_threads", 0);
                        } else {
                            iIntValue = 0;
                        }
                        bcVarA3 = g10Var3.a.a();
                        if (bcVarA3 != null) {
                            iIntValue2 = ((Bundle) bcVarA3.c).getInt("loader_worker_threads", 0);
                        } else {
                            iIntValue2 = 0;
                        }
                        if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                            iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                        } else {
                            iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                        }
                        if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                            iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                        } else {
                            iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                        }
                        ThreadPoolExecutor threadPoolExecutor7 = (ThreadPoolExecutor) g10Var3.e.a;
                        int iMax7 = Math.max(2, Math.min(iIntValue2, Runtime.getRuntime().availableProcessors()));
                        int i12 = g10.l;
                        yn1.d(threadPoolExecutor7, iMax7, iz0Var);
                        ThreadPoolExecutor threadPoolExecutor8 = (ThreadPoolExecutor) g10Var3.b.a;
                        int iMax8 = Math.max(2, Math.min(iIntValue, Runtime.getRuntime().availableProcessors()));
                        int i13 = g10.l;
                        yn1.d(threadPoolExecutor8, iMax8, iz0Var);
                        ThreadPoolExecutor threadPoolExecutor9 = (ThreadPoolExecutor) g10Var3.h.a;
                        int iMax9 = Math.max(2, Math.min(((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue(), Runtime.getRuntime().availableProcessors()));
                        int i14 = g10.l;
                        yn1.d(threadPoolExecutor9, iMax9, iz0Var);
                        ((m14) g10Var3.h.b).b = Integer.valueOf(((Number) iz0Var.a("gads:webview_initialization_thread_priority_offset", 0, isVar2)).intValue());
                        Set set3 = dp1Var3.d;
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        while (r1.hasNext()) {
                            if (((hf1) obj3).b) {
                                arrayList.add(obj3);
                            } else {
                                arrayList2.add(obj3);
                            }
                        }
                        arrayList3 = new ArrayList(mn.l0(arrayList));
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            arrayList3.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj6, dqVar, true ? 1 : 0), 3));
                        }
                        arrayList4 = new ArrayList(mn.l0(arrayList2));
                        size2 = arrayList2.size();
                        i3 = 0;
                        while (i3 < size2) {
                            Object obj7 = arrayList2.get(i3);
                            i3++;
                            arrayList4.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj7, dqVar, i5), 3));
                        }
                        z = false;
                        oo1Var.a = dp1Var3;
                        oo1Var.b = arrayList4;
                        oo1Var.e = 4;
                        objG = cg0.g(arrayList3, oo1Var);
                        if (objG != arVar) {
                            dp1Var = dp1Var3;
                            arrayList5 = arrayList4;
                            iterable = (Iterable) objG;
                            if (iterable instanceof Collection) {
                                it = iterable.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        oo1Var.a = dp1Var;
                                        oo1Var.b = null;
                                        oo1Var.e = i;
                                        objG = cg0.g(arrayList5, oo1Var);
                                        if (objG != arVar) {
                                            dp1Var2 = dp1Var;
                                            iterable2 = (Iterable) objG;
                                            if (iterable2 instanceof Collection) {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            } else {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            }
                                            it2 = dp1Var2.f.iterator();
                                            while (it2.hasNext()) {
                                                f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                            }
                                            oo1Var.a = null;
                                            oo1Var.b = null;
                                            oo1Var.e = 6;
                                        }
                                        break;
                                    } else if (((defpackage.fi2) it.next()) instanceof m21) {
                                    }
                                }
                            } else {
                                it = iterable.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        oo1Var.a = dp1Var;
                                        oo1Var.b = null;
                                        oo1Var.e = i;
                                        objG = cg0.g(arrayList5, oo1Var);
                                        if (objG != arVar) {
                                            dp1Var2 = dp1Var;
                                            iterable2 = (Iterable) objG;
                                            if (iterable2 instanceof Collection) {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            } else {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            }
                                            it2 = dp1Var2.f.iterator();
                                            while (it2.hasNext()) {
                                                f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                            }
                                            oo1Var.a = null;
                                            oo1Var.b = null;
                                            oo1Var.e = 6;
                                        }
                                        break;
                                    } else if (((defpackage.fi2) it.next()) instanceof m21) {
                                    }
                                }
                            }
                            dp1Var2 = dp1Var;
                            z2 = z;
                            it2 = dp1Var2.f.iterator();
                            while (it2.hasNext()) {
                                f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                            }
                            oo1Var.a = null;
                            oo1Var.b = null;
                            oo1Var.e = 6;
                        }
                    }
                    break;
                } else {
                    oo1Var.a = dp1Var3;
                    oo1Var.e = 3;
                    if (dp1Var3.a$1(oo1Var) != arVar) {
                        i24Var = dp1Var3.j;
                        bcVarA = i24Var.f.a();
                        u24Var = i24Var.d;
                        z11Var = u24Var.h;
                        if (z11Var == null) {
                            th0.U("baseMessage");
                            throw null;
                        }
                        defpackage.pd2 pd2Var4 = (defpackage.pd2) ((f41) z11Var).u();
                        if (bcVarA != null) {
                            i = 5;
                            str = (String) bcVarA.b;
                        } else {
                            i = 5;
                            str = "";
                        }
                        pd2Var4.d$4();
                        ((f41) pd2Var4.b).d(str);
                        u24Var.h = (f41) pd2Var4.b();
                        os0Var = i24Var.e;
                        z11Var2 = os0Var.h;
                        if (z11Var2 == null) {
                            th0.U("baseMessage");
                            throw null;
                        }
                        p pVar4 = (p) ((i31) z11Var2).u();
                        if (bcVarA != null) {
                        }
                        pVar4.d$4();
                        ((i31) pVar4.b).e(str2);
                        os0Var.h = (i31) pVar4.b();
                        iz0 iz0Var5 = i24Var.b;
                        iz0Var5.getClass();
                        bool = Boolean.TRUE;
                        isVar = is.a;
                        i24Var.p = ((Boolean) iz0Var5.a("gads:uncaught_exception_handler", bool, isVar)).booleanValue();
                        if (i24Var.p) {
                            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler4 = Thread.getDefaultUncaughtExceptionHandler();
                            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t32
                                @Override // java.lang.Thread.UncaughtExceptionHandler
                                public final void uncaughtException(Thread thread4, Throwable th) {
                                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler4;
                                    i24 i24Var2 = i24Var;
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
                                    uncaughtExceptionHandler.uncaughtException(thread4, th);
                                }
                            });
                            Thread thread4 = Looper.getMainLooper().getThread();
                            thread4.getClass();
                            thread4.setUncaughtExceptionHandler(new d24(i24Var, thread4.getUncaughtExceptionHandler()));
                        }
                        g10 g10Var4 = dp1Var3.h;
                        iz0Var = dp1Var3.l;
                        g10Var4.getClass();
                        iz0Var.getClass();
                        bcVarA2 = g10Var4.a.a();
                        if (bcVarA2 != null) {
                            iIntValue = ((Bundle) bcVarA2.c).getInt("background_worker_threads", 0);
                        } else {
                            iIntValue = 0;
                        }
                        bcVarA3 = g10Var4.a.a();
                        if (bcVarA3 != null) {
                            iIntValue2 = ((Bundle) bcVarA3.c).getInt("loader_worker_threads", 0);
                        } else {
                            iIntValue2 = 0;
                        }
                        if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                            iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                        } else {
                            iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                        }
                        if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                            iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                        } else {
                            iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                        }
                        ThreadPoolExecutor threadPoolExecutor10 = (ThreadPoolExecutor) g10Var4.e.a;
                        int iMax10 = Math.max(2, Math.min(iIntValue2, Runtime.getRuntime().availableProcessors()));
                        int i15 = g10.l;
                        yn1.d(threadPoolExecutor10, iMax10, iz0Var);
                        ThreadPoolExecutor threadPoolExecutor11 = (ThreadPoolExecutor) g10Var4.b.a;
                        int iMax11 = Math.max(2, Math.min(iIntValue, Runtime.getRuntime().availableProcessors()));
                        int i16 = g10.l;
                        yn1.d(threadPoolExecutor11, iMax11, iz0Var);
                        ThreadPoolExecutor threadPoolExecutor12 = (ThreadPoolExecutor) g10Var4.h.a;
                        int iMax12 = Math.max(2, Math.min(((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue(), Runtime.getRuntime().availableProcessors()));
                        int i17 = g10.l;
                        yn1.d(threadPoolExecutor12, iMax12, iz0Var);
                        ((m14) g10Var4.h.b).b = Integer.valueOf(((Number) iz0Var.a("gads:webview_initialization_thread_priority_offset", 0, isVar2)).intValue());
                        Set set4 = dp1Var3.d;
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        while (r1.hasNext()) {
                            if (((hf1) obj3).b) {
                                arrayList.add(obj3);
                            } else {
                                arrayList2.add(obj3);
                            }
                        }
                        arrayList3 = new ArrayList(mn.l0(arrayList));
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj8 = arrayList.get(i2);
                            i2++;
                            arrayList3.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj8, dqVar, true ? 1 : 0), 3));
                        }
                        arrayList4 = new ArrayList(mn.l0(arrayList2));
                        size2 = arrayList2.size();
                        i3 = 0;
                        while (i3 < size2) {
                            Object obj9 = arrayList2.get(i3);
                            i3++;
                            arrayList4.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj9, dqVar, i5), 3));
                        }
                        z = false;
                        oo1Var.a = dp1Var3;
                        oo1Var.b = arrayList4;
                        oo1Var.e = 4;
                        objG = cg0.g(arrayList3, oo1Var);
                        if (objG != arVar) {
                            dp1Var = dp1Var3;
                            arrayList5 = arrayList4;
                            iterable = (Iterable) objG;
                            if (iterable instanceof Collection) {
                                it = iterable.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        oo1Var.a = dp1Var;
                                        oo1Var.b = null;
                                        oo1Var.e = i;
                                        objG = cg0.g(arrayList5, oo1Var);
                                        if (objG != arVar) {
                                            dp1Var2 = dp1Var;
                                            iterable2 = (Iterable) objG;
                                            if (iterable2 instanceof Collection) {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            } else {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            }
                                            it2 = dp1Var2.f.iterator();
                                            while (it2.hasNext()) {
                                                f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                            }
                                            oo1Var.a = null;
                                            oo1Var.b = null;
                                            oo1Var.e = 6;
                                        }
                                        break;
                                    } else if (((defpackage.fi2) it.next()) instanceof m21) {
                                    }
                                }
                            } else {
                                it = iterable.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        oo1Var.a = dp1Var;
                                        oo1Var.b = null;
                                        oo1Var.e = i;
                                        objG = cg0.g(arrayList5, oo1Var);
                                        if (objG != arVar) {
                                            dp1Var2 = dp1Var;
                                            iterable2 = (Iterable) objG;
                                            if (iterable2 instanceof Collection) {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            } else {
                                                it3 = iterable2.iterator();
                                                while (it3.hasNext()) {
                                                    if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                        dp1Var = dp1Var2;
                                                    }
                                                }
                                            }
                                            it2 = dp1Var2.f.iterator();
                                            while (it2.hasNext()) {
                                                f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                            }
                                            oo1Var.a = null;
                                            oo1Var.b = null;
                                            oo1Var.e = 6;
                                        }
                                        break;
                                    } else if (((defpackage.fi2) it.next()) instanceof m21) {
                                    }
                                }
                            }
                            dp1Var2 = dp1Var;
                            z2 = z;
                            it2 = dp1Var2.f.iterator();
                            while (it2.hasNext()) {
                                f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                            }
                            oo1Var.a = null;
                            oo1Var.b = null;
                            oo1Var.e = 6;
                        }
                    }
                    break;
                }
                return arVar;
            case 2:
            case 3:
                dp1Var3 = oo1Var.a;
                ih0.E(objG);
                i24Var = dp1Var3.j;
                bcVarA = i24Var.f.a();
                u24Var = i24Var.d;
                z11Var = u24Var.h;
                if (z11Var == null) {
                    th0.U("baseMessage");
                    throw null;
                }
                defpackage.pd2 pd2Var5 = (defpackage.pd2) ((f41) z11Var).u();
                if (bcVarA != null) {
                    i = 5;
                    str = (String) bcVarA.b;
                } else {
                    i = 5;
                    str = "";
                }
                pd2Var5.d$4();
                ((f41) pd2Var5.b).d(str);
                u24Var.h = (f41) pd2Var5.b();
                os0Var = i24Var.e;
                z11Var2 = os0Var.h;
                if (z11Var2 == null) {
                    th0.U("baseMessage");
                    throw null;
                }
                p pVar5 = (p) ((i31) z11Var2).u();
                if (bcVarA != null) {
                }
                pVar5.d$4();
                ((i31) pVar5.b).e(str2);
                os0Var.h = (i31) pVar5.b();
                iz0 iz0Var6 = i24Var.b;
                iz0Var6.getClass();
                bool = Boolean.TRUE;
                isVar = is.a;
                i24Var.p = ((Boolean) iz0Var6.a("gads:uncaught_exception_handler", bool, isVar)).booleanValue();
                if (i24Var.p) {
                    final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler5 = Thread.getDefaultUncaughtExceptionHandler();
                    Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: t32
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread5, Throwable th) {
                            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler5;
                            i24 i24Var2 = i24Var;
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
                            uncaughtExceptionHandler.uncaughtException(thread5, th);
                        }
                    });
                    Thread thread5 = Looper.getMainLooper().getThread();
                    thread5.getClass();
                    thread5.setUncaughtExceptionHandler(new d24(i24Var, thread5.getUncaughtExceptionHandler()));
                }
                g10 g10Var5 = dp1Var3.h;
                iz0Var = dp1Var3.l;
                g10Var5.getClass();
                iz0Var.getClass();
                bcVarA2 = g10Var5.a.a();
                if (bcVarA2 != null) {
                    iIntValue = ((Bundle) bcVarA2.c).getInt("background_worker_threads", 0);
                } else {
                    iIntValue = 0;
                }
                bcVarA3 = g10Var5.a.a();
                if (bcVarA3 != null) {
                    iIntValue2 = ((Bundle) bcVarA3.c).getInt("loader_worker_threads", 0);
                } else {
                    iIntValue2 = 0;
                }
                if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                    iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                } else {
                    iIntValue = ((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue();
                }
                if (((Boolean) iz0Var.a("gad:enable_custom_thread_pool_configuration", bool, isVar)).booleanValue()) {
                    iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                } else {
                    iIntValue2 = ((Number) iz0Var.a("gad:min_loader_worker_threads", Integer.valueOf(i), isVar2)).intValue();
                }
                ThreadPoolExecutor threadPoolExecutor13 = (ThreadPoolExecutor) g10Var5.e.a;
                int iMax13 = Math.max(2, Math.min(iIntValue2, Runtime.getRuntime().availableProcessors()));
                int i18 = g10.l;
                yn1.d(threadPoolExecutor13, iMax13, iz0Var);
                ThreadPoolExecutor threadPoolExecutor14 = (ThreadPoolExecutor) g10Var5.b.a;
                int iMax14 = Math.max(2, Math.min(iIntValue, Runtime.getRuntime().availableProcessors()));
                int i19 = g10.l;
                yn1.d(threadPoolExecutor14, iMax14, iz0Var);
                ThreadPoolExecutor threadPoolExecutor15 = (ThreadPoolExecutor) g10Var5.h.a;
                int iMax15 = Math.max(2, Math.min(((Number) iz0Var.a("gad:min_background_worker_threads", 10, isVar2)).intValue(), Runtime.getRuntime().availableProcessors()));
                int i110 = g10.l;
                yn1.d(threadPoolExecutor15, iMax15, iz0Var);
                ((m14) g10Var5.h.b).b = Integer.valueOf(((Number) iz0Var.a("gads:webview_initialization_thread_priority_offset", 0, isVar2)).intValue());
                Set set5 = dp1Var3.d;
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (((hf1) obj3).b) {
                        arrayList.add(obj3);
                    } else {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList(mn.l0(arrayList));
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj10 = arrayList.get(i2);
                    i2++;
                    arrayList3.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj10, dqVar, true ? 1 : 0), 3));
                }
                arrayList4 = new ArrayList(mn.l0(arrayList2));
                size2 = arrayList2.size();
                i3 = 0;
                while (i3 < size2) {
                    Object obj11 = arrayList2.get(i3);
                    i3++;
                    arrayList4.add(bw1.f(dp1Var3.b, null, new qo1((hf1) obj11, dqVar, i5), 3));
                }
                z = false;
                oo1Var.a = dp1Var3;
                oo1Var.b = arrayList4;
                oo1Var.e = 4;
                objG = cg0.g(arrayList3, oo1Var);
                if (objG != arVar) {
                    dp1Var = dp1Var3;
                    arrayList5 = arrayList4;
                    iterable = (Iterable) objG;
                    if (iterable instanceof Collection) {
                        it = iterable.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                oo1Var.a = dp1Var;
                                oo1Var.b = null;
                                oo1Var.e = i;
                                objG = cg0.g(arrayList5, oo1Var);
                                if (objG != arVar) {
                                    dp1Var2 = dp1Var;
                                    iterable2 = (Iterable) objG;
                                    if (iterable2 instanceof Collection) {
                                        it3 = iterable2.iterator();
                                        while (it3.hasNext()) {
                                            if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                dp1Var = dp1Var2;
                                            }
                                        }
                                    } else {
                                        it3 = iterable2.iterator();
                                        while (it3.hasNext()) {
                                            if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                dp1Var = dp1Var2;
                                            }
                                        }
                                    }
                                    it2 = dp1Var2.f.iterator();
                                    while (it2.hasNext()) {
                                        f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                    }
                                    oo1Var.a = null;
                                    oo1Var.b = null;
                                    oo1Var.e = 6;
                                }
                                break;
                            } else if (((defpackage.fi2) it.next()) instanceof m21) {
                            }
                        }
                    } else {
                        it = iterable.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                oo1Var.a = dp1Var;
                                oo1Var.b = null;
                                oo1Var.e = i;
                                objG = cg0.g(arrayList5, oo1Var);
                                if (objG != arVar) {
                                    dp1Var2 = dp1Var;
                                    iterable2 = (Iterable) objG;
                                    if (iterable2 instanceof Collection) {
                                        it3 = iterable2.iterator();
                                        while (it3.hasNext()) {
                                            if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                dp1Var = dp1Var2;
                                            }
                                        }
                                    } else {
                                        it3 = iterable2.iterator();
                                        while (it3.hasNext()) {
                                            if (((defpackage.fi2) it3.next()) instanceof m21) {
                                                dp1Var = dp1Var2;
                                            }
                                        }
                                    }
                                    it2 = dp1Var2.f.iterator();
                                    while (it2.hasNext()) {
                                        f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                    }
                                    oo1Var.a = null;
                                    oo1Var.b = null;
                                    oo1Var.e = 6;
                                }
                                break;
                            } else if (((defpackage.fi2) it.next()) instanceof m21) {
                            }
                        }
                    }
                    dp1Var2 = dp1Var;
                    z2 = z;
                    it2 = dp1Var2.f.iterator();
                    while (it2.hasNext()) {
                        f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                    }
                    oo1Var.a = null;
                    oo1Var.b = null;
                    oo1Var.e = 6;
                    break;
                }
                return arVar;
            case 4:
                arrayList5 = oo1Var.b;
                dp1Var = oo1Var.a;
                ih0.E(objG);
                z = false;
                i = 5;
                iterable = (Iterable) objG;
                if (iterable instanceof Collection) {
                    it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            oo1Var.a = dp1Var;
                            oo1Var.b = null;
                            oo1Var.e = i;
                            objG = cg0.g(arrayList5, oo1Var);
                            if (objG != arVar) {
                                dp1Var2 = dp1Var;
                                iterable2 = (Iterable) objG;
                                if (iterable2 instanceof Collection) {
                                    it3 = iterable2.iterator();
                                    while (it3.hasNext()) {
                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                            dp1Var = dp1Var2;
                                        }
                                    }
                                } else {
                                    it3 = iterable2.iterator();
                                    while (it3.hasNext()) {
                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                            dp1Var = dp1Var2;
                                        }
                                    }
                                }
                                it2 = dp1Var2.f.iterator();
                                while (it2.hasNext()) {
                                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                }
                                oo1Var.a = null;
                                oo1Var.b = null;
                                oo1Var.e = 6;
                                break;
                            }
                            return arVar;
                        }
                        if (((defpackage.fi2) it.next()) instanceof m21) {
                        }
                    }
                } else {
                    it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            oo1Var.a = dp1Var;
                            oo1Var.b = null;
                            oo1Var.e = i;
                            objG = cg0.g(arrayList5, oo1Var);
                            if (objG != arVar) {
                                dp1Var2 = dp1Var;
                                iterable2 = (Iterable) objG;
                                if (iterable2 instanceof Collection) {
                                    it3 = iterable2.iterator();
                                    while (it3.hasNext()) {
                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                            dp1Var = dp1Var2;
                                        }
                                    }
                                } else {
                                    it3 = iterable2.iterator();
                                    while (it3.hasNext()) {
                                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                                            dp1Var = dp1Var2;
                                        }
                                    }
                                }
                                it2 = dp1Var2.f.iterator();
                                while (it2.hasNext()) {
                                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                                }
                                oo1Var.a = null;
                                oo1Var.b = null;
                                oo1Var.e = 6;
                                break;
                            }
                            return arVar;
                        }
                        if (((defpackage.fi2) it.next()) instanceof m21) {
                        }
                    }
                }
                dp1Var2 = dp1Var;
                z2 = z;
                it2 = dp1Var2.f.iterator();
                while (it2.hasNext()) {
                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                }
                oo1Var.a = null;
                oo1Var.b = null;
                oo1Var.e = 6;
                break;
            case 5:
                dp1Var2 = oo1Var.a;
                ih0.E(objG);
                z = false;
                iterable2 = (Iterable) objG;
                if (iterable2 instanceof Collection) {
                    it3 = iterable2.iterator();
                    while (it3.hasNext()) {
                        if (((defpackage.fi2) it3.next()) instanceof m21) {
                            dp1Var = dp1Var2;
                            dp1Var2 = dp1Var;
                            z2 = z;
                        }
                    }
                } else {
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
                    f34.a(dp1Var2.b, (defpackage.xh1) null, new defpackage.kw1((defpackage.z52) it2.next(), dqVar, 16), 3);
                }
                oo1Var.a = null;
                oo1Var.b = null;
                oo1Var.e = 6;
                break;
            case 6:
                ih0.E(objG);
                return defpackage.mo1.a;
            default:
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be A[Catch: all -> 0x00da, PHI: r1 r12 r13
      0x00be: PHI (r1v20 ads_mobile_sdk.z14) = (r1v30 ads_mobile_sdk.z14), (r1v31 ads_mobile_sdk.z14) binds: [B:47:0x00bb, B:34:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r12v18 ??) = (r12v32 ??), (r12v22 ??) binds: [B:47:0x00bb, B:34:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r13v22 java.io.Closeable) = (r13v32 java.io.Closeable), (r13v26 java.io.Closeable) binds: [B:47:0x00bb, B:34:0x0075] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x00da, blocks: (B:56:0x00dc, B:49:0x00be, B:51:0x00c6, B:46:0x00af), top: B:115:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6 A[Catch: all -> 0x00da, TryCatch #6 {all -> 0x00da, blocks: (B:56:0x00dc, B:49:0x00be, B:51:0x00c6, B:46:0x00af), top: B:115:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc A[Catch: all -> 0x00da, PHI: r1 r12 r13
      0x00dc: PHI (r1v19 ads_mobile_sdk.z14) = (r1v32 ads_mobile_sdk.z14), (r1v33 ads_mobile_sdk.z14), (r1v34 ads_mobile_sdk.z14) binds: [B:50:0x00c4, B:52:0x00d7, B:29:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r12v16 ??) = (r12v33 ??), (r12v34 ??), (r12v24 ??) binds: [B:50:0x00c4, B:52:0x00d7, B:29:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r13v21 java.io.Closeable) = (r13v33 java.io.Closeable), (r13v34 java.io.Closeable), (r13v27 java.io.Closeable) binds: [B:50:0x00c4, B:52:0x00d7, B:29:0x0062] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {all -> 0x00da, blocks: (B:56:0x00dc, B:49:0x00be, B:51:0x00c6, B:46:0x00af), top: B:115:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #8 {all -> 0x003b, blocks: (B:16:0x0036, B:64:0x011f, B:66:0x0125), top: B:118:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0143 A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0147 A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:0x0155 A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0159 A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x015d A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x015e A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0164 A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x016c A[Catch: all -> 0x014f, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0174 A[Catch: all -> 0x014f, TRY_LEAVE, TryCatch #9 {all -> 0x014f, blocks: (B:74:0x013c, B:76:0x0143, B:78:0x0147, B:80:0x014b, B:83:0x0151, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:90:0x015e, B:91:0x0163, B:92:0x0164, B:93:0x016b, B:94:0x016c, B:95:0x0173, B:96:0x0174), top: B:120:0x013c, outer: #7 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r12v0, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v16, types: [ads_mobile_sdk.dp1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v18, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v19, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v8, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [ads_mobile_sdk.dp1] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final Object a$1(defpackage.eq eqVar) throws Throwable {
        so1 so1Var;
        ?? r1;
        z14 z14Var;
        Closeable closeable;
        ?? r12;
        Closeable closeable2;
        ?? r3;
        z14 z14Var2;
        ?? r13;
        Throwable th;
        Closeable closeable3;
        z14 z14Var3;
        ?? r0;
        defpackage.fi2 fi2Var;
        s32 s32Var;
        Closeable closeable4;
        ?? r14;
        z14 z14Var4;
        boolean zT;
        ko koVar;
        Object objC;
        if (eqVar instanceof so1) {
            so1Var = (so1) eqVar;
            int i = so1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                so1Var.g = i - Integer.MIN_VALUE;
            } else {
                so1Var = new so1(this, eqVar);
            }
        } else {
            so1Var = new so1(this, eqVar);
        }
        Object objV = so1Var.e;
        int i2 = so1Var.g;
        dq dqVar = null;
        defpackage.ar arVar = defpackage.ar.a;
        if (i2 != 0) {
            if (i2 == 1) {
                Closeable closeable5 = so1Var.c;
                z14 z14Var5 = so1Var.b;
                dp1 dp1Var = so1Var.a;
                try {
                    ih0.E(objV);
                    closeable = closeable5;
                    r12 = dp1Var;
                    z14Var = z14Var5;
                    try {
                        so1Var.a = r12;
                        so1Var.b = z14Var;
                        so1Var.c = closeable;
                        so1Var.g = 2;
                        objC = r12.c(so1Var);
                        z14Var4 = z14Var;
                        r14 = r12;
                        closeable4 = closeable;
                        if (objC == arVar) {
                            zT = r14.l.T();
                            z14Var = z14Var4;
                            r12 = r14;
                            closeable = closeable4;
                            if (zT) {
                                koVar = r14.u;
                                so1Var.a = r14;
                                so1Var.b = z14Var4;
                                so1Var.c = closeable4;
                                so1Var.g = 3;
                                koVar.getClass();
                                z14Var = z14Var4;
                                r12 = r14;
                                closeable = closeable4;
                                if (ko.a(koVar, so1Var) != arVar) {
                                    f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                                    r12.l.getClass();
                                    s32Var = r12.k;
                                    so1Var.a = r12;
                                    so1Var.b = z14Var;
                                    so1Var.c = closeable;
                                    so1Var.g = 4;
                                    if (s32Var.a(so1Var) != arVar) {
                                        r3 = r12;
                                        closeable2 = closeable;
                                        z14Var2 = z14Var;
                                        r3.j.a(r3.b);
                                        nk nkVar = (nk) r3.w.get();
                                        so1Var.a = r3;
                                        so1Var.b = z14Var2;
                                        so1Var.c = closeable2;
                                        so1Var.g = 5;
                                        objV = nkVar.v(so1Var);
                                        if (objV != arVar) {
                                            r0 = r3;
                                            z14Var3 = z14Var2;
                                            closeable3 = closeable2;
                                            fi2Var = (defpackage.fi2) objV;
                                            if (fi2Var instanceof m21) {
                                                f34.a((m21) fi2Var, false);
                                            }
                                            defpackage.lo2.g(closeable3, null);
                                            r0.A.U();
                                            return defpackage.mo1.a;
                                        }
                                    }
                                }
                            } else {
                                f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                                r12.l.getClass();
                                s32Var = r12.k;
                                so1Var.a = r12;
                                so1Var.b = z14Var;
                                so1Var.c = closeable;
                                so1Var.g = 4;
                                if (s32Var.a(so1Var) != arVar) {
                                    r3 = r12;
                                    closeable2 = closeable;
                                    z14Var2 = z14Var;
                                    r3.j.a(r3.b);
                                    nk nkVar2 = (nk) r3.w.get();
                                    so1Var.a = r3;
                                    so1Var.b = z14Var2;
                                    so1Var.c = closeable2;
                                    so1Var.g = 5;
                                    objV = nkVar2.v(so1Var);
                                    if (objV != arVar) {
                                        r0 = r3;
                                        z14Var3 = z14Var2;
                                        closeable3 = closeable2;
                                        fi2Var = (defpackage.fi2) objV;
                                        if (fi2Var instanceof m21) {
                                            f34.a((m21) fi2Var, false);
                                        }
                                        defpackage.lo2.g(closeable3, null);
                                        r0.A.U();
                                        return defpackage.mo1.a;
                                    }
                                }
                            }
                        }
                        return arVar;
                    } catch (Throwable th2) {
                        th = th2;
                        r1 = z14Var;
                        this = r12;
                        r13 = closeable;
                        r1.b(th);
                        if (th instanceof de2) {
                            throw th;
                        }
                        if (!(th instanceof tk1)) {
                            r1.a(th);
                        }
                        if (th instanceof tk1) {
                            throw new n41(th);
                        }
                        if (th instanceof CancellationException) {
                            throw new a21(th);
                        }
                        if (th instanceof a31) {
                            throw th;
                        }
                        throw new f21(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r13 = closeable5;
                    this = dp1Var;
                    r1 = z14Var5;
                    r1.b(th);
                    if (th instanceof de2) {
                        throw th;
                    }
                    if (!(th instanceof tk1)) {
                        r1.a(th);
                    }
                    if (th instanceof tk1) {
                        throw new n41(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new a21(th);
                    }
                    if (th instanceof a31) {
                        throw th;
                    }
                    throw new f21(th);
                }
            }
            try {
                if (i2 == 2) {
                    Closeable closeable6 = so1Var.c;
                    z14 z14Var6 = so1Var.b;
                    dp1 dp1Var2 = so1Var.a;
                    ih0.E(objV);
                    closeable4 = closeable6;
                    r14 = dp1Var2;
                    z14Var4 = z14Var6;
                    zT = r14.l.T();
                    z14Var = z14Var4;
                    r12 = r14;
                    closeable = closeable4;
                    if (zT) {
                        koVar = r14.u;
                        so1Var.a = r14;
                        so1Var.b = z14Var4;
                        so1Var.c = closeable4;
                        so1Var.g = 3;
                        koVar.getClass();
                        z14Var = z14Var4;
                        r12 = r14;
                        closeable = closeable4;
                        if (ko.a(koVar, so1Var) != arVar) {
                            f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                            r12.l.getClass();
                            s32Var = r12.k;
                            so1Var.a = r12;
                            so1Var.b = z14Var;
                            so1Var.c = closeable;
                            so1Var.g = 4;
                            if (s32Var.a(so1Var) != arVar) {
                                r3 = r12;
                                closeable2 = closeable;
                                z14Var2 = z14Var;
                                r3.j.a(r3.b);
                                nk nkVar3 = (nk) r3.w.get();
                                so1Var.a = r3;
                                so1Var.b = z14Var2;
                                so1Var.c = closeable2;
                                so1Var.g = 5;
                                objV = nkVar3.v(so1Var);
                                if (objV != arVar) {
                                    r0 = r3;
                                    z14Var3 = z14Var2;
                                    closeable3 = closeable2;
                                    fi2Var = (defpackage.fi2) objV;
                                    if (fi2Var instanceof m21) {
                                        f34.a((m21) fi2Var, false);
                                    }
                                    defpackage.lo2.g(closeable3, null);
                                    r0.A.U();
                                    return defpackage.mo1.a;
                                }
                            }
                        }
                    } else {
                        f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                        r12.l.getClass();
                        s32Var = r12.k;
                        so1Var.a = r12;
                        so1Var.b = z14Var;
                        so1Var.c = closeable;
                        so1Var.g = 4;
                        if (s32Var.a(so1Var) != arVar) {
                            r3 = r12;
                            closeable2 = closeable;
                            z14Var2 = z14Var;
                            r3.j.a(r3.b);
                            nk nkVar4 = (nk) r3.w.get();
                            so1Var.a = r3;
                            so1Var.b = z14Var2;
                            so1Var.c = closeable2;
                            so1Var.g = 5;
                            objV = nkVar4.v(so1Var);
                            if (objV != arVar) {
                                r0 = r3;
                                z14Var3 = z14Var2;
                                closeable3 = closeable2;
                                fi2Var = (defpackage.fi2) objV;
                                if (fi2Var instanceof m21) {
                                    f34.a((m21) fi2Var, false);
                                }
                                defpackage.lo2.g(closeable3, null);
                                r0.A.U();
                                return defpackage.mo1.a;
                            }
                        }
                    }
                    return arVar;
                }
                if (i2 == 3) {
                    Closeable closeable7 = so1Var.c;
                    z14 z14Var7 = so1Var.b;
                    dp1 dp1Var3 = so1Var.a;
                    ih0.E(objV);
                    closeable = closeable7;
                    r12 = dp1Var3;
                    z14Var = z14Var7;
                    f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                    r12.l.getClass();
                    s32Var = r12.k;
                    so1Var.a = r12;
                    so1Var.b = z14Var;
                    so1Var.c = closeable;
                    so1Var.g = 4;
                    if (s32Var.a(so1Var) != arVar) {
                        r3 = r12;
                        closeable2 = closeable;
                        z14Var2 = z14Var;
                        r3.j.a(r3.b);
                        nk nkVar5 = (nk) r3.w.get();
                        so1Var.a = r3;
                        so1Var.b = z14Var2;
                        so1Var.c = closeable2;
                        so1Var.g = 5;
                        objV = nkVar5.v(so1Var);
                        if (objV != arVar) {
                            r0 = r3;
                            z14Var3 = z14Var2;
                            closeable3 = closeable2;
                            fi2Var = (defpackage.fi2) objV;
                            if (fi2Var instanceof m21) {
                                f34.a((m21) fi2Var, false);
                            }
                            defpackage.lo2.g(closeable3, null);
                            r0.A.U();
                            return defpackage.mo1.a;
                        }
                    }
                    return arVar;
                }
                if (i2 == 4) {
                    closeable2 = so1Var.c;
                    z14Var2 = so1Var.b;
                    r3 = so1Var.a;
                    try {
                        ih0.E(objV);
                        z14Var2 = z14Var2;
                        r3 = r3;
                        closeable2 = closeable2;
                        r3.j.a(r3.b);
                        nk nkVar6 = (nk) r3.w.get();
                        so1Var.a = r3;
                        so1Var.b = z14Var2;
                        so1Var.c = closeable2;
                        so1Var.g = 5;
                        objV = nkVar6.v(so1Var);
                        if (objV != arVar) {
                            r0 = r3;
                            z14Var3 = z14Var2;
                            closeable3 = closeable2;
                            fi2Var = (defpackage.fi2) objV;
                            if (fi2Var instanceof m21) {
                                f34.a((m21) fi2Var, false);
                            }
                            defpackage.lo2.g(closeable3, null);
                            r0.A.U();
                            return defpackage.mo1.a;
                        }
                        return arVar;
                    } catch (Throwable th4) {
                        th = th4;
                        r13 = closeable2;
                        this = r3;
                        r1 = z14Var2;
                        r1.b(th);
                        if (th instanceof de2) {
                            throw th;
                        }
                        if (!(th instanceof tk1)) {
                            r1.a(th);
                        }
                        if (th instanceof tk1) {
                            throw new n41(th);
                        }
                        if (th instanceof CancellationException) {
                            throw new a21(th);
                        }
                        if (th instanceof a31) {
                            throw th;
                        }
                        throw new f21(th);
                    }
                }
                if (i2 != 5) {
                    cw1.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable3 = so1Var.c;
                z14Var3 = so1Var.b;
                r0 = so1Var.a;
                try {
                    ih0.E(objV);
                    r0 = r0;
                    z14Var3 = z14Var3;
                    closeable3 = closeable3;
                    fi2Var = (defpackage.fi2) objV;
                    if (fi2Var instanceof m21) {
                        f34.a((m21) fi2Var, false);
                    }
                    try {
                        defpackage.lo2.g(closeable3, null);
                        r0.A.U();
                        return defpackage.mo1.a;
                    } catch (Throwable th5) {
                        th = th5;
                        this = r0;
                    }
                } catch (Throwable th6) {
                    r13 = closeable3;
                    this = r0;
                    th = th6;
                    r1 = z14Var3;
                    r1.b(th);
                    if (th instanceof de2) {
                        throw th;
                    }
                    if (!(th instanceof tk1)) {
                        r1.a(th);
                    }
                    if (th instanceof tk1) {
                        throw new n41(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new a21(th);
                    }
                    if (th instanceof a31) {
                        throw th;
                    }
                    throw new f21(th);
                }
            } catch (Throwable th7) {
                th = th7;
                r13 = this;
                this = 2;
                r1 = i2;
                r1.b(th);
                if (th instanceof de2) {
                    throw th;
                }
                if (!(th instanceof tk1)) {
                    r1.a(th);
                }
                if (th instanceof tk1) {
                    throw new n41(th);
                }
                if (th instanceof CancellationException) {
                    throw new a21(th);
                }
                if (th instanceof a31) {
                    throw th;
                }
                throw new f21(th);
            }
            try {
                r1.b(th);
                if (th instanceof de2) {
                    throw th;
                }
                if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                    r1.a(th);
                }
                if (th instanceof tk1) {
                    throw new n41(th);
                }
                if (th instanceof CancellationException) {
                    throw new a21(th);
                }
                if (th instanceof a31) {
                    throw th;
                }
                throw new f21(th);
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    defpackage.lo2.g(r13, th8);
                    throw th9;
                }
            }
        }
        ih0.E(objV);
        try {
            z14 z14VarA = p24.a(w31.d, p10.a, true);
            try {
                iz0 iz0Var = this.l;
                pq pqVar = this.c;
                defpackage.zq zqVar = this.b;
                so1Var.a = this;
                so1Var.b = z14VarA;
                so1Var.c = z14VarA;
                so1Var.g = 1;
                iz0Var.getClass();
                if (iz0.a(iz0Var, pqVar, zqVar, so1Var) != arVar) {
                    z14Var = z14VarA;
                    this = this;
                    closeable = z14VarA;
                    so1Var.a = r12;
                    so1Var.b = z14Var;
                    so1Var.c = closeable;
                    so1Var.g = 2;
                    objC = r12.c(so1Var);
                    z14Var4 = z14Var;
                    r14 = r12;
                    closeable4 = closeable;
                    if (objC == arVar) {
                        zT = r14.l.T();
                        z14Var = z14Var4;
                        r12 = r14;
                        closeable = closeable4;
                        if (zT) {
                            koVar = r14.u;
                            so1Var.a = r14;
                            so1Var.b = z14Var4;
                            so1Var.c = closeable4;
                            so1Var.g = 3;
                            koVar.getClass();
                            z14Var = z14Var4;
                            r12 = r14;
                            closeable = closeable4;
                            if (ko.a(koVar, so1Var) != arVar) {
                                f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                                r12.l.getClass();
                                s32Var = r12.k;
                                so1Var.a = r12;
                                so1Var.b = z14Var;
                                so1Var.c = closeable;
                                so1Var.g = 4;
                                if (s32Var.a(so1Var) != arVar) {
                                    r3 = r12;
                                    closeable2 = closeable;
                                    z14Var2 = z14Var;
                                    r3.j.a(r3.b);
                                    nk nkVar7 = (nk) r3.w.get();
                                    so1Var.a = r3;
                                    so1Var.b = z14Var2;
                                    so1Var.c = closeable2;
                                    so1Var.g = 5;
                                    objV = nkVar7.v(so1Var);
                                    if (objV != arVar) {
                                        r0 = r3;
                                        z14Var3 = z14Var2;
                                        closeable3 = closeable2;
                                        fi2Var = (defpackage.fi2) objV;
                                        if (fi2Var instanceof m21) {
                                            f34.a((m21) fi2Var, false);
                                        }
                                        defpackage.lo2.g(closeable3, null);
                                        r0.A.U();
                                        return defpackage.mo1.a;
                                    }
                                }
                            }
                        } else {
                            f34.a(r12.b, (defpackage.xh1) null, new defpackage.kw1(r12, dqVar, 23), 3);
                            r12.l.getClass();
                            s32Var = r12.k;
                            so1Var.a = r12;
                            so1Var.b = z14Var;
                            so1Var.c = closeable;
                            so1Var.g = 4;
                            if (s32Var.a(so1Var) != arVar) {
                                r3 = r12;
                                closeable2 = closeable;
                                z14Var2 = z14Var;
                                r3.j.a(r3.b);
                                nk nkVar8 = (nk) r3.w.get();
                                so1Var.a = r3;
                                so1Var.b = z14Var2;
                                so1Var.c = closeable2;
                                so1Var.g = 5;
                                objV = nkVar8.v(so1Var);
                                if (objV != arVar) {
                                    r0 = r3;
                                    z14Var3 = z14Var2;
                                    closeable3 = closeable2;
                                    fi2Var = (defpackage.fi2) objV;
                                    if (fi2Var instanceof m21) {
                                        f34.a((m21) fi2Var, false);
                                    }
                                    defpackage.lo2.g(closeable3, null);
                                    r0.A.U();
                                    return defpackage.mo1.a;
                                }
                            }
                        }
                    }
                }
                return arVar;
            } catch (Throwable th10) {
                th = th10;
                r1 = z14VarA;
                this = this;
                r13 = z14VarA;
                r1.b(th);
                if (th instanceof de2) {
                    throw th;
                }
                if (!(th instanceof tk1)) {
                    r1.a(th);
                }
                if (th instanceof tk1) {
                    throw new n41(th);
                }
                if (th instanceof CancellationException) {
                    throw new a21(th);
                }
                if (th instanceof a31) {
                    throw th;
                }
                throw new f21(th);
            }
        } catch (Throwable th11) {
            th = th11;
        }
        this.A.U();
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, defpackage.eq eqVar) throws Throwable {
        wo1 wo1Var;
        nw0 nw0Var;
        nw0 nw0Var2;
        ff ffVarB;
        dp1 dp1Var;
        if (eqVar instanceof wo1) {
            wo1Var = (wo1) eqVar;
            int i = wo1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                wo1Var.f = i - Integer.MIN_VALUE;
            } else {
                wo1Var = new wo1(this, eqVar);
            }
        } else {
            wo1Var = new wo1(this, eqVar);
        }
        Object obj = wo1Var.d;
        int i2 = wo1Var.f;
        dq dqVar = null;
        defpackage.ar arVar = defpackage.ar.a;
        try {
            if (i2 == 0) {
                ih0.E(obj);
                wo1Var.a = this;
                nw0Var = this.x;
                wo1Var.b = nw0Var;
                wo1Var.c = z;
                wo1Var.f = 1;
                if (nw0Var.c(wo1Var) != arVar) {
                }
                return arVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    cw1.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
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
            z = wo1Var.c;
            nw0 nw0Var3 = wo1Var.b;
            dp1 dp1Var2 = wo1Var.a;
            ih0.E(obj);
            nw0Var = nw0Var3;
            this = dp1Var2;
            this.y = 3;
            int i3 = qy.d;
            this.m.getClass();
            long jH = qy.h(b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS), this.E);
            this.z.U();
            int iE = (int) qy.e(jH);
            eg egVar = this.i;
            if (z) {
                List list = eg.A;
                ffVarB = ku2.b(o5.c, "The Google Mobile Ads SDK has successfully initialized.", iE);
            } else {
                List list2 = eg.A;
                ffVarB = ku2.b(o5.e, "The Google Mobile Ads SDK has failed to initialize. Ad loading may be impacted.", iE);
            }
            wo1Var.a = this;
            wo1Var.b = nw0Var;
            wo1Var.f = 2;
            egVar.getClass();
            if (eg.a(egVar, ffVarB, wo1Var) != arVar) {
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
        } catch (Throwable th2) {
            th = th2;
            nw0Var2 = nw0Var;
            nw0Var2.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(defpackage.eq eqVar) throws Throwable {
        ap1 ap1Var;
        if (eqVar instanceof ap1) {
            ap1Var = (ap1) eqVar;
            int i = ap1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ap1Var.d = i - Integer.MIN_VALUE;
            } else {
                ap1Var = new ap1(this, eqVar);
            }
        } else {
            ap1Var = new ap1(this, eqVar);
        }
        Object objC = ap1Var.b;
        int i2 = ap1Var.d;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        defpackage.ar arVar = defpackage.ar.a;
        if (i2 == 0) {
            ih0.E(objC);
            ap1Var.a = this;
            ap1Var.d = 1;
            ko koVar = this.u;
            koVar.getClass();
            objC = ko.c(koVar, ap1Var);
            if (objC != arVar) {
            }
            return arVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ih0.E(objC);
                return mo1Var;
            }
            cw1.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = ap1Var.a;
        ih0.E(objC);
        if (((Boolean) objC).booleanValue()) {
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

    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:29:0x006f, B:31:0x0075, B:34:0x0089, B:24:0x0059, B:28:0x0061), top: B:39:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:29:0x006f->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5, types: [nw0] */
    public final Object b(defpackage.eq eqVar) throws Throwable {
        vo1 vo1Var;
        nw0 nw0Var;
        dp1 dp1Var;
        Iterator it;
        if (eqVar instanceof vo1) {
            vo1Var = (vo1) eqVar;
            int i = vo1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo1Var.f = i - Integer.MIN_VALUE;
            } else {
                vo1Var = new vo1(this, eqVar);
            }
        } else {
            vo1Var = new vo1(this, eqVar);
        }
        Object obj = vo1Var.d;
        nw0 nw0Var2 = vo1Var.f;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        defpackage.ar arVar = defpackage.ar.a;
        try {
            if (nw0Var2 == 0) {
                ih0.E(obj);
                vo1Var.a = this;
                nw0 nw0Var3 = this.C;
                vo1Var.b = nw0Var3;
                vo1Var.f = 1;
                if (nw0Var3.c(vo1Var) != arVar) {
                    nw0Var = nw0Var3;
                }
                return arVar;
            }
            if (nw0Var2 == 1) {
                nw0 nw0Var4 = vo1Var.b;
                dp1 dp1Var2 = vo1Var.a;
                ih0.E(obj);
                nw0Var = nw0Var4;
                this = dp1Var2;
            } else {
                if (nw0Var2 != 2) {
                    cw1.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = vo1Var.c;
                nw0 nw0Var5 = vo1Var.b;
                dp1Var = vo1Var.a;
                ih0.E(obj);
                nw0Var2 = nw0Var5;
            }
            while (it.hasNext()) {
                k92 k92Var = (k92) it.next();
                vo1Var.a = dp1Var;
                vo1Var.b = nw0Var2;
                vo1Var.c = it;
                vo1Var.f = 2;
                k92Var.a();
                if (mo1Var == arVar) {
                    return arVar;
                }
            }
            dp1Var.D = true;
            nw0Var2.e(null);
            return mo1Var;
            if (this.D) {
                nw0Var.e(null);
                return mo1Var;
            }
            dp1Var = this;
            it = ((Set) this.e.get()).iterator();
            nw0Var2 = nw0Var;
            while (it.hasNext()) {
                k92 k92Var2 = (k92) it.next();
                vo1Var.a = dp1Var;
                vo1Var.b = nw0Var2;
                vo1Var.c = it;
                vo1Var.f = 2;
                k92Var2.a();
                if (mo1Var == arVar) {
                    return arVar;
                }
            }
            dp1Var.D = true;
            nw0Var2.e(null);
            return mo1Var;
        } catch (Throwable th) {
            nw0Var2.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01cb A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01cf A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01d3 A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01d4 A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01da A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e2 A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea A[Catch: all -> 0x01c4, TRY_LEAVE, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:127:0x0205 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x015a A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016d A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0171 A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0175 A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0176 A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x017c A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0184 A[Catch: all -> 0x0166, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x018c A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #5 {all -> 0x0166, blocks: (B:61:0x0153, B:63:0x015a, B:65:0x015e, B:67:0x0162, B:70:0x0169, B:72:0x016d, B:74:0x0171, B:76:0x0175, B:77:0x0176, B:78:0x017b, B:79:0x017c, B:80:0x0183, B:81:0x0184, B:82:0x018b, B:83:0x018c), top: B:138:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0193  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8 A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:97:0x01b1, B:99:0x01b8, B:101:0x01bc, B:103:0x01c0, B:106:0x01c7, B:108:0x01cb, B:110:0x01cf, B:112:0x01d3, B:113:0x01d4, B:114:0x01d9, B:115:0x01da, B:116:0x01e1, B:117:0x01e2, B:118:0x01e9, B:119:0x01ea), top: B:136:0x01b1 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, nw0] */
    public final Object a(o71 o71Var, defpackage.eq eqVar) throws Throwable {
        mo1 mo1Var;
        nw0 nw0Var;
        o71 o71Var2;
        dp1 dp1Var;
        defpackage.h51 h51Var;
        cj0 cj0Var;
        jd3 jd3Var;
        w31 w31Var;
        p10 p10Var;
        s24 s24Var;
        z14 z14VarA;
        z14 z14Var;
        Closeable closeable;
        dz2 dz2VarA;
        z14 z14Var2;
        Closeable closeable2;
        defpackage.mo1 mo1Var2 = defpackage.mo1.a;
        if (eqVar instanceof mo1) {
            mo1Var = (mo1) eqVar;
            int i = mo1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                mo1Var.g = i - Integer.MIN_VALUE;
            } else {
                mo1Var = new mo1(this, eqVar);
            }
        } else {
            mo1Var = new mo1(this, eqVar);
        }
        Object obj = mo1Var.e;
        defpackage.ar arVar = defpackage.ar.a;
        ?? r5 = mo1Var.g;
        int i2 = 0;
        dq dqVar = null;
        try {
            if (r5 == 0) {
                ih0.E(obj);
                defpackage.h51 h51Var2 = new defpackage.h51();
                nw0Var = this.x;
                mo1Var.a = this;
                o71Var2 = o71Var;
                mo1Var.b = o71Var2;
                mo1Var.c = h51Var2;
                mo1Var.d = nw0Var;
                mo1Var.g = 1;
                if (nw0Var.c(mo1Var) != arVar) {
                    dp1Var = this;
                    h51Var = h51Var2;
                }
                return arVar;
            }
            if (r5 != 1) {
                if (r5 != 2) {
                    if (r5 == 3) {
                        closeable2 = (Closeable) mo1Var.b;
                        z14Var2 = (z14) mo1Var.a;
                        try {
                            ih0.E(obj);
                            defpackage.lo2.g(closeable2, null);
                            return mo1Var2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                z14Var2.b(th);
                                if (!(th instanceof de2)) {
                                    if (!(th instanceof tk1)) {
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
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    defpackage.lo2.g(closeable2, th2);
                                    throw th3;
                                }
                            }
                        }
                    }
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
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            z14Var.b(th);
                            if (!(th instanceof de2)) {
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
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                defpackage.lo2.g(closeable, th5);
                                throw th6;
                            }
                        }
                    }
                }
                nw0Var = mo1Var.d;
                h51Var = mo1Var.c;
                o71Var2 = (o71) mo1Var.b;
                dp1Var = (dp1) mo1Var.a;
                ih0.E(obj);
                int i3 = qy.d;
                dp1Var.m.getClass();
                dp1Var.E = b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS);
                dp1Var.m.getClass();
                defpackage.ui.p = System.currentTimeMillis();
                dp1Var.y = 2;
                nw0Var.e(null);
                f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i2), 3);
                if (h51Var.a) {
                    jd3Var = dp1Var.g;
                    w31Var = w31.c;
                    p10Var = p10.a;
                    s24Var = new s24(new a53(), new uq1(), new p83(0, null, false, 255), new mc());
                    if (p24.b().a == null) {
                        dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                        try {
                            mo1Var.a = dz2VarA;
                            mo1Var.b = dz2VarA;
                            mo1Var.c = null;
                            mo1Var.d = null;
                            mo1Var.g = 3;
                            if (dp1Var.a(mo1Var) != arVar) {
                                closeable2 = dz2VarA;
                                defpackage.lo2.g(closeable2, null);
                                return mo1Var2;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z14Var2 = dz2VarA;
                            closeable2 = z14Var2;
                            z14Var2.b(th);
                            if (!(th instanceof de2)) {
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
                        z14VarA = p24.a(w31Var, p10Var, true);
                        try {
                            mo1Var.a = z14VarA;
                            mo1Var.b = z14VarA;
                            mo1Var.c = null;
                            mo1Var.d = null;
                            mo1Var.g = 4;
                            if (dp1Var.a(mo1Var) != arVar) {
                                closeable = z14VarA;
                                defpackage.lo2.g(closeable, null);
                                return mo1Var2;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            z14Var = z14VarA;
                            closeable = z14Var;
                            z14Var.b(th);
                            if (!(th instanceof de2)) {
                                if (!(th instanceof tk1)) {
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
                        }
                    }
                } else {
                    cj0Var = dp1Var.z;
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
            nw0 nw0Var2 = mo1Var.d;
            defpackage.h51 h51Var3 = mo1Var.c;
            o71Var2 = (o71) mo1Var.b;
            dp1Var = (dp1) mo1Var.a;
            ih0.E(obj);
            nw0Var = nw0Var2;
            h51Var = h51Var3;
            int i4 = dp1Var.y;
            if (i4 != 2 && i4 != 3) {
                h51Var.a = true;
                eg egVar = dp1Var.i;
                List list = eg.A;
                ff ffVarG = ku2.g(4, "The Google Mobile Ads SDK is still initializing.");
                mo1Var.a = dp1Var;
                mo1Var.b = o71Var2;
                mo1Var.c = h51Var;
                mo1Var.d = nw0Var;
                mo1Var.g = 2;
                egVar.getClass();
                if (eg.a(egVar, ffVarG, mo1Var) != arVar) {
                    int i5 = qy.d;
                    dp1Var.m.getClass();
                    dp1Var.E = b5.U(SystemClock.elapsedRealtime(), sy.MILLISECONDS);
                    dp1Var.m.getClass();
                    defpackage.ui.p = System.currentTimeMillis();
                    dp1Var.y = 2;
                    nw0Var.e(null);
                    f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i2), 3);
                    if (h51Var.a) {
                        jd3Var = dp1Var.g;
                        w31Var = w31.c;
                        p10Var = p10.a;
                        s24Var = new s24(new a53(), new uq1(), new p83(0, null, false, 255), new mc());
                        if (p24.b().a == null) {
                            dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                            mo1Var.a = dz2VarA;
                            mo1Var.b = dz2VarA;
                            mo1Var.c = null;
                            mo1Var.d = null;
                            mo1Var.g = 3;
                            if (dp1Var.a(mo1Var) != arVar) {
                                closeable2 = dz2VarA;
                                defpackage.lo2.g(closeable2, null);
                                return mo1Var2;
                            }
                        } else {
                            z14VarA = p24.a(w31Var, p10Var, true);
                            mo1Var.a = z14VarA;
                            mo1Var.b = z14VarA;
                            mo1Var.c = null;
                            mo1Var.d = null;
                            mo1Var.g = 4;
                            if (dp1Var.a(mo1Var) != arVar) {
                                closeable = z14VarA;
                                defpackage.lo2.g(closeable, null);
                                return mo1Var2;
                            }
                        }
                    } else {
                        cj0Var = dp1Var.z;
                        mo1Var.a = null;
                        mo1Var.b = null;
                        mo1Var.c = null;
                        mo1Var.d = null;
                        mo1Var.g = 5;
                        if (cj0Var.k(mo1Var) != arVar) {
                            return mo1Var2;
                        }
                    }
                }
            } else {
                q.c("MobileAds.initialize was called already, any different settings will be ignored.", null);
                nw0Var.e(null);
                f34.a(dp1Var.b, (defpackage.xh1) null, new no1(dp1Var, o71Var2, dqVar, i2), 3);
                if (h51Var.a) {
                    jd3Var = dp1Var.g;
                    w31Var = w31.c;
                    p10Var = p10.a;
                    s24Var = new s24(new a53(), new uq1(), new p83(0, null, false, 255), new mc());
                    if (p24.b().a == null) {
                        dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                        mo1Var.a = dz2VarA;
                        mo1Var.b = dz2VarA;
                        mo1Var.c = null;
                        mo1Var.d = null;
                        mo1Var.g = 3;
                        if (dp1Var.a(mo1Var) != arVar) {
                            closeable2 = dz2VarA;
                            defpackage.lo2.g(closeable2, null);
                            return mo1Var2;
                        }
                    } else {
                        z14VarA = p24.a(w31Var, p10Var, true);
                        mo1Var.a = z14VarA;
                        mo1Var.b = z14VarA;
                        mo1Var.c = null;
                        mo1Var.d = null;
                        mo1Var.g = 4;
                        if (dp1Var.a(mo1Var) != arVar) {
                            closeable = z14VarA;
                            defpackage.lo2.g(closeable, null);
                            return mo1Var2;
                        }
                    }
                } else {
                    cj0Var = dp1Var.z;
                    mo1Var.a = null;
                    mo1Var.b = null;
                    mo1Var.c = null;
                    mo1Var.d = null;
                    mo1Var.g = 5;
                    if (cj0Var.k(mo1Var) != arVar) {
                        return mo1Var2;
                    }
                }
            }
            return arVar;
        } catch (Throwable th9) {
            r5.e(null);
            throw th9;
        }
    }
}
