package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vh {
    public final /* synthetic */ ai a;

    public void a(ci ciVar, List list) {
        int i = ciVar.a;
        ai aiVar = this.a;
        if (i == 0 && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                aiVar.f((g31) it.next(), true);
            }
        } else if (i == 7) {
            aiVar.h();
        } else if (i != 1) {
            aiVar.g(10);
        }
    }

    public void b(ci ciVar, List list) {
        if (ciVar.a != 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g31 g31Var = (g31) it.next();
            if (g31Var.c.optInt("purchaseState", 1) != 4) {
                ai aiVar = this.a;
                if (!aiVar.g.contains(g31Var.b())) {
                    aiVar.f(g31Var, false);
                }
            }
        }
    }
}
