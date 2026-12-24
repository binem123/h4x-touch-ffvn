package defpackage;

import android.os.Build;
import com.nebula.hnx.adb.activation.AdbKeyKt;
import com.nebula.hnx.adb.activation.AdbProtocol;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class sh2 extends v42 {
    private static final sh2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 5;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    public static final int l = 10;
    public static final int m = 11;
    public static final int n = 12;
    public static final int o = 13;
    public static final int p = 14;
    public static final int q = 15;
    public static final int r = 16;
    private int androidSdkVersion_;
    private int appVersionCode_;
    private int autoServiceReconnectionSource_;
    private int billingApiVersion_;
    private long billingClientSessionId_;
    private long billingClientTransactionId_;
    private int bitField0_;
    private long buildChangelist_;
    private int deviceRamInMb_;
    private boolean isAutoServiceReconnectionEnabled_;
    private String playBillingLibraryVersion_ = "";
    private String playBillingLibraryWrapperVersion_ = "";
    private String callingPackage_ = "";
    private String deviceBrand_ = "";
    private String deviceModel_ = "";
    private String deviceManufacturer_ = "";
    private String deviceFingerprint_ = "";

    static {
        sh2 sh2Var = new sh2();
        DEFAULT_INSTANCE = sh2Var;
        v42.g(sh2.class, sh2Var);
    }

    public static void A(sh2 sh2Var, int i2) {
        sh2Var.bitField0_ |= AdbKeyKt.ANDROID_PUBKEY_MODULUS_SIZE;
        sh2Var.appVersionCode_ = i2;
    }

    public static void B(sh2 sh2Var, String str) {
        sh2Var.getClass();
        Objects.requireNonNull(str);
        sh2Var.bitField0_ |= 4;
        sh2Var.callingPackage_ = str;
    }

    public static void C(sh2 sh2Var) {
        String str = Build.MANUFACTURER;
        sh2Var.getClass();
        Objects.requireNonNull(str);
        sh2Var.bitField0_ |= AdbProtocol.A_MAXDATA;
        sh2Var.deviceManufacturer_ = str;
    }

    public static void D(sh2 sh2Var, int i2) {
        sh2Var.bitField0_ |= 16384;
        sh2Var.deviceRamInMb_ = i2;
    }

    public static void E(sh2 sh2Var) {
        String str = Build.FINGERPRINT;
        sh2Var.getClass();
        Objects.requireNonNull(str);
        sh2Var.bitField0_ |= 8192;
        sh2Var.deviceFingerprint_ = str;
    }

    public static ah2 K() {
        return (ah2) DEFAULT_INSTANCE.i();
    }

    public static void p(sh2 sh2Var) {
        sh2Var.getClass();
        sh2Var.bitField0_ |= 1;
        sh2Var.playBillingLibraryVersion_ = "9.2.1";
    }

    public static void q(sh2 sh2Var, int i2) {
        sh2Var.bitField0_ |= 8;
        sh2Var.billingApiVersion_ = i2;
    }

    public static void r(sh2 sh2Var, long j2) {
        sh2Var.bitField0_ |= 16;
        sh2Var.billingClientSessionId_ = j2;
    }

    public static void s(sh2 sh2Var, boolean z) {
        sh2Var.bitField0_ |= 64;
        sh2Var.isAutoServiceReconnectionEnabled_ = z;
    }

    public static void t(sh2 sh2Var) {
        sh2Var.bitField0_ |= 512;
        sh2Var.buildChangelist_ = 1036142202L;
    }

    public static void u(sh2 sh2Var, int i2) {
        sh2Var.getClass();
        sh2Var.autoServiceReconnectionSource_ = i82.y(i2);
        sh2Var.bitField0_ |= 32768;
    }

    public static void v(sh2 sh2Var) {
        String str = Build.BRAND;
        sh2Var.getClass();
        Objects.requireNonNull(str);
        sh2Var.bitField0_ |= 1024;
        sh2Var.deviceBrand_ = str;
    }

    public static void w(sh2 sh2Var, int i2) {
        sh2Var.bitField0_ |= 128;
        sh2Var.androidSdkVersion_ = i2;
    }

    public static void x(sh2 sh2Var, long j2) {
        sh2Var.bitField0_ |= 32;
        sh2Var.billingClientTransactionId_ = j2;
    }

    public static void y(sh2 sh2Var, String str) {
        sh2Var.getClass();
        Objects.requireNonNull(str);
        sh2Var.bitField0_ |= 2;
        sh2Var.playBillingLibraryWrapperVersion_ = str;
    }

    public static void z(sh2 sh2Var) {
        String str = Build.MODEL;
        sh2Var.getClass();
        Objects.requireNonNull(str);
        sh2Var.bitField0_ |= 2048;
        sh2Var.deviceModel_ = str;
    }

    public final int F() {
        int i2;
        int i3 = this.autoServiceReconnectionSource_;
        if (i3 != 0) {
            i2 = 2;
            if (i3 != 1) {
                if (i3 != 2) {
                    i2 = 4;
                    if (i3 != 3) {
                        i2 = i3 != 4 ? 0 : 5;
                    }
                } else {
                    i2 = 3;
                }
            }
        } else {
            i2 = 1;
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int G() {
        return this.billingApiVersion_;
    }

    public final boolean H() {
        return this.isAutoServiceReconnectionEnabled_;
    }

    public final boolean I() {
        return (this.bitField0_ & 32768) != 0;
    }

    public final boolean J() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // defpackage.v42
    public final Object d(int i2) {
        int iA = eu.a(i2);
        if (iA == 2) {
            return new kx1(DEFAULT_INSTANCE, "\u0004\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e\u0010᠌\u000f", new Object[]{"bitField0_", "playBillingLibraryVersion_", "callingPackage_", "billingApiVersion_", "billingClientSessionId_", "playBillingLibraryWrapperVersion_", "billingClientTransactionId_", "isAutoServiceReconnectionEnabled_", "androidSdkVersion_", "appVersionCode_", "buildChangelist_", "deviceBrand_", "deviceModel_", "deviceManufacturer_", "deviceFingerprint_", "deviceRamInMb_", "autoServiceReconnectionSource_", ey1.m});
        }
        if (iA == 3) {
            return new sh2();
        }
        if (iA == 4) {
            return new ah2(DEFAULT_INSTANCE);
        }
        if (iA == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iA != 6) {
            return null;
        }
        return v42.j(sh2.class);
    }
}
