package defpackage;

import ads_mobile_sdk.a72;
import ads_mobile_sdk.cx0;
import ads_mobile_sdk.is;
import ads_mobile_sdk.iz0;
import ads_mobile_sdk.vm0;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.libraries.ads.mobile.sdk.common.AdActivity;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdAssetNames;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public abstract class rg extends FrameLayout {
    public final a72 a;
    public final FrameLayout b;

    public rg(AdActivity adActivity) {
        super(adActivity);
        FrameLayout frameLayout = new FrameLayout(adActivity);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.b = frameLayout;
        this.a = new a72(this, frameLayout);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.b);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.b;
        if (!th0.g(frameLayout, view)) {
            super.bringChildToFront(frameLayout);
        }
    }

    public final y4 getAdChoicesView() {
        View b = this.a.b(NativeAdAssetNames.ASSET_ADCHOICES_CONTAINER_VIEW);
        if (b instanceof y4) {
            return (y4) b;
        }
        return null;
    }

    public final View getCallToActionView() {
        return this.a.b(NativeAdAssetNames.ASSET_CALL_TO_ACTION);
    }

    public final View getHeadlineView() {
        return this.a.b(NativeAdAssetNames.ASSET_HEADLINE);
    }

    public final View getIconView() {
        return this.a.b(NativeAdAssetNames.ASSET_ICON);
    }

    public final a72 getNativeAdViewContainer() {
        return this.a;
    }

    public final FrameLayout getOverlayFrame() {
        return this.b;
    }

    public final View getStarRatingView() {
        return this.a.b(NativeAdAssetNames.ASSET_STAR_RATING);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        cx0 cx0Var;
        GestureDetector gestureDetector;
        vm0 vm0Var;
        motionEvent.getClass();
        a72 a72Var = this.a;
        a72Var.getClass();
        synchronized (a72Var) {
            try {
                if (!a72Var.d.get()) {
                    InternalNativeAd internalNativeAd = a72Var.i;
                    if (internalNativeAd != null && (cx0Var = internalNativeAd.e) != null) {
                        iz0 iz0Var = internalNativeAd.r;
                        iz0Var.getClass();
                        Boolean bool = Boolean.FALSE;
                        is isVar = is.a;
                        if (((Boolean) iz0Var.a("gads:report_touch_event_on_intercept_touch:enabled", bool, isVar)).booleanValue()) {
                            cx0Var.a(a72Var.b, motionEvent);
                        }
                        InternalNativeAd internalNativeAd2 = a72Var.i;
                        if (internalNativeAd2 != null) {
                            iz0 iz0Var2 = internalNativeAd2.r;
                            iz0Var2.getClass();
                            if (((Boolean) iz0Var2.a("gads:native_ad_view:on_intercept_touch_event:enabled", Boolean.TRUE, isVar)).booleanValue()) {
                                InternalNativeAd internalNativeAd3 = a72Var.i;
                                if (internalNativeAd3 != null && internalNativeAd3.d()) {
                                    if (cx0Var.e() != 0 && motionEvent.getActionMasked() == 0) {
                                        cx0Var.f = new WeakReference(this);
                                    }
                                } else if (cx0Var.e() != 0) {
                                    cx0Var.f = new WeakReference(this);
                                }
                                InternalNativeAd internalNativeAd4 = a72Var.i;
                                if (internalNativeAd4 != null && (vm0Var = internalNativeAd4.s) != null) {
                                    vm0Var.a(motionEvent);
                                }
                                if (cx0Var.e() != 0 && (gestureDetector = a72Var.g) != null) {
                                    gestureDetector.onTouchEvent(motionEvent);
                                }
                            }
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        super.addView(this.b);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (th0.g(this.b, view)) {
            return;
        }
        super.removeView(view);
    }

    public final void setAdChoicesView(y4 y4Var) {
        this.a.a(y4Var, NativeAdAssetNames.ASSET_ADCHOICES_CONTAINER_VIEW);
    }

    public final void setCallToActionView(View view) {
        this.a.a(view, NativeAdAssetNames.ASSET_CALL_TO_ACTION);
    }

    public final void setHeadlineView(View view) {
        this.a.a(view, NativeAdAssetNames.ASSET_HEADLINE);
    }

    public final void setIconView(View view) {
        this.a.a(view, NativeAdAssetNames.ASSET_ICON);
    }

    public final void setStarRatingView(View view) {
        this.a.a(view, NativeAdAssetNames.ASSET_STAR_RATING);
    }
}
