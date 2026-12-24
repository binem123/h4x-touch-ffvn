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
public final /* synthetic */ class p22 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ rh b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p22(rh rhVar, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = rhVar;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x029f */
    /* JADX WARN: Code duplicated, block: B:130:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d7 A[LOOP:5: B:131:0x02d5->B:132:0x02d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [rh] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Throwable {
        ?? r18;
        yb ybVar;
        ci ciVarC;
        ArrayList arrayList;
        ai aiVar;
        int size;
        int i;
        ?? r19;
        f12 f12Var;
        Bundle bundleC;
        f12 f12Var2;
        int i2 = this.a;
        int i3 = ci.h1;
        switch (i2) {
            case 0:
                ?? r1 = this.b;
                vh vhVar = (vh) this.c;
                j31 j31Var = (j31) this.d;
                int i4 = 2;
                int i5 = 0;
                ?? r8 = 0;
                if (!r1.v(s42.m)) {
                    ci ciVar = e62.j;
                    r1.g(2, 7, ciVar);
                    int i6 = c82.b;
                    z12 z12Var = z12.e;
                    ai aiVar2 = vhVar.a;
                    if (ciVar.a == 0) {
                        j62 j62VarListIterator = z12Var.listIterator(0);
                        while (j62VarListIterator.hasNext()) {
                            i21 i21Var = (i21) j62VarListIterator.next();
                            aiVar2.e.put(i21Var.c, i21Var);
                        }
                        aiVar2.c.post(new xh(aiVar2, 0));
                    }
                } else {
                    if (r1.r) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ((k31) j31Var.a.get(0)).getClass();
                        c82 c82Var = j31Var.a;
                        int size2 = c82Var.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size2) {
                                r18 = r8;
                                ybVar = new yb(0, "", arrayList2, arrayList3);
                            } else {
                                int i8 = i7 + 20;
                                ArrayList arrayList4 = new ArrayList(c82Var.subList(i7, i8 > size2 ? size2 : i8));
                                ArrayList<String> arrayList5 = new ArrayList<>();
                                int size3 = arrayList4.size();
                                int i9 = i5;
                                while (i9 < size3) {
                                    Object obj = arrayList4.get(i9);
                                    i9++;
                                    arrayList5.add(((k31) obj).a);
                                }
                                Bundle bundle = new Bundle();
                                bundle.putStringArrayList("ITEM_ID_LIST", arrayList5);
                                bundle.putString("playBillingLibraryVersion", r1.c);
                                try {
                                    synchronized (r1.a) {
                                        try {
                                            f12Var = r1.i;
                                            break;
                                        } catch (Throwable th) {
                                            th = th;
                                            r19 = r8;
                                            while (true) {
                                                try {
                                                    throw th;
                                                } catch (DeadObjectException e) {
                                                    e = e;
                                                    ybVar = r1.a(e62.j, 43, e);
                                                    r18 = r19;
                                                    int i10 = ybVar.a;
                                                    String str = (String) ybVar.c;
                                                    ci ciVar2 = e62.a;
                                                    ciVarC = ti2.c(i10, str);
                                                    arrayList = (ArrayList) ybVar.b;
                                                    aiVar = vhVar.a;
                                                    if (ciVarC.a != 0) {
                                                        return r18;
                                                    }
                                                    size = arrayList.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        Object obj2 = arrayList.get(i);
                                                        i++;
                                                        i21 i21Var2 = (i21) obj2;
                                                        aiVar.e.put(i21Var2.c, i21Var2);
                                                    }
                                                    aiVar.c.post(new xh(aiVar, 0));
                                                    return r18;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    ybVar = r1.a(e62.h, 43, e);
                                                    r18 = r19;
                                                    int i11 = ybVar.a;
                                                    String str2 = (String) ybVar.c;
                                                    ci ciVar3 = e62.a;
                                                    ciVarC = ti2.c(i11, str2);
                                                    arrayList = (ArrayList) ybVar.b;
                                                    aiVar = vhVar.a;
                                                    if (ciVarC.a != 0) {
                                                        return r18;
                                                    }
                                                    size = arrayList.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        Object obj3 = arrayList.get(i);
                                                        i++;
                                                        i21 i21Var3 = (i21) obj3;
                                                        aiVar.e.put(i21Var3.c, i21Var3);
                                                    }
                                                    aiVar.c.post(new xh(aiVar, 0));
                                                    return r18;
                                                }
                                            }
                                        }
                                    }
                                    if (f12Var == null) {
                                        ybVar = r1.a(e62.j, i3, r8);
                                        break;
                                    } else {
                                        b22 b22Var = r1.E;
                                        if (TextUtils.isEmpty(r8)) {
                                            r1.g.getPackageName();
                                        }
                                        b22Var.getClass();
                                        b22 b22Var2 = r1.E;
                                        if (TextUtils.isEmpty(r8)) {
                                            r1.g.getPackageName();
                                        }
                                        b22Var2.getClass();
                                        b22 b22Var3 = r1.E;
                                        if (TextUtils.isEmpty(r8)) {
                                            r1.g.getPackageName();
                                        }
                                        b22Var3.getClass();
                                        b22 b22Var4 = r1.E;
                                        if (TextUtils.isEmpty(r8)) {
                                            r1.g.getPackageName();
                                        }
                                        b22Var4.getClass();
                                        r1.E.getClass();
                                        Bundle bundleK = ((jz1) f12Var).k(r1.t ? 20 : 17, r1.g.getPackageName(), bundle, z72.d(r1.A(), arrayList4, new e32(i4)));
                                        if (bundleK == null) {
                                            ybVar = r1.a(e62.q, 44, r8);
                                        } else if (bundleK.containsKey("DETAILS_LIST")) {
                                            ArrayList<String> stringArrayList = bundleK.getStringArrayList("DETAILS_LIST");
                                            if (stringArrayList == null) {
                                                ybVar = r1.a(e62.q, 46, r8);
                                            } else {
                                                ArrayList arrayList6 = new ArrayList();
                                                int size4 = stringArrayList.size();
                                                int i12 = 0;
                                                ?? r9 = r8;
                                                while (i12 < size4) {
                                                    String str3 = stringArrayList.get(i12);
                                                    i12++;
                                                    ?? r110 = r9;
                                                    try {
                                                        i21 i21Var4 = new i21(str3);
                                                        z72.g("BillingClient", "Got product details: " + i21Var4);
                                                        arrayList6.add(i21Var4);
                                                        r9 = r110;
                                                    } catch (JSONException e3) {
                                                        ci ciVar4 = e62.a;
                                                        ybVar = r1.a(ti2.c(6, "Error trying to decode SkuDetails."), 47, e3);
                                                        r18 = r110;
                                                    }
                                                }
                                                ?? r111 = r9;
                                                ArrayList<String> stringArrayList2 = bundleK.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                                new ArrayList();
                                                try {
                                                    ArrayList arrayListC = rh.c(arrayList4, arrayList6, stringArrayList2);
                                                    arrayList2.addAll(arrayList6);
                                                    arrayList3.addAll(arrayListC);
                                                    i7 = i8;
                                                    r8 = r111;
                                                    i3 = ci.h1;
                                                    i4 = 2;
                                                    i5 = 0;
                                                } catch (JSONException e4) {
                                                    ci ciVar5 = e62.a;
                                                    ybVar = r1.a(ti2.c(6, "Error trying to decode SkuDetails."), 47, e4);
                                                    r18 = r111;
                                                }
                                            }
                                        } else {
                                            int i13 = z72.i(bundleK, "BillingClient");
                                            String strE = z72.e(bundleK, "BillingClient");
                                            if (i13 != 0) {
                                                ci ciVar6 = e62.a;
                                                ybVar = r1.a(ti2.c(i13, strE), 23, r8);
                                            } else {
                                                ci ciVar7 = e62.a;
                                                ybVar = r1.a(ti2.c(6, strE), 45, r8);
                                            }
                                        }
                                    }
                                    r18 = r8;
                                } catch (DeadObjectException e5) {
                                    e = e5;
                                    r19 = r8;
                                } catch (Exception e6) {
                                    e = e6;
                                    r19 = r8;
                                }
                            }
                        }
                        int i14 = ybVar.a;
                        String str4 = (String) ybVar.c;
                        ci ciVar8 = e62.a;
                        ciVarC = ti2.c(i14, str4);
                        arrayList = (ArrayList) ybVar.b;
                        aiVar = vhVar.a;
                        if (ciVarC.a != 0) {
                            return r18;
                        }
                        size = arrayList.size();
                        i = 0;
                        while (i < size) {
                            Object obj4 = arrayList.get(i);
                            i++;
                            i21 i21Var5 = (i21) obj4;
                            aiVar.e.put(i21Var5.c, i21Var5);
                        }
                        aiVar.c.post(new xh(aiVar, 0));
                        return r18;
                    }
                    int i15 = z72.a;
                    ci ciVar9 = e62.p;
                    r1.g(20, 7, ciVar9);
                    int i16 = c82.b;
                    z12 z12Var2 = z12.e;
                    ai aiVar3 = vhVar.a;
                    if (ciVar9.a == 0) {
                        j62 j62VarListIterator2 = z12Var2.listIterator(0);
                        while (j62VarListIterator2.hasNext()) {
                            i21 i21Var6 = (i21) j62VarListIterator2.next();
                            aiVar3.e.put(i21Var6.c, i21Var6);
                        }
                        aiVar3.c.post(new xh(aiVar3, 0));
                    }
                }
                return null;
            default:
                rh rhVar = this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                try {
                    synchronized (rhVar.a) {
                        f12Var2 = rhVar.i;
                        break;
                    }
                    if (f12Var2 == null) {
                        return z72.c(e62.j, ci.h1);
                    }
                    return ((jz1) f12Var2).o(rhVar.g.getPackageName(), str5, str6);
                } catch (DeadObjectException e7) {
                    ci ciVar10 = e62.j;
                    String strA = s82.a(e7);
                    bundleC = z72.c(ciVar10, 5);
                    if (strA != null) {
                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                    }
                    return bundleC;
                } catch (Exception e8) {
                    ci ciVar11 = e62.h;
                    String strA2 = s82.a(e8);
                    bundleC = z72.c(ciVar11, 5);
                    if (strA2 != null) {
                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                    }
                    return bundleC;
                }
        }
    }
}
