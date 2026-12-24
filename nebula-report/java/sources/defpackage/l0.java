package defpackage;

import com.nebula.hnx.adb.activation.AdbStarter;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements o90 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(nw0 nw0Var, mw0 mw0Var) {
        this.a = 3;
        this.b = nw0Var;
    }

    @Override // defpackage.o90
    public final Object invoke(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return obj == ((m0) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                return AdbStarter.lambda$startAdbClient$4((StringBuilder) obj2, (byte[]) obj);
            case 2:
                return ((ks0) obj2).c(((Integer) obj).intValue());
            case 3:
                ((nw0) obj2).e(null);
                return mo1.a;
            default:
                obj.getClass();
                return ((t4) obj2).invoke();
        }
    }

    public /* synthetic */ l0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
