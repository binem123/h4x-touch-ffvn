package ads_mobile_sdk;

import defpackage.cw1;
import defpackage.dq;
import defpackage.f52;
import defpackage.ih0;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class g4 extends f52 {
    public final d4 c;
    public final iz0 d;

    public g4(d4 d4Var, iz0 iz0Var) {
        d4Var.getClass();
        iz0Var.getClass();
        this.c = d4Var;
        this.d = iz0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // ads_mobile_sdk.gf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(dq dqVar) {
        f4 f4Var;
        int i;
        if (dqVar instanceof f4) {
            f4Var = (f4) dqVar;
            int i2 = f4Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f4Var.c = i2 - Integer.MIN_VALUE;
                Object obj = f4Var.a;
                i = f4Var.c;
                if (i == 0) {
                    if (i == 1) {
                        ih0.E(obj);
                    } else {
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    ih0.E(obj);
                    iz0 iz0Var = this.d;
                    iz0Var.getClass();
                    Boolean bool = Boolean.TRUE;
                    is isVar = is.a;
                    if (((Boolean) iz0Var.a("gads:ad_id_init_enabled", bool, isVar)).booleanValue() && !((Boolean) iz0Var.a("gads:ad_id_init_from_signal_source_enabled", Boolean.FALSE, isVar)).booleanValue()) {
                        f4Var.c = 1;
                        d4 d4Var = this.c;
                        d4Var.getClass();
                        obj = sv.a((sv) d4Var, (defpackage.eq) f4Var);
                        defpackage.ar arVar = defpackage.ar.a;
                        if (obj == arVar) {
                            return arVar;
                        }
                    }
                    return new u21(defpackage.mo1.a);
                }
                return new u21(defpackage.mo1.a);
            }
        }
        f4Var = new f4(this, (defpackage.eq) dqVar);
        Object obj2 = f4Var.a;
        i = f4Var.c;
        if (i == 0) {
        }
        return new u21(defpackage.mo1.a);
    }
}
