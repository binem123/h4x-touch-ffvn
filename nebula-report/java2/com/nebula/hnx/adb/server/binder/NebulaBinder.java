package com.nebula.hnx.adb.server.binder;

import android.app.ActivityManager;
import android.content.pm.ApplicationInfo;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Build;
import android.os.Debug;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import com.nebula.hnx.IGameState;
import com.nebula.hnx.IGrabCallback;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import com.nebula.hnx.adb.activation.core.OsUtils;
import com.nebula.hnx.adb.touch.TouchPerformer;
import com.nebula.hnx.adb.zone.SensitivityZone;
import com.nebula.hnx.adb.zone.TargetZone;
import com.nebula.hnx.adb.zone.TriggerZone;
import com.nebula.hnx.runtime.NebulaIntNative;
import com.nebula.hnx.runtime.NebulaNative;
import defpackage.aj1;
import defpackage.bu0;
import defpackage.c6;
import defpackage.cu0;
import defpackage.du0;
import defpackage.fn2;
import defpackage.fx0;
import defpackage.gx0;
import defpackage.ml1;
import defpackage.ox;
import defpackage.pf0;
import defpackage.rf0;
import defpackage.th0;
import defpackage.ti2;
import defpackage.w5;
import defpackage.wy0;
import defpackage.xy0;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class NebulaBinder extends INebulaBinder.Stub {
    private static final SparseBooleanArray callerSigCache = new SparseBooleanArray();
    private final ox displayOrientation;
    private final NebulaNative grabbingInput;
    private IBinder.DeathRecipient monitorDeath;
    private rf0 monitorListener;
    private volatile IGrabCallback pendingGrabCallback;
    private TouchPerformer touchPerformer;
    private final ml1 touchPipeline;
    private final xy0 gameStateObserver = new xy0();
    private final Object grabLock = new Object();
    private boolean grabRequested = false;
    private boolean grabActive = false;
    private boolean grabStarting = false;
    private final Object monitorLock = new Object();
    private final du0 memoryBoost = new du0();
    private final ExecutorService boostExecutor = Executors.newSingleThreadExecutor();
    private final long startTime = SystemClock.elapsedRealtime();

    public NebulaBinder() {
        NebulaNative nebulaNative;
        try {
            nebulaNative = new NebulaNative();
        } catch (Exception unused) {
            nebulaNative = null;
        }
        this.grabbingInput = nebulaNative;
        try {
            NebulaNative.g0(ti2.k());
        } catch (Throwable unused2) {
        }
        try {
            this.touchPerformer = new TouchPerformer();
        } catch (Exception unused3) {
            this.touchPerformer = null;
        }
        this.touchPipeline = new ml1();
        this.displayOrientation = new ox(new gx0(this));
        NebulaNative nebulaNative2 = this.grabbingInput;
        if (nebulaNative2 != null) {
            nebulaNative2.b = new gx0(this);
            this.grabbingInput.a = new gx0(this);
        }
    }

    private static boolean callerConnectPermission(int i) {
        boolean z;
        String str;
        try {
            if ((Build.VERSION.SDK_INT != 30 ? th0.l.a().checkUidPermission("com.nebula.hnx.permission.MANAGER", i) : th0.m.a().checkUidPermission("com.nebula.hnx.permission.MANAGER", i)) != 0) {
                return false;
            }
            SparseBooleanArray sparseBooleanArray = callerSigCache;
            synchronized (sparseBooleanArray) {
                try {
                    int iIndexOfKey = sparseBooleanArray.indexOfKey(i);
                    if (iIndexOfKey >= 0) {
                        return sparseBooleanArray.valueAt(iIndexOfKey);
                    }
                    String[] packagesForUid = th0.l.a().getPackagesForUid(i);
                    if (packagesForUid == null) {
                        z = false;
                        break;
                    }
                    int i2 = i / 100000;
                    int length = packagesForUid.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        String str2 = packagesForUid[i3];
                        aj1 aj1Var = th0.l;
                        ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? aj1Var.a().getApplicationInfo(str2, 0L, i2) : aj1Var.a().getApplicationInfo(str2, 0, i2);
                        if (applicationInfo != null && (str = applicationInfo.sourceDir) != null && NebulaIntNative.a(str)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    SparseBooleanArray sparseBooleanArray2 = callerSigCache;
                    synchronized (sparseBooleanArray2) {
                        sparseBooleanArray2.put(i, z);
                    }
                    return z;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static int[] computePhysicalFrame(int i, int i2, int i3, int i4, int i5) {
        if (i == 1 || i == 3) {
            i5 = i4;
            i4 = i5;
        }
        float f = i2;
        float f2 = i3;
        float fMin = Math.min(i4 / f, i5 / f2);
        int iRound = Math.round(f * fMin);
        int iRound2 = Math.round(f2 * fMin);
        int i6 = (i4 - iRound) / 2;
        int i7 = (i5 - iRound2) / 2;
        return new int[]{i6, i7, iRound + i6, iRound2 + i7};
    }

    private void detachMonitorListener() {
        rf0 rf0Var;
        IBinder.DeathRecipient deathRecipient;
        synchronized (this.monitorLock) {
            rf0Var = this.monitorListener;
            deathRecipient = this.monitorDeath;
            this.monitorListener = null;
            this.monitorDeath = null;
        }
        if (rf0Var == null || deathRecipient == null) {
            return;
        }
        try {
            rf0Var.asBinder().unlinkToDeath(deathRecipient, 0);
        } catch (Throwable unused) {
        }
    }

    private String execAndRead(String... strArr) throws InterruptedException, IOException {
        Process processStart = new ProcessBuilder(strArr).redirectErrorStream(true).start();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    processStart.waitFor();
                    return sb.toString();
                }
                sb.append(line);
                sb.append('\n');
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGrabReleased() {
        synchronized (this.grabLock) {
            try {
                this.grabActive = false;
                this.touchPipeline.getClass();
                NebulaNative.p8();
                if (!this.grabRequested) {
                    this.displayOrientation.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGrabStarted(boolean z) {
        IGrabCallback iGrabCallback;
        boolean z2;
        synchronized (this.grabLock) {
            try {
                iGrabCallback = this.pendingGrabCallback;
                this.pendingGrabCallback = null;
                z2 = false;
                this.grabStarting = false;
                if (z && this.grabRequested) {
                    this.grabActive = true;
                    this.touchPipeline.getClass();
                    NebulaNative.p8();
                    this.displayOrientation.g();
                    z2 = z;
                    z = false;
                } else {
                    this.grabActive = false;
                    this.grabRequested = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.grabbingInput.b();
        }
        notifyGrab(iGrabCallback, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:85:0x02a8 A[Catch: all -> 0x02c5, TRY_ENTER, TryCatch #3 {all -> 0x02c5, blocks: (B:82:0x02a0, B:85:0x02a8, B:86:0x02b4), top: B:134:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02b4 A[Catch: all -> 0x02c5, TRY_LEAVE, TryCatch #3 {all -> 0x02c5, blocks: (B:82:0x02a0, B:85:0x02a8, B:86:0x02b4), top: B:134:0x02a0 }] */
    public void lambda$memoryBoost$2(String str, final pf0 pf0Var) {
        List<ActivityManager.RunningAppProcessInfo> list;
        String strC;
        int i;
        long totalPss;
        int i2;
        boolean z;
        Method method;
        Object obj;
        Debug.MemoryInfo memoryInfo;
        int i3;
        long j;
        du0 du0Var = this.memoryBoost;
        cu0 cu0Var = new cu0(this) { // from class: com.nebula.hnx.adb.server.binder.NebulaBinder.1
            @Override // defpackage.cu0
            public void onDone(int i4, int i5, long j2) {
                try {
                    pf0Var.c(i4, i5, j2);
                } catch (RemoteException unused) {
                }
            }

            @Override // defpackage.cu0
            public void onKilled(String str2, int i4) {
                try {
                    pf0Var.onKilled(str2, i4);
                } catch (RemoteException unused) {
                }
            }

            @Override // defpackage.cu0
            public void onProgress(int i4, int i5) {
                try {
                    pf0Var.onProgress(i4, i5);
                } catch (RemoteException unused) {
                }
            }

            @Override // defpackage.cu0
            public void onStep(int i4, int i5, int i6, String str2) {
                try {
                    pf0Var.onStep(i4, i5, i6, str2);
                } catch (RemoteException unused) {
                }
            }
        };
        du0Var.getClass();
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        du0.b(cu0Var, 3);
        int i4 = 1;
        du0.e(cu0Var, 1);
        du0.d(1500L);
        du0.b(cu0Var, 8);
        du0.e(cu0Var, 2);
        du0.d(1500L);
        Class cls = Integer.TYPE;
        if (du0Var.a == null) {
            try {
                IBinder iBinder = (IBinder) Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "activity");
                if (iBinder == null) {
                    du0.e(cu0Var, 3);
                    du0.d(7000 - (System.currentTimeMillis() - jCurrentTimeMillis));
                    cu0Var.onDone(0, 0, 0L);
                    return;
                }
                Object objInvoke = Class.forName("android.app.IActivityManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, iBinder);
                du0Var.a = objInvoke;
                try {
                    du0Var.b = objInvoke.getClass().getMethod("killBackgroundProcesses", String.class, cls);
                    du0Var.c = true;
                } catch (NoSuchMethodException unused) {
                    du0Var.b = du0Var.a.getClass().getMethod("killBackgroundProcesses", String.class);
                    du0Var.c = false;
                }
                try {
                    du0Var.d = du0Var.a.getClass().getMethod("setProcessMemoryTrimLevel", String.class, cls, cls);
                } catch (NoSuchMethodException unused2) {
                    du0Var.d = null;
                }
                try {
                    du0Var.e = du0Var.a.getClass().getMethod("getProcessMemoryInfo", int[].class);
                } catch (NoSuchMethodException unused3) {
                    du0Var.e = null;
                }
            } catch (Throwable unused4) {
                du0Var.a = null;
            }
        }
        du0.b(cu0Var, 14);
        du0.e(cu0Var, 4);
        du0.d(1500L);
        du0.b(cu0Var, 18);
        du0.e(cu0Var, 5);
        du0.d(1500L);
        HashSet hashSet = new HashSet();
        hashSet.add("com.nebula.hnx");
        if (str != null && !str.isEmpty()) {
            hashSet.add(str);
        }
        String strA = du0.a(du0.c("cmd package resolve-activity --brief -a android.intent.action.MAIN -c android.intent.category.HOME"));
        if (strA != null) {
            hashSet.add(strA);
        }
        String strA2 = du0.a(du0.c("settings get secure default_input_method"));
        if (strA2 != null) {
            hashSet.add(strA2);
        }
        hashSet.add("com.android.systemui");
        hashSet.add("com.google.android.gms");
        hashSet.add("com.google.android.gsf");
        du0.b(cu0Var, 24);
        cu0Var.onStep(6, hashSet.size(), 0, null);
        du0.d(1500L);
        du0.b(cu0Var, 28);
        du0.e(cu0Var, 7);
        du0.d(1500L);
        try {
            list = (List) du0Var.a.getClass().getMethod("getRunningAppProcesses", null).invoke(du0Var.a, null);
        } catch (Throwable unused5) {
            list = null;
        }
        if (list == null) {
            du0.e(cu0Var, 8);
            du0.d(7000 - (System.currentTimeMillis() - jCurrentTimeMillis));
            cu0Var.onDone(0, 0, 0L);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
            if (runningAppProcessInfo != null) {
                i3 = i4;
                String[] strArr = runningAppProcessInfo.pkgList;
                if (strArr != null) {
                    int i5 = runningAppProcessInfo.uid;
                    if (i5 % 100000 >= 10000) {
                        if (runningAppProcessInfo.importance >= 400) {
                            int i6 = i5 / 100000;
                            int length = strArr.length;
                            int i7 = 0;
                            while (i7 < length) {
                                List list2 = list;
                                String str2 = strArr[i7];
                                if (str2 == null || hashSet.contains(str2)) {
                                    j = jCurrentTimeMillis;
                                } else {
                                    j = jCurrentTimeMillis;
                                    if (hashSet2.add(str2 + ":" + i6)) {
                                        arrayList2.add(new bu0(i6, str2, runningAppProcessInfo.pid));
                                    }
                                }
                                i7++;
                                list = list2;
                                jCurrentTimeMillis = j;
                            }
                        }
                        i4 = i3;
                    }
                }
            } else {
                i3 = i4;
            }
            i4 = i3;
            list = list;
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
        List<ActivityManager.RunningAppProcessInfo> list3 = list;
        long j2 = jCurrentTimeMillis;
        int i8 = i4;
        char c = '#';
        du0.b(cu0Var, 35);
        cu0Var.onStep(9, arrayList2.size(), 0, null);
        du0.d(1500L);
        int size = arrayList2.size();
        int size2 = arrayList2.size();
        int i9 = 0;
        int i10 = 0;
        long j3 = 0;
        int i11 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            int i12 = i10 + 1;
            bu0 bu0Var = (bu0) obj2;
            int i13 = i9 + 1;
            int i14 = bu0Var.c;
            char c2 = c;
            String str3 = bu0Var.a;
            Method method2 = du0Var.e;
            try {
                if (method2 == null || i14 <= 0) {
                    i = size2;
                } else {
                    i = size2;
                    try {
                        Debug.MemoryInfo[] memoryInfoArr = (Debug.MemoryInfo[]) method2.invoke(du0Var.a, new int[]{i14});
                        if (memoryInfoArr != null && memoryInfoArr.length > 0 && (memoryInfo = memoryInfoArr[0]) != null) {
                            totalPss = memoryInfo.getTotalPss();
                        }
                    } catch (Throwable unused6) {
                    }
                    StringBuilder sb = new StringBuilder(str3);
                    long j4 = totalPss;
                    sb.append("|");
                    sb.append(j4 / 1024);
                    cu0Var.onStep(10, i13, size, sb.toString());
                    du0.b(cu0Var, ((int) ((((long) i13) * 55) / ((long) Math.max(i8, size)))) + 35);
                    i2 = bu0Var.b;
                    z = du0Var.c;
                    method = du0Var.b;
                    obj = du0Var.a;
                    if (z) {
                        method.invoke(obj, str3, Integer.valueOf(i2));
                    } else {
                        method.invoke(obj, str3);
                    }
                    i11++;
                    j3 += j4;
                    arrayList.add(str3);
                    cu0Var.onKilled(str3, i11);
                    du0.d(90L);
                    arrayList2 = arrayList2;
                    i10 = i12;
                    i9 = i13;
                    c = c2;
                    size2 = i;
                    i8 = 1;
                }
                z = du0Var.c;
                method = du0Var.b;
                obj = du0Var.a;
                if (z) {
                    method.invoke(obj, str3, Integer.valueOf(i2));
                } else {
                    method.invoke(obj, str3);
                }
                i11++;
                j3 += j4;
                arrayList.add(str3);
                cu0Var.onKilled(str3, i11);
            } catch (Throwable unused7) {
            }
            totalPss = 0;
            StringBuilder sb2 = new StringBuilder(str3);
            long j5 = totalPss;
            sb2.append("|");
            sb2.append(j5 / 1024);
            cu0Var.onStep(10, i13, size, sb2.toString());
            du0.b(cu0Var, ((int) ((((long) i13) * 55) / ((long) Math.max(i8, size)))) + 35);
            i2 = bu0Var.b;
            du0.d(90L);
            arrayList2 = arrayList2;
            i10 = i12;
            i9 = i13;
            c = c2;
            size2 = i;
            i8 = 1;
        }
        du0.b(cu0Var, 93);
        du0.e(cu0Var, 11);
        du0.d(1500L);
        HashSet hashSet3 = new HashSet();
        int i15 = 0;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 : list3) {
            if (runningAppProcessInfo2 != null && runningAppProcessInfo2.pkgList != null) {
                int i16 = runningAppProcessInfo2.uid;
                if (i16 % 100000 >= 10000) {
                    int i17 = runningAppProcessInfo2.importance;
                    if (i17 >= 300 && i17 < 400) {
                        int i18 = i16 / 100000;
                        String str4 = runningAppProcessInfo2.processName;
                        if (str4 != null) {
                            if (hashSet3.add(str4 + ":" + i18)) {
                                Method method3 = du0Var.d;
                                if (method3 != null) {
                                    try {
                                        Object objInvoke2 = method3.invoke(du0Var.a, str4, Integer.valueOf(i18), 80);
                                        if (!(objInvoke2 instanceof Boolean) || ((Boolean) objInvoke2).booleanValue()) {
                                            i15++;
                                        }
                                    } catch (Throwable unused8) {
                                        strC = du0.c("am send-trim-memory --user " + i18 + " " + str4 + " COMPLETE");
                                        if (strC == null) {
                                        }
                                    }
                                }
                                strC = du0.c("am send-trim-memory --user " + i18 + " " + str4 + " COMPLETE");
                                if (strC == null && !strC.toLowerCase().contains("error")) {
                                    i15++;
                                }
                            }
                        }
                    }
                }
            }
        }
        du0.b(cu0Var, 100);
        du0.d(7000 - (System.currentTimeMillis() - j2));
        cu0Var.onDone(i11, i15, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0(int i, int i2, int i3, int i4, int i5) {
        int[] iArrComputePhysicalFrame = computePhysicalFrame(i, i2, i3, i4, i5);
        ml1 ml1Var = this.touchPipeline;
        int i6 = iArrComputePhysicalFrame[0];
        int i7 = iArrComputePhysicalFrame[1];
        int i8 = iArrComputePhysicalFrame[2];
        int i9 = iArrComputePhysicalFrame[3];
        ml1Var.getClass();
        NebulaNative.p0(i, i4, i5, i6, i7, i8, i9, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitor$1(int i, int i2) throws RemoteException {
        rf0 rf0Var;
        synchronized (this.monitorLock) {
            rf0Var = this.monitorListener;
        }
        if (rf0Var == null) {
            return;
        }
        try {
            rf0Var.d(i, i2);
        } catch (RemoteException e) {
            detachMonitorListener();
            throw e;
        }
    }

    private static void notifyGrab(IGrabCallback iGrabCallback, boolean z) {
        if (iGrabCallback == null) {
            return;
        }
        try {
            iGrabCallback.onGrabResult(z);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void addSensitivityZone(SensitivityZone sensitivityZone) {
        Rect rect;
        this.touchPipeline.getClass();
        if (sensitivityZone == null || (rect = sensitivityZone.rect) == null) {
            return;
        }
        NebulaNative.p4(sensitivityZone.id, rect.left, rect.top, rect.right, rect.bottom, sensitivityZone.stretchMultiplierX, sensitivityZone.stretchMultiplierY, sensitivityZone.acceleration, sensitivityZone.accelerationEnabled);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void addTarget(TargetZone targetZone) {
        this.touchPipeline.getClass();
        if (targetZone == null) {
            return;
        }
        NebulaNative.m0(targetZone.id, targetZone.triggerId, targetZone.x, targetZone.y, targetZone.tapMode, targetZone.clickDuration, targetZone.clickInterval, targetZone.randomRange, targetZone.durationJitter, targetZone.intervalJitter, targetZone.doubleTapGap, targetZone.doubleTapGapJitter);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void addTriggerZone(TriggerZone triggerZone) {
        Rect rect;
        this.touchPipeline.getClass();
        if (triggerZone == null || (rect = triggerZone.rect) == null) {
            return;
        }
        NebulaNative.p1(triggerZone.id, rect.left, rect.top, rect.right, rect.bottom, triggerZone.blockTouch, triggerZone.mergeWithActiveSensitivity);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public String[] beginLicense(long j) {
        try {
            return NebulaNative.g1(j);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public boolean checkAdbPermissionLimited() {
        if (OsUtils.getUid() == 0) {
            return false;
        }
        try {
            Process processStart = new ProcessBuilder(NebulaPreferences.NAME, "put", "secure", "nebula_binder", "1").redirectErrorStream(true).start();
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            int iWaitFor = processStart.waitFor();
            String string = sb.toString();
            boolean z = iWaitFor != 0 || string.contains("SecurityException") || string.contains("Permission Denial");
            new ProcessBuilder(NebulaPreferences.NAME, "delete", "secure", "nebula_binder").start().waitFor();
            return z;
        } catch (IOException | InterruptedException unused) {
            return true;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void clearSensitivityZones() {
        this.touchPipeline.getClass();
        NebulaNative.p6();
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void clearSession() {
        try {
            NebulaNative.g9();
        } catch (Throwable unused) {
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void clearTargets(int i) {
        this.touchPipeline.getClass();
        NebulaNative.m2(i);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void clearTriggerZones() {
        this.touchPipeline.getClass();
        NebulaNative.p3();
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void destroy() {
        NebulaNative nebulaNative = this.grabbingInput;
        if (nebulaNative != null) {
            nebulaNative.b();
        }
        ox oxVar = this.displayOrientation;
        if (oxVar != null) {
            oxVar.h();
        }
        this.touchPipeline.getClass();
        NebulaNative.p8();
        System.exit(0);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public String exec(String str) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        Process processStart;
        BufferedReader bufferedReader2 = null;
        try {
            processStart = new ProcessBuilder("sh", "-c", str).redirectError(ProcessBuilder.Redirect.to(new File("/dev/null"))).start();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (sb.length() > 0) {
                            sb.append("\n");
                        }
                        sb.append(line);
                    }
                    processStart.waitFor();
                    String string = sb.toString();
                    try {
                        bufferedReader.close();
                    } catch (Exception unused) {
                    }
                    processStart.destroy();
                    return string;
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (processStart != null) {
                        processStart.destroy();
                    }
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (processStart == null) {
                        throw th;
                    }
                    processStart.destroy();
                    throw th;
                }
            } catch (Exception unused5) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Exception unused6) {
            processStart = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            processStart = null;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public String getDeviceSignature() {
        return ti2.k();
    }

    @Override // com.nebula.hnx.INebulaBinder
    public int getPidBinder() {
        return Process.myPid();
    }

    @Override // com.nebula.hnx.INebulaBinder
    public double getProtocolVersion() {
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #3 {Exception -> 0x0083, blocks: (B:17:0x0061, B:19:0x007b), top: B:30:0x0061 }] */
    @Override // com.nebula.hnx.INebulaBinder
    public int[] getResolution() {
        int i;
        Matcher matcher;
        int i2 = 0;
        int i3 = -1;
        try {
            String strExecAndRead = execAndRead("wm", "size");
            Matcher matcher2 = Pattern.compile("Override size:\\s*(\\d+)x(\\d+)").matcher(strExecAndRead);
            if (matcher2.find()) {
                int i4 = Integer.parseInt(matcher2.group(1));
                try {
                    i = Integer.parseInt(matcher2.group(2));
                    i2 = i4;
                    try {
                        matcher = Pattern.compile("Override density:\\s*(\\d+)").matcher(execAndRead("wm", "density"));
                        if (matcher.find()) {
                            i3 = Integer.parseInt(matcher.group(1));
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    i = 0;
                    i2 = i4;
                }
            } else {
                Matcher matcher3 = Pattern.compile("Physical size:\\s*(\\d+)x(\\d+)").matcher(strExecAndRead);
                if (matcher3.find()) {
                    int i5 = Integer.parseInt(matcher3.group(1));
                    try {
                        i = Integer.parseInt(matcher3.group(2));
                        i2 = i5;
                    } catch (Exception unused3) {
                        i = 0;
                        i2 = i5;
                    }
                } else {
                    i = 0;
                }
                matcher = Pattern.compile("Override density:\\s*(\\d+)").matcher(execAndRead("wm", "density"));
                if (matcher.find()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            }
        } catch (Exception unused4) {
            i = i2;
        }
        return new int[]{i2, i, i3};
    }

    @Override // com.nebula.hnx.INebulaBinder
    public long getStartTimeBinder() {
        return this.startTime;
    }

    @Override // com.nebula.hnx.INebulaBinder
    public int getUidBinder() {
        return Process.myUid();
    }

    @Override // com.nebula.hnx.INebulaBinder
    public long licenseEnt(String str) {
        try {
            return NebulaNative.g5(str);
        } catch (Throwable unused) {
            return -1L;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public long[] licenseState() {
        try {
            return NebulaNative.g4();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void memoryBoost(String str, pf0 pf0Var) {
        this.boostExecutor.execute(new c6(7, this, str, pf0Var));
    }

    @Override // com.nebula.hnx.INebulaBinder.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int callingUid = Binder.getCallingUid();
        if (callingUid == Process.myUid()) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (callerConnectPermission(callingUid)) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        return false;
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void removeSensitivityZone(int i) {
        this.touchPipeline.getClass();
        NebulaNative.p5(i);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void removeTarget(int i, int i2) {
        this.touchPipeline.getClass();
        NebulaNative.m1(i, i2);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void removeTriggerZone(int i) {
        this.touchPipeline.getClass();
        NebulaNative.p2(i);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void resetLicense() {
        try {
            NebulaNative.ga();
        } catch (Throwable unused) {
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void resetResolution() {
        try {
            exec("wm", "size", "reset");
            exec("wm", "density", "reset");
        } catch (Exception unused) {
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public int restoreLicense(String str, String str2) {
        try {
            return NebulaNative.g3(str, str2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public int sessionMode(String str) {
        try {
            return NebulaNative.g8(str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void setGameObserverListener(IGameState iGameState) {
        xy0 xy0Var = this.gameStateObserver;
        synchronized (xy0Var) {
            xy0Var.d = iGameState;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void setGlobalSensitivity(boolean z, int i, float f, float f2, float f3, boolean z2, float f4, float f5, float f6, float f7) {
        this.touchPipeline.getClass();
        NebulaNative.p7(z, i, f, f2, f3, z2, f4, f5, f6, f7);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void setResolution(int i, int i2, int i3) {
        try {
            exec("wm", "size", i + "x" + i2);
            if (i3 == -1) {
                exec("wm", "density", "reset");
            } else {
                exec("wm", "density", String.valueOf((Math.min(i, i2) * 160) / i3));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void startGameObserver(String str) {
        xy0 xy0Var = this.gameStateObserver;
        synchronized (xy0Var) {
            try {
                boolean z = xy0Var.c == null || !xy0Var.c.equals(str);
                if (!xy0Var.a || z) {
                    xy0Var.a();
                    xy0Var.f.clear();
                    xy0Var.g.clear();
                    xy0Var.c = str;
                    xy0Var.b = false;
                    if (!xy0Var.a) {
                        wy0 wy0Var = new wy0(xy0Var);
                        xy0Var.e = wy0Var;
                        try {
                            th0.j.a().registerProcessObserver(wy0Var);
                            xy0Var.a = true;
                        } catch (Throwable unused) {
                            xy0Var.e = null;
                            return;
                        }
                    }
                    xy0Var.b(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void startMonitor(rf0 rf0Var, boolean z, int i) throws RemoteException {
        if (rf0Var == null) {
            stopMonitor();
            return;
        }
        IBinder iBinderAsBinder = rf0Var.asBinder();
        if (!iBinderAsBinder.isBinderAlive()) {
            stopMonitor();
            return;
        }
        fx0 fx0Var = new fx0(0, this);
        synchronized (this.monitorLock) {
            detachMonitorListener();
            try {
                iBinderAsBinder.linkToDeath(fx0Var, 0);
                this.monitorListener = rf0Var;
                this.monitorDeath = fx0Var;
            } catch (RemoteException unused) {
                fn2.y();
                return;
            }
        }
        fn2.h = z;
        fn2.s = Math.max(250L, i);
        Object obj = fn2.d;
        synchronized (obj) {
            obj.notifyAll();
        }
        gx0 gx0Var = new gx0(this);
        synchronized (obj) {
            try {
                fn2.i = gx0Var;
                fn2.p = -1;
                fn2.q = -1;
                fn2.r = true;
                if (fn2.g) {
                    obj.notifyAll();
                    return;
                }
                fn2.k = -1L;
                fn2.l = -1L;
                fn2.o = 0L;
                fn2.g = true;
                Thread thread = new Thread(new w5(7), "NebulaMonitor");
                thread.setDaemon(true);
                fn2.j = thread;
                thread.start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0027 A[PHI: r4
      0x0027: PHI (r4v1 com.nebula.hnx.IGrabCallback) = (r4v0 com.nebula.hnx.IGrabCallback), (r4v4 com.nebula.hnx.IGrabCallback) binds: [B:11:0x0013, B:17:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.nebula.hnx.INebulaBinder
    public void startNativeGrab(IGrabCallback iGrabCallback) {
        boolean z;
        IGrabCallback iGrabCallback2;
        boolean z2;
        if (this.grabbingInput == null || this.touchPerformer == null) {
            notifyGrab(iGrabCallback, false);
            return;
        }
        synchronized (this.grabLock) {
            try {
                this.grabRequested = true;
                z = this.grabActive;
                iGrabCallback2 = null;
                if (z) {
                    z2 = false;
                } else {
                    IGrabCallback iGrabCallback3 = this.pendingGrabCallback;
                    this.pendingGrabCallback = iGrabCallback;
                    if (iGrabCallback3 != iGrabCallback) {
                        iGrabCallback2 = iGrabCallback3;
                    }
                    if (this.grabStarting) {
                        z2 = false;
                    } else {
                        this.grabStarting = true;
                        z2 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.grabbingInput.a();
        }
        if (z) {
            notifyGrab(iGrabCallback, true);
        } else if (iGrabCallback2 != null) {
            notifyGrab(iGrabCallback2, false);
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void stopGameObserver() {
        xy0 xy0Var = this.gameStateObserver;
        synchronized (xy0Var) {
            if (xy0Var.a) {
                xy0Var.a = false;
                xy0Var.b = false;
                xy0Var.a();
                xy0Var.f.clear();
                xy0Var.g.clear();
                wy0 wy0Var = xy0Var.e;
                if (wy0Var != null) {
                    try {
                        th0.j.a().unregisterProcessObserver(wy0Var);
                    } catch (Throwable unused) {
                    }
                    xy0Var.e = null;
                }
            }
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void stopMonitor() {
        detachMonitorListener();
        fn2.y();
    }

    @Override // com.nebula.hnx.INebulaBinder
    public void stopNativeGrab() {
        IGrabCallback iGrabCallback;
        synchronized (this.grabLock) {
            this.grabRequested = false;
            this.grabActive = false;
            this.grabStarting = false;
            iGrabCallback = this.pendingGrabCallback;
            this.pendingGrabCallback = null;
        }
        ox oxVar = this.displayOrientation;
        if (oxVar != null) {
            oxVar.h();
        }
        NebulaNative nebulaNative = this.grabbingInput;
        if (nebulaNative != null) {
            nebulaNative.b();
        }
        this.touchPipeline.getClass();
        NebulaNative.p8();
        notifyGrab(iGrabCallback, false);
    }

    @Override // com.nebula.hnx.INebulaBinder
    public int submitLicense(String str, String str2) {
        try {
            return NebulaNative.g2(str, str2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public String ticketChallenge() {
        try {
            return NebulaNative.g6();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public int verifyTicket(String str, String str2, String str3, String str4) {
        try {
            return NebulaNative.g7(str, str2, str3, str4);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private void exec(String... strArr) throws InterruptedException, IOException {
        new ProcessBuilder(strArr).redirectErrorStream(true).start().waitFor();
    }
}
