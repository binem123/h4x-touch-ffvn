package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wh implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;

    public /* synthetic */ wh(dp1 dp1Var, String str, int i, String str2, String str3, boolean z) {
        this.a = 2;
        this.b = dp1Var;
        this.d = str;
        this.g = i;
        this.e = str2;
        this.c = str3;
        this.f = z;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i;
        int iN;
        switch (this.a) {
            case 0:
                ai aiVar = (ai) this.b;
                g31 g31Var = (g31) this.c;
                String str = this.d;
                String str2 = this.e;
                boolean z = this.f;
                int i2 = this.g;
                String strB = g31Var.b();
                Context context = aiVar.a;
                String packageName = context.getPackageName();
                String strOptString = g31Var.c.optString("orderId");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = null;
                }
                Context applicationContext = context.getApplicationContext();
                boolean z2 = false;
                while (true) {
                    String str3 = cn0.d;
                    i = 5;
                    if (str3 != null) {
                        try {
                            iN = on2.N(new JSONObject().put("token", str3).put("packageName", packageName).put("userId", str).put("productId", str2).put("purchaseToken", strB).put("orderId", strOptString));
                            if (iN != 401 && !z2) {
                                on2.w(applicationContext);
                                z2 = true;
                            } else if (iN < 200 && iN < 300) {
                                i = 1;
                            } else if (iN == 400) {
                                i = 2;
                            } else if (iN == 403) {
                                i = 3;
                            } else if (iN == 409) {
                                i = 4;
                            }
                        } catch (Exception e) {
                            e.toString();
                        }
                    } else if (!z2) {
                        on2.w(applicationContext);
                        str3 = cn0.d;
                        if (str3 != null) {
                            z2 = true;
                            iN = on2.N(new JSONObject().put("token", str3).put("packageName", packageName).put("userId", str).put("productId", str2).put("purchaseToken", strB).put("orderId", strOptString));
                            if (iN != 401) {
                            }
                            if (iN < 200) {
                                if (iN == 400) {
                                    i = 2;
                                } else if (iN == 403) {
                                    i = 3;
                                } else if (iN == 409) {
                                    i = 4;
                                }
                            } else if (iN == 400) {
                                i = 2;
                            } else if (iN == 403) {
                                i = 3;
                            } else if (iN == 409) {
                                i = 4;
                            }
                        }
                    }
                }
                int iY = i82.y(i);
                int i3 = 8;
                if (iY == 0) {
                    aiVar.f.remove(strB);
                    if (!g31Var.c.optBoolean("acknowledged", true)) {
                        if (strB == null) {
                            cw1.h("Purchase token must be set");
                        } else {
                            c7 c7Var = new c7(23);
                            c7Var.b = strB;
                            aiVar.b.r(c7Var, new s8(i3));
                        }
                    }
                    aiVar.c.post(new yh(aiVar, z, 0));
                } else if (iY == 1) {
                    aiVar.c(strB, z, 6);
                } else if (iY == 3) {
                    aiVar.c(strB, z, 8);
                } else if (iY == 4) {
                    long[] jArr = ai.k;
                    if (i2 >= jArr.length) {
                        aiVar.c(strB, z, 9);
                    } else {
                        aiVar.d.schedule(new wh(aiVar, g31Var, str, str2, z, i2, 1), jArr[i2], TimeUnit.MILLISECONDS);
                    }
                } else {
                    aiVar.c(strB, z, 7);
                }
                break;
            case 1:
                ai aiVar2 = (ai) this.b;
                aiVar2.d.execute(new wh(aiVar2, (g31) this.c, this.d, this.e, this.f, this.g + 1, 0));
                break;
            default:
                ((dp1) this.b).i(this.d, this.g, this.e, (String) this.c, this.f);
                break;
        }
    }

    public /* synthetic */ wh(ai aiVar, g31 g31Var, String str, String str2, boolean z, int i, int i2) {
        this.a = i2;
        this.b = aiVar;
        this.c = g31Var;
        this.d = str;
        this.e = str2;
        this.f = z;
        this.g = i;
    }
}
