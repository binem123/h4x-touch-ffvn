package ads_mobile_sdk;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import defpackage.b52;
import defpackage.bw1;
import defpackage.cp0;
import defpackage.cw1;
import defpackage.dq;
import defpackage.e2;
import defpackage.eu;
import defpackage.f2;
import defpackage.g2;
import defpackage.gc2;
import defpackage.gx;
import defpackage.ih0;
import defpackage.j42;
import defpackage.mn;
import defpackage.na0;
import defpackage.p10;
import defpackage.qz1;
import defpackage.wj0;
import defpackage.zs1;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class sa implements na0, defpackage.nh2, gc2 {
    public static final Object b = new Object();
    public static sa c;
    public Object a;
    public final /* synthetic */ int d;

    public sa(int i) {
        this.d = i;
        switch (i) {
            case 12:
                this.a = new int[2];
                break;
            case 16:
                this.a = new AtomicBoolean(true);
                break;
            case 21:
                break;
            default:
                this.a = new AtomicReference(null);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(View view, JSONObject jSONObject, z34 z34Var, boolean z, boolean z2) {
        int i = 0;
        switch (this.d) {
            case 12:
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (z) {
                        HashMap map = new HashMap();
                        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                            View childAt = viewGroup.getChildAt(i2);
                            ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                map.put(Float.valueOf(childAt.getZ()), arrayList);
                            }
                            arrayList.add(childAt);
                        }
                        ArrayList arrayList2 = new ArrayList(map.keySet());
                        Collections.sort(arrayList2);
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            ArrayList arrayList3 = (ArrayList) map.get((Float) obj);
                            int size2 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj2 = arrayList3.get(i4);
                                i4++;
                                z34Var.a((View) obj2, this, jSONObject, z2);
                            }
                        }
                    } else {
                        while (i < viewGroup.getChildCount()) {
                            z34Var.a(viewGroup.getChildAt(i), this, jSONObject, z2);
                            i++;
                        }
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList4 = new ArrayList();
                da daVar = da.c;
                if (daVar != null) {
                    Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(daVar.b);
                    IdentityHashMap identityHashMap = new IdentityHashMap((collectionUnmodifiableCollection.size() * 2) + 3);
                    Iterator it = collectionUnmodifiableCollection.iterator();
                    while (it.hasNext()) {
                        View view2 = (View) ((ca) it.next()).c.get();
                        if (view2 != null && view2.isAttachedToWindow() && view2.isShown()) {
                            View view3 = view2;
                            while (true) {
                                if (view3 == null) {
                                    View rootView = view2.getRootView();
                                    if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                        identityHashMap.put(rootView, rootView);
                                        float z3 = rootView.getZ();
                                        int size3 = arrayList4.size();
                                        while (size3 > 0 && ((View) arrayList4.get(size3 - 1)).getZ() > z3) {
                                            size3--;
                                        }
                                        arrayList4.add(size3, rootView);
                                    }
                                }
                                if (view3.getAlpha() == 0.0f) {
                                }
                                Object parent = view3.getParent();
                                view3 = parent instanceof View ? (View) parent : null;
                                break;
                                break;
                            }
                        }
                    }
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    z34Var.a((View) obj3, (sa) this.a, jSONObject, z2);
                }
                break;
        }
    }

    public oq0 b() {
        switch (this.d) {
            case 2:
                List listUnmodifiableList = Collections.unmodifiableList(((yu) ((j42) this.a).b).thirdPartySdk_);
                listUnmodifiableList.getClass();
                return new oq0(listUnmodifiableList);
            default:
                return new oq0(((v) this.a).e());
        }
    }

    @Override // defpackage.nh2
    public d41 f() {
        switch (this.d) {
            case 6:
                return d41.I;
            case 10:
                return d41.z;
            case 15:
                return d41.j;
            case 17:
                return d41.x;
            case 26:
                return d41.k;
            default:
                return d41.G;
        }
    }

    @Override // defpackage.na0
    public void onFailure(Throwable th) {
        switch (this.d) {
            case 1:
                break;
            default:
                y14 y14Var = (y14) this.a;
                y14Var.a(th);
                y14Var.a();
                break;
        }
    }

    @Override // defpackage.na0
    public void onSuccess(Object obj) {
        switch (this.d) {
            case 1:
                defpackage.kk2 kk2Var = (defpackage.kk2) obj;
                ex1 ex1Var = ((fs3) this.a).c;
                synchronized (ex1Var.n) {
                    b52 b52Var = ex1Var.q;
                    String strB = kk2Var.b();
                    b52Var.d$4();
                    ((kb) b52Var.b).b(strB);
                    break;
                }
                return;
            default:
                ((y14) this.a).a();
                return;
        }
    }

    @Override // defpackage.gc2
    public long size() {
        return ((ByteBuffer) this.a).capacity();
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // defpackage.nh2
    public Object u(dq dqVar) throws Throwable {
        ds0 ds0Var;
        cp0 cp0VarW;
        String strA;
        f2 f2Var;
        ro0 ro0Var;
        pj1 pj1Var;
        switch (this.d) {
            case 6:
                Runtime runtime = Runtime.getRuntime();
                return new u21(new b02(runtime.freeMemory(), runtime.maxMemory(), runtime.totalMemory(), ((lo) this.a).a.c));
            case 10:
                if (dqVar instanceof ds0) {
                    ds0Var = (ds0) dqVar;
                    int i = ds0Var.c;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ds0Var.c = i - Integer.MIN_VALUE;
                    } else {
                        ds0Var = new ds0(this, (defpackage.eq) dqVar);
                    }
                } else {
                    ds0Var = new ds0(this, (defpackage.eq) dqVar);
                }
                Object objF = ds0Var.a;
                defpackage.ar arVar = defpackage.ar.a;
                int i2 = ds0Var.c;
                if (i2 == 0) {
                    ih0.E(objF);
                    x40 x40Var = (x40) this.a;
                    ds0Var.c = 1;
                    x40Var.getClass();
                    objF = x40.f(x40Var, ds0Var);
                    if (objF == arVar) {
                        return arVar;
                    }
                } else {
                    if (i2 != 1) {
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ih0.E(objF);
                }
                as0 as0Var = (as0) objF;
                return new u21(new cs0(as0Var != null ? as0Var.w() : null, as0Var != null ? new Long(as0Var.x()) : null));
            case 15:
                ec ecVar = (ec) this.a;
                sa saVarG = ecVar.g();
                Context contextI = ecVar.i();
                va vaVar = (va) saVarG.a;
                boolean z = vaVar.j && System.currentTimeMillis() - vaVar.i <= vaVar.k;
                b34 b34Var = vaVar.d;
                y14 y14Var = new y14(is0.d, b34Var.b, b34Var.a);
                boolean z2 = vaVar.l;
                jf1 jf1Var = vaVar.a;
                if (z2) {
                    synchronized (jf1Var) {
                        f2Var = jf1Var.e;
                        f2Var.getClass();
                    }
                    cp0VarW = defpackage.ui.w(f2Var);
                } else {
                    synchronized (jf1Var) {
                        cp0VarW = jf1Var.e;
                        cp0VarW.getClass();
                    }
                }
                e2 e2VarS = g2.s(cp0VarW, new defpackage.b62(2, vaVar, contextI), gx.a);
                try {
                    try {
                        try {
                            try {
                                y14Var.b();
                                strA = (String) e2VarS.get(z ? vaVar.h : vaVar.f, TimeUnit.MILLISECONDS);
                                y14Var.a();
                                vaVar.e.a();
                            } catch (ExecutionException e) {
                                Throwable th = e;
                                Throwable cause = th.getCause();
                                if (cause != null) {
                                    th = cause;
                                }
                                y14Var.a(th);
                                strA = Integer.toString(3);
                                y14Var.a();
                                vaVar.e.a();
                            }
                        } catch (InterruptedException e2) {
                            Thread.currentThread().interrupt();
                            y14Var.a(e2);
                            strA = "";
                            y14Var.a();
                            vaVar.e.a();
                        }
                    } catch (TimeoutException unused) {
                        if (vaVar.l) {
                            e2VarS.cancel(false);
                        }
                        strA = vaVar.a(z);
                        y14Var.a();
                        vaVar.e.a();
                    } catch (Throwable th2) {
                        y14Var.a(th2);
                        throw th2;
                    }
                    strA.getClass();
                    return new u21(new gc(strA));
                } catch (Throwable th3) {
                    y14Var.a();
                    vaVar.e.a();
                    throw th3;
                }
            case 17:
                fp0 fp0Var = (fp0) this.a;
                Integer num = new Integer(((po0) fp0Var.c.get()).getNumber());
                Integer num2 = new Integer(fp0Var.a().getNumber());
                iz0 iz0Var = fp0Var.a;
                AtomicReference atomicReference = fp0Var.d;
                if (((Boolean) iz0Var.a("gads:available_processors_tier:enabled", Boolean.FALSE, is.a)).booleanValue()) {
                    atomicReference.set(fp0Var.a(Runtime.getRuntime().availableProcessors()));
                    Object obj = atomicReference.get();
                    obj.getClass();
                    ro0Var = (ro0) obj;
                } else {
                    ro0Var = ro0.b;
                }
                return new u21(new hp0(num, num2, new Integer(ro0Var.getNumber())));
            case 26:
                Set set = (Set) this.a;
                ArrayList arrayList = new ArrayList(mn.l0(set));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ma3) it.next()).a);
                }
                return new u21(new pc(arrayList));
            default:
                if (dqVar instanceof pj1) {
                    pj1Var = (pj1) dqVar;
                    int i3 = pj1Var.c;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        pj1Var.c = i3 - Integer.MIN_VALUE;
                    } else {
                        pj1Var = new pj1(this, (defpackage.eq) dqVar);
                    }
                } else {
                    pj1Var = new pj1(this, (defpackage.eq) dqVar);
                }
                Object objZ = pj1Var.a;
                defpackage.ar arVar2 = defpackage.ar.a;
                int i4 = pj1Var.c;
                if (i4 == 0) {
                    ih0.E(objZ);
                    bi1 bi1Var = (bi1) this.a;
                    pj1Var.c = 1;
                    objZ = bi1Var.z(pj1Var);
                    if (objZ == arVar2) {
                        return arVar2;
                    }
                } else {
                    if (i4 != 1) {
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ih0.E(objZ);
                }
                return new u21(objZ);
        }
    }

    public sa(bi1 bi1Var) {
        this.d = 27;
        bi1Var.getClass();
        this.a = bi1Var;
    }

    public sa(ec ecVar) {
        this.d = 15;
        ecVar.getClass();
        this.a = ecVar;
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            a((String) this.a, str, objArr);
        }
    }

    public sa(g82 g82Var) {
        this.d = 29;
        g82Var.getClass();
        this.a = g82Var;
    }

    public void onSuccess(zs1 zs1Var) {
        vz vzVar = (vz) this.a;
        AtomicBoolean atomicBoolean = j94.a;
        vzVar.a.resumeWith(new u21(new i94(zs1Var)));
    }

    public sa(lo loVar) {
        this.d = 6;
        loVar.getClass();
        this.a = loVar;
    }

    public sa(x40 x40Var) {
        this.d = 10;
        x40Var.getClass();
        this.a = x40Var;
    }

    public sa(Context context, fp0 fp0Var) {
        this.d = 17;
        context.getClass();
        fp0Var.getClass();
        this.a = fp0Var;
    }

    public sa(Set set) {
        this.d = 26;
        set.getClass();
        this.a = set;
    }

    public sa(hf0 hf0Var) {
        this.d = 0;
        this.a = (va) hf0Var.C.get();
    }

    public /* synthetic */ sa(ByteArrayOutputStream byteArrayOutputStream, int i) {
        this.d = 4;
        this.a = byteArrayOutputStream;
    }

    public sa(String str) {
        this.d = 5;
        this.a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    public /* synthetic */ sa(int i, Object obj) {
        this.d = i;
        this.a = obj;
    }

    public sa(ByteBuffer byteBuffer) {
        this.d = 28;
        this.a = byteBuffer.slice();
    }

    public void a(pu2 pu2Var) {
        sy2 sy2Var = (sy2) this.a;
        sa saVar = sy2.c;
        saVar.a("prewarm(%s)", sy2Var.b);
        pk3 pk3Var = sy2Var.a;
        if (pk3Var == null) {
            Object[] objArr = {"Play Store not found."};
            if (Log.isLoggable("PlayCore", 6)) {
                a((String) saVar.a, "error: %s", objArr);
                return;
            }
            return;
        }
        defpackage.vj1 vj1Var = new defpackage.vj1();
        pk3Var.b(new jk3(pk3Var, vj1Var, vj1Var, new jk3(sy2Var, vj1Var, pu2Var, vj1Var)));
    }

    public JSONObject a(View view) {
        switch (this.d) {
            case 12:
                int[] iArr = (int[]) this.a;
                if (view == null) {
                    return yh2.a(0, 0, 0, 0);
                }
                int width = view.getWidth();
                int height = view.getHeight();
                view.getLocationOnScreen(iArr);
                return yh2.a(iArr[0], iArr[1], width, height);
            default:
                JSONObject jSONObjectA = yh2.a(0, 0, 0, 0);
                int i = q.a() != 1 ? 2 : eu.n;
                if (i != 0) {
                    try {
                        jSONObjectA.put("noOutputDevice", i - 1 == 0);
                        break;
                    } catch (JSONException unused) {
                    }
                    return jSONObjectA;
                }
                throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(sa saVar, wj0 wj0Var, defpackage.eq eqVar) throws Throwable {
        n82 n82Var;
        wj0 wj0VarW;
        String str;
        if (eqVar instanceof n82) {
            n82Var = (n82) eqVar;
            int i = n82Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                n82Var.d = i - Integer.MIN_VALUE;
            } else {
                n82Var = new n82(saVar, eqVar);
            }
        } else {
            n82Var = new n82(saVar, eqVar);
        }
        Object obj = n82Var.b;
        int i2 = n82Var.d;
        if (i2 == 0) {
            ih0.E(obj);
            String strA = pv1.a(wj0Var, "name", "");
            if (strA.length() == 0) {
                return null;
            }
            String strA2 = pv1.a(wj0Var, "type", "");
            if (strA2.equals("string")) {
                return new ce0(strA, pv1.a(wj0Var, "string_value", ""));
            }
            if (!strA2.equals("image")) {
                return null;
            }
            g82 g82Var = (g82) saVar.a;
            n82Var.a = strA;
            n82Var.d = 1;
            g82Var.getClass();
            if (wj0Var == null) {
                wj0VarW = null;
            } else {
                try {
                    wj0VarW = wj0Var.w("image_value");
                } catch (Exception unused) {
                    wj0VarW = null;
                }
            }
            Object objA = g82Var.a(wj0VarW, g82Var.a.d(), n82Var);
            defpackage.ar arVar = defpackage.ar.a;
            if (objA == arVar) {
                return arVar;
            }
            obj = objA;
            str = strA;
        } else {
            if (i2 != 1) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = n82Var.a;
            ih0.E(obj);
        }
        lp1 lp1Var = (lp1) obj;
        if (lp1Var != null) {
            return new be0(str, lp1Var);
        }
        return null;
    }

    public void a(int i) {
        mk1 mk1Var = (mk1) this.a;
        bw1.o(mk1Var.c, null, new ik1(i, null, mk1Var), 3);
    }

    public static void a(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                StringBuilder sb = new StringBuilder(str2);
                sb.append(" [");
                sb.append(TextUtils.join(", ", objArr));
                sb.append("]");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r10 == r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        if (r10 == r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0082 -> B:32:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(wj0 wj0Var, String str, defpackage.eq eqVar) throws Throwable {
        o82 o82Var;
        Collection arrayList;
        Iterator it;
        if (eqVar instanceof o82) {
            o82Var = (o82) eqVar;
            int i = o82Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                o82Var.e = i - Integer.MIN_VALUE;
            } else {
                o82Var = new o82(this, eqVar);
            }
        } else {
            o82Var = new o82(this, eqVar);
        }
        Object objJ = o82Var.c;
        int i2 = o82Var.e;
        dq dqVar = null;
        defpackage.ar arVar = defpackage.ar.a;
        if (i2 == 0) {
            ih0.E(objJ);
            defpackage.mj0 mj0VarE = pv1.e(wj0Var, str);
            if (mj0VarE == null || mj0VarE.a.isEmpty()) {
                return p10.a;
            }
            pj pjVar = new pj(mj0VarE, this, dqVar, 9);
            o82Var.e = 1;
            objJ = bw1.j(pjVar, o82Var);
        } else {
            if (i2 == 1) {
                ih0.E(objJ);
            } else {
                if (i2 != 2) {
                    cw1.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = o82Var.b;
                arrayList = o82Var.a;
                ih0.E(objJ);
            }
            qz1 qz1Var = (qz1) objJ;
            if (qz1Var != null) {
                arrayList.add(qz1Var);
            }
            if (it.hasNext()) {
                defpackage.mv mvVar = (defpackage.mv) it.next();
                o82Var.a = arrayList;
                o82Var.b = it;
                o82Var.e = 2;
                objJ = mvVar.b(o82Var);
            } else {
                return (List) arrayList;
            }
        }
        arrayList = new ArrayList();
        it = ((List) objJ).iterator();
        if (it.hasNext()) {
            defpackage.mv mvVar2 = (defpackage.mv) it.next();
            o82Var.a = arrayList;
            o82Var.b = it;
            o82Var.e = 2;
            objJ = mvVar2.b(o82Var);
        } else {
            return (List) arrayList;
        }
    }

    public void a(oq0 oq0Var, xu xuVar) {
        j42 j42Var = (j42) this.a;
        j42Var.d$4();
        ((yu) j42Var.b).a(xuVar);
    }

    public void a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            a((String) this.a, str, objArr);
        }
    }

    @Override // defpackage.gc2
    public void a(MessageDigest[] messageDigestArr, long j, int i) {
        ByteBuffer byteBufferSlice;
        synchronized (((ByteBuffer) this.a)) {
            int i2 = (int) j;
            ((ByteBuffer) this.a).position(i2);
            ((ByteBuffer) this.a).limit(i2 + i);
            byteBufferSlice = ((ByteBuffer) this.a).slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    private final void onFailure$ads_mobile_sdk$es3(Throwable th) {
    }
}
