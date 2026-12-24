package com.nebula.hnx.adb.server.service;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.nebula.hnx.IGameState;
import com.nebula.hnx.IGrabCallback;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.zone.SensitivityZone;
import com.nebula.hnx.adb.zone.TargetZone;
import com.nebula.hnx.adb.zone.TriggerZone;
import defpackage.e4;
import defpackage.ix0;
import defpackage.pf0;
import defpackage.rf0;
import defpackage.w5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class NebulaUserService {
    private static volatile INebulaBinder binder;
    private static volatile IGameState pendingObserverListener;
    private static volatile String pendingObserverPackage;
    private static final CopyOnWriteArrayList<ConnectionServiceListener> listeners = new CopyOnWriteArrayList<>();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static final Object LOCK = new Object();
    private static final IBinder.DeathRecipient DEATH_RECIPIENT = new ix0(0);

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* renamed from: com.nebula.hnx.adb.server.service.NebulaUserService$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends IGrabCallback.Stub {
        public AnonymousClass1() {
        }

        @Override // com.nebula.hnx.IGrabCallback
        public void onGrabResult(boolean z) {
            GrabResultCallback grabResultCallback = GrabResultCallback.this;
            if (grabResultCallback != null) {
                grabResultCallback.onResult(z);
            }
        }
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public interface ConnectionServiceListener {
        void onConnected();

        void onDisconnected();
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public interface GrabResultCallback {
        void onResult(boolean z);
    }

    public static void addConnectionBinderListener(ConnectionServiceListener connectionServiceListener) {
        boolean z;
        synchronized (LOCK) {
            try {
                CopyOnWriteArrayList<ConnectionServiceListener> copyOnWriteArrayList = listeners;
                if (!copyOnWriteArrayList.contains(connectionServiceListener)) {
                    copyOnWriteArrayList.add(connectionServiceListener);
                }
                if (binder != null) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            Handler handler = mainHandler;
            Objects.requireNonNull(connectionServiceListener);
            handler.post(new e4(25, connectionServiceListener));
        }
    }

    public static void addSensitivityZone(SensitivityZone sensitivityZone) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.addSensitivityZone(sensitivityZone);
        } catch (RemoteException unused) {
        }
    }

    public static void addTarget(TargetZone targetZone) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.addTarget(targetZone);
        } catch (RemoteException unused) {
        }
    }

    public static void addTriggerZone(TriggerZone triggerZone) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.addTriggerZone(triggerZone);
        } catch (RemoteException unused) {
        }
    }

    public static boolean checkAdbPermissionLimited() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return false;
        }
        try {
            return iNebulaBinder.checkAdbPermissionLimited();
        } catch (RemoteException unused) {
            return false;
        }
    }

    public static void clearSensitivityZones() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.clearSensitivityZones();
        } catch (RemoteException unused) {
        }
    }

    public static void clearTarget(int i) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.clearTargets(i);
        } catch (RemoteException unused) {
        }
    }

    public static void clearTriggerZones() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.clearTriggerZones();
        } catch (RemoteException unused) {
        }
    }

    public static void destroy() {
        try {
            INebulaBinder iNebulaBinder = binder;
            if (iNebulaBinder != null) {
                iNebulaBinder.destroy();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String exec(String str) {
        try {
            INebulaBinder iNebulaBinder = binder;
            if (iNebulaBinder != null) {
                return iNebulaBinder.exec(str);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static INebulaBinder getBinder() {
        return binder;
    }

    public static String getDeviceSignature() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return "";
        }
        try {
            return iNebulaBinder.getDeviceSignature();
        } catch (RemoteException unused) {
            return "";
        }
    }

    public static int getPidBinder() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return -1;
        }
        try {
            return iNebulaBinder.getPidBinder();
        } catch (RemoteException unused) {
            return -1;
        }
    }

    public static double getProtocolVersion() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return -0.0d;
        }
        try {
            return iNebulaBinder.getProtocolVersion();
        } catch (RemoteException unused) {
            return -0.0d;
        }
    }

    public static int[] getResolution() {
        if (binder == null) {
            return new int[]{0, 0, -1};
        }
        try {
            return binder.getResolution();
        } catch (RemoteException unused) {
            return new int[]{0, 0, -1};
        }
    }

    public static long getStartTimeBinder() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return -1L;
        }
        try {
            return iNebulaBinder.getStartTimeBinder();
        } catch (RemoteException unused) {
            return -1L;
        }
    }

    public static int getUidBinder() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return -1;
        }
        try {
            return iNebulaBinder.getUidBinder();
        } catch (RemoteException unused) {
            return -1;
        }
    }

    public static boolean isConnected() {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return false;
        }
        try {
            return iNebulaBinder.asBinder().pingBinder();
        } catch (Throwable unused) {
            binder = null;
            return false;
        }
    }

    public static /* synthetic */ void lambda$notifyDisconnected$2() {
        Iterator<ConnectionServiceListener> it = listeners.iterator();
        while (it.hasNext()) {
            notifyDisconnectCallback(it.next());
        }
    }

    public static /* synthetic */ void lambda$onBinderReceived$1(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            notifyCallback((ConnectionServiceListener) it.next());
        }
    }

    public static /* synthetic */ void lambda$static$0() {
        binder = null;
        notifyDisconnected();
    }

    private static void linkBinderDeath(INebulaBinder iNebulaBinder) {
        try {
            iNebulaBinder.asBinder().linkToDeath(DEATH_RECIPIENT, 0);
        } catch (Throwable unused) {
        }
    }

    public static void memoryBoost(String str, pf0 pf0Var) {
        INebulaBinder iNebulaBinder = binder;
        try {
            if (iNebulaBinder == null) {
                if (pf0Var != null) {
                    pf0Var.onStep(12, 0, 0, null);
                    pf0Var.c(0, 0, 0L);
                    return;
                }
                return;
            }
            try {
                iNebulaBinder.memoryBoost(str, pf0Var);
            } catch (RemoteException unused) {
                if (pf0Var != null) {
                    pf0Var.c(0, 0, 0L);
                }
            }
        } catch (RemoteException unused2) {
        }
    }

    private static void notifyCallback(ConnectionServiceListener connectionServiceListener) {
        try {
            connectionServiceListener.onConnected();
        } catch (Throwable unused) {
        }
    }

    private static void notifyDisconnectCallback(ConnectionServiceListener connectionServiceListener) {
        try {
            connectionServiceListener.onDisconnected();
        } catch (Throwable unused) {
        }
    }

    private static void notifyDisconnected() {
        mainHandler.post(new w5(8));
    }

    public static void onBinderReceived(INebulaBinder iNebulaBinder) {
        if (iNebulaBinder != null) {
            synchronized (LOCK) {
                if (binder != null) {
                    return;
                }
                try {
                    if (iNebulaBinder.getProtocolVersion() != 1.0d) {
                        try {
                            iNebulaBinder.destroy();
                        } catch (RemoteException unused) {
                        }
                        return;
                    }
                    binder = iNebulaBinder;
                    linkBinderDeath(iNebulaBinder);
                    ArrayList arrayList = new ArrayList(listeners);
                    if (pendingObserverPackage != null && pendingObserverListener != null) {
                        try {
                            iNebulaBinder.setGameObserverListener(pendingObserverListener);
                            iNebulaBinder.startGameObserver(pendingObserverPackage);
                        } catch (RemoteException unused2) {
                        }
                    }
                    mainHandler.post(new e4(26, arrayList));
                } catch (RemoteException unused3) {
                }
            }
        }
    }

    public static void removeConnectionBinderListener(ConnectionServiceListener connectionServiceListener) {
        if (connectionServiceListener == null) {
            return;
        }
        synchronized (LOCK) {
            listeners.remove(connectionServiceListener);
        }
    }

    public static void removeSensitivityZone(int i) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.removeSensitivityZone(i);
        } catch (RemoteException unused) {
        }
    }

    public static void removeTarget(int i, int i2) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.removeTarget(i, i2);
        } catch (RemoteException unused) {
        }
    }

    public static void removeTriggerZone(int i) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.removeTriggerZone(i);
        } catch (RemoteException unused) {
        }
    }

    public static void resetResolution() {
        if (binder != null) {
            try {
                binder.resetResolution();
            } catch (RemoteException unused) {
            }
        }
    }

    public static void setGlobalSensitivity(boolean z, int i, float f, float f2, float f3, boolean z2, float f4, float f5, float f6, float f7) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.setGlobalSensitivity(z, i, f, f2, f3, z2, f4, f5, f6, f7);
        } catch (RemoteException unused) {
        }
    }

    public static void setResolution(int i, int i2, int i3) {
        if (binder != null) {
            try {
                binder.setResolution(i, i2, i3);
            } catch (RemoteException unused) {
            }
        }
    }

    public static void startGameObserver(String str, IGameState iGameState) {
        pendingObserverPackage = str;
        pendingObserverListener = iGameState;
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            return;
        }
        try {
            iNebulaBinder.setGameObserverListener(iGameState);
            iNebulaBinder.startGameObserver(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean startMonitor(rf0 rf0Var, boolean z, int i) {
        if (binder == null) {
            return false;
        }
        try {
            binder.startMonitor(rf0Var, z, i);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    public static void startNativeGrab(GrabResultCallback grabResultCallback) {
        INebulaBinder iNebulaBinder = binder;
        if (iNebulaBinder == null) {
            if (grabResultCallback != null) {
                grabResultCallback.onResult(false);
            }
        } else {
            try {
                iNebulaBinder.startNativeGrab(new IGrabCallback.Stub() { // from class: com.nebula.hnx.adb.server.service.NebulaUserService.1
                    public AnonymousClass1() {
                    }

                    @Override // com.nebula.hnx.IGrabCallback
                    public void onGrabResult(boolean z) {
                        GrabResultCallback grabResultCallback2 = GrabResultCallback.this;
                        if (grabResultCallback2 != null) {
                            grabResultCallback2.onResult(z);
                        }
                    }
                });
            } catch (RemoteException unused) {
                if (grabResultCallback != null) {
                    grabResultCallback.onResult(false);
                }
            }
        }
    }

    public static void stopGameObserver() {
        pendingObserverPackage = null;
        pendingObserverListener = null;
        try {
            INebulaBinder iNebulaBinder = binder;
            if (iNebulaBinder != null) {
                iNebulaBinder.stopGameObserver();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopMonitor() {
        if (binder != null) {
            try {
                binder.stopMonitor();
            } catch (RemoteException unused) {
            }
        }
    }

    public static void stopNativeGrab() {
        try {
            INebulaBinder iNebulaBinder = binder;
            if (iNebulaBinder != null) {
                iNebulaBinder.stopNativeGrab();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setGlobalSensitivity(boolean z, int i, float f, float f2, float f3, boolean z2) {
        setGlobalSensitivity(z, i, f, f2, f3, z2, 0.0f, 0.0f, 1.0f, 1.0f);
    }
}
