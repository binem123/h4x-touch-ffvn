package ads_mobile_sdk;

import ads_mobile_sdk.y64;
import ads_mobile_sdk.z64;
import defpackage.ch2;
import defpackage.g2;
import defpackage.gx;
import defpackage.h60;
import defpackage.ka0;
import defpackage.mi2;
import defpackage.ng2;
import defpackage.ry1;
import defpackage.tf2;
import defpackage.w52;
import defpackage.x02;
import defpackage.xy1;
import defpackage.zz1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class z64 {
    public final x02 a;
    public final defpackage.q32 b;
    public final zz1 c;
    public final b34 d;
    public final w52 e;
    public final boolean f;
    public final long g;
    public final long h;

    public z64(x02 x02Var, defpackage.q32 q32Var, zz1 zz1Var, b34 b34Var, w52 w52Var, boolean z, long j, long j2) {
        this.a = x02Var;
        this.b = q32Var;
        this.c = zz1Var;
        this.d = b34Var;
        this.e = w52Var;
        this.f = z;
        this.g = j;
        this.h = j2;
    }

    public final defpackage.i60 a() {
        defpackage.i60 i60VarR = defpackage.i60.r(this.c.a());
        xy1 xy1Var = new xy1(9);
        gx gxVar = gx.a;
        defpackage.j0 j0VarQ = i60VarR.q(Throwable.class, xy1Var, gxVar);
        x02 x02Var = this.a;
        Objects.requireNonNull(x02Var);
        return g2.s(g2.t(j0VarQ, new ry1(4, x02Var), gxVar), new mi2(this, 0), gxVar);
    }

    public final defpackage.j0 c(final int i) {
        is0 is0Var = is0.O;
        defpackage.i60 i60VarR = defpackage.i60.r(this.b.a());
        ry1 ry1Var = new ry1(5, this);
        gx gxVar = gx.a;
        defpackage.j0 j0VarQ = g2.t(g2.s(g2.t(i60VarR, ry1Var, gxVar), new mi2(this, 1), gxVar), new xy1(10), gxVar).q(ng2.class, new xy1(11), gxVar).q(ch2.class, new xy1(12), gxVar).q(tf2.class, new ka0() { // from class: ni2
            @Override // defpackage.ka0
            public final Object apply(Object obj) {
                z64 z64Var = this.a;
                if (z64Var.f) {
                    int i2 = i;
                    if (i2 < z64Var.g) {
                        z64Var.e.a(new f4(i2, 9, z64Var), z64Var.h * ((long) Math.pow(2.0d, i2)));
                    }
                }
                return y64.f;
            }
        }, gxVar);
        this.d.a(is0Var, (h60) j0VarQ);
        return j0VarQ;
    }
}
