package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Base64;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn0 {
    public static final Pattern a = Pattern.compile("[A-Za-z0-9_\\-:.]{8,128}");
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static volatile String d = null;
    public static volatile long e = 300000;
    public static volatile long f = 0;
    public static volatile boolean g = false;
    public static volatile String h = null;
    public static volatile int i = -1;
    public static volatile w5 j = null;
    public static volatile t5 k = null;
    public static ScheduledFuture l = null;
    public static volatile int m = 0;
    public static volatile long n = 0;
    public static volatile IBinder o = null;
    public static volatile xh p = null;

    public static void a(Context context, boolean z, zm0 zm0Var) {
        Context applicationContext = context.getApplicationContext();
        String deviceSignature = NebulaUserService.getDeviceSignature();
        if (deviceSignature == null || !a.matcher(deviceSignature).matches()) {
            zm0Var.e(new IllegalStateException("Device signature not ready"));
        } else {
            b.execute(new hr(zm0Var, z, deviceSignature, applicationContext));
        }
    }

    public static void b(Context context, JSONObject jSONObject) throws RemoteException, IOException {
        String strOptString = jSONObject.optString("data", "");
        String strOptString2 = jSONObject.optString("sig", "");
        INebulaBinder binder = NebulaUserService.getBinder();
        if (binder == null) {
            cw1.x("engine belum terhubung");
            return;
        }
        int iSubmitLicense = binder.submitLicense(strOptString, strOptString2);
        try {
            long[] jArrLicenseState = binder.licenseState();
            if (jArrLicenseState != null && jArrLicenseState.length >= 2) {
                m = (int) jArrLicenseState[0];
                n = jArrLicenseState[1];
            }
        } catch (Exception unused) {
        }
        if (iSubmitLicense != 0) {
            throw new SecurityException(yw1.k(iSubmitLicense, "License rejected: "));
        }
        context.getSharedPreferences("lic_cache", 0).edit().putString("d", strOptString).putString("s", strOptString2).apply();
        try {
            String str = new String(Base64.decode(strOptString, 11), StandardCharsets.UTF_8);
            h = str;
            t5 t5Var = k;
            if (t5Var != null) {
                JSONObject jSONObject2 = new JSONObject(str);
                pr prVar = (pr) t5Var.b;
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("credits");
                if (jSONObjectOptJSONObject != null) {
                    prVar.l(jSONObjectOptJSONObject);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static void c(Context context) throws Exception {
        long longVersionCode;
        try {
            longVersionCode = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
        } catch (Exception unused) {
            longVersionCode = 0;
        }
        String[] strArrD = d(longVersionCode);
        c12 c12VarG = g("/session/beat", new JSONObject().put("token", d).put("vc", longVersionCode).put("nonce", strArrD[0]).put("proof", strArrD[1]));
        int i2 = c12VarG.a;
        if (i2 == 401) {
            throw new an0();
        }
        if (i2 != 200) {
            throw new IOException("HTTP " + c12VarG.a);
        }
        if (!((JSONObject) c12VarG.b).optBoolean("update", false)) {
            b(context, ((JSONObject) c12VarG.b).getJSONObject("license"));
            return;
        }
        g = true;
        d = null;
        ScheduledFuture scheduledFuture = l;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        throw new bn0();
    }

    public static String[] d(long j2) throws RemoteException, IOException {
        INebulaBinder binder = NebulaUserService.getBinder();
        if (binder == null) {
            cw1.x("engine belum terhubung");
            return null;
        }
        String[] strArrBeginLicense = binder.beginLicense(j2);
        if (strArrBeginLicense != null && strArrBeginLicense.length >= 2 && strArrBeginLicense[0] != null && strArrBeginLicense[1] != null) {
            return strArrBeginLicense;
        }
        cw1.x("engine menolak membuat sesi");
        return null;
    }

    public static String e() {
        if (m == 0) {
            return null;
        }
        long j2 = n;
        if (j2 <= 0) {
            return null;
        }
        return new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date(j2));
    }

    public static void f() {
        int i2 = m;
        if (i2 == i) {
            return;
        }
        i = i2;
        w5 w5Var = j;
        if (w5Var != null) {
            c.post(w5Var);
        }
    }

    public static c12 g(String str, JSONObject jSONObject) throws Exception {
        JSONObject jSONObject2;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://sensix-api.com/touch".concat(str)).openConnection();
                try {
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setConnectTimeout(8000);
                    httpURLConnection2.setReadTimeout(8000);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection2.setRequestProperty("Accept", "application/json");
                    byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
                    httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                    try {
                        httpURLConnection2.connect();
                        OutputStream outputStream = httpURLConnection2.getOutputStream();
                        try {
                            outputStream.write(bytes);
                            outputStream.close();
                            int responseCode = httpURLConnection2.getResponseCode();
                            InputStream errorStream = responseCode >= 400 ? httpURLConnection2.getErrorStream() : httpURLConnection2.getInputStream();
                            String strH = errorStream != null ? h(errorStream) : "";
                            try {
                                jSONObject2 = strH.isEmpty() ? new JSONObject() : new JSONObject(strH);
                            } catch (Exception unused) {
                                jSONObject2 = new JSONObject();
                            }
                            return new c12(responseCode, jSONObject2);
                        } catch (Throwable th) {
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e2) {
                        throw new ym0(e2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw e;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public static String h(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            do {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    String string = byteArrayOutputStream.toString("UTF-8");
                    inputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } while (byteArrayOutputStream.size() <= 8192);
            throw new IOException("Response too large");
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void i(Context context, long j2) {
        ScheduledFuture scheduledFuture = l;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        if (g) {
            return;
        }
        l = b.schedule(new ya(context, 2), j2, TimeUnit.MILLISECONDS);
    }

    public static void j(Context context, String str) throws Exception {
        long longVersionCode;
        try {
            longVersionCode = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
        } catch (Exception unused) {
            longVersionCode = 0;
        }
        String[] strArrD = d(longVersionCode);
        JSONObject jSONObjectPut = new JSONObject().put("deviceSig", str).put("vc", longVersionCode).put("nonce", strArrD[0]).put("proof", strArrD[1]);
        c12 c12VarG = null;
        for (int i2 = 0; i2 < 3; i2++) {
            c12VarG = g("/session/start", jSONObjectPut);
            if (c12VarG.a != 503) {
                break;
            }
            Thread.sleep(2000L);
        }
        if (c12VarG.a != 200) {
            throw new IOException("HTTP " + c12VarG.a);
        }
        if (((JSONObject) c12VarG.b).optBoolean("update", false)) {
            g = true;
            d = null;
            ScheduledFuture scheduledFuture = l;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            throw new bn0();
        }
        String strOptString = ((JSONObject) c12VarG.b).optString("token", "");
        if (strOptString.isEmpty()) {
            cw1.x("token kosong");
            return;
        }
        d = strOptString;
        e = Math.max(60000L, ((JSONObject) c12VarG.b).optLong("beatMs", 300000L));
        b(context, ((JSONObject) c12VarG.b).getJSONObject("license"));
    }

    public static void k(Context context, String str) {
        boolean z = true;
        try {
            INebulaBinder binder = NebulaUserService.getBinder();
            if (binder == null) {
                throw new IOException("engine belum terhubung");
            }
            IBinder iBinderAsBinder = binder.asBinder();
            if (o != iBinderAsBinder) {
                o = iBinderAsBinder;
                SharedPreferences sharedPreferences = context.getSharedPreferences("lic_cache", 0);
                String string = sharedPreferences.getString("d", null);
                String string2 = sharedPreferences.getString("s", null);
                if (string != null && string2 != null) {
                    binder.restoreLicense(string, string2);
                }
                long[] jArrLicenseState = binder.licenseState();
                if (jArrLicenseState != null && jArrLicenseState.length >= 2) {
                    m = (int) jArrLicenseState[0];
                    n = jArrLicenseState[1];
                }
            }
            if (d == null) {
                j(context, str);
            } else {
                try {
                    c(context);
                    z = false;
                } catch (an0 unused) {
                    d = null;
                    j(context, str);
                }
            }
            f = System.currentTimeMillis();
            i(context, e);
            f();
            xh xhVar = p;
            if (!z || xhVar == null) {
                return;
            }
            c.post(xhVar);
        } catch (Exception unused2) {
        }
    }
}
