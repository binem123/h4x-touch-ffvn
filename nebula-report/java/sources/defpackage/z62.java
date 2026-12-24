package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class z62 extends v42 {
    private static final z62 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 5;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    private int apiDetailsCase_ = 0;
    private Object apiDetails_;
    private int apiMethod_;
    private int billingBroadcastAction_;
    private int bitField0_;

    static {
        z62 z62Var = new z62();
        DEFAULT_INSTANCE = z62Var;
        v42.g(z62.class, z62Var);
    }

    public static void p(z62 z62Var, int i) {
        z62Var.getClass();
        z62Var.apiMethod_ = yw1.c(i);
        z62Var.bitField0_ |= 1;
    }

    public static void q(z62 z62Var, hz1 hz1Var) {
        z62Var.getClass();
        z62Var.billingBroadcastAction_ = hz1Var.a;
        z62Var.bitField0_ |= 2;
    }

    public static void r(z62 z62Var, r52 r52Var) {
        z62Var.getClass();
        z62Var.apiDetails_ = r52Var;
        z62Var.apiDetailsCase_ = 3;
    }

    public static void s(z62 z62Var, xe2 xe2Var) {
        z62Var.getClass();
        z62Var.apiDetails_ = xe2Var;
        z62Var.apiDetailsCase_ = 4;
    }

    public static f62 u() {
        return (f62) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.v42
    public final Object d(int i) {
        int iA = eu.a(i);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"apiDetails_", "apiDetailsCase_", "bitField0_", "apiMethod_", ey1.g, h72.class, r52.class, xe2.class, "billingBroadcastAction_", ey1.b});
        }
        if (iA == 3) {
            return new z62();
        }
        if (iA == 4) {
            return new f62(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(z62.class);
    }

    public final xe2 t() {
        return this.apiDetailsCase_ == 4 ? (xe2) this.apiDetails_ : xe2.q();
    }
}
