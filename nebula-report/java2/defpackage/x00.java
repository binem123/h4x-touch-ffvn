package defpackage;

import ads_mobile_sdk.ca;
import ads_mobile_sdk.da;
import ads_mobile_sdk.ha;
import ads_mobile_sdk.rd;
import ads_mobile_sdk.sa;
import ads_mobile_sdk.sd;
import ads_mobile_sdk.si3;
import ads_mobile_sdk.vm;
import ads_mobile_sdk.wz0;
import ads_mobile_sdk.yh2;
import ads_mobile_sdk.z34;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.os.Handler;
import android.os.Trace;
import android.view.View;
import internal.J.N;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.chromium.net.NetworkChangeNotifier;
import org.chromium.net.RegistrationPolicyAlwaysRegister;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class x00 implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ x00(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:185:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Point point;
        HashMap map;
        KeyguardManager keyguardManager;
        Activity activity;
        Boolean bool;
        WeakHashMap weakHashMap;
        HashSet hashSet;
        String str;
        ArrayList arrayList;
        int size;
        int i;
        wz0 wz0Var;
        View view;
        rd rdVar;
        switch (this.a) {
            case 0:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (v00.k != null) {
                        v00.a().c();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 1:
                return;
            case 2:
                if (yh2.b != null) {
                    point = new Point(0, 0);
                    yh2.b.getDefaultDisplay().getRealSize(point);
                } else {
                    point = null;
                }
                if (point != null) {
                    yh2.c = point;
                    return;
                }
                return;
            case 3:
                z34 z34Var = z34.g;
                z34Var.getClass();
                ArrayList arrayList2 = z34Var.a;
                vm vmVar = z34Var.c;
                vm vmVar2 = z34Var.e;
                ha haVar = (ha) vmVar2.b;
                sd sdVar = z34Var.d;
                HashMap map2 = sdVar.a;
                HashSet hashSet2 = sdVar.d;
                HashSet hashSet3 = sdVar.h;
                HashMap map3 = sdVar.b;
                HashMap map4 = sdVar.c;
                HashMap map5 = sdVar.g;
                HashSet hashSet4 = sdVar.e;
                HashSet<String> hashSet5 = sdVar.f;
                z34Var.b.clear();
                Iterator it = Collections.unmodifiableCollection(da.c.b).iterator();
                while (it.hasNext()) {
                    ((ca) it.next()).getClass();
                }
                System.nanoTime();
                WeakHashMap weakHashMap2 = sdVar.i;
                da daVar = da.c;
                if (daVar != null) {
                    Iterator it2 = Collections.unmodifiableCollection(daVar.b).iterator();
                    while (it2.hasNext()) {
                        arrayList2 = arrayList2;
                        ca caVar = (ca) it2.next();
                        it2 = it2;
                        ky1 ky1Var = caVar.c;
                        String str2 = caVar.g;
                        sdVar = sdVar;
                        View view2 = (View) ky1Var.get();
                        z34Var = z34Var;
                        if (caVar.e && !caVar.f) {
                            if (view2 != null) {
                                Context context = view2.getContext();
                                vm vmVar3 = vmVar2;
                                while (true) {
                                    if (!(context instanceof ContextWrapper)) {
                                        activity = null;
                                    } else if (context instanceof Activity) {
                                        activity = (Activity) context;
                                    } else {
                                        context = ((ContextWrapper) context).getBaseContext();
                                    }
                                }
                                boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                                if (zIsInPictureInPictureMode) {
                                    hashSet3.add(str2);
                                }
                                boolean z = zIsInPictureInPictureMode;
                                if (view2.isAttachedToWindow()) {
                                    if (view2.hasWindowFocus()) {
                                        weakHashMap2.remove(view2);
                                        bool = Boolean.FALSE;
                                    } else if (weakHashMap2.containsKey(view2)) {
                                        bool = (Boolean) weakHashMap2.get(view2);
                                    } else {
                                        bool = Boolean.FALSE;
                                        weakHashMap2.put(view2, bool);
                                    }
                                    if (!bool.booleanValue() || z) {
                                        HashSet hashSet6 = new HashSet();
                                        weakHashMap = weakHashMap2;
                                        View view3 = view2;
                                        while (true) {
                                            if (view3 == null) {
                                                hashSet = hashSet3;
                                                hashSet2.addAll(hashSet6);
                                                str = null;
                                            } else {
                                                String strL = b5.l(view3);
                                                if (strL != null) {
                                                    str = strL;
                                                } else {
                                                    hashSet6.add(view3);
                                                    Object parent = view3.getParent();
                                                    hashSet3 = hashSet3;
                                                    view3 = parent instanceof View ? (View) parent : null;
                                                }
                                            }
                                        }
                                        if (str == null) {
                                            hashSet4.add(str2);
                                            map2.put(view2, str2);
                                            arrayList = caVar.b.a;
                                            size = arrayList.size();
                                            i = 0;
                                            while (i < size) {
                                                Object obj = arrayList.get(i);
                                                i++;
                                                wz0Var = (wz0) obj;
                                                view = (View) wz0Var.a.get();
                                                if (view != null) {
                                                    rdVar = (rd) map3.get(view);
                                                    if (rdVar != null) {
                                                        rdVar.b.add(str2);
                                                    } else {
                                                        map3.put(view, new rd(wz0Var, str2));
                                                    }
                                                }
                                            }
                                        } else if (str != "noWindowFocus") {
                                            hashSet5.add(str2);
                                            map4.put(str2, view2);
                                            map5.put(str2, str);
                                        }
                                        vmVar2 = vmVar3;
                                        weakHashMap2 = weakHashMap;
                                        hashSet3 = hashSet;
                                    } else {
                                        weakHashMap = weakHashMap2;
                                        str = "noWindowFocus";
                                    }
                                } else {
                                    str = "notAttached";
                                    weakHashMap = weakHashMap2;
                                }
                                hashSet = hashSet3;
                                if (str == null) {
                                    hashSet4.add(str2);
                                    map2.put(view2, str2);
                                    arrayList = caVar.b.a;
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayList.get(i);
                                        i++;
                                        wz0Var = (wz0) obj2;
                                        view = (View) wz0Var.a.get();
                                        if (view != null) {
                                            rdVar = (rd) map3.get(view);
                                            if (rdVar != null) {
                                                rdVar.b.add(str2);
                                            } else {
                                                map3.put(view, new rd(wz0Var, str2));
                                            }
                                        }
                                    }
                                } else if (str != "noWindowFocus") {
                                    hashSet5.add(str2);
                                    map4.put(str2, view2);
                                    map5.put(str2, str);
                                }
                                vmVar2 = vmVar3;
                                weakHashMap2 = weakHashMap;
                                hashSet3 = hashSet;
                            } else {
                                hashSet5.add(str2);
                                map5.put(str2, "noAdView");
                            }
                        }
                    }
                }
                ArrayList arrayList3 = arrayList2;
                sd sdVar2 = sdVar;
                z34 z34Var2 = z34Var;
                HashSet hashSet7 = hashSet3;
                vm vmVar4 = vmVar2;
                long jNanoTime = System.nanoTime();
                sa saVar = (sa) vmVar.b;
                if (hashSet5.size() > 0) {
                    for (String str3 : hashSet5) {
                        JSONObject jSONObjectA = saVar.a((View) null);
                        View view4 = (View) map4.get(str3);
                        long j = jNanoTime;
                        sa saVar2 = (sa) vmVar.a;
                        String str4 = (String) map5.get(str3);
                        if (str4 != null) {
                            JSONObject jSONObjectA2 = saVar2.a(view4);
                            try {
                                jSONObjectA2.put("adSessionId", str3);
                                break;
                            } catch (JSONException unused) {
                            }
                            try {
                                jSONObjectA2.put("notVisibleReason", str4);
                                break;
                            } catch (JSONException unused2) {
                            }
                            yh2.a(jSONObjectA, jSONObjectA2);
                        }
                        yh2.b(jSONObjectA);
                        HashMap map6 = map3;
                        HashSet hashSet8 = new HashSet();
                        hashSet8.add(str3);
                        vm vmVar5 = vmVar4;
                        haVar.a(new tz1(vmVar5, hashSet8, jSONObjectA, j, 0));
                        map4 = map4;
                        hashSet5 = hashSet5;
                        map3 = map6;
                        jNanoTime = j;
                        map5 = map5;
                        hashSet4 = hashSet4;
                        vmVar4 = vmVar5;
                    }
                }
                HashMap map7 = map5;
                HashSet hashSet9 = hashSet5;
                long j2 = jNanoTime;
                HashMap map8 = map3;
                HashMap map9 = map4;
                vm vmVar6 = vmVar4;
                HashSet hashSet10 = hashSet4;
                if (hashSet10.size() > 0) {
                    JSONObject jSONObjectA3 = saVar.a((View) null);
                    map = map2;
                    saVar.a(null, jSONObjectA3, z34Var2, true, false);
                    yh2.b(jSONObjectA3);
                    haVar.a(new tz1(vmVar6, hashSet10, jSONObjectA3, j2, 1));
                } else {
                    map = map2;
                    haVar.a(new uw1(vmVar6));
                }
                map.clear();
                map8.clear();
                map9.clear();
                hashSet2.clear();
                hashSet10.clear();
                hashSet9.clear();
                map7.clear();
                sdVar2.j = false;
                hashSet7.clear();
                System.nanoTime();
                if (arrayList3.size() > 0) {
                    Iterator it3 = arrayList3.iterator();
                    if (it3.hasNext()) {
                        throw yw1.i(it3);
                    }
                }
                si3 si3Var = si3.d;
                Context context2 = (Context) si3Var.a.get();
                if (context2 == null || (keyguardManager = (KeyguardManager) context2.getSystemService("keyguard")) == null) {
                    return;
                }
                boolean zIsDeviceLocked = keyguardManager.isDeviceLocked();
                si3Var.a(si3Var.b, zIsDeviceLocked);
                si3Var.c = zIsDeviceLocked;
                return;
            case 4:
                Handler handler = z34.i;
                if (handler != null) {
                    handler.post(z34.j);
                    z34.i.postDelayed(z34.k, 200L);
                    return;
                }
                return;
            default:
                dq2.a("CronetLibraryLoader#initializeOnInitThread");
                try {
                    iw1.Q(s62.t, ir2.t);
                    tr.h.open();
                    NetworkChangeNotifier.init();
                    NetworkChangeNotifier.setAutoDetectConnectivityState(new RegistrationPolicyAlwaysRegister());
                    ds.a();
                    int iA = bw1.A();
                    dq2.a("CronetLibraryLoader#initializeOnInitThread waiting on library load");
                    try {
                        tr.g.block();
                        Trace.endSection();
                        dq2.a("CronetLibraryLoader#ensureInitialized calling cronetInitOnInitThread");
                        try {
                            N.MROCxiBo(iA);
                            Trace.endSection();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            try {
                                Trace.endSection();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            Trace.endSection();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        Trace.endSection();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
        }
    }

    private final void a() {
    }
}
