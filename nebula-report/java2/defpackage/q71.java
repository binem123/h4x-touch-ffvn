package defpackage;

import ads_mobile_sdk.an1;
import ads_mobile_sdk.b53;
import ads_mobile_sdk.d21;
import ads_mobile_sdk.dp1;
import ads_mobile_sdk.f34;
import ads_mobile_sdk.gq0;
import ads_mobile_sdk.jx;
import ads_mobile_sdk.k74;
import ads_mobile_sdk.lf0;
import ads_mobile_sdk.ma3;
import ads_mobile_sdk.ok1;
import ads_mobile_sdk.tq;
import ads_mobile_sdk.vh0;
import ads_mobile_sdk.xb3;
import ads_mobile_sdk.xq;
import ads_mobile_sdk.zq;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class q71 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final ArrayList b = new ArrayList();
    public static boolean c;
    public static boolean d;
    public static xb3 e;
    public static boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Context context) {
        t61 t61Var;
        if (c) {
            return;
        }
        c = true;
        Context applicationContext = context.getApplicationContext();
        bc bcVar = new bc(26, (boolean) (0 == true ? 1 : 0));
        bcVar.b = new Bundle();
        ArrayList arrayList = new ArrayList(new rd(new String[]{"B3EEABB8EE11C2BE770B684D95219ECB"}, true));
        p61 p61Var = p61.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        q61 q61Var = q61.b;
        bcVar.c = new t61(p61Var, arrayList, q61Var);
        ArrayList arrayList2 = new ArrayList();
        for (String str : "".split(",")) {
            if (!str.trim().isEmpty()) {
                arrayList2.add(str.trim());
            }
        }
        if (arrayList2.isEmpty()) {
            t61Var = null;
        } else {
            ArrayList arrayList3 = new ArrayList(new rd(new String[]{"B3EEABB8EE11C2BE770B684D95219ECB"}, true));
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            arrayList3.add("B3EEABB8EE11C2BE770B684D95219ECB");
            t61Var = new t61(p61Var, arrayList3, q61Var);
        }
        if (t61Var != null) {
            bcVar.c = t61Var;
        }
        new Thread(new c6(8, applicationContext, bcVar, t61Var), "NebulaAdsInit").start();
    }

    public static void b() {
        d5 d5Var = new d5("ca-app-pub-3364178460447715/5401381312", new LinkedHashSet(), null, new LinkedHashMap(), new Bundle(), new HashSet(), new HashSet(), new LinkedHashMap(), null);
        j00 j00Var = new j00(21);
        xb3.d.getClass();
        c02.a.getClass();
        dp1 dp1Var = (dp1) ((vh0) d21.a()).D3.get();
        vh0 vh0Var = ((vh0) d21.a()).c;
        ma3 ma3Var = ma3.REWARDED;
        Boolean bool = Boolean.FALSE;
        ok1 ok1Var = f92.a;
        gq0 gq0Var = new gq0(new an1(ok1Var, ok1Var, (y72) ok1Var, 10));
        gq0 gq0Var2 = new gq0(new xq(vh0Var.D0, 4));
        ok1 ok1VarA = ok1.a(ma3Var);
        ok1 ok1VarA2 = ok1.a(bool);
        gq0 gq0Var3 = new gq0(new jx(vh0Var.V0, ok1VarA, new lf0(ok1.a(d5Var)), gq0Var2, ok1.a(bool), vh0Var.h, vh0Var.s, ok1Var));
        ok1 ok1VarA3 = ok1.a(d5Var);
        gq0 gq0Var4 = new gq0(t12.l);
        gq0 gq0Var5 = new gq0(new zq(vh0Var.r4, vh0Var.t, gq0Var, vh0Var.s, vh0Var.G, gq0Var2, ok1VarA, vh0Var.d, ok1VarA2, gq0Var3, ok1VarA3, vh0Var.t4, new gq0(new tq(gq0Var4, 15)), vh0Var.i0, 2));
        new tq(gq0Var4, 8);
        dq dqVar = null;
        k74 k74Var = new k74((b53) gq0Var5.get(), j00Var, dqVar, 1);
        dp1Var.getClass();
        f34.a(dp1Var.b, (xh1) null, new rl(dp1Var, k74Var, dqVar, 9, false), 3);
    }

    public final void c(Context context) {
        if (e != null || f) {
            return;
        }
        f = true;
        if (d) {
            b();
            return;
        }
        a(context);
        b.add(new w5(9, this));
    }
}
