package defpackage;

import android.content.Context;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hr implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hr(zm0 zm0Var, boolean z, String str, Context context) {
        this.a = 2;
        this.d = zm0Var;
        this.c = z;
        this.b = str;
        this.e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kr krVar;
        switch (this.a) {
            case 0:
                pr prVar = (pr) this.d;
                String str = this.b;
                boolean z = this.c;
                zw zwVar = (zw) this.e;
                prVar.getClass();
                try {
                    JSONObject jSONObjectA = prVar.a("/credit/wait/claim", new JSONObject().put("nonce", str).put("noAd", z));
                    String strOptString = jSONObjectA.optString("result", "");
                    strOptString.getClass();
                    int i = 4;
                    switch (strOptString) {
                        case "TOO_EARLY":
                            i = 2;
                            break;
                        case "OK":
                            i = 0;
                            break;
                        case "FULL":
                            i = 3;
                            break;
                        case "COOLDOWN":
                            break;
                        case "NO_SESSION":
                            i = 1;
                            break;
                        case "DENIED":
                            i = 6;
                            break;
                        default:
                            i = 5;
                            break;
                    }
                    double dK = i == 0 ? pr.k(jSONObjectA.optDouble("granted", 0.0d)) / 10.0d : 0.0d;
                    jSONObjectA.optString("source", "");
                    krVar = new kr(i, dK);
                    break;
                } catch (Exception e) {
                    e.toString();
                    krVar = new kr(5, 0.0d);
                }
                prVar.c.post(new d3(9, zwVar, krVar));
                return;
            case 1:
                Context context = (Context) this.d;
                String str2 = this.b;
                boolean z2 = this.c;
                d3 d3Var = (d3) this.e;
                try {
                    gb0.b();
                    if (gb0.f != null) {
                        gb0.a(context, str2);
                    }
                    if (gb0.e.remove(str2) && z2) {
                        NebulaUserService.exec("am force-stop " + str2);
                        break;
                    }
                    return;
                } finally {
                    gb0.b.post(d3Var);
                }
            default:
                zm0 zm0Var = (zm0) this.d;
                boolean z3 = this.c;
                String str3 = this.b;
                Context context2 = (Context) this.e;
                if (cn0.g) {
                    cn0.c.post(new e4(21, zm0Var));
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = 10;
                if (!z3 && cn0.d != null && jCurrentTimeMillis - cn0.f < 30000) {
                    cn0.c.post(new c9(zm0Var, cn0.m, str3, i2));
                    return;
                }
                try {
                    cn0.k(context2, str3);
                    cn0.c.post(new c9(zm0Var, cn0.m, str3, i2));
                    return;
                } catch (Exception e2) {
                    e2.toString();
                    if (!(e2 instanceof bn0)) {
                        cn0.i(context2, 30000L);
                    }
                    cn0.f();
                    cn0.c.post(new d3(25, zm0Var, e2));
                    return;
                }
        }
    }

    public /* synthetic */ hr(Object obj, String str, boolean z, Object obj2, int i) {
        this.a = i;
        this.d = obj;
        this.b = str;
        this.c = z;
        this.e = obj2;
    }
}
