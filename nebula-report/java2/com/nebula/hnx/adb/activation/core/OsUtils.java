package com.nebula.hnx.adb.activation.core;

import android.os.SELinux;
import android.system.Os;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class OsUtils {
    private static final String SELINUX_CONTEXT;
    private static final int UID = Os.getuid();
    private static final int PID = Os.getpid();

    static {
        String str;
        try {
            str = SELinux.getContext();
        } catch (Throwable unused) {
            str = null;
        }
        SELINUX_CONTEXT = str;
    }

    public static int getPid() {
        return PID;
    }

    public static String getSELinuxContext() {
        return SELINUX_CONTEXT;
    }

    public static int getUid() {
        return UID;
    }
}
