package com.nebula.hnx.adb.touch;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.lang.invoke.MethodHandle;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
final class InjectBridge {
    public static MethodHandle a;
    public static boolean b;
    static final ByteBuffer BUF = ByteBuffer.allocateDirect(192).order(ByteOrder.nativeOrder());
    public static final MotionEvent.PointerProperties[] c = new MotionEvent.PointerProperties[16];
    public static final MotionEvent.PointerCoords[] d = new MotionEvent.PointerCoords[16];

    static {
        for (int i = 0; i < 16; i++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.toolType = 1;
            c[i] = pointerProperties;
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.pressure = 1.0f;
            pointerCoords.size = 0.0f;
            d[i] = pointerCoords;
        }
    }

    public static void inject(int i, int i2, long j) {
        int i3;
        MethodHandle methodHandle = a;
        if (methodHandle != null && i2 > 0) {
            if (i2 > 16) {
                i3 = 16;
            } else {
                i3 = i2;
            }
            ByteBuffer byteBuffer = BUF;
            int i4 = 0;
            int i5 = 0;
            while (i4 < i3) {
                c[i4].id = byteBuffer.getInt(i5);
                MotionEvent.PointerCoords pointerCoords = d[i4];
                pointerCoords.x = byteBuffer.getFloat(i5 + 4);
                pointerCoords.y = byteBuffer.getFloat(i5 + 8);
                i4++;
                i5 += 12;
            }
            MotionEvent obtain = MotionEvent.obtain(j, SystemClock.uptimeMillis(), i, i3, c, d, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
            try {
                try {
                    if (!(boolean) methodHandle.invokeExact(obtain, 0) && !b) {
                        b = true;
                    }
                } finally {
                    obtain.recycle();
                }
            } catch (Throwable unused) {
                if (!b) {
                    b = true;
                }
            }
        }
    }
}
