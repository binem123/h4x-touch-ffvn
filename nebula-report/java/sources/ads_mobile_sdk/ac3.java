package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import defpackage.ei2;
import defpackage.ih0;
import defpackage.l5;
import defpackage.wj0;
import defpackage.zt0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ac3 implements defpackage.d92 {
    public final ma3 a;
    public final defpackage.ih b;
    public final o93 c;
    public final Context d;
    public final i0 e;
    public final ko0 f;
    public final defpackage.y72 g;

    public ac3(ma3 ma3Var, defpackage.ih ihVar, o93 o93Var, Context context, i0 i0Var, ko0 ko0Var, ah0 ah0Var) {
        ma3Var.getClass();
        ihVar.getClass();
        o93Var.getClass();
        context.getClass();
        i0Var.getClass();
        ko0Var.getClass();
        ah0Var.getClass();
        this.a = ma3Var;
        this.b = ihVar;
        this.c = o93Var;
        this.d = context;
        this.e = i0Var;
        this.f = ko0Var;
        this.g = ah0Var;
    }

    @Override // defpackage.d92
    public final void a(ik3 ik3Var, l2 l2Var, defpackage.h22 h22Var, ky3 ky3Var) {
        dz1 dz1Var = (dz1) h22Var;
        ik3Var.getClass();
        l2Var.getClass();
        wj0 wj0Var = l2Var.c;
        dz1Var.getClass();
        l5 l5Var = dz1Var.a;
        ma3 ma3Var = this.a;
        ma3 ma3Var2 = ma3.REWARDED_INTERSTITIAL;
        ko0 ko0Var = this.f;
        o93 o93Var = this.c;
        defpackage.ih ihVar = this.b;
        Context context = this.d;
        if (ma3Var == ma3Var2) {
            defpackage.t61 t61VarA = o93Var.a();
            context.getClass();
            ihVar.getClass();
            t61VarA.getClass();
            wj0Var.getClass();
            ko0Var.getClass();
            ih0.h(wj0Var);
            ih0.g(ihVar, l5Var);
            t61VarA.a(context);
            ih0.i(wj0Var, t61VarA);
            l5Var.loadRewardedInterstitialAd(new zt0(), new jz1(ky3Var, 4));
            return;
        }
        Activity activityG = this.e.g();
        if (activityG != null) {
            context = activityG;
        }
        defpackage.t61 t61VarA2 = o93Var.a();
        context.getClass();
        ihVar.getClass();
        t61VarA2.getClass();
        wj0Var.getClass();
        ko0Var.getClass();
        ih0.h(wj0Var);
        ih0.g(ihVar, l5Var);
        t61VarA2.a(context);
        ih0.i(wj0Var, t61VarA2);
        l5Var.loadRewardedAd(new zt0(), new jz1(ky3Var, 4));
    }

    @Override // defpackage.d92
    public final ei2 a(ik3 ik3Var, l2 l2Var, defpackage.h22 h22Var) {
        ik3Var.getClass();
        l2Var.getClass();
        ml0 ml0Var = (ml0) this.g.get();
        defpackage.sw1 sw1Var = new defpackage.sw1((dz1) h22Var, this, 0);
        ml0Var.getClass();
        ml0Var.p = sw1Var;
        return ml0Var;
    }
}
