package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class qi2 extends v42 {
    private static final qi2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    private int bitField0_;
    private int purchaseState_;
    private lw1 productId_ = xf2.e;
    private String packageName_ = "";

    static {
        qi2 qi2Var = new qi2();
        DEFAULT_INSTANCE = qi2Var;
        v42.g(qi2.class, qi2Var);
    }

    @Override // defpackage.v42
    public final Object d(int i) {
        int iA = eu.a(i);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"bitField0_", "productId_", "purchaseState_", "packageName_"});
        }
        if (iA == 3) {
            return new qi2();
        }
        if (iA == 4) {
            return new fx1(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(qi2.class);
    }
}
