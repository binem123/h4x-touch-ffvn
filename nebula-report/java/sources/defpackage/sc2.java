package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class sc2 extends v42 {
    private static final sc2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private zg2 billingResultDetails_;
    private int bitField0_;
    private long connectionEstablishmentDurationMs_;

    static {
        sc2 sc2Var = new sc2();
        DEFAULT_INSTANCE = sc2Var;
        v42.g(sc2.class, sc2Var);
    }

    public static void p(sc2 sc2Var, long j) {
        sc2Var.bitField0_ |= 2;
        sc2Var.connectionEstablishmentDurationMs_ = j;
    }

    public static void q(sc2 sc2Var, zg2 zg2Var) {
        sc2Var.getClass();
        sc2Var.billingResultDetails_ = zg2Var;
        sc2Var.bitField0_ |= 1;
    }

    public static ub2 r() {
        return (ub2) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.v42
    public final Object d(int i) {
        int iA = eu.a(i);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"bitField0_", "billingResultDetails_", "connectionEstablishmentDurationMs_"});
        }
        if (iA == 3) {
            return new sc2();
        }
        if (iA == 4) {
            return new ub2(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(sc2.class);
    }
}
