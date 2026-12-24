package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class zg2 extends v42 {
    private static final zg2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 7;
    public static final int h = 8;
    private int bitField0_;
    private int initializeRetryAttemptCount_;
    private int onPurchasesUpdatedSubResponseCode_;
    private int reason_;
    private int responseCode_;
    private String debugMessage_ = "";
    private String additionalDetails_ = "";

    static {
        zg2 zg2Var = new zg2();
        DEFAULT_INSTANCE = zg2Var;
        v42.g(zg2.class, zg2Var);
    }

    public static void p(zg2 zg2Var, int i) {
        zg2Var.bitField0_ |= 1;
        zg2Var.responseCode_ = i;
    }

    public static void q(zg2 zg2Var, String str) {
        zg2Var.getClass();
        Objects.requireNonNull(str);
        zg2Var.bitField0_ |= 2;
        zg2Var.debugMessage_ = str;
    }

    public static void r(zg2 zg2Var, int i) {
        zg2Var.getClass();
        zg2Var.reason_ = k62.b(i);
        zg2Var.bitField0_ |= 4;
    }

    public static void s(zg2 zg2Var, int i) {
        zg2Var.bitField0_ |= 16;
        zg2Var.onPurchasesUpdatedSubResponseCode_ = i;
    }

    public static void t(zg2 zg2Var, String str) {
        zg2Var.getClass();
        Objects.requireNonNull(str);
        zg2Var.bitField0_ |= 8;
        zg2Var.additionalDetails_ = str;
    }

    public static void u(zg2 zg2Var, int i) {
        zg2Var.bitField0_ |= 32;
        zg2Var.initializeRetryAttemptCount_ = i;
    }

    public static ue2 v() {
        return (ue2) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.v42
    public final Object d(int i) {
        int iA = eu.a(i);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"bitField0_", "responseCode_", "debugMessage_", "reason_", ey1.l, "additionalDetails_", "onPurchasesUpdatedSubResponseCode_", "initializeRetryAttemptCount_"});
        }
        if (iA == 3) {
            return new zg2();
        }
        if (iA == 4) {
            return new ue2(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(zg2.class);
    }
}
