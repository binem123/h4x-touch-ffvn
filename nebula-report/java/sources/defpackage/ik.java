package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import androidx.lifecycle.a;
import androidx.savedstate.Recreator;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ik {
    public boolean a;
    public final Object b;
    public Object c;

    public ik(qa1 qa1Var) {
        this.b = qa1Var;
        this.c = new xa();
    }

    public void a() {
        qa1 qa1Var = (qa1) this.b;
        a aVarD = qa1Var.d();
        if (aVarD.b != gn0.b) {
            cw1.t("Restarter must be created only during owner's initialization stage");
            return;
        }
        aVarD.a(new Recreator(qa1Var));
        xa xaVar = (xa) this.c;
        if (xaVar.c) {
            cw1.t("SavedStateRegistry was already attached.");
            return;
        }
        aVarD.a(new ko(2, xaVar));
        xaVar.c = true;
        this.a = true;
    }

    public void b(Bundle bundle) {
        if (!this.a) {
            a();
        }
        a aVarD = ((qa1) this.b).d();
        if (aVarD.b.compareTo(gn0.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + aVarD.b).toString());
        }
        xa xaVar = (xa) this.c;
        if (!xaVar.c) {
            cw1.t("You must call performAttach() before calling performRestore(Bundle).");
        } else if (xaVar.d) {
            cw1.t("SavedStateRegistry was already restored.");
        } else {
            xaVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            xaVar.d = true;
        }
    }

    public void c(Bundle bundle) {
        xa xaVar = (xa) this.c;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) xaVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        ga1 ga1Var = (ga1) xaVar.f;
        ea1 ea1Var = new ea1(ga1Var);
        ga1Var.c.put(ea1Var, Boolean.FALSE);
        while (ea1Var.hasNext()) {
            Map.Entry entry = (Map.Entry) ea1Var.next();
            bundle2.putBundle((String) entry.getKey(), ((pa1) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public void d(Typeface typeface) {
        if (this.a) {
            return;
        }
        fn fnVar = (fn) ((v71) this.c).b;
        if (fnVar.l(typeface)) {
            fnVar.j(false);
        }
    }

    public void e(cu2 cu2Var) {
        synchronized (this.b) {
            try {
                ArrayDeque arrayDeque = (ArrayDeque) this.c;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.c = arrayDeque;
                }
                arrayDeque.add(cu2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(xu2 xu2Var) {
        cu2 cu2Var;
        synchronized (this.b) {
            if (((ArrayDeque) this.c) != null && !this.a) {
                this.a = true;
                while (true) {
                    synchronized (this.b) {
                        try {
                            cu2Var = (cu2) ((ArrayDeque) this.c).poll();
                            if (cu2Var == null) {
                                this.a = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    cu2Var.a(xu2Var);
                }
            }
        }
    }

    public ik() {
        this.b = new Object();
    }

    public ik(v71 v71Var, Typeface typeface) {
        this.b = typeface;
        this.c = v71Var;
    }

    public ik(ra raVar) {
        this.a = false;
        this.b = raVar;
    }
}
