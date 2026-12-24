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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                g4 g4Var = (g4) this.c;
                int i2 = this.b;
                View view = ((b) g4Var.b).Z;
                if (view != null) {
                    view.setVisibility(i2 <= 0 ? 8 : 0);
                    break;
                }
                break;
            case 1:
                ai aiVar = (ai) this.c;
                int i3 = this.b;
                ArrayList arrayListJ = aiVar.j();
                int size = arrayListJ.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayListJ.get(i4);
                    i4++;
                    a aVar = ((f3) obj).a;
                    if (aVar.n()) {
                        switch (i82.y(i3)) {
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
                break;
            case 2:
                g gVar = (g) this.c;
                int i5 = this.b;
                ai aiVar2 = (ai) gVar.c;
                aiVar2.c.post(new yh(aiVar2, (boolean) (objArr == true ? 1 : 0), i5 + 1));
                break;
            case 3:
                ya0 ya0Var = (ya0) this.c;
                int i6 = this.b;
                int i7 = ya0Var.a;
                ab0 ab0Var = (ab0) ya0Var.e;
                int i8 = ab0Var.C;
                ra raVar = ab0Var.c;
                pr prVar = ab0Var.f;
                if (i7 == i8) {
                    ab0Var.D.removeCallbacks((f4) ya0Var.c);
                    int i9 = i6 != 1 ? 2 : 1;
                    ab0Var.B = false;
                    if (raVar.isFinishing() || raVar.isDestroyed()) {
                        ab0Var.t(false);
                        prVar.i();
                    } else {
                        ol1 ol1Var = ab0Var.k;
                        c9 c9Var = new c9(ya0Var, (ApplicationInfo) ya0Var.d, i9, 6);
                        Dialog dialog = (Dialog) ol1Var.c;
                        if (dialog != null && dialog.isShowing()) {
                            ol1Var.d(10000, 300L, new d3(10, ol1Var, c9Var));
                        } else {
                            c9Var.run();
                        }
                    }
                } else {
                    prVar.i();
                }
                break;
            case 4:
                cx cxVar = (cx) this.c;
                if (this.b == cxVar.k && cxVar.m != 5 && !cxVar.p) {
                    cxVar.h();
                    break;
                }
                break;
            case 5:
                ab0 ab0Var2 = (ab0) this.c;
                int i10 = this.b;
                ra raVar2 = ab0Var2.c;
                int i11 = ab0Var2.C;
                if (i10 == i11) {
                    ab0Var2.C = i11 + 1;
                    ab0Var2.B = false;
                    ab0Var2.t(false);
                    ab0Var2.r();
                    if (!raVar2.isFinishing()) {
                        Toast.makeText(raVar2, R.string.server_timeout, 0).show();
                    }
                    break;
                }
                break;
            case 6:
                ((cg0) this.c).t(this.b);
                break;
            case 7:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.c;
                int i12 = this.b;
                WeakReference weakReference = sideSheetBehavior.p;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null) {
                    sideSheetBehavior.y(view2, i12, false);
                }
                break;
            case 8:
                dp1 dp1Var = (dp1) this.c;
                int i13 = this.b;
                try {
                    JSONObject jSONObjectB = ep1.c;
                    if (jSONObjectB == null) {
                        jSONObjectB = ep1.b("https://sensix-api.com/touch".concat("/app/version"));
                        ep1.c = jSONObjectB;
                    }
                    if (!jSONObjectB.has("versionCode")) {
                        ep1.b.post(new cp1(dp1Var));
                    } else {
                        int iOptInt = jSONObjectB.optInt("versionCode", i13);
                        String strOptString = jSONObjectB.optString("versionName", null);
                        String strOptString2 = jSONObjectB.optString("updateUrl", null);
                        String strOptString3 = jSONObjectB.optString("changelog", null);
                        boolean zOptBoolean = jSONObjectB.optBoolean("forceUpdate", false);
                        if (iOptInt <= i13) {
                            ep1.b.post(new cp1(dp1Var));
                        } else {
                            ep1.b.post(new wh(dp1Var, strOptString, iOptInt, strOptString2, strOptString3, zOptBoolean));
                        }
                    }
                } catch (Exception e) {
                    ep1.b.post(new cp1(dp1Var, e));
                    return;
                }
                break;
            default:
                ((z64) this.c).c(this.b + 1);
                break;
        }
    }
}
