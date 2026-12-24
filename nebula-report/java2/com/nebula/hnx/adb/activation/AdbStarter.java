package com.nebula.hnx.adb.activation;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import com.nebula.hnx.adb.activation.AdbStarter;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import defpackage.d3;
import defpackage.eu;
import defpackage.l0;
import defpackage.mo1;
import defpackage.v5;
import defpackage.vy0;
import defpackage.w5;
import defpackage.x5;
import java.io.EOFException;
import java.net.SocketException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class AdbStarter {
    private static final String HOST = "127.0.0.1";
    public static final String KEY_NAME = "NebulaTouch";
    private static final long MDNS_TIMEOUT_MS = 5000;
    private static final String TAG = "AdbStarter";
    private static final long TCP_READY_INTERVAL_MS = 200;
    private static final long TCP_READY_TIMEOUT_MS = 5000;
    private static final long TCP_START_TIMEOUT_MS = 15000;
    private static final AtomicBoolean sActivating = new AtomicBoolean(false);
    private static final ExecutorService sExecutor = Executors.newCachedThreadPool();
    private static final Handler sMainHandler = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public interface Callback {
        void onResult(boolean z, String str);
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Result {
        public final String message;
        public final boolean success;

        private Result(boolean z, String str) {
            this.success = z;
            this.message = str;
        }

        public static Result fail(String str) {
            return new Result(false, str);
        }

        public static Result ok(String str) {
            return new Result(true, str);
        }
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class WirelessSession {
        private final Callback callback;
        private volatile boolean cancelled;
        private final Context context;
        private AdbMdns mdns;
        private final AtomicBoolean portClaimed = new AtomicBoolean(false);
        private final Runnable timeoutRunnable = new b(this, 2);

        public WirelessSession(Context context, Callback callback) {
            this.context = context;
            this.callback = callback;
        }

        private void finish(Result result) {
            AdbStarter.sActivating.set(false);
            if (!this.cancelled) {
                AdbStarter.post(this.callback, result);
            }
        }

        public /* synthetic */ void lambda$cancel$2() {
            AdbStarter.sMainHandler.removeCallbacks(this.timeoutRunnable);
            if (this.portClaimed.compareAndSet(false, true)) {
                stopMdns();
                AdbStarter.sActivating.set(false);
            }
        }

        public /* synthetic */ void lambda$startDiscovery$0(Integer num) {
            finish(AdbStarter.startAdbClient(this.context, num.intValue()));
        }

        public /* synthetic */ void lambda$startDiscovery$1(final Integer num) {
            if (num != null && num.intValue() > 0 && this.portClaimed.compareAndSet(false, true)) {
                AdbStarter.sMainHandler.removeCallbacks(this.timeoutRunnable);
                AdbStarter.sMainHandler.post(new b(this, 4));
                AdbStarter.sExecutor.execute(new Runnable() { // from class: com.nebula.hnx.adb.activation.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdbStarter.WirelessSession.this.lambda$startDiscovery$0(num);
                    }
                });
            }
        }

        public void onTimeout() {
            if (!this.portClaimed.compareAndSet(false, true)) {
                return;
            }
            stopMdns();
            finish(Result.fail(this.context.getString(R.string.adb_error_connect)));
        }

        public void stopMdns() {
            AdbMdns adbMdns = this.mdns;
            if (adbMdns != null) {
                adbMdns.stop();
                this.mdns = null;
            }
        }

        public void cancel() {
            this.cancelled = true;
            AdbStarter.sMainHandler.post(new b(this, 3));
        }

        public void startDiscovery() {
            if (this.portClaimed.get()) {
                return;
            }
            this.mdns = new AdbMdns(this.context, AdbMdns.TLS_CONNECT, new vy0() { // from class: com.nebula.hnx.adb.activation.c
                @Override // defpackage.vy0
                public final void onChanged(Object obj) {
                    AdbStarter.WirelessSession.this.lambda$startDiscovery$1((Integer) obj);
                }
            });
            AdbStarter.sMainHandler.postDelayed(this.timeoutRunnable, 5000L);
            this.mdns.start();
        }
    }

    private AdbStarter() {
    }

    public static boolean isActivating() {
        return sActivating.get();
    }

    private static boolean isAdbdRestart(Throwable th) {
        if (!(th instanceof EOFException) && !(th instanceof SocketException)) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ void lambda$post$5(Callback callback, Result result) {
        callback.onResult(result.success, result.message);
    }

    public static /* synthetic */ mo1 lambda$startAdbClient$4(StringBuilder sb, byte[] bArr) {
        sb.append(new String(bArr));
        return null;
    }

    public static /* synthetic */ Result lambda$startAdbTcp$1(Context context) throws Exception {
        return startAdbClient(context, AdbEnvironment.getAdbTcpPort());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$startAdbTcp$2(Context context, Callback callback) {
        Result fail;
        boolean z = false;
        Future submit = sExecutor.submit(new v5(0 == true ? 1 : 0, context));
        try {
            try {
                try {
                    fail = (Result) submit.get(TCP_START_TIMEOUT_MS, TimeUnit.MILLISECONDS);
                } catch (TimeoutException unused) {
                    submit.cancel(true);
                    fail = Result.fail(context.getString(R.string.adb_tcp_timeout));
                }
            } catch (InterruptedException | ExecutionException e) {
                fail = Result.fail(String.valueOf(e.getMessage()));
            }
            post(callback, fail);
        } finally {
            sActivating.set(false);
        }
    }

    public static /* synthetic */ void lambda$stopAdbTcp$3(Context context, Callback callback) {
        Result fail;
        try {
            int adbTcpPort = AdbEnvironment.getAdbTcpPort();
            if (adbTcpPort > 0) {
                fail = stopTcp(context, adbTcpPort);
            } else {
                fail = Result.fail(context.getString(R.string.adb_tcp_not_active));
            }
            sActivating.set(false);
            post(callback, fail);
        } catch (Throwable th) {
            sActivating.set(false);
            throw th;
        }
    }

    private static AdbKey newAdbKey() {
        return new AdbKey(new PreferenceAdbKeyStore(NebulaPreferences.getPreferences()), KEY_NAME);
    }

    public static void post(Callback callback, Result result) {
        sMainHandler.post(new d3(2, callback, result));
    }

    public static Result startAdbClient(Context context, int i) {
        AdbClient adbClient;
        if (i <= 0) {
            return Result.fail(context.getString(R.string.adb_failed_to_get_port));
        }
        try {
            AdbKey newAdbKey = newAdbKey();
            int tcpPort = NebulaPreferences.getTcpPort();
            int adbTcpPort = AdbEnvironment.getAdbTcpPort();
            if (adbTcpPort > 0) {
                String.valueOf(adbTcpPort);
            }
            if (adbTcpPort != tcpPort) {
                try {
                    adbClient = new AdbClient(HOST, i, newAdbKey);
                } catch (Throwable th) {
                    if (!isAdbdRestart(th)) {
                        return Result.fail(context.getString(R.string.adb_failed_to_switch_tcp));
                    }
                }
                try {
                    adbClient.connect();
                    adbClient.command("tcpip:" + tcpPort, null);
                    adbClient.close();
                    try {
                        waitTcpReady(context, newAdbKey, tcpPort);
                        i = tcpPort;
                    } catch (Throwable unused) {
                        return Result.fail(context.getString(R.string.adb_failed_to_switch_tcp));
                    }
                } finally {
                }
            }
            StringBuilder sb = new StringBuilder();
            try {
                adbClient = new AdbClient(HOST, i, newAdbKey);
                try {
                    adbClient.connect();
                    adbClient.shellCommand(eu.n(context), new l0(1, sb));
                    adbClient.close();
                    return Result.ok(sb.toString());
                } finally {
                    try {
                        adbClient.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            } catch (Throwable th3) {
                return Result.fail("Start error: " + th3.getMessage());
            }
        } catch (Throwable th4) {
            return Result.fail("Start error: " + th4.getMessage());
        }
    }

    public static void startAdbTcp(Context context, Callback callback) {
        Context applicationContext = context.getApplicationContext();
        if (!sActivating.compareAndSet(false, true)) {
            post(callback, Result.fail(applicationContext.getString(R.string.adb_activation_running)));
        } else {
            sExecutor.execute(new x5(applicationContext, callback, 0));
        }
    }

    public static Runnable startAdbWireless(Context context, Callback callback) {
        Context applicationContext = context.getApplicationContext();
        if (!sActivating.compareAndSet(false, true)) {
            post(callback, Result.fail(applicationContext.getString(R.string.adb_activation_running)));
            return new w5(0);
        }
        WirelessSession wirelessSession = new WirelessSession(applicationContext, callback);
        sMainHandler.post(new b(wirelessSession, 0));
        return new b(wirelessSession, 1);
    }

    public static void stopAdbTcp(Context context, Callback callback) {
        Context applicationContext = context.getApplicationContext();
        if (!sActivating.compareAndSet(false, true)) {
            post(callback, Result.fail(applicationContext.getString(R.string.adb_activation_running)));
        } else {
            sExecutor.execute(new x5(applicationContext, callback, 1));
        }
    }

    public static Result stopTcp(Context context, int i) {
        boolean isAdbdRestart;
        IllegalStateException illegalStateException;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                Settings.Global.putInt(contentResolver, "adb_enabled", 1);
            }
            if (Settings.Global.getInt(contentResolver, "adb_enabled", 0) != 0) {
                AdbKey newAdbKey = newAdbKey();
                waitTcpReady(context, newAdbKey, i);
                AdbClient adbClient = new AdbClient(HOST, i, newAdbKey);
                try {
                    adbClient.connect();
                    try {
                        adbClient.command("usb:", null);
                    } finally {
                        if (!isAdbdRestart) {
                        }
                        adbClient.close();
                        return Result.ok(context.getString(R.string.adb_tcp_stopped));
                    }
                    adbClient.close();
                    return Result.ok(context.getString(R.string.adb_tcp_stopped));
                } finally {
                }
            }
            throw new IllegalStateException(context.getString(R.string.adb_is_not_enabled));
        } catch (Throwable th) {
            return Result.fail(context.getString(R.string.adb_tcp_stop_failed) + ": " + th.getMessage());
        }
    }

    public static void waitTcpReady(Context context, AdbKey adbKey, int i, long j, long j2) throws InterruptedException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Throwable th = null;
        while (SystemClock.elapsedRealtime() - elapsedRealtime < j) {
            try {
                AdbClient adbClient = new AdbClient(HOST, i, adbKey);
                try {
                    adbClient.connect();
                    adbClient.close();
                    return;
                } finally {
                }
            } catch (Throwable th2) {
                th = th2;
                Thread.sleep(j2);
            }
        }
        throw new IllegalStateException(context.getString(R.string.adb_tcp_not_ready, Integer.valueOf(i)), th);
    }

    public static void waitTcpReady(Context context, AdbKey adbKey, int i) throws InterruptedException {
        waitTcpReady(context, adbKey, i, 5000L, TCP_READY_INTERVAL_MS);
    }

    public static /* synthetic */ void lambda$startAdbWireless$0() {
    }
}
