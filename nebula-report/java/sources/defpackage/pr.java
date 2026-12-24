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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("credits");
                if (jSONObjectOptJSONObject != null) {
                    l(jSONObjectOptJSONObject);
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
        if (prVar2 != null) {
            return prVar2;
        }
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

    public static boolean e(Exception exc) {
        if ((exc instanceof mr) || (exc instanceof RemoteException) || (exc instanceof ym0)) {
            return true;
        }
        if (!(exc instanceof lr)) {
            return false;
        }
        int i = ((lr) exc).a;
        return i == 429 || i == 503;
    }

    public static or g(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("nonce", "");
        String strOptString2 = jSONObject.optString("userId", "");
        if (strOptString.isEmpty() || strOptString2.isEmpty()) {
            return null;
        }
        double dK = k(jSONObject.optDouble("adReward", 0.0d)) / 10.0d;
        double dK2 = k(jSONObject.optDouble("noAdReward", 0.0d)) / 10.0d;
        long jMax = Math.max(0L, jSONObject.optLong("adWaitMs", 15000L));
        Math.max(0L, jSONObject.optLong("noAdWaitMs", 15000L));
        return new or(strOptString, strOptString2, dK, dK2, jMax, SystemClock.elapsedRealtime());
    }

    public static long k(double d) {
        return Math.round(d * 10.0d);
    }

    public final JSONObject a(String str, JSONObject jSONObject) {
        c12 c12VarG;
        int i;
        int i2 = 0;
        while (true) {
            String str2 = cn0.d;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (str2 == null) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                cn0.a(this.a, false, new jr(countDownLatch, 0));
                countDownLatch.await(15L, timeUnit);
                str2 = cn0.d;
                if (str2 == null) {
                    throw new mr("session belum ada");
                }
            }
            JSONObject jSONObject2 = jSONObject != null ? new JSONObject(jSONObject.toString()) : new JSONObject();
            jSONObject2.put("token", str2);
            c12VarG = cn0.g(str, jSONObject2);
            i = c12VarG.a;
            if (i != 401 || i2 != 0) {
                break;
            }
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            cn0.a(this.a, true, new jr(countDownLatch2, 0));
            countDownLatch2.await(15L, timeUnit);
            i2++;
        }
        if (i != 200) {
            throw new lr(i);
        }
        l((JSONObject) c12VarG.b);
        return (JSONObject) c12VarG.b;
    }

    public final boolean d() {
        return f() || this.e >= this.f;
    }

    public final boolean f() {
        return this.g || cn0.m > 0;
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

    public final int j(String str, int i, ArrayList arrayList) throws mr, RemoteException {
        INebulaBinder binder = NebulaUserService.getBinder();
        if (binder == null) {
            throw new mr("binder belum terhubung");
        }
        String str2 = i == 1 ? "competitive" : "balanced";
        String strTicketChallenge = binder.ticketChallenge();
        if (strTicketChallenge == null || strTicketChallenge.isEmpty()) {
            throw new mr("challenge kosong");
        }
        JSONObject jSONObjectA = a("/credit/spend", new JSONObject().put("gamePkg", str).put("challenge", strTicketChallenge).put("mode", str2));
        String strOptString = jSONObjectA.optString("result", "");
        if ("NO_CREDIT".equals(strOptString)) {
            return -1;
        }
        if (!"OK".equals(strOptString)) {
            cw1.t(yw1.m("spend: ", strOptString));
            return 0;
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("ticket");
        nr nrVar = null;
        String strOptString2 = null;
        nrVar = null;
        nrVar = null;
        if (jSONObjectOptJSONObject != null) {
            String strOptString3 = jSONObjectOptJSONObject.optString("data", "");
            String strOptString4 = jSONObjectOptJSONObject.optString("sig", "");
            if (!strOptString3.isEmpty() && !strOptString4.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(strOptString3, 11), StandardCharsets.UTF_8));
                    strOptString2 = jSONObject.optString("nonce", null);
                    jSONObject.optString("mode", "balanced");
                    jSONObject.optDouble("cost", 0.0d);
                } catch (Exception unused) {
                }
                nrVar = new nr(strOptString3, strOptString4, strOptString2);
            }
        }
        if (nrVar == null) {
            cw1.t("tiket kosong");
            return 0;
        }
        arrayList.add(nrVar);
        int iVerifyTicket = binder.verifyTicket(nrVar.a, nrVar.b, str, str2);
        if (iVerifyTicket != 0) {
            throw new SecurityException(yw1.k(iVerifyTicket, "tiket ditolak: "));
        }
        int iSessionMode = binder.sessionMode(str);
        if (iSessionMode != -1) {
            return iSessionMode == 1 ? 1 : 0;
        }
        throw new SecurityException("sesi tidak aktif");
    }

    public final void l(JSONObject jSONObject) {
        if (jSONObject.has("balance")) {
            this.e = Math.max(0L, k(jSONObject.optDouble("balance", this.e / 10.0d)));
            this.f = Math.max(1L, k(jSONObject.optDouble("max", this.f / 10.0d)));
            this.g = jSONObject.optBoolean("unlimited", this.g);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("modeCost");
            if (jSONObjectOptJSONObject != null) {
                this.j = Math.max(1L, k(jSONObjectOptJSONObject.optDouble("balanced", this.j / 10.0d)));
                this.k = Math.max(1L, k(jSONObjectOptJSONObject.optDouble("competitive", this.k / 10.0d)));
            }
            this.h = Math.max(0L, jSONObject.optLong("cooldownMs", 0L)) + SystemClock.elapsedRealtime();
            this.i = true;
            this.c.post(new e4(7, this));
        }
    }
}
