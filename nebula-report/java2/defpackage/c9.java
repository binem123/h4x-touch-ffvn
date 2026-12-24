package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetFileDescriptor;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.nebula.hnx.activity.MainActivity;
import com.nebula.hnx.activity.fragment.c;
import com.nebula.hnx.activity.service.MainForegroundService;
import com.nebula.hnx.runtime.NebulaIntNative;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c9(Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gg0 gg0Var = null;
        switch (this.a) {
            case 0:
                d9 d9Var = (d9) this.c;
                cp0 cp0Var = (cp0) this.d;
                int i = this.b;
                try {
                    if (cp0Var.isCancelled()) {
                        d9Var.l = null;
                        d9Var.cancel(false);
                    } else {
                        d9Var.r(i, cp0Var);
                    }
                    return;
                } finally {
                    d9Var.s(null);
                }
            case 1:
                po poVar = (po) this.c;
                int i2 = this.b;
                Object obj = ((p4) this.d).a;
                String str = (String) poVar.a.get(Integer.valueOf(i2));
                if (str == null) {
                    return;
                }
                u4 u4Var = (u4) poVar.e.get(str);
                if ((u4Var != null ? u4Var.a : null) == null) {
                    poVar.g.remove(str);
                    poVar.f.put(str, obj);
                    return;
                } else {
                    o4 o4Var = u4Var.a;
                    if (poVar.d.remove(str)) {
                        o4Var.e(obj);
                        return;
                    }
                    return;
                }
            case 2:
                ((po) this.c).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.d));
                return;
            case 3:
                ((zw) this.c).a(this.b, (or) this.d);
                return;
            case 4:
                ((k21) ((cw) this.c).c).j(this.b, this.d);
                return;
            case 5:
                ab0 ab0Var = (ab0) this.c;
                ApplicationInfo applicationInfo = (ApplicationInfo) this.d;
                int i3 = this.b;
                if (!ab0Var.B) {
                    ab0Var.B = true;
                    int i4 = ab0Var.C + 1;
                    ab0Var.C = i4;
                    FrameLayout frameLayout = ab0Var.o;
                    if (frameLayout != null) {
                        frameLayout.setEnabled(false);
                    }
                    si siVar = ab0Var.j;
                    if (siVar != null) {
                        siVar.setCancelable(false);
                    }
                    ab0Var.t(true);
                    f4 f4Var = new f4(i4, 5, ab0Var);
                    ab0Var.D.postDelayed(f4Var, 30000L);
                    pr prVar = ab0Var.f;
                    prVar.b.execute(new ir(prVar, applicationInfo.packageName, i3 == 1 ? 1 : 0, new ya0(ab0Var, i4, f4Var, applicationInfo, i3), 0));
                }
                NebulaIntNative.b(ab0Var.c);
                return;
            case 6:
                ya0 ya0Var = (ya0) this.c;
                ApplicationInfo applicationInfo2 = (ApplicationInfo) this.d;
                int i5 = this.b;
                ab0 ab0Var2 = (ab0) ya0Var.e;
                ra raVar = ab0Var2.c;
                fb0 fb0Var = ab0Var2.g;
                if (raVar.isFinishing() || ab0Var2.c.isDestroyed()) {
                    ab0Var2.f.i();
                    return;
                }
                si siVar2 = ab0Var2.j;
                if (siVar2 != null) {
                    try {
                        siVar2.dismiss();
                        break;
                    } catch (IllegalStateException unused) {
                    }
                }
                if (fb0Var != null) {
                    fb0Var.a.O();
                    c cVar = fb0Var.a;
                    if (i5 == 1) {
                        rc0 rc0VarM = cVar.M();
                        String str2 = applicationInfo2.packageName;
                        ((MainActivity) rc0VarM.b).setRequestedOrientation(6);
                        qb0 qb0Var = new qb0();
                        Bundle bundle = new Bundle();
                        bundle.putString("package", str2);
                        bundle.putInt("mode", i5);
                        c80 c80Var = qb0Var.r;
                        if (c80Var != null && c80Var.K()) {
                            cw1.t("Fragment already added and state has been saved");
                            return;
                        } else {
                            qb0Var.f = bundle;
                            rc0VarM.o(qb0Var, true, false);
                            return;
                        }
                    }
                    Intent launchIntentForPackage = cVar.I().getPackageManager().getLaunchIntentForPackage(applicationInfo2.packageName);
                    if (launchIntentForPackage == null) {
                        cVar.g0.i();
                        return;
                    }
                    Intent intent = new Intent(cVar.J(), (Class<?>) MainForegroundService.class);
                    intent.putExtra("com.nebula.hnx.extra.PACKAGE_NAME", applicationInfo2.packageName);
                    intent.putExtra("com.nebula.hnx.extra.GAME_MODE", i5);
                    cVar.J().startForegroundService(intent);
                    p70 p70Var = cVar.s;
                    if (p70Var == null) {
                        throw new IllegalStateException("Fragment " + cVar + " not attached to Activity");
                    }
                    p70Var.o.startActivity(launchIntentForPackage, null);
                    pr prVar2 = cVar.g0;
                    synchronized (prVar2.l) {
                        prVar2.l.clear();
                        break;
                    }
                    return;
                }
                return;
            case 7:
                qb0 qb0Var2 = (qb0) this.c;
                int i6 = this.b;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.d;
                RecyclerView recyclerView = qb0Var2.h0;
                if (recyclerView == null) {
                    return;
                }
                if (recyclerView.getPaddingLeft() == i6) {
                    qb0Var2.Y();
                    return;
                }
                RecyclerView recyclerView2 = qb0Var2.h0;
                recyclerView2.setPadding(i6, recyclerView2.getPaddingTop(), i6, qb0Var2.h0.getPaddingBottom());
                if (linearLayoutManager != null) {
                    linearLayoutManager.x = Math.max(0, qb0Var2.Q(qb0Var2.V));
                    linearLayoutManager.y = 0;
                    bo0 bo0Var = linearLayoutManager.z;
                    if (bo0Var != null) {
                        bo0Var.a = -1;
                    }
                    linearLayoutManager.o0();
                    return;
                }
                return;
            case 8:
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c;
                int i7 = this.b;
                View view = (View) this.d;
                marginLayoutParams.bottomMargin = -i7;
                view.setPadding(0, 0, 0, i7);
                view.setLayoutParams(marginLayoutParams);
                return;
            case 9:
                ii0 ii0Var = (ii0) this.c;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) this.d;
                int i8 = this.b;
                bv bvVar = ii0Var.b;
                xj xjVar = ii0Var.a;
                bvVar.h(xjVar);
                try {
                    bvVar.e(xjVar, i8, eu.t(assetFileDescriptor, true));
                    return;
                } catch (IOException | UnsupportedOperationException e) {
                    xjVar.b(new qi0("Retrieving error failed: " + e.getMessage()));
                    return;
                } catch (wm0 unused2) {
                    cw1.f("unreachable");
                    return;
                }
            default:
                ((zm0) this.c).g(this.b, (String) this.d);
                return;
        }
    }

    public /* synthetic */ c9(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
