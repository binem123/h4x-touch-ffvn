package com.nebula.hnx.adb.activation;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class AdbExceptionKt {
    public static final Void adbError(Object obj) {
        obj.getClass();
        throw new AdbException(obj.toString());
    }
}
