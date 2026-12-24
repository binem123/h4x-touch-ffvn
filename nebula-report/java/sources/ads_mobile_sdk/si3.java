package ads_mobile_sdk;

import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class si3 {
    public static final si3 d;
    public WeakReference a;
    public boolean b;
    public boolean c;

    static {
        si3 si3Var = new si3();
        si3Var.b = false;
        si3Var.c = false;
        d = si3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z, boolean z2) {
        if ((z2 || z) == (this.c || this.b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(da.c.a).iterator();
        while (it.hasNext()) {
            ea eaVar = ((ca) it.next()).d;
            boolean z3 = z2 || z;
            if (eaVar.b.get() != 0) {
                d.a$1.a((WebView) eaVar.b.get(), "setDeviceLockState", z3 ? "locked" : "unlocked");
            }
        }
    }
}
