package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class zz extends ne1 {
    public final d00 s;
    public final rc0 t;

    public zz(d00 d00Var, rc0 rc0Var) {
        this.s = d00Var;
        this.t = rc0Var;
    }

    public static zz L(d00 d00Var, rc0 rc0Var) throws GeneralSecurityException {
        tj tjVar = (tj) rc0Var.b;
        if (tjVar.a.length != 32) {
            throw new GeneralSecurityException(yw1.k(tjVar.a.length, "Ed25519 key must be constructed with key of length 32 bytes, not "));
        }
        if (Arrays.equals(d00Var.t.b(), b5.O(b5.F(tjVar.b())).N())) {
            return new zz(d00Var, rc0Var);
        }
        cw1.v("Ed25519 keys mismatch");
        return null;
    }

    @Override // defpackage.ne1
    public final oe1 K() {
        return this.s;
    }

    @Override // defpackage.ui
    public final i01 s() {
        return this.s.s;
    }
}
