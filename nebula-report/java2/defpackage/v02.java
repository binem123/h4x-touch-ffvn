package defpackage;

import ads_mobile_sdk.ag2;
import ads_mobile_sdk.le;
import ads_mobile_sdk.ma3;
import ads_mobile_sdk.me;
import ads_mobile_sdk.mf1;
import ads_mobile_sdk.ne;
import ads_mobile_sdk.xd3;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class v02 {
    /* JADX WARN: Type inference failed for: r4v1, types: [h22, ads_mobile_sdk.mf1] */
    public static th0 a(String str, boolean z, boolean z2, ma3 ma3Var) {
        me meVar = me.a;
        le leVar = le.a;
        str.getClass();
        try {
            try {
                Object newInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
                if (z) {
                    if (newInstance instanceof RtbAdapter) {
                        return new ne(new xd3((RtbAdapter) newInstance));
                    }
                } else {
                    if (newInstance instanceof pt0) {
                        pt0 pt0Var = (pt0) newInstance;
                        if (((ma3Var == ma3.f && (pt0Var instanceof MediationBannerAdapter)) || ((ma3Var == ma3.h && (pt0Var instanceof MediationInterstitialAdapter)) || (ma3Var == ma3.i && (pt0Var instanceof MediationNativeAdapter)))) && !z2) {
                            return new ne(new ag2((pt0) newInstance));
                        }
                    }
                    if (newInstance instanceof l5) {
                        return new ne(new mf1((l5) newInstance));
                    }
                }
            } catch (Exception | LinkageError unused) {
            }
            return leVar;
        } catch (Exception | LinkageError unused2) {
            return meVar;
        }
    }

    public static h22 b(v02 v02Var, String str, boolean z, ma3 ma3Var, int i) {
        if ((i & 8) != 0) {
            ma3Var = ma3.d;
        }
        v02Var.getClass();
        str.getClass();
        ma3Var.getClass();
        th0 a = a(str, z, false, ma3Var);
        if (a instanceof ne) {
            return ((ne) a).a;
        }
        return null;
    }
}
