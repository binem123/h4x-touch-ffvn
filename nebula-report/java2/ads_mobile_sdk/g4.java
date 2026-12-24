package ads_mobile_sdk;

import defpackage.cw1;
import defpackage.dq;
import defpackage.f52;
import defpackage.ih0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class g4 extends f52 {
    public final d4 c;
    public final iz0 d;

    public g4(d4 d4Var, iz0 iz0Var) {
        d4Var.getClass();
        iz0Var.getClass();
        this.c = d4Var;
        this.d = iz0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ads_mobile_sdk.gf1
    public final Object w(dq dqVar) throws Throwable {
        f4 f4Var;
        if (dqVar instanceof f4) {
            f4Var = (f4) dqVar;
            int i = f4Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                f4Var.c = i - Integer.MIN_VALUE;
            } else {
                f4Var = new f4(this, (defpackage.eq) dqVar);
            }
        } else {
            f4Var = new f4(this, (defpackage.eq) dqVar);
        }
        Object objA = f4Var.a;
        int i2 = f4Var.c;
        if (i2 == 0) {
            ih0.E(objA);
            iz0 iz0Var = this.d;
            iz0Var.getClass();
            Boolean bool = Boolean.TRUE;
            is isVar = is.a;
            if (((Boolean) iz0Var.a("gads:ad_id_init_enabled", bool, isVar)).booleanValue() && !((Boolean) iz0Var.a("gads:ad_id_init_from_signal_source_enabled", Boolean.FALSE, isVar)).booleanValue()) {
                f4Var.c = 1;
                d4 d4Var = this.c;
                d4Var.getClass();
                objA = sv.a((sv) d4Var, (defpackage.eq) f4Var);
                defpackage.ar arVar = defpackage.ar.a;
                if (objA == arVar) {
                    return arVar;
                }
            }
            return new u21(defpackage.mo1.a);
        }
        if (i2 != 1) {
            cw1.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ih0.E(objA);
        return new u21(defpackage.mo1.a);
    }
}
