package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ai {
    public static final List j = List.of("nebula_starter", "nebula_plus", "nebula_elite");
    public static final long[] k = {5000, 15000, 45000};
    public static final long[] l = {3000, 10000};
    public static volatile ai m;
    public final Context a;
    public final rh b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ScheduledExecutorService d = Executors.newSingleThreadScheduledExecutor();
    public final Map e = Collections.synchronizedMap(new HashMap());
    public final Set f = Collections.synchronizedSet(new HashSet());
    public final Set g = Collections.synchronizedSet(new HashSet());
    public final ArrayList h = new ArrayList();
    public volatile boolean i = false;

    public ai(Context context) {
        rh l52Var;
        this.a = context;
        qh qhVar = new qh(context);
        qhVar.c = new vh(this);
        qhVar.a = new ed0(17);
        qhVar.d = 2;
        if (context == null) {
            cw1.h("Please provide a valid Context.");
            throw null;
        }
        if (qhVar.c == null) {
            cw1.h("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (qhVar.a == null) {
            cw1.h("Pending purchases for one-time products must be supported.");
            throw null;
        }
        qhVar.a.getClass();
        vh vhVar = qhVar.c;
        ed0 ed0Var = qhVar.a;
        if (vhVar != null) {
            vh vhVar2 = qhVar.c;
            l52Var = qhVar.a() ? new l52(ed0Var, context, vhVar2, qhVar) : new rh(ed0Var, context, vhVar2, qhVar);
        } else {
            l52Var = qhVar.a() ? new l52(ed0Var, context, qhVar) : new rh(ed0Var, context, qhVar);
        }
        this.b = l52Var;
    }

    public static h21 a(i21 i21Var) {
        ArrayList arrayList;
        if (i21Var == null || (arrayList = i21Var.h) == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h21 h21Var = (h21) obj;
            if (h21Var.a == null) {
                return h21Var;
            }
        }
        return (h21) arrayList.get(0);
    }

    public static ai d(Context context) {
        if (m == null) {
            synchronized (ai.class) {
                try {
                    if (m == null) {
                        m = new ai(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final void b() {
        rh rhVar = this.b;
        if (rhVar.D()) {
            i();
        } else {
            rhVar.I(new zh(this));
        }
    }

    public final void c(String str, boolean z, int i) {
        this.f.remove(str);
        this.g.add(str);
        if (z) {
            g(i);
        }
    }

    public final String e(String str) {
        h21 h21VarA = a((i21) this.e.get(str));
        if (h21VarA == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) h21VarA.c.b;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((g21) arrayList.get(arrayList.size() - 1)).a;
    }

    public final void f(g31 g31Var, boolean z) {
        JSONObject jSONObject = g31Var.c;
        JSONObject jSONObject2 = g31Var.c;
        if (jSONObject.optInt("purchaseState", 1) == 4) {
            if (z) {
                g(5);
                return;
            }
            return;
        }
        if (jSONObject2.optInt("purchaseState", 1) != 4) {
            String deviceSignature = NebulaUserService.getDeviceSignature();
            if (deviceSignature == null || deviceSignature.isEmpty()) {
                String strOptString = jSONObject2.optString("obfuscatedAccountId");
                if (((strOptString == null && jSONObject2.optString("obfuscatedProfileId") == null) ? null : new c7(strOptString, 22)) != null) {
                    String strOptString2 = jSONObject2.optString("obfuscatedAccountId");
                    deviceSignature = ((strOptString2 == null && jSONObject2.optString("obfuscatedProfileId") == null) ? null : new c7(strOptString2, 22)).b;
                }
            }
            String str = deviceSignature;
            if (str == null || str.isEmpty()) {
                if (z) {
                    g(2);
                }
            } else {
                if (this.f.add(g31Var.b())) {
                    this.d.execute(new wh(this, g31Var, str, g31Var.a().isEmpty() ? null : (String) g31Var.a().get(0), z, 0, 0));
                }
            }
        }
    }

    public final void g(int i) {
        this.c.post(new f4(i, 1, this));
    }

    public final void h() {
        vh vhVar = new vh(this);
        rh rhVar = this.b;
        rhVar.getClass();
        if (rhVar.d(new m52(rhVar, vhVar), 30000L, new d02(15, rhVar, vhVar), rhVar.y()) == null) {
            ci ciVarX = rhVar.x();
            rhVar.g(25, 9, ciVarX);
            int i = c82.b;
            vhVar.b(ciVarX, z12.e);
        }
    }

    public final void i() {
        ArrayList arrayList = new ArrayList();
        for (String str : j) {
            c7 c7Var = new c7(26);
            c7Var.b = str;
            if (str == null) {
                cw1.h("Product id must be provided.");
                return;
            }
            arrayList.add(new k31(c7Var));
        }
        j31 j31Var = new j31();
        if (arrayList.isEmpty()) {
            cw1.h("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k31) obj).getClass();
            hashSet.add("subs");
        }
        if (hashSet.size() > 1) {
            cw1.h("All products should be of the same product type.");
            return;
        }
        int i2 = c82.b;
        z12 z12VarL = c82.l(arrayList.toArray());
        j31Var.a = z12VarL;
        if (z12VarL == null) {
            cw1.h("Product list must be set to a non empty list.");
            return;
        }
        j31 j31Var2 = new j31();
        j31Var2.a = j31Var.a;
        this.b.H(j31Var2, new vh(this));
    }

    public final ArrayList j() {
        ArrayList arrayList;
        synchronized (this.h) {
            arrayList = new ArrayList(this.h);
        }
        return arrayList;
    }
}
