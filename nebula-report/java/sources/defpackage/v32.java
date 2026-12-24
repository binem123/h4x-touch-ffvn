package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class v32 extends v42 {
    private static final v32 DEFAULT_INSTANCE;
    private static final ki2 broadcastAction_converter_ = new ed0(28);
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    private zg2 billingResultDetails_;
    private int bitField0_;
    private int broadcastActionMemoizedSerializedSize;
    private boolean phoneskyHasRequiredPermission_;
    private int receiverEvent_;
    private boolean receiverRegisteredWithPermission_;
    private j12 registerFailure_;
    private String details_ = "";
    private uh2 broadcastAction_ = uf2.e;
    private lw1 purchase_ = xf2.e;

    static {
        v32 v32Var = new v32();
        DEFAULT_INSTANCE = v32Var;
        v42.g(v32.class, v32Var);
    }

    public static void p(v32 v32Var) {
        v32Var.getClass();
        v32Var.bitField0_ |= 1;
        v32Var.details_ = "ProxyBillingBroadcastReceiver";
    }

    public static void q(v32 v32Var, int i2) {
        v32Var.getClass();
        v32Var.receiverEvent_ = i82.y(i2);
        v32Var.bitField0_ |= 2;
    }

    public static void r(v32 v32Var, hz1 hz1Var) {
        v32Var.getClass();
        RandomAccess randomAccess = v32Var.broadcastAction_;
        boolean z = ((ta2) randomAccess).a;
        RandomAccess randomAccess2 = randomAccess;
        if (!z) {
            uf2 uf2Var = (uf2) randomAccess;
            uf2 uf2VarG = uf2Var.a(uf2Var.c * 2);
            v32Var.broadcastAction_ = uf2VarG;
            randomAccess2 = uf2VarG;
        }
        ((uf2) randomAccess2).e(hz1Var.a);
    }

    public static void s(v32 v32Var, j12 j12Var) {
        v32Var.getClass();
        v32Var.registerFailure_ = j12Var;
        v32Var.bitField0_ |= 32;
    }

    public static void t(v32 v32Var, zg2 zg2Var) {
        v32Var.getClass();
        v32Var.billingResultDetails_ = zg2Var;
        v32Var.bitField0_ |= 4;
    }

    public static d12 u() {
        return (d12) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.v42
    public final Object d(int i2) {
        int iA = eu.a(i2);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"bitField0_", "details_", "receiverEvent_", ey1.e, "broadcastAction_", ey1.b, "purchase_", qi2.class, "billingResultDetails_", "phoneskyHasRequiredPermission_", "receiverRegisteredWithPermission_", "registerFailure_"});
        }
        if (iA == 3) {
            return new v32();
        }
        if (iA == 4) {
            return new d12(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(v32.class);
    }
}
