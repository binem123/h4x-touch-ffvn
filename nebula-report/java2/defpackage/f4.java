package defpackage;

import ads_mobile_sdk.z64;
import android.app.Dialog;
import android.content.pm.ApplicationInfo;
import android.view.View;
import android.widget.Toast;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.nebula.hnx.activity.fragment.a;
import com.nebula.hnx.activity.fragment.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.chromium.net.R;
import org.json.JSONObject;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class f4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f4(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        View view = null;
        int i2 = 1;
        int i3 = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                g4 g4Var = (g4) this.c;
                int i4 = this.b;
                View view2 = ((b) g4Var.b).Z;
                if (view2 != null) {
                    if (i4 <= 0) {
                        i3 = 8;
                    }
                    view2.setVisibility(i3);
                    return;
                }
                return;
            case 1:
                ai aiVar = (ai) this.c;
                int i5 = this.b;
                ArrayList j = aiVar.j();
                int size = j.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = j.get(i6);
                    i6++;
                    a aVar = ((f3) obj).a;
                    if (aVar.n()) {
                        switch (i82.y(i5)) {
                            case 0:
                            case 1:
                                i = R.string.billing_not_ready;
                                break;
                            case 2:
                                i = R.string.billing_sig_too_long;
                                break;
                            case 3:
                                i = 0;
                                break;
                            case 4:
                                i = R.string.billing_pending;
                                break;
                            case 5:
                                i = R.string.billing_verify_failed;
                                break;
                            case 6:
                                i = R.string.billing_not_active;
                                break;
                            case 7:
                                i = R.string.billing_token_used;
                                break;
                            case 8:
                                i = R.string.billing_retry_later;
                                break;
                            default:
                                i = R.string.billing_failed;
                                break;
                        }
                        if (i != 0) {
                            Toast.makeText(aVar.J(), i, 1).show();
                        }
                    }
                }
                return;
            case 2:
                g gVar = (g) this.c;
                int i7 = this.b;
                ai aiVar2 = (ai) gVar.c;
                aiVar2.c.post(new yh(aiVar2, (boolean) (objArr == true ? 1 : 0), i7 + 1));
                return;
            case 3:
                ya0 ya0Var = (ya0) this.c;
                int i8 = this.b;
                int i9 = ya0Var.a;
                ab0 ab0Var = (ab0) ya0Var.e;
                int i10 = ab0Var.C;
                ra raVar = ab0Var.c;
                pr prVar = ab0Var.f;
                if (i9 != i10) {
                    prVar.i();
                    return;
                }
                ab0Var.D.removeCallbacks((f4) ya0Var.c);
                if (i8 != 1) {
                    i2 = 2;
                }
                ab0Var.B = false;
                if (!raVar.isFinishing() && !raVar.isDestroyed()) {
                    ol1 ol1Var = ab0Var.k;
                    c9 c9Var = new c9(ya0Var, (ApplicationInfo) ya0Var.d, i2, 6);
                    Dialog dialog = (Dialog) ol1Var.c;
                    if (dialog != null && dialog.isShowing()) {
                        ol1Var.d(10000, 300L, new d3(10, ol1Var, c9Var));
                        return;
                    } else {
                        c9Var.run();
                        return;
                    }
                }
                ab0Var.t(false);
                prVar.i();
                return;
            case 4:
                cx cxVar = (cx) this.c;
                if (this.b == cxVar.k && cxVar.m != 5 && !cxVar.p) {
                    cxVar.h();
                    return;
                }
                return;
            case 5:
                ab0 ab0Var2 = (ab0) this.c;
                int i11 = this.b;
                ra raVar2 = ab0Var2.c;
                int i12 = ab0Var2.C;
                if (i11 == i12) {
                    ab0Var2.C = i12 + 1;
                    ab0Var2.B = false;
                    ab0Var2.t(false);
                    ab0Var2.r();
                    if (!raVar2.isFinishing()) {
                        Toast.makeText(raVar2, R.string.server_timeout, 0).show();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((cg0) this.c).t(this.b);
                return;
            case 7:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.c;
                int i13 = this.b;
                WeakReference weakReference = sideSheetBehavior.p;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                }
                if (view != null) {
                    sideSheetBehavior.y(view, i13, false);
                    return;
                }
                return;
            case 8:
                dp1 dp1Var = (dp1) this.c;
                int i14 = this.b;
                try {
                    JSONObject jSONObject = ep1.c;
                    if (jSONObject == null) {
                        jSONObject = ep1.b("https://sensix-api.com/touch".concat("/app/version"));
                        ep1.c = jSONObject;
                    }
                    if (!jSONObject.has("versionCode")) {
                        ep1.b.post(new cp1(dp1Var));
                        return;
                    }
                    int optInt = jSONObject.optInt("versionCode", i14);
                    String optString = jSONObject.optString("versionName", null);
                    String optString2 = jSONObject.optString("updateUrl", null);
                    String optString3 = jSONObject.optString("changelog", null);
                    boolean optBoolean = jSONObject.optBoolean("forceUpdate", false);
                    if (optInt > i14) {
                        ep1.b.post(new wh(dp1Var, optString, optInt, optString2, optString3, optBoolean));
                        return;
                    } else {
                        ep1.b.post(new cp1(dp1Var));
                        return;
                    }
                } catch (Exception e) {
                    ep1.b.post(new cp1(dp1Var, e));
                    return;
                }
            default:
                ((z64) this.c).c(this.b + 1);
                return;
        }
    }
}
