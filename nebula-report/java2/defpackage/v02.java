package defpackage;

import ads_mobile_sdk.ag2;
import ads_mobile_sdk.dz1;
import ads_mobile_sdk.le;
import ads_mobile_sdk.ma3;
import ads_mobile_sdk.me;
import ads_mobile_sdk.ne;
import ads_mobile_sdk.xd3;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class v02 {
    public static th0 a(String str, boolean z, boolean z2, ma3 ma3Var) {
        me meVar = me.a;
        le leVar = le.a;
        str.getClass();
        try {
            try {
                Object objNewInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
                if (!z) {
                    if (objNewInstance instanceof pt0) {
                        pt0 pt0Var = (pt0) objNewInstance;
                        if (((ma3Var == ma3.BANNER && (pt0Var instanceof MediationBannerAdapter)) || ((ma3Var == ma3.INTERSTITIAL && (pt0Var instanceof MediationInterstitialAdapter)) || (ma3Var == ma3.NATIVE && (pt0Var instanceof MediationNativeAdapter)))) && !z2) {
                            return new ne(new ag2((pt0) objNewInstance));
                        }
                    }
                    if (objNewInstance instanceof l5) {
                        return new ne(new dz1((l5) objNewInstance));
                    }
                } else if (objNewInstance instanceof RtbAdapter) {
                    return new ne(new xd3((RtbAdapter) objNewInstance));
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
            ma3Var = ma3.UNKNOWN;
        }
        v02Var.getClass();
        str.getClass();
        ma3Var.getClass();
        th0 th0VarA = a(str, z, false, ma3Var);
        if (th0VarA instanceof ne) {
            return ((ne) th0VarA).a;
        }
        return null;
    }
}
