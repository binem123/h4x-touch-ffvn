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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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
        int i;
        o4 o4Var = null;
        switch (this.a) {
            case 0:
                d9 d9Var = (d9) this.c;
                cp0 cp0Var = (cp0) this.d;
                int i2 = this.b;
                try {
                    if (cp0Var.isCancelled()) {
                        d9Var.l = null;
                        d9Var.cancel(false);
                    } else {
                        d9Var.r(i2, cp0Var);
                    }
                    d9Var.s(null);
                    return;
                } catch (Throwable th) {
                    d9Var.s(null);
                    throw th;
                }
            case 1:
                po poVar = (po) this.c;
                int i3 = this.b;
                Object obj = ((p4) this.d).a;
                String str = (String) poVar.a.get(Integer.valueOf(i3));
                if (str != null) {
                    u4 u4Var = (u4) poVar.e.get(str);
                    if (u4Var != null) {
                        o4Var = u4Var.a;
                    }
                    if (o4Var == null) {
                        poVar.g.remove(str);
                        poVar.f.put(str, obj);
                        return;
                    } else {
                        o4 o4Var2 = u4Var.a;
                        if (poVar.d.remove(str)) {
                            o4Var2.e(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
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
                int i4 = this.b;
                if (!ab0Var.B) {
                    ab0Var.B = true;
                    int i5 = ab0Var.C + 1;
                    ab0Var.C = i5;
                    FrameLayout frameLayout = ab0Var.o;
                    if (frameLayout != null) {
                        frameLayout.setEnabled(false);
                    }
                    si siVar = ab0Var.j;
                    if (siVar != null) {
                        siVar.setCancelable(false);
                    }
                    ab0Var.t(true);
                    f4 f4Var = new f4(i5, 5, ab0Var);
                    ab0Var.D.postDelayed(f4Var, 30000L);
                    pr prVar = ab0Var.f;
                    String str2 = applicationInfo.packageName;
                    if (i4 == 1) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    prVar.b.execute(new ir(prVar, str2, i, new ya0(ab0Var, i5, f4Var, applicationInfo, i4), 0));
                }
                NebulaIntNative.b(ab0Var.c);
                return;
            case 6:
                ya0 ya0Var = (ya0) this.c;
                ApplicationInfo applicationInfo2 = (ApplicationInfo) this.d;
                int i6 = this.b;
                ab0 ab0Var2 = (ab0) ya0Var.e;
                ra raVar = ab0Var2.c;
                fb0 fb0Var = ab0Var2.g;
                if (!raVar.isFinishing() && !ab0Var2.c.isDestroyed()) {
                    si siVar2 = ab0Var2.j;
                    if (siVar2 != null) {
                        try {
                            siVar2.dismiss();
                        } catch (IllegalStateException unused) {
                        }
                    }
                    if (fb0Var != null) {
                        fb0Var.a.O();
                        c cVar = fb0Var.a;
                        if (i6 == 1) {
                            rc0 M = cVar.M();
                            String str3 = applicationInfo2.packageName;
                            ((MainActivity) M.b).setRequestedOrientation(6);
                            qb0 qb0Var = new qb0();
                            Bundle bundle = new Bundle();
                            bundle.putString("package", str3);
                            bundle.putInt("mode", i6);
                            c80 c80Var = qb0Var.r;
                            if (c80Var != null && c80Var.K()) {
                                cw1.t("Fragment already added and state has been saved");
                                return;
                            } else {
                                qb0Var.f = bundle;
                                M.o(qb0Var, true, false);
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
                        intent.putExtra("com.nebula.hnx.extra.GAME_MODE", i6);
                        cVar.J().startForegroundService(intent);
                        p70 p70Var = cVar.s;
                        if (p70Var != null) {
                            p70Var.o.startActivity(launchIntentForPackage, null);
                            pr prVar2 = cVar.g0;
                            synchronized (prVar2.l) {
                                prVar2.l.clear();
                            }
                            return;
                        }
                        throw new IllegalStateException("Fragment " + cVar + " not attached to Activity");
                    }
                    return;
                }
                ab0Var2.f.i();
                return;
            case 7:
                qb0 qb0Var2 = (qb0) this.c;
                int i7 = this.b;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.d;
                RecyclerView recyclerView = qb0Var2.h0;
                if (recyclerView != null) {
                    if (recyclerView.getPaddingLeft() != i7) {
                        RecyclerView recyclerView2 = qb0Var2.h0;
                        recyclerView2.setPadding(i7, recyclerView2.getPaddingTop(), i7, qb0Var2.h0.getPaddingBottom());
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
                    }
                    qb0Var2.Y();
                    return;
                }
                return;
            case 8:
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c;
                int i8 = this.b;
                View view = (View) this.d;
                marginLayoutParams.bottomMargin = -i8;
                view.setPadding(0, 0, 0, i8);
                view.setLayoutParams(marginLayoutParams);
                return;
            case 9:
                ii0 ii0Var = (ii0) this.c;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) this.d;
                int i9 = this.b;
                bv bvVar = ii0Var.b;
                xj xjVar = ii0Var.a;
                bvVar.h(xjVar);
                try {
                    bvVar.e(xjVar, i9, eu.t(assetFileDescriptor, true));
                    return;
                } catch (IOException | UnsupportedOperationException e) {
                    xjVar.b(new Exception("Retrieving error failed: " + e.getMessage()));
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
