package ads_mobile_sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import defpackage.ln;
import defpackage.mn;
import defpackage.vg2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class fp0 {
    public static final long[] g = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};
    public final iz0 a;
    public vg2 b;
    public final AtomicReference c = new AtomicReference(po0.b);
    public final AtomicReference d = new AtomicReference(ro0.b);
    public final AtomicLong e = new AtomicLong(-1);
    public final ActivityManager f;

    public fp0(Context context, iz0 iz0Var) {
        this.a = iz0Var;
        this.f = (ActivityManager) context.getSystemService(ActivityManager.class);
    }

    public final qo0 a() {
        Boolean bool = Boolean.FALSE;
        is isVar = is.a;
        iz0 iz0Var = this.a;
        if (!((Boolean) iz0Var.a("gads:available_memory_tier:enabled", bool, isVar)).booleanValue()) {
            return qo0.b;
        }
        return (qo0) a(b().availMem, (List) iz0Var.a("gads:device_tier:available_memory_thresholds_gb", ln.j0(1, 2, 4, 6, 8, 12, 16), is.a$12), ln.j0(1L, 2L, 4L, 6L, 8L, 12L, 16L), ln.j0(qo0.d, qo0.e, qo0.f, qo0.g, qo0.h, qo0.i, qo0.j), qo0.c, qo0.k, 1073741824L);
    }

    public final ActivityManager.MemoryInfo b() {
        i24 i24Var;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            ActivityManager activityManager = this.f;
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
        } catch (NullPointerException e) {
            q.b("SDK infra failed to retrieve the meminfo.", e);
            vg2 vg2Var = this.b;
            if (vg2Var != null && (i24Var = (i24) vg2Var.get()) != null) {
                i24Var.a("DeviceTierManager.getMemoryInfo", e);
            }
        }
        return memoryInfo;
    }

    public final void c() {
        AtomicReference atomicReference = this.c;
        Object obj = atomicReference.get();
        po0 po0Var = po0.b;
        AtomicLong atomicLong = this.e;
        AtomicReference atomicReference2 = this.d;
        if (obj == po0Var || atomicReference2.get() == ro0.b || atomicLong.get() == -1) {
            long j = Build.VERSION.SDK_INT >= 34 ? b().advertisedMem : b().totalMem;
            List listJ0 = ln.j0(1, 2, 4, 6, 8, 12, 16);
            is isVar = is.a$12;
            iz0 iz0Var = this.a;
            atomicReference.set((po0) a(j, (List) iz0Var.a("gads:device_tier:advertised_memory_thresholds_gb", listJ0, isVar), ln.j0(1L, 2L, 4L, 6L, 8L, 12L, 16L), ln.j0(po0.d, po0.e, po0.f, po0.g, po0.h, po0.i, po0.j), po0.c, po0.k, 1073741824L));
            int iIntValue = ((Number) iz0Var.a("gads:device_tier:advertised_memory_granularity", 7, is.a$11)).intValue();
            if (j <= 0 || iIntValue >= 19) {
                j = 0;
            } else if (iIntValue > 0) {
                long j2 = g[iIntValue];
                j = (j / j2) * j2;
            }
            atomicLong.set(j);
            atomicReference2.set(a(Runtime.getRuntime().availableProcessors()));
        }
    }

    public final ro0 a(int i) {
        return (ro0) a(i, (List) this.a.a("gads:device_tier:available_processor_thresholds", ln.j0(2, 4, 6, 8, 10), is.a$12), ln.j0(2L, 4L, 6L, 8L, 10L), ln.j0(ro0.d, ro0.e, ro0.f, ro0.g, ro0.h), ro0.c, ro0.i, 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public static Object a(long j, List list, List list2, List list3, Enum r7, Enum r8, long j2) {
        if (j <= 0) {
            return r7;
        }
        if (!list.isEmpty()) {
            list2 = new ArrayList(mn.l0(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2.add(Long.valueOf(((Number) it.next()).intValue()));
            }
        }
        int size = list2.size();
        for (int i = 0; i < size && i < list3.size(); i++) {
            if (j <= ((Number) list2.get(i)).longValue() * j2) {
                return list3.get(i);
            }
        }
        return r8;
    }
}
