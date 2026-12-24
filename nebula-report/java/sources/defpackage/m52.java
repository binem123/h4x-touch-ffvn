package defpackage;

import ads_mobile_sdk.ci;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m52 implements Callable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ rh b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m52(rh rhVar, s8 s8Var, c7 c7Var) {
        this.b = rhVar;
        this.c = c7Var;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x020b */
    /* JADX WARN: Code duplicated, block: B:103:0x0228  */
    /* JADX WARN: Code duplicated, block: B:104:0x022c  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Throwable {
        f12 f12Var;
        Exception exc;
        xq0 xq0VarT;
        ArrayList arrayList;
        vh vhVar;
        ci ciVar;
        f12 f12Var2;
        Bundle bundleP;
        c12 c12Var;
        int i;
        int i2 = this.a;
        int i3 = ci.h1;
        Exception exc2 = null;
        switch (i2) {
            case 0:
                rh rhVar = this.b;
                c7 c7Var = (c7) this.c;
                try {
                    if (!rhVar.v(s42.m)) {
                        ci ciVar2 = e62.j;
                        rhVar.g(2, 3, ciVar2);
                        int i4 = ciVar2.a;
                    } else if (TextUtils.isEmpty(c7Var.b)) {
                        int i5 = z72.a;
                        ci ciVar3 = e62.g;
                        rhVar.g(26, 3, ciVar3);
                        int i6 = ciVar3.a;
                    } else if (rhVar.n) {
                        synchronized (rhVar.a) {
                            f12Var = rhVar.i;
                            break;
                        }
                        if (f12Var == null) {
                            ci ciVar4 = e62.j;
                            int i7 = z72.a;
                            rhVar.h(ci.h1, 3, ciVar4, s82.a(null));
                            int i8 = ciVar4.a;
                        } else {
                            String packageName = rhVar.g.getPackageName();
                            String str = c7Var.b;
                            od2 od2VarA = rhVar.A();
                            int i9 = z72.a;
                            Bundle bundle = new Bundle();
                            z72.f(bundle, od2VarA);
                            Bundle bundleN = ((jz1) f12Var).n(packageName, str, bundle);
                            int i10 = z72.i(bundleN, "BillingClient");
                            String strE = z72.e(bundleN, "BillingClient");
                            ci ciVar5 = e62.a;
                            bi biVarA = ci.a();
                            biVarA.a = i10;
                            biVarA.c = strE;
                            biVarA.a();
                        }
                    } else {
                        ci ciVar6 = e62.a;
                        rhVar.g(27, 3, ciVar6);
                        int i11 = ciVar6.a;
                    }
                } catch (DeadObjectException e) {
                    ci ciVar7 = e62.j;
                    int i12 = z72.a;
                    rhVar.h(28, 3, ciVar7, s82.a(e));
                    int i13 = ciVar7.a;
                } catch (Exception e2) {
                    ci ciVar8 = e62.h;
                    int i14 = z72.a;
                    rhVar.h(28, 3, ciVar8, s82.a(e2));
                    int i15 = ciVar8.a;
                }
                return null;
            default:
                if (!this.b.v(s42.m)) {
                    rh rhVar2 = this.b;
                    ci ciVar9 = e62.j;
                    rhVar2.g(2, 9, ciVar9);
                    vh vhVar2 = (vh) this.c;
                    int i16 = c82.b;
                    vhVar2.b(ciVar9, z12.e);
                } else {
                    if (!TextUtils.isEmpty("subs")) {
                        rh rhVar3 = this.b;
                        z72.g("BillingClient", "Querying owned items, item type: subs");
                        ArrayList arrayList2 = new ArrayList();
                        od2 od2VarA2 = rhVar3.A();
                        int i17 = 1;
                        boolean z = rhVar3.n && rhVar3.y != null;
                        Bundle bundle2 = new Bundle();
                        z72.f(bundle2, od2VarA2);
                        if (z) {
                            bundle2.putBoolean("enablePendingPurchases", true);
                        }
                        String string = null;
                        while (true) {
                            try {
                                synchronized (rhVar3.a) {
                                    try {
                                        f12Var2 = rhVar3.i;
                                        break;
                                    } catch (Throwable th) {
                                        th = th;
                                        exc = exc2;
                                        while (true) {
                                            try {
                                                throw th;
                                            } catch (DeadObjectException e3) {
                                                e = e3;
                                                xq0VarT = rhVar3.t(e62.j, 52, e);
                                                arrayList = (ArrayList) xq0VarT.b;
                                                vhVar = (vh) this.c;
                                                ciVar = (ci) xq0VarT.c;
                                                if (arrayList != null) {
                                                    vhVar.b(ciVar, arrayList);
                                                    return exc;
                                                }
                                                int i18 = c82.b;
                                                vhVar.b(ciVar, z12.e);
                                                return exc;
                                            } catch (Exception e4) {
                                                e = e4;
                                                xq0VarT = rhVar3.t(e62.h, 52, e);
                                                arrayList = (ArrayList) xq0VarT.b;
                                                vhVar = (vh) this.c;
                                                ciVar = (ci) xq0VarT.c;
                                                if (arrayList != null) {
                                                    vhVar.b(ciVar, arrayList);
                                                    return exc;
                                                }
                                                int i19 = c82.b;
                                                vhVar.b(ciVar, z12.e);
                                                return exc;
                                            }
                                        }
                                    }
                                }
                                if (f12Var2 == null) {
                                    xq0VarT = rhVar3.t(e62.j, i3, exc2);
                                    break;
                                } else {
                                    if (rhVar3.n) {
                                        if (rhVar3.w) {
                                            i = 26;
                                        } else if (rhVar3.v) {
                                            i = 24;
                                        } else {
                                            i = rhVar3.s ? 19 : 9;
                                        }
                                        bundleP = ((jz1) f12Var2).l(i, rhVar3.g.getPackageName(), string, bundle2);
                                    } else {
                                        bundleP = ((jz1) f12Var2).p(rhVar3.g.getPackageName(), string);
                                    }
                                    ci ciVar10 = e62.h;
                                    if (bundleP == null) {
                                        int i20 = z72.a;
                                        c12Var = new c12(54, ciVar10);
                                    } else {
                                        int i21 = z72.i(bundleP, "BillingClient");
                                        ci ciVarC = ti2.c(i21, z72.e(bundleP, "BillingClient"));
                                        if (i21 != 0) {
                                            c12Var = new c12(23, ciVarC);
                                        } else if (bundleP.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleP.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleP.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                                            ArrayList<String> stringArrayList = bundleP.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                            ArrayList<String> stringArrayList2 = bundleP.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                            ArrayList<String> stringArrayList3 = bundleP.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                            if (stringArrayList == null) {
                                                c12Var = new c12(56, ciVar10);
                                            } else if (stringArrayList2 == null) {
                                                c12Var = new c12(57, ciVar10);
                                            } else {
                                                c12Var = stringArrayList3 == null ? new c12(58, ciVar10) : new c12(i17, e62.i);
                                            }
                                        } else {
                                            c12Var = new c12(55, ciVar10);
                                        }
                                    }
                                    ci ciVar11 = (ci) c12Var.b;
                                    if (ciVar11 != e62.i) {
                                        xq0VarT = rhVar3.t(ciVar11, c12Var.a, exc2);
                                    } else {
                                        ArrayList<String> stringArrayList4 = bundleP.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                        ArrayList<String> stringArrayList5 = bundleP.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                        ArrayList<String> stringArrayList6 = bundleP.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                        exc = exc2;
                                        boolean z2 = false;
                                        for (int i22 = 0; i22 < stringArrayList5.size(); i22++) {
                                            String str2 = stringArrayList5.get(i22);
                                            String str3 = stringArrayList6.get(i22);
                                            z72.g("BillingClient", "Product is owned: " + stringArrayList4.get(i22));
                                            try {
                                                g31 g31Var = new g31(str2, str3);
                                                rhVar3.z.isEmpty();
                                                if (TextUtils.isEmpty(g31Var.b())) {
                                                    z2 = true;
                                                }
                                                arrayList2.add(g31Var);
                                            } catch (JSONException e5) {
                                                xq0VarT = rhVar3.t(e62.h, 51, e5);
                                            }
                                        }
                                        if (z2) {
                                            rhVar3.g(26, 9, e62.h);
                                        }
                                        string = bundleP.getString("INAPP_CONTINUATION_TOKEN");
                                        z72.g("BillingClient", "Continuation token: " + string);
                                        if (TextUtils.isEmpty(string)) {
                                            xq0VarT = new xq0(22, e62.i, arrayList2);
                                        } else {
                                            exc2 = exc;
                                            i3 = ci.h1;
                                            i17 = 1;
                                        }
                                    }
                                }
                                exc = exc2;
                            } catch (DeadObjectException e6) {
                                e = e6;
                                exc = exc2;
                            } catch (Exception e7) {
                                e = e7;
                                exc = exc2;
                            }
                        }
                        arrayList = (ArrayList) xq0VarT.b;
                        vhVar = (vh) this.c;
                        ciVar = (ci) xq0VarT.c;
                        if (arrayList != null) {
                            vhVar.b(ciVar, arrayList);
                            return exc;
                        }
                        int i110 = c82.b;
                        vhVar.b(ciVar, z12.e);
                        return exc;
                    }
                    int i23 = z72.a;
                    rh rhVar4 = this.b;
                    ci ciVar12 = e62.e;
                    rhVar4.g(50, 9, ciVar12);
                    vh vhVar3 = (vh) this.c;
                    int i24 = c82.b;
                    vhVar3.b(ciVar12, z12.e);
                }
                return null;
        }
    }

    public m52(rh rhVar, vh vhVar) {
        this.b = rhVar;
        this.c = vhVar;
    }
}
