package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class r52 extends v42 {
    private static final r52 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    private int autoServiceReconnectionAttemptCount_;
    private boolean autoServiceReconnectionAttempt_;
    private int billingApiVersion_;
    private int bitField0_;
    private long connectionEstablishmentDurationMs_;
    private int initializeRetryAttemptCount_;
    private boolean isConnectionAlreadyEstablished_;
    private int reconnectionTrigger_;

    static {
        r52 r52Var = new r52();
        DEFAULT_INSTANCE = r52Var;
        v42.g(r52.class, r52Var);
    }

    public static void p(r52 r52Var) {
        r52Var.bitField0_ |= 2;
        r52Var.isConnectionAlreadyEstablished_ = true;
    }

    public static void q(r52 r52Var, int i2) {
        r52Var.bitField0_ |= 32;
        r52Var.initializeRetryAttemptCount_ = i2;
    }

    public static void r(r52 r52Var, long j) {
        r52Var.bitField0_ |= 4;
        r52Var.connectionEstablishmentDurationMs_ = j;
    }

    public static void s(r52 r52Var, boolean z) {
        r52Var.bitField0_ |= 8;
        r52Var.autoServiceReconnectionAttempt_ = z;
    }

    public static void t(r52 r52Var, int i2) {
        r52Var.getClass();
        r52Var.reconnectionTrigger_ = i82.y(i2);
        r52Var.bitField0_ |= 64;
    }

    public static void u(r52 r52Var, int i2) {
        r52Var.bitField0_ |= 16;
        r52Var.autoServiceReconnectionAttemptCount_ = i2;
    }

    public static b32 v() {
        return (b32) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.v42
    public final Object d(int i2) {
        int iA = eu.a(i2);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005\u0007᠌\u0006", new Object[]{"bitField0_", "billingApiVersion_", "isConnectionAlreadyEstablished_", "connectionEstablishmentDurationMs_", "autoServiceReconnectionAttempt_", "autoServiceReconnectionAttemptCount_", "initializeRetryAttemptCount_", "reconnectionTrigger_", ey1.f});
        }
        if (iA == 3) {
            return new r52();
        }
        if (iA == 4) {
            return new b32(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(r52.class);
    }
}
