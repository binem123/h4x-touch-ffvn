package defpackage;

import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdAssetNames;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ww0 extends rg {
    public final View getAdvertiserView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_ADVERTISER);
    }

    public final View getBodyView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_BODY);
    }

    public final View getCreativeSummaryView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_CREATIVE_SUMMARY);
    }

    public final lt0 getMediaView() {
        View viewB = getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_MEDIA_CONTENT);
        if (viewB instanceof lt0) {
            return (lt0) viewB;
        }
        return null;
    }

    public final View getPriceView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_PRICE);
    }

    public final View getStoreView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_STORE);
    }

    public final void setAdvertiserView(View view) {
        getNativeAdViewContainer().a(view, NativeAdAssetNames.ASSET_ADVERTISER);
    }

    public final void setBodyView(View view) {
        getNativeAdViewContainer().a(view, NativeAdAssetNames.ASSET_BODY);
    }

    public final void setCreativeSummaryView(View view) {
        getNativeAdViewContainer().a(view, NativeAdAssetNames.ASSET_CREATIVE_SUMMARY);
    }

    public final void setPriceView(View view) {
        getNativeAdViewContainer().a(view, NativeAdAssetNames.ASSET_PRICE);
    }

    public final void setStoreView(View view) {
        getNativeAdViewContainer().a(view, NativeAdAssetNames.ASSET_STORE);
    }
}
