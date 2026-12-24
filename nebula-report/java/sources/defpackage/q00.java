package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class q00 extends th0 {
    public final /* synthetic */ r00 q;

    public q00(r00 r00Var) {
        this.q = r00Var;
    }

    @Override // defpackage.th0
    public final void y(Throwable th) {
        this.q.a.d(th);
    }

    @Override // defpackage.th0
    public final void z(ol1 ol1Var) {
        r00 r00Var = this.q;
        r00Var.c = ol1Var;
        ol1 ol1Var2 = r00Var.c;
        v00 v00Var = r00Var.a;
        r00Var.b = new id(ol1Var2, v00Var.g, v00Var.i, Build.VERSION.SDK_INT >= 34 ? z00.a() : vv0.p());
        v00 v00Var2 = r00Var.a;
        ArrayList arrayList = new ArrayList();
        v00Var2.a.writeLock().lock();
        try {
            v00Var2.c = 1;
            arrayList.addAll(v00Var2.b);
            v00Var2.b.clear();
            v00Var2.a.writeLock().unlock();
            v00Var2.d.post(new bk(arrayList, v00Var2.c, (Throwable) null));
        } catch (Throwable th) {
            v00Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
