package defpackage;

import ads_mobile_sdk.ca;
import ads_mobile_sdk.da;
import ads_mobile_sdk.ha;
import ads_mobile_sdk.rd;
import ads_mobile_sdk.sa;
import ads_mobile_sdk.sd;
import ads_mobile_sdk.si3;
import ads_mobile_sdk.vm;
import ads_mobile_sdk.wg2;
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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class x00 implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ x00(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0190  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Point point;
        HashMap hashMap;
        HashSet hashSet;
        sd sdVar;
        KeyguardManager keyguardManager;
        Activity activity;
        boolean z2;
        Boolean bool;
        WeakHashMap weakHashMap;
        HashSet hashSet2;
        String str;
        switch (this.a) {
            case 0:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (v00.k != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        v00.a().c();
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
                ArrayList arrayList = z34Var.a;
                vm vmVar = z34Var.c;
                vm vmVar2 = z34Var.e;
                ha haVar = (ha) vmVar2.b;
                sd sdVar2 = z34Var.d;
                HashMap hashMap2 = sdVar2.a;
                HashSet hashSet3 = sdVar2.d;
                HashSet hashSet4 = sdVar2.h;
                HashMap hashMap3 = sdVar2.b;
                HashMap hashMap4 = sdVar2.c;
                HashMap hashMap5 = sdVar2.g;
                HashSet hashSet5 = sdVar2.e;
                HashSet hashSet6 = sdVar2.f;
                z34Var.b.clear();
                Iterator it = Collections.unmodifiableCollection(da.c.b).iterator();
                while (it.hasNext()) {
                    ((ca) it.next()).getClass();
                }
                System.nanoTime();
                WeakHashMap weakHashMap2 = sdVar2.i;
                da daVar = da.c;
                if (daVar != null) {
                    Iterator it2 = Collections.unmodifiableCollection(daVar.b).iterator();
                    while (it2.hasNext()) {
                        ArrayList arrayList2 = arrayList;
                        ca caVar = (ca) it2.next();
                        Iterator it3 = it2;
                        ky1 ky1Var = caVar.c;
                        String str2 = caVar.g;
                        sd sdVar3 = sdVar2;
                        View view = (View) ky1Var.get();
                        z34 z34Var2 = z34Var;
                        if (caVar.e && !caVar.f) {
                            if (view != null) {
                                Context context = view.getContext();
                                vm vmVar3 = vmVar2;
                                while (true) {
                                    if (context instanceof ContextWrapper) {
                                        if (context instanceof Activity) {
                                            activity = (Activity) context;
                                        } else {
                                            context = ((ContextWrapper) context).getBaseContext();
                                        }
                                    } else {
                                        activity = null;
                                    }
                                }
                                if (activity != null) {
                                    z2 = activity.isInPictureInPictureMode();
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    hashSet4.add(str2);
                                }
                                boolean z3 = z2;
                                if (!view.isAttachedToWindow()) {
                                    str = "notAttached";
                                    weakHashMap = weakHashMap2;
                                } else {
                                    if (view.hasWindowFocus()) {
                                        weakHashMap2.remove(view);
                                        bool = Boolean.FALSE;
                                    } else if (weakHashMap2.containsKey(view)) {
                                        bool = (Boolean) weakHashMap2.get(view);
                                    } else {
                                        bool = Boolean.FALSE;
                                        weakHashMap2.put(view, bool);
                                    }
                                    if (bool.booleanValue() && !z3) {
                                        weakHashMap = weakHashMap2;
                                        str = "noWindowFocus";
                                    } else {
                                        HashSet hashSet7 = new HashSet();
                                        weakHashMap = weakHashMap2;
                                        View view2 = view;
                                        while (view2 != null) {
                                            String l = b5.l(view2);
                                            if (l != null) {
                                                str = l;
                                            } else {
                                                hashSet7.add(view2);
                                                Object parent = view2.getParent();
                                                HashSet hashSet8 = hashSet4;
                                                if (parent instanceof View) {
                                                    view2 = (View) parent;
                                                    hashSet4 = hashSet8;
                                                } else {
                                                    hashSet4 = hashSet8;
                                                    view2 = null;
                                                }
                                            }
                                        }
                                        hashSet2 = hashSet4;
                                        hashSet3.addAll(hashSet7);
                                        str = null;
                                        if (str != null) {
                                            hashSet5.add(str2);
                                            hashMap2.put(view, str2);
                                            ArrayList arrayList3 = caVar.b.a;
                                            int size = arrayList3.size();
                                            int i = 0;
                                            while (i < size) {
                                                Object obj = arrayList3.get(i);
                                                i++;
                                                wz0 wz0Var = (wz0) obj;
                                                View view3 = (View) wz0Var.a.get();
                                                if (view3 != null) {
                                                    rd rdVar = (rd) hashMap3.get(view3);
                                                    if (rdVar != null) {
                                                        rdVar.b.add(str2);
                                                    } else {
                                                        hashMap3.put(view3, new rd(wz0Var, str2));
                                                    }
                                                }
                                            }
                                        } else if (str != "noWindowFocus") {
                                            hashSet6.add(str2);
                                            hashMap4.put(str2, view);
                                            hashMap5.put(str2, str);
                                        }
                                        it2 = it3;
                                        arrayList = arrayList2;
                                        z34Var = z34Var2;
                                        sdVar2 = sdVar3;
                                        vmVar2 = vmVar3;
                                        weakHashMap2 = weakHashMap;
                                        hashSet4 = hashSet2;
                                    }
                                }
                                hashSet2 = hashSet4;
                                if (str != null) {
                                }
                                it2 = it3;
                                arrayList = arrayList2;
                                z34Var = z34Var2;
                                sdVar2 = sdVar3;
                                vmVar2 = vmVar3;
                                weakHashMap2 = weakHashMap;
                                hashSet4 = hashSet2;
                            } else {
                                hashSet6.add(str2);
                                hashMap5.put(str2, "noAdView");
                            }
                        }
                        it2 = it3;
                        arrayList = arrayList2;
                        z34Var = z34Var2;
                        sdVar2 = sdVar3;
                    }
                }
                ArrayList arrayList4 = arrayList;
                sd sdVar4 = sdVar2;
                z34 z34Var3 = z34Var;
                HashSet hashSet9 = hashSet4;
                vm vmVar4 = vmVar2;
                long nanoTime = System.nanoTime();
                sa saVar = (sa) vmVar.b;
                if (hashSet6.size() > 0) {
                    Iterator it4 = hashSet6.iterator();
                    while (it4.hasNext()) {
                        String str3 = (String) it4.next();
                        JSONObject a = saVar.a((View) null);
                        View view4 = (View) hashMap4.get(str3);
                        long j = nanoTime;
                        sa saVar2 = (sa) vmVar.a;
                        String str4 = (String) hashMap5.get(str3);
                        if (str4 != null) {
                            JSONObject a2 = saVar2.a(view4);
                            try {
                                a2.put("adSessionId", str3);
                            } catch (JSONException unused) {
                            }
                            try {
                                a2.put("notVisibleReason", str4);
                            } catch (JSONException unused2) {
                            }
                            yh2.a(a, a2);
                        }
                        yh2.b(a);
                        HashMap hashMap6 = hashMap3;
                        HashSet hashSet10 = new HashSet();
                        hashSet10.add(str3);
                        vm vmVar5 = vmVar4;
                        haVar.a(new tz1(vmVar5, hashSet10, a, j, 0));
                        hashMap4 = hashMap4;
                        hashSet6 = hashSet6;
                        hashMap3 = hashMap6;
                        nanoTime = j;
                        hashMap5 = hashMap5;
                        hashSet5 = hashSet5;
                        vmVar4 = vmVar5;
                    }
                }
                HashMap hashMap7 = hashMap5;
                HashSet hashSet11 = hashSet6;
                long j2 = nanoTime;
                HashMap hashMap8 = hashMap3;
                HashMap hashMap9 = hashMap4;
                vm vmVar6 = vmVar4;
                HashSet hashSet12 = hashSet5;
                if (hashSet12.size() > 0) {
                    JSONObject a3 = saVar.a((View) null);
                    hashMap = hashMap2;
                    hashSet = hashSet3;
                    sdVar = sdVar4;
                    saVar.a(null, a3, z34Var3, true, false);
                    yh2.b(a3);
                    haVar.a(new tz1(vmVar6, hashSet12, a3, j2, 1));
                } else {
                    hashMap = hashMap2;
                    hashSet = hashSet3;
                    sdVar = sdVar4;
                    haVar.a(new wg2(vmVar6));
                }
                hashMap.clear();
                hashMap8.clear();
                hashMap9.clear();
                hashSet.clear();
                hashSet12.clear();
                hashSet11.clear();
                hashMap7.clear();
                sdVar.j = false;
                hashSet9.clear();
                System.nanoTime();
                if (arrayList4.size() > 0) {
                    Iterator it5 = arrayList4.iterator();
                    if (it5.hasNext()) {
                        throw yw1.i(it5);
                    }
                }
                si3 si3Var = si3.d;
                Context context2 = (Context) si3Var.a.get();
                if (context2 != null && (keyguardManager = (KeyguardManager) context2.getSystemService("keyguard")) != null) {
                    boolean isDeviceLocked = keyguardManager.isDeviceLocked();
                    si3Var.a(si3Var.b, isDeviceLocked);
                    si3Var.c = isDeviceLocked;
                    return;
                }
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
                    int A = bw1.A();
                    dq2.a("CronetLibraryLoader#initializeOnInitThread waiting on library load");
                    try {
                        tr.g.block();
                        Trace.endSection();
                        dq2.a("CronetLibraryLoader#ensureInitialized calling cronetInitOnInitThread");
                        try {
                            N.MROCxiBo(A);
                            Trace.endSection();
                            return;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
        }
    }

    private final void a() {
    }
}
