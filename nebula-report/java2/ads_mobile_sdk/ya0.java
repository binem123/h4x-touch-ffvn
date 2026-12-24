package ads_mobile_sdk;

import ads_mobile_sdk.z11;
import defpackage.zf2;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class ya0 extends z11 {
    private static final ya0 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    private int bitField0_;
    private ev body_;
    private ev bodydigest_;
    private int bodylength_;
    private xa0 firstline_;
    private byte memoizedIsInitialized = 2;
    private defpackage.fc2 headers_ = l03.e();

    static {
        ya0 ya0Var = new ya0();
        DEFAULT_INSTANCE = ya0Var;
        z11.a((Class<ya0>) ya0.class, ya0Var);
    }

    public ya0() {
        ev evVar = ev.b;
        this.body_ = evVar;
        this.bodydigest_ = evVar;
    }

    public static zf2 v() {
        return (zf2) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d dVar, z11 z11Var) {
        int i;
        switch (defpackage.z92.a[dVar.ordinal()]) {
            case 1:
                return new ya0();
            case 2:
                return new z11.a(DEFAULT_INSTANCE);
            case 3:
                return new c63(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"bitField0_", "firstline_", "headers_", ua0.class, "body_", "bodydigest_", "bodylength_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                return z11.b(ya0.class);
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

    public final void a(ua0 ua0Var) {
        i iVar = (i) this.headers_;
        if (!iVar.b()) {
            this.headers_ = iVar.a(iVar.size() * 2);
        }
        this.headers_.add(ua0Var);
    }
}
