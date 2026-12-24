package com.nebula.hnx.runtime;

import defpackage.ra;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class NebulaIntNative {
    public static final /* synthetic */ int a = 0;

    static {
        System.loadLibrary("int_core");
    }

    public static boolean a(String str) {
        if (str != null) {
            try {
                if (i1(str)) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void b(ra raVar) {
        i0(raVar.getApplicationInfo().sourceDir);
    }

    private static native boolean i0(String str);

    private static native boolean i1(String str);
}
