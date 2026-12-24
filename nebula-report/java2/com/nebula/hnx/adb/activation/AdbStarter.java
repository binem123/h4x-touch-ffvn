package com.nebula.hnx.adb.activation;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public interface Callback {
        void onResult(boolean z, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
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

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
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
            if (this.cancelled) {
                return;
            }
            AdbStarter.post(this.callback, result);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$cancel$2() {
            AdbStarter.sMainHandler.removeCallbacks(this.timeoutRunnable);
            if (this.portClaimed.compareAndSet(false, true)) {
                stopMdns();
                AdbStarter.sActivating.set(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startDiscovery$0(Integer num) {
            finish(AdbStarter.startAdbClient(this.context, num.intValue()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startDiscovery$1(final Integer num) {
            if (num == null || num.intValue() <= 0 || !this.portClaimed.compareAndSet(false, true)) {
                return;
            }
            AdbStarter.sMainHandler.removeCallbacks(this.timeoutRunnable);
            AdbStarter.sMainHandler.post(new b(this, 4));
            AdbStarter.sExecutor.execute(new Runnable() { // from class: com.nebula.hnx.adb.activation.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startDiscovery$0(num);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onTimeout() {
            if (this.portClaimed.compareAndSet(false, true)) {
                stopMdns();
                finish(Result.fail(this.context.getString(R.string.adb_error_connect)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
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
                    this.a.lambda$startDiscovery$1((Integer) obj);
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
        return (th instanceof EOFException) || (th instanceof SocketException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$post$5(Callback callback, Result result) {
        callback.onResult(result.success, result.message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mo1 lambda$startAdbClient$4(StringBuilder sb, byte[] bArr) {
        sb.append(new String(bArr));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Result lambda$startAdbTcp$1(Context context) throws Exception {
        return startAdbClient(context, AdbEnvironment.getAdbTcpPort());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAdbTcp$2(Context context, Callback callback) {
        Result resultFail;
        Future futureSubmit = sExecutor.submit(new v5(0, context));
        try {
            try {
                try {
                    resultFail = (Result) futureSubmit.get(TCP_START_TIMEOUT_MS, TimeUnit.MILLISECONDS);
                } catch (TimeoutException unused) {
                    futureSubmit.cancel(true);
                    resultFail = Result.fail(context.getString(R.string.adb_tcp_timeout));
                }
            } catch (InterruptedException | ExecutionException e) {
                resultFail = Result.fail(String.valueOf(e.getMessage()));
            }
            sActivating.set(false);
            post(callback, resultFail);
        } catch (Throwable th) {
            sActivating.set(false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopAdbTcp$3(Context context, Callback callback) {
        try {
            int adbTcpPort = AdbEnvironment.getAdbTcpPort();
            Result resultStopTcp = adbTcpPort > 0 ? stopTcp(context, adbTcpPort) : Result.fail(context.getString(R.string.adb_tcp_not_active));
            sActivating.set(false);
            post(callback, resultStopTcp);
        } catch (Throwable th) {
            sActivating.set(false);
            throw th;
        }
    }

    private static AdbKey newAdbKey() {
        return new AdbKey(new PreferenceAdbKeyStore(NebulaPreferences.getPreferences()), KEY_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void post(Callback callback, Result result) {
        sMainHandler.post(new d3(2, callback, result));
    }

    public static Result startAdbClient(Context context, int i) {
        if (i <= 0) {
            return Result.fail(context.getString(R.string.adb_failed_to_get_port));
        }
        try {
            AdbKey adbKeyNewAdbKey = newAdbKey();
            int tcpPort = NebulaPreferences.getTcpPort();
            int adbTcpPort = AdbEnvironment.getAdbTcpPort();
            if (adbTcpPort > 0) {
                String.valueOf(adbTcpPort);
            }
            if (adbTcpPort != tcpPort) {
                try {
                    AdbClient adbClient = new AdbClient(HOST, i, adbKeyNewAdbKey);
                    try {
                        adbClient.connect();
                        adbClient.command("tcpip:" + tcpPort, null);
                        adbClient.close();
                        try {
                            waitTcpReady(context, adbKeyNewAdbKey, tcpPort);
                            i = tcpPort;
                        } catch (Throwable unused) {
                            return Result.fail(context.getString(R.string.adb_failed_to_switch_tcp));
                        }
                    } catch (Throwable th) {
                        try {
                            adbClient.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (!isAdbdRestart(th3)) {
                        return Result.fail(context.getString(R.string.adb_failed_to_switch_tcp));
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            try {
                AdbClient adbClient2 = new AdbClient(HOST, i, adbKeyNewAdbKey);
                try {
                    adbClient2.connect();
                    adbClient2.shellCommand(eu.n(context), new l0(1, sb));
                    adbClient2.close();
                    return Result.ok(sb.toString());
                } catch (Throwable th4) {
                    try {
                        adbClient2.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                return Result.fail("Start error: " + th6.getMessage());
            }
        } catch (Throwable th7) {
            return Result.fail("Start error: " + th7.getMessage());
        }
    }

    public static void startAdbTcp(Context context, Callback callback) {
        Context applicationContext = context.getApplicationContext();
        int i = 0;
        if (sActivating.compareAndSet(false, true)) {
            sExecutor.execute(new x5(applicationContext, callback, i));
        } else {
            post(callback, Result.fail(applicationContext.getString(R.string.adb_activation_running)));
        }
    }

    public static Runnable startAdbWireless(Context context, Callback callback) {
        Context applicationContext = context.getApplicationContext();
        int i = 0;
        int i2 = 1;
        if (!sActivating.compareAndSet(false, true)) {
            post(callback, Result.fail(applicationContext.getString(R.string.adb_activation_running)));
            return new w5(i);
        }
        WirelessSession wirelessSession = new WirelessSession(applicationContext, callback);
        sMainHandler.post(new b(wirelessSession, i));
        return new b(wirelessSession, i2);
    }

    public static void stopAdbTcp(Context context, Callback callback) {
        Context applicationContext = context.getApplicationContext();
        int i = 1;
        if (sActivating.compareAndSet(false, true)) {
            sExecutor.execute(new x5(applicationContext, callback, i));
        } else {
            post(callback, Result.fail(applicationContext.getString(R.string.adb_activation_running)));
        }
    }

    public static Result stopTcp(Context context, int i) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                Settings.Global.putInt(contentResolver, "adb_enabled", 1);
            }
            if (Settings.Global.getInt(contentResolver, "adb_enabled", 0) == 0) {
                throw new IllegalStateException(context.getString(R.string.adb_is_not_enabled));
            }
            AdbKey adbKeyNewAdbKey = newAdbKey();
            waitTcpReady(context, adbKeyNewAdbKey, i);
            AdbClient adbClient = new AdbClient(HOST, i, adbKeyNewAdbKey);
            try {
                adbClient.connect();
                try {
                    adbClient.command("usb:", null);
                } catch (Throwable th) {
                    if (!isAdbdRestart(th)) {
                        throw new IllegalStateException(th.getMessage(), th);
                    }
                }
                adbClient.close();
                return Result.ok(context.getString(R.string.adb_tcp_stopped));
            } catch (Throwable th2) {
                try {
                    adbClient.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            return Result.fail(context.getString(R.string.adb_tcp_stop_failed) + ": " + th4.getMessage());
        }
    }

    public static void waitTcpReady(Context context, AdbKey adbKey, int i, long j, long j2) throws InterruptedException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Throwable th = null;
        while (SystemClock.elapsedRealtime() - jElapsedRealtime < j) {
            try {
                AdbClient adbClient = new AdbClient(HOST, i, adbKey);
                try {
                    adbClient.connect();
                    adbClient.close();
                    return;
                } catch (Throwable th2) {
                    try {
                        adbClient.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                Thread.sleep(j2);
            }
        }
        throw new IllegalStateException(context.getString(R.string.adb_tcp_not_ready, Integer.valueOf(i)), th);
    }

    public static void waitTcpReady(Context context, AdbKey adbKey, int i) throws InterruptedException {
        waitTcpReady(context, adbKey, i, 5000L, TCP_READY_INTERVAL_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAdbWireless$0() {
    }
}
