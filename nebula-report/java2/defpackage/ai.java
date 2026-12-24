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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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
        rh rhVar;
        this.a = context;
        qh qhVar = new qh(context);
        qhVar.c = new vh(this);
        qhVar.a = new ed0(17);
        qhVar.d = 2;
        if (context != null) {
            if (qhVar.c != null) {
                if (qhVar.a != null) {
                    qhVar.a.getClass();
                    vh vhVar = qhVar.c;
                    ed0 ed0Var = qhVar.a;
                    if (vhVar != null) {
                        vh vhVar2 = qhVar.c;
                        if (qhVar.a()) {
                            rhVar = new l52(ed0Var, context, vhVar2, qhVar);
                        } else {
                            rhVar = new rh(ed0Var, context, vhVar2, qhVar);
                        }
                    } else if (qhVar.a()) {
                        rhVar = new l52(ed0Var, context, qhVar);
                    } else {
                        rhVar = new rh(ed0Var, context, qhVar);
                    }
                    this.b = rhVar;
                    return;
                }
                cw1.h("Pending purchases for one-time products must be supported.");
                throw null;
            }
            cw1.h("Please provide a valid listener for purchases updates.");
            throw null;
        }
        cw1.h("Please provide a valid Context.");
        throw null;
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
                } finally {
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
        h21 a = a((i21) this.e.get(str));
        if (a != null) {
            ArrayList arrayList = (ArrayList) a.c.b;
            if (arrayList.isEmpty()) {
                return null;
            }
            return ((g21) arrayList.get(arrayList.size() - 1)).a;
        }
        return null;
    }

    public final void f(g31 g31Var, boolean z) {
        c7 c7Var;
        c7 c7Var2;
        JSONObject jSONObject = g31Var.c;
        JSONObject jSONObject2 = g31Var.c;
        if (jSONObject.optInt("purchaseState", 1) != 4) {
            if (jSONObject2.optInt("purchaseState", 1) != 4) {
                String deviceSignature = NebulaUserService.getDeviceSignature();
                String str = null;
                if (deviceSignature == null || deviceSignature.isEmpty()) {
                    String optString = jSONObject2.optString("obfuscatedAccountId");
                    String optString2 = jSONObject2.optString("obfuscatedProfileId");
                    if (optString == null && optString2 == null) {
                        c7Var = null;
                    } else {
                        c7Var = new c7(optString, 22);
                    }
                    if (c7Var != null) {
                        String optString3 = jSONObject2.optString("obfuscatedAccountId");
                        String optString4 = jSONObject2.optString("obfuscatedProfileId");
                        if (optString3 == null && optString4 == null) {
                            c7Var2 = null;
                        } else {
                            c7Var2 = new c7(optString3, 22);
                        }
                        deviceSignature = c7Var2.b;
                    }
                }
                String str2 = deviceSignature;
                if (str2 != null && !str2.isEmpty()) {
                    if (this.f.add(g31Var.b())) {
                        if (!g31Var.a().isEmpty()) {
                            str = (String) g31Var.a().get(0);
                        }
                        this.d.execute(new wh(this, g31Var, str2, str, z, 0, 0));
                        return;
                    }
                    return;
                }
                if (z) {
                    g(2);
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            g(5);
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
            ci x = rhVar.x();
            rhVar.g(25, 9, x);
            int i = c82.b;
            vhVar.b(x, z12.e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [j31, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [j31, java.lang.Object] */
    public final void i() {
        ArrayList arrayList = new ArrayList();
        for (String str : j) {
            c7 c7Var = new c7(26);
            c7Var.b = str;
            if (str != null) {
                arrayList.add(new k31(c7Var));
            } else {
                cw1.h("Product id must be provided.");
                return;
            }
        }
        ?? obj = new Object();
        if (!arrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ((k31) obj2).getClass();
                hashSet.add("subs");
            }
            if (hashSet.size() <= 1) {
                int i2 = c82.b;
                z12 l2 = c82.l(arrayList.toArray());
                obj.a = l2;
                if (l2 != null) {
                    ?? obj3 = new Object();
                    obj3.a = obj.a;
                    this.b.H(obj3, new vh(this));
                    return;
                }
                cw1.h("Product list must be set to a non empty list.");
                return;
            }
            cw1.h("All products should be of the same product type.");
            return;
        }
        cw1.h("Product list cannot be empty.");
    }

    public final ArrayList j() {
        ArrayList arrayList;
        synchronized (this.h) {
            arrayList = new ArrayList(this.h);
        }
        return arrayList;
    }
}
