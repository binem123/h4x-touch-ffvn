package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l5 implements ut0 {
    public static final k5 Companion = new k5();
    public static final String ERROR_MESSAGE_METHOD_NOT_FOUND = "Method is not found";

    public abstract hq1 getSDKVersionInfo();

    public abstract hq1 getVersionInfo();

    public abstract void initialize(Context context, yg0 yg0Var, List<tt0> list);

    public void loadAppOpenAd(qt0 qt0Var, nt0 nt0Var) {
        qt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support app open ads.")));
    }

    public void loadBannerAd(rt0 rt0Var, nt0 nt0Var) {
        rt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support banner ads.")));
    }

    public void loadInterscrollerAd(rt0 rt0Var, nt0 nt0Var) {
        rt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support interscroller ads.")));
    }

    public void loadInterstitialAd(vt0 vt0Var, nt0 nt0Var) {
        vt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support interstitial ads.")));
    }

    public void loadNativeAd(xt0 xt0Var, nt0 nt0Var) {
        xt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support native ads.")));
    }

    public void loadNativeAdMapper(xt0 xt0Var, nt0 nt0Var) {
        xt0Var.getClass();
        nt0Var.getClass();
        throw new IllegalStateException(ERROR_MESSAGE_METHOD_NOT_FOUND);
    }

    public void loadRewardedAd(zt0 zt0Var, nt0 nt0Var) {
        zt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support rewarded ads.")));
    }

    public void loadRewardedInterstitialAd(zt0 zt0Var, nt0 nt0Var) {
        zt0Var.getClass();
        nt0Var.getClass();
        nt0Var.onFailure(new z4(getClass().getSimpleName().concat(" does not support rewarded interstitial ads.")));
    }
}
