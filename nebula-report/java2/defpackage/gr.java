package defpackage;

import android.widget.Toast;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ ya0 b;

    public /* synthetic */ gr(ya0 ya0Var) {
        this.b = ya0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ya0 ya0Var = this.b;
        switch (i) {
            case 0:
                int i2 = ya0Var.a;
                ab0 ab0Var = (ab0) ya0Var.e;
                if (i2 == ab0Var.C) {
                    ab0Var.D.removeCallbacks((f4) ya0Var.c);
                    ab0Var.B = false;
                    ab0Var.t(false);
                    ab0Var.r();
                    ra raVar = ab0Var.c;
                    Toast.makeText(raVar, raVar.getString(R.string.credit_needed_format, ab0Var.o(ya0Var.b)), 0).show();
                    ab0Var.u();
                    return;
                }
                return;
            default:
                int i3 = ya0Var.a;
                ab0 ab0Var2 = (ab0) ya0Var.e;
                int i4 = ab0Var2.C;
                ra raVar2 = ab0Var2.c;
                if (i3 == i4) {
                    ab0Var2.D.removeCallbacks((f4) ya0Var.c);
                    ab0Var2.B = false;
                    ab0Var2.t(false);
                    ab0Var2.r();
                    if (!raVar2.isFinishing()) {
                        Toast.makeText(raVar2, R.string.server_unavailable, 0).show();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ gr(ya0 ya0Var, Exception exc) {
        this.b = ya0Var;
    }
}
