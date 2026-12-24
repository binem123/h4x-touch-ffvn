package com.nebula.hnx.adb.touch;

import android.os.IBinder;
import android.view.InputEvent;
import defpackage.cw1;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class TouchPerformer {
    static {
        System.loadLibrary("input_native");
    }

    public TouchPerformer() {
        boolean z;
        MethodHandle methodHandle = InjectBridge.a;
        synchronized (InjectBridge.class) {
            try {
                z = true;
                if (InjectBridge.a == null) {
                    try {
                        IBinder iBinder = (IBinder) Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "input");
                        if (iBinder != null) {
                            Class<?> cls = Class.forName("android.hardware.input.IInputManager");
                            Object objInvoke = Class.forName("android.hardware.input.IInputManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, iBinder);
                            if (objInvoke != null) {
                                Class cls2 = Integer.TYPE;
                                InjectBridge.a = MethodHandles.insertArguments(MethodHandles.lookup().unreflect(cls.getMethod("injectInputEvent", InputEvent.class, cls2)), 0, objInvoke).asType(MethodType.methodType(Boolean.TYPE, InputEvent.class, cls2));
                            }
                            z = InjectBridge.a != null;
                        }
                        z = false;
                    } catch (Throwable unused) {
                        InjectBridge.a = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            cw1.t("injectInputEvent tidak tersedia");
            throw null;
        }
        if (t0(InjectBridge.BUF)) {
            t1();
        } else {
            cw1.t("init TouchPerformer native gagal");
            throw null;
        }
    }

    private static native boolean t0(ByteBuffer byteBuffer);

    private static native void t1();
}
