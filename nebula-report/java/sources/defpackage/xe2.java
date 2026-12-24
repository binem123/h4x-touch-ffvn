package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class xe2 extends v42 {
    private static final xe2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    private int bitField0_;
    private boolean wasServiceAutoReconnected_;
    private lw1 purchaseExtractionResults_ = xf2.e;
    private String additionalDetails_ = "";

    static {
        xe2 xe2Var = new xe2();
        DEFAULT_INSTANCE = xe2Var;
        v42.g(xe2.class, xe2Var);
    }

    public static void p(xe2 xe2Var, boolean z) {
        xe2Var.bitField0_ |= 2;
        xe2Var.wasServiceAutoReconnected_ = z;
    }

    public static xe2 q() {
        return DEFAULT_INSTANCE;
    }

    @Override // defpackage.v42
    public final Object d(int i) {
        int iA = eu.a(i);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"bitField0_", "purchaseExtractionResults_", vd2.class, "additionalDetails_", "wasServiceAutoReconnected_"});
        }
        if (iA == 3) {
            return new xe2();
        }
        if (iA == 4) {
            return new y92(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(xe2.class);
    }
}
