package ads_mobile_sdk;

import defpackage.dq;
import defpackage.kz1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class sj1 implements kz1 {
    public final bi1 a;

    public sj1(bi1 bi1Var) {
        bi1Var.getClass();
        this.a = bi1Var;
    }

    @Override // defpackage.kz1
    public final Object a(d61 d61Var, Map map, dq dqVar) throws Throwable {
        String str = (String) map.get("persistentData");
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        if (str != null && !defpackage.jh1.n0(str)) {
            bi1 bi1Var = this.a;
            bi1Var.getClass();
            Object objB = bi1.b(bi1Var, str, dqVar);
            if (objB == defpackage.ar.a) {
                return objB;
            }
        }
        return mo1Var;
    }

    @Override // defpackage.kz1
    public final int g() {
        return 42;
    }
}
