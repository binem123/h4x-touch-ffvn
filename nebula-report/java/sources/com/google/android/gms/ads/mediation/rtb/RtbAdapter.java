package com.google.android.gms.ads.mediation.rtb;

import defpackage.au0;
import defpackage.je1;
import defpackage.l5;
import defpackage.nt0;
import defpackage.p91;
import defpackage.qt0;
import defpackage.rt0;
import defpackage.vt0;
import defpackage.xt0;
import defpackage.zt0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RtbAdapter extends l5 {
    public abstract void collectSignals(p91 p91Var, je1 je1Var);

    public void loadRtbAppOpenAd(qt0 qt0Var, nt0 nt0Var) {
        qt0Var.getClass();
        nt0Var.getClass();
        loadAppOpenAd(qt0Var, nt0Var);
    }

    public void loadRtbBannerAd(rt0 rt0Var, nt0 nt0Var) {
        rt0Var.getClass();
        nt0Var.getClass();
        loadBannerAd(rt0Var, nt0Var);
    }

    public void loadRtbInterscrollerAd(rt0 rt0Var, nt0 nt0Var) {
        rt0Var.getClass();
        nt0Var.getClass();
        loadInterscrollerAd(rt0Var, nt0Var);
    }

    public void loadRtbInterstitialAd(vt0 vt0Var, nt0 nt0Var) {
        vt0Var.getClass();
        nt0Var.getClass();
        loadInterstitialAd(vt0Var, nt0Var);
    }

    public void loadRtbNativeAd(xt0 xt0Var, nt0 nt0Var) {
        xt0Var.getClass();
        nt0Var.getClass();
        loadNativeAd(xt0Var, nt0Var);
    }

    public void loadRtbNativeAdMapper(xt0 xt0Var, nt0 nt0Var) {
        xt0Var.getClass();
        nt0Var.getClass();
        loadNativeAdMapper(xt0Var, nt0Var);
    }

    public void loadRtbRewardedAd(zt0 zt0Var, nt0 nt0Var) {
        zt0Var.getClass();
        nt0Var.getClass();
        loadRewardedAd(zt0Var, nt0Var);
    }

    public void loadRtbRewardedInterstitialAd(zt0 zt0Var, nt0 nt0Var) {
        zt0Var.getClass();
        nt0Var.getClass();
        loadRewardedInterstitialAd(zt0Var, nt0Var);
    }

    public void loadRtbSwipeableInterstitialAd(au0 au0Var, nt0 nt0Var) {
        throw null;
    }
}
