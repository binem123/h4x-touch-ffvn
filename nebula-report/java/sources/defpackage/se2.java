package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class se2 implements sh {
    public final /* synthetic */ ob2 a;
    public final /* synthetic */ rh b;

    public se2(rh rhVar, ob2 ob2Var) {
        this.b = rhVar;
        this.a = ob2Var;
    }

    @Override // defpackage.sh
    public final void a(ci ciVar) {
        z72.g("BillingClient", "Reconnection finished with result: " + ciVar.a);
        try {
            this.a.a(ciVar);
        } catch (Throwable unused) {
            int i = z72.a;
        }
        if (this.b.A != null) {
            rh rhVar = this.b;
            oa0 oa0Var = new oa0(15, this, ciVar);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                oa0Var.run();
            } else {
                rhVar.e.post(oa0Var);
            }
        }
    }

    @Override // defpackage.sh
    public final void b() {
        z72.g("BillingClient", "Reconnection attempt failed.");
        try {
            this.a.a(e62.j);
        } catch (Throwable unused) {
            int i = z72.a;
        }
        if (this.b.A != null) {
            rh rhVar = this.b;
            g4 g4Var = new g4(24, this);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                g4Var.run();
            } else {
                rhVar.e.post(g4Var);
            }
        }
    }
}
