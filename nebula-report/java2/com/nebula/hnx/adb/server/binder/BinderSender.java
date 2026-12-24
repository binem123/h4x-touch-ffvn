package com.nebula.hnx.adb.server.binder;

import android.app.ActivityManager;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.activation.AdbProtocol;
import com.nebula.hnx.adb.server.service.NebulaService;
import defpackage.aj1;
import defpackage.b21;
import defpackage.ee;
import defpackage.fo1;
import defpackage.hx0;
import defpackage.t12;
import defpackage.th0;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class BinderSender {
    private static final hx0 LOGGER = new Object();
    private static final String PERMISSION_MANAGER = "com.nebula.hnx.permission.MANAGER";
    private static INebulaBinder sBinder;

    public static void register(INebulaBinder iNebulaBinder) {
        aj1 aj1Var = th0.j;
        sBinder = iNebulaBinder;
        int i = 0;
        try {
            aj1Var.a().registerProcessObserver(new ProcessObserver(i));
        } catch (Throwable unused) {
            LOGGER.getClass();
            Locale locale = Locale.ENGLISH;
        }
        int i2 = ActivityManager.UID_OBSERVER_GONE | ActivityManager.UID_OBSERVER_IDLE | ActivityManager.UID_OBSERVER_ACTIVE | ActivityManager.UID_OBSERVER_CACHED;
        try {
            aj1Var.a().registerUidObserver(new UidObserver(i), i2, ActivityManager.PROCESS_STATE_UNKNOWN, (String) null);
        } catch (Throwable unused2) {
            LOGGER.getClass();
            Locale locale2 = Locale.ENGLISH;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendBinder(int i, int i2) throws RemoteException {
        PackageInfo packageInfo;
        String[] strArr;
        int checkUidPermission;
        boolean z;
        aj1 aj1Var = th0.l;
        ArrayList z2 = t12.z(i);
        if (!z2.isEmpty()) {
            hx0 hx0Var = LOGGER;
            Object[] objArr = {Integer.valueOf(i), TextUtils.join(", ", z2)};
            hx0Var.getClass();
            hx0.a("sendBinder to uid %d: packages=%s", objArr);
            int i3 = i / 100000;
            int size = z2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = z2.get(i4);
                i4++;
                String str = (String) obj;
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        packageInfo = aj1Var.a().getPackageInfo(str, 4096L, i3);
                    } else {
                        packageInfo = aj1Var.a().getPackageInfo(str, AdbProtocol.A_MAXDATA, i3);
                    }
                } catch (Throwable unused) {
                    packageInfo = null;
                }
                if (packageInfo != null && (strArr = packageInfo.requestedPermissions) != null && ee.H(strArr, PERMISSION_MANAGER)) {
                    if (i2 == -1) {
                        if (Build.VERSION.SDK_INT != 30) {
                            checkUidPermission = aj1Var.a().checkUidPermission(PERMISSION_MANAGER, i);
                        } else {
                            checkUidPermission = th0.m.a().checkUidPermission(PERMISSION_MANAGER, i);
                        }
                        if (checkUidPermission == 0) {
                            NebulaService.sendBinderToManger(sBinder, i3);
                            return;
                        }
                    } else if (th0.j.a().checkPermission(PERMISSION_MANAGER, i2, i) == 0) {
                        NebulaService.sendBinderToManger(sBinder, i3);
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static class ProcessObserver extends b21 {
        private static final List<Integer> PID_LIST = new ArrayList();

        public /* synthetic */ ProcessObserver(int i) {
            this();
        }

        public void onForegroundActivitiesChanged(int i, int i2, boolean z) throws RemoteException {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Boolean.toString(z)};
            hx0Var.getClass();
            hx0.a("onForegroundActivitiesChanged: pid=%d, uid=%d, foregroundActivities=%s", objArr);
            List<Integer> list = PID_LIST;
            synchronized (list) {
                if (!list.contains(Integer.valueOf(i)) && z) {
                    list.add(Integer.valueOf(i));
                    BinderSender.sendBinder(i2, i);
                }
            }
        }

        public void onProcessDied(int i, int i2) {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2)};
            hx0Var.getClass();
            hx0.a("onProcessDied: pid=%d, uid=%d", objArr);
            List<Integer> list = PID_LIST;
            synchronized (list) {
                try {
                    int indexOf = list.indexOf(Integer.valueOf(i));
                    if (indexOf != -1) {
                        list.remove(indexOf);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.b21
        public void onProcessStateChanged(int i, int i2, int i3) throws RemoteException {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)};
            hx0Var.getClass();
            hx0.a("onProcessStateChanged: pid=%d, uid=%d, procState=%d", objArr);
            List<Integer> list = PID_LIST;
            synchronized (list) {
                try {
                    if (list.contains(Integer.valueOf(i))) {
                        return;
                    }
                    list.add(Integer.valueOf(i));
                    BinderSender.sendBinder(i2, i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private ProcessObserver() {
        }
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static class UidObserver extends fo1 {
        private static final List<Integer> UID_LIST = new ArrayList();

        public /* synthetic */ UidObserver(int i) {
            this();
        }

        private void uidGone(int i) {
            List<Integer> list = UID_LIST;
            synchronized (list) {
                try {
                    int indexOf = list.indexOf(Integer.valueOf(i));
                    if (indexOf != -1) {
                        list.remove(indexOf);
                        BinderSender.LOGGER.getClass();
                        Locale locale = Locale.ENGLISH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void uidStarts(int i) throws RemoteException {
            List<Integer> list = UID_LIST;
            synchronized (list) {
                try {
                    if (list.contains(Integer.valueOf(i))) {
                        BinderSender.LOGGER.getClass();
                        Locale locale = Locale.ENGLISH;
                    } else {
                        list.add(Integer.valueOf(i));
                        BinderSender.LOGGER.getClass();
                        Locale locale2 = Locale.ENGLISH;
                        BinderSender.sendBinder(i, -1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onUidActive(int i) throws RemoteException {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i)};
            hx0Var.getClass();
            hx0.a("onUidCachedChanged: uid=%d", objArr);
            uidStarts(i);
        }

        public void onUidCachedChanged(int i, boolean z) throws RemoteException {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i), Boolean.toString(z)};
            hx0Var.getClass();
            hx0.a("onUidCachedChanged: uid=%d, cached=%s", objArr);
            if (!z) {
                uidStarts(i);
            }
        }

        public void onUidGone(int i, boolean z) throws RemoteException {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i), Boolean.toString(z)};
            hx0Var.getClass();
            hx0.a("onUidGone: uid=%d, disabled=%s", objArr);
            uidGone(i);
        }

        public void onUidIdle(int i, boolean z) throws RemoteException {
            hx0 hx0Var = BinderSender.LOGGER;
            Object[] objArr = {Integer.valueOf(i), Boolean.toString(z)};
            hx0Var.getClass();
            hx0.a("onUidIdle: uid=%d, disabled=%s", objArr);
            uidStarts(i);
        }

        private UidObserver() {
        }
    }
}
