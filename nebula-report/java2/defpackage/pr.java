package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Base64;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class pr {
    public static volatile pr m;
    public final Context a;
    public final ExecutorService b = Executors.newSingleThreadExecutor();
    public final Handler c = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public volatile long e = 0;
    public volatile long f = 1000;
    public volatile boolean g = false;
    public volatile long h = 0;
    public volatile boolean i = false;
    public volatile long j = 10;
    public volatile long k = 50;
    public final ArrayList l = new ArrayList();

    public pr(Context context) {
        this.a = context.getApplicationContext();
        cn0.k = new t5(4, this);
        String str = cn0.h;
        if (str != null) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject("credits");
                if (optJSONObject != null) {
                    l(optJSONObject);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String b(double d) {
        return String.format(Locale.US, "%.1f", Double.valueOf(k(d) / 10.0d));
    }

    public static pr c(Context context) {
        pr prVar;
        pr prVar2 = m;
        if (prVar2 == null) {
            synchronized (pr.class) {
                try {
                    prVar = m;
                    if (prVar == null) {
                        prVar = new pr(context);
                        m = prVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return prVar;
        }
        return prVar2;
    }

    public static boolean e(Exception exc) {
        if (!(exc instanceof mr) && !(exc instanceof RemoteException) && !(exc instanceof ym0)) {
            if (exc instanceof lr) {
                int i = ((lr) exc).a;
                if (i != 429 && i != 503) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static or g(JSONObject jSONObject) {
        String optString = jSONObject.optString("nonce", "");
        String optString2 = jSONObject.optString("userId", "");
        if (!optString.isEmpty() && !optString2.isEmpty()) {
            double k = k(jSONObject.optDouble("adReward", 0.0d)) / 10.0d;
            double k2 = k(jSONObject.optDouble("noAdReward", 0.0d)) / 10.0d;
            long max = Math.max(0L, jSONObject.optLong("adWaitMs", 15000L));
            Math.max(0L, jSONObject.optLong("noAdWaitMs", 15000L));
            return new or(optString, optString2, k, k2, max, SystemClock.elapsedRealtime());
        }
        return null;
    }

    public static long k(double d) {
        return Math.round(d * 10.0d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r7 != 200) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        l((org.json.JSONObject) r2.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        return (org.json.JSONObject) r2.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        throw new defpackage.lr(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        int i = 0;
        while (true) {
            String str2 = cn0.d;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (str2 == null) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                cn0.a(this.a, false, new jr(countDownLatch, 0));
                countDownLatch.await(15L, timeUnit);
                str2 = cn0.d;
                if (str2 == null) {
                    throw new Exception("session belum ada");
                }
            }
            if (jSONObject != null) {
                jSONObject2 = new JSONObject(jSONObject.toString());
            } else {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("token", str2);
            c12 g = cn0.g(str, jSONObject2);
            int i2 = g.a;
            if (i2 != 401 || i != 0) {
                break;
            }
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            cn0.a(this.a, true, new jr(countDownLatch2, 0));
            countDownLatch2.await(15L, timeUnit);
            i++;
        }
    }

    public final boolean d() {
        if (!f() && this.e < this.f) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        if (!this.g && cn0.m <= 0) {
            return false;
        }
        return true;
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nr nrVar = (nr) obj;
            if (nrVar.c != null) {
                try {
                    a("/credit/refund", new JSONObject().put("nonce", nrVar.c));
                } catch (Exception e) {
                    e.toString();
                }
            }
        }
        arrayList.clear();
    }

    public final void i() {
        ArrayList arrayList;
        synchronized (this.l) {
            arrayList = new ArrayList(this.l);
            this.l.clear();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        INebulaBinder binder = NebulaUserService.getBinder();
        if (binder != null) {
            try {
                binder.clearSession();
            } catch (Exception unused) {
            }
        }
        this.b.execute(new d3(6, this, arrayList));
    }

    public final int j(String str, int i, ArrayList arrayList) {
        String str2;
        INebulaBinder binder = NebulaUserService.getBinder();
        if (binder != null) {
            if (i != 1) {
                str2 = "balanced";
            } else {
                str2 = "competitive";
            }
            String ticketChallenge = binder.ticketChallenge();
            if (ticketChallenge != null && !ticketChallenge.isEmpty()) {
                JSONObject a = a("/credit/spend", new JSONObject().put("gamePkg", str).put("challenge", ticketChallenge).put("mode", str2));
                String optString = a.optString("result", "");
                if ("NO_CREDIT".equals(optString)) {
                    return -1;
                }
                if ("OK".equals(optString)) {
                    JSONObject optJSONObject = a.optJSONObject("ticket");
                    nr nrVar = null;
                    String str3 = null;
                    nrVar = null;
                    nrVar = null;
                    if (optJSONObject != null) {
                        String optString2 = optJSONObject.optString("data", "");
                        String optString3 = optJSONObject.optString("sig", "");
                        if (!optString2.isEmpty() && !optString3.isEmpty()) {
                            try {
                                JSONObject jSONObject = new JSONObject(new String(Base64.decode(optString2, 11), StandardCharsets.UTF_8));
                                str3 = jSONObject.optString("nonce", null);
                                jSONObject.optString("mode", "balanced");
                                jSONObject.optDouble("cost", 0.0d);
                            } catch (Exception unused) {
                            }
                            nrVar = new nr(optString2, optString3, str3);
                        }
                    }
                    if (nrVar != null) {
                        arrayList.add(nrVar);
                        int verifyTicket = binder.verifyTicket(nrVar.a, nrVar.b, str, str2);
                        if (verifyTicket == 0) {
                            int sessionMode = binder.sessionMode(str);
                            if (sessionMode != -1) {
                                if (sessionMode == 1) {
                                    return 1;
                                }
                                return 0;
                            }
                            throw new SecurityException("sesi tidak aktif");
                        }
                        throw new SecurityException(yw1.k(verifyTicket, "tiket ditolak: "));
                    }
                    cw1.t("tiket kosong");
                    return 0;
                }
                cw1.t(yw1.m("spend: ", optString));
                return 0;
            }
            throw new Exception("challenge kosong");
        }
        throw new Exception("binder belum terhubung");
    }

    public final void l(JSONObject jSONObject) {
        if (!jSONObject.has("balance")) {
            return;
        }
        this.e = Math.max(0L, k(jSONObject.optDouble("balance", this.e / 10.0d)));
        this.f = Math.max(1L, k(jSONObject.optDouble("max", this.f / 10.0d)));
        this.g = jSONObject.optBoolean("unlimited", this.g);
        JSONObject optJSONObject = jSONObject.optJSONObject("modeCost");
        if (optJSONObject != null) {
            this.j = Math.max(1L, k(optJSONObject.optDouble("balanced", this.j / 10.0d)));
            this.k = Math.max(1L, k(optJSONObject.optDouble("competitive", this.k / 10.0d)));
        }
        this.h = Math.max(0L, jSONObject.optLong("cooldownMs", 0L)) + SystemClock.elapsedRealtime();
        this.i = true;
        this.c.post(new e4(7, this));
    }
}
