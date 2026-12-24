package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class r32 extends v42 {
    private static final r32 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 5;
    public static final int f = 4;
    public static final int g = 6;
    public static final int h = 7;
    private int apiDetailsCase_ = 0;
    private Object apiDetails_;
    private int apiMethod_;
    private int billingBroadcastAction_;
    private zg2 billingResultDetails_;
    private int bitField0_;

    static {
        r32 r32Var = new r32();
        DEFAULT_INSTANCE = r32Var;
        v42.g(r32.class, r32Var);
    }

    public static r32 p(byte[] bArr) throws v12 {
        v42 v42Var = DEFAULT_INSTANCE;
        int length = bArr.length;
        oc2 oc2VarA = oc2.a();
        if (length != 0) {
            v42 v42VarN = v42Var.n();
            try {
                ye2 ye2Var = ye2.b;
                ye2Var.getClass();
                aa2 aa2VarA = ye2Var.a(v42VarN.getClass());
                sd sdVar = new sd();
                byte[] bArr2 = hx1.a;
                oc2VarA.getClass();
                aa2VarA.e(v42VarN, bArr, 0, length, sdVar);
                aa2VarA.c(v42VarN);
                v42Var = v42VarN;
            } catch (IOException e2) {
                if (e2.getCause() instanceof v12) {
                    throw ((v12) e2.getCause());
                }
                throw new v12(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                throw new v12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            } catch (l02 e3) {
                throw new v12(e3.getMessage());
            } catch (v12 e4) {
                throw e4;
            }
        }
        if (v42Var == null || v42.h(v42Var)) {
            return (r32) v42Var;
        }
        throw new v12(new l02().getMessage());
    }

    public static void q(r32 r32Var, int i) {
        r32Var.getClass();
        r32Var.apiMethod_ = yw1.c(i);
        r32Var.bitField0_ |= 1;
    }

    public static void r(r32 r32Var, hz1 hz1Var) {
        r32Var.getClass();
        r32Var.billingBroadcastAction_ = hz1Var.a;
        r32Var.bitField0_ |= 4;
    }

    public static void s(r32 r32Var, r52 r52Var) {
        r32Var.getClass();
        r32Var.apiDetails_ = r52Var;
        r32Var.apiDetailsCase_ = 6;
    }

    public static void t(r32 r32Var, xe2 xe2Var) {
        r32Var.getClass();
        r32Var.apiDetails_ = xe2Var;
        r32Var.apiDetailsCase_ = 7;
    }

    public static void u(r32 r32Var, zg2 zg2Var) {
        r32Var.getClass();
        r32Var.billingResultDetails_ = zg2Var;
        r32Var.bitField0_ |= 2;
    }

    public static q22 w() {
        return (q22) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.v42
    public final Object d(int i) {
        int iA = eu.a(i);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"apiDetails_", "apiDetailsCase_", "bitField0_", "apiMethod_", ey1.g, "billingResultDetails_", h72.class, "billingBroadcastAction_", ey1.b, r52.class, xe2.class});
        }
        if (iA == 3) {
            return new r32();
        }
        if (iA == 4) {
            return new q22(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(r32.class);
    }

    public final xe2 v() {
        return this.apiDetailsCase_ == 7 ? (xe2) this.apiDetails_ : xe2.q();
    }
}
