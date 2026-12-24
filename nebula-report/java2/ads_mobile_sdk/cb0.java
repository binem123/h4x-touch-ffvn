package ads_mobile_sdk;

import ads_mobile_sdk.z11;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class cb0 extends z11 {
    private static final cb0 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    private int bitField0_;
    private ev body_;
    private ev bodydigest_;
    private int bodylength_;
    private bb0 firstline_;
    private ev remoteIp_;
    private byte memoizedIsInitialized = 2;
    private defpackage.fc2 headers_ = l03.e();

    static {
        cb0 cb0Var = new cb0();
        DEFAULT_INSTANCE = cb0Var;
        z11.a((Class<cb0>) cb0.class, cb0Var);
    }

    public cb0() {
        ev evVar = ev.b;
        this.body_ = evVar;
        this.bodydigest_ = evVar;
        this.remoteIp_ = evVar;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d dVar, z11 z11Var) {
        int i;
        switch (defpackage.z92.a[dVar.ordinal()]) {
            case 1:
                return new cb0();
            case 2:
                return new z11.a(DEFAULT_INSTANCE);
            case 3:
                return new c63(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"bitField0_", "firstline_", "headers_", ua0.class, "body_", "bodydigest_", "bodylength_", "remoteIp_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                return z11.b(cb0.class);
            case 6:
                return Byte.valueOf(this.memoizedIsInitialized);
            case 7:
                if (z11Var == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.memoizedIsInitialized = (byte) i;
                return null;
            default:
                return null;
        }
    }
}
