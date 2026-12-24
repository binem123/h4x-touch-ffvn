package defpackage;

import android.os.Process;
import android.os.SystemClock;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.nebula.hnx.adb.activation.AdbStarter;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.util.Iterator;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class w5 implements Runnable {
    public final /* synthetic */ int a;

    /* JADX WARN: Removed duplicated region for block: B:57:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int k;
        switch (this.a) {
            case 0:
                AdbStarter.lambda$startAdbWireless$0();
                return;
            case 1:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 2:
                return;
            case 3:
                NebulaUserService.destroy();
                Process.killProcess(Process.myPid());
                System.exit(0);
                return;
            case 4:
                if (NebulaUserService.isConnected()) {
                    NebulaUserService.exec("am kill-all");
                    return;
                }
                return;
            case 5:
                NebulaUserService.stopNativeGrab();
                return;
            case 6:
                xm0.b(new ya0(3, cn0.m, (String) xm0.c().c, cn0.e(), (String) null));
                return;
            case 7:
                int i2 = fn2.m;
                try {
                    fn2.s();
                    int i3 = 0;
                    while (fn2.m()) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j = fn2.s;
                        Object obj = fn2.d;
                        synchronized (obj) {
                            z = fn2.r;
                            fn2.r = false;
                        }
                        long j2 = fn2.o;
                        if (j2 != 0 && elapsedRealtime - j2 < 200) {
                            k = fn2.n;
                            if ((z && fn2.q >= 0 && Math.abs(k - fn2.q) < 5) || fn2.w(i2, k)) {
                                int max = (int) Math.max(1L, 3000 / j);
                                if (fn2.h && i3 % max == 0) {
                                    int v = fn2.v();
                                    if (fn2.m()) {
                                        if (v != fn2.p) {
                                            if (fn2.w(v, fn2.n)) {
                                                i2 = v;
                                            }
                                        }
                                    }
                                }
                                i3++;
                                long elapsedRealtime2 = j - (SystemClock.elapsedRealtime() - elapsedRealtime);
                                if (elapsedRealtime2 > 0) {
                                    synchronized (obj) {
                                        try {
                                            if (!fn2.r && fn2.g) {
                                                obj.wait(elapsedRealtime2);
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            }
                            synchronized (fn2.d) {
                                try {
                                    if (fn2.j == Thread.currentThread()) {
                                        fn2.g = false;
                                        fn2.j = null;
                                        fn2.i = null;
                                    }
                                } finally {
                                }
                            }
                            return;
                        }
                        k = fn2.k();
                        fn2.n = k;
                        fn2.o = elapsedRealtime;
                        if (z) {
                        }
                        synchronized (fn2.d) {
                        }
                    }
                    synchronized (fn2.d) {
                    }
                } catch (InterruptedException unused) {
                    synchronized (fn2.d) {
                        try {
                            if (fn2.j == Thread.currentThread()) {
                                fn2.g = false;
                                fn2.j = null;
                                fn2.i = null;
                            }
                            return;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    synchronized (fn2.d) {
                        try {
                            if (fn2.j == Thread.currentThread()) {
                                fn2.g = false;
                                fn2.j = null;
                                fn2.i = null;
                            }
                            throw th;
                        } finally {
                        }
                    }
                }
                break;
            case 8:
                NebulaUserService.lambda$notifyDisconnected$2();
                return;
            case 9:
                q71.b();
                return;
            case 10:
                q71.e = null;
                q71.f = false;
                return;
            case 11:
                return;
            case 12:
                Iterator it = be1.g.iterator();
                if (!it.hasNext()) {
                    return;
                } else {
                    throw yw1.i(it);
                }
            default:
                Iterator it2 = be1.h.iterator();
                if (!it2.hasNext()) {
                    return;
                } else {
                    throw yw1.i(it2);
                }
        }
    }

    public /* synthetic */ w5(int i, Object obj) {
        this.a = i;
    }

    public /* synthetic */ w5(int i) {
        this.a = i;
    }

    private final void a() {
    }

    private final void b() {
    }
}
