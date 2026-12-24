package com.nebula.hnx.runtime;

import defpackage.gx0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class NebulaNative {
    public volatile gx0 a;
    public volatile gx0 b;

    static {
        System.loadLibrary("input_native");
    }

    public static native void g0(String str);

    public static native String[] g1(long j);

    public static native int g2(String str, String str2);

    public static native int g3(String str, String str2);

    public static native long[] g4();

    public static native long g5(String str);

    public static native String g6();

    public static native int g7(String str, String str2, String str3, String str4);

    public static native int g8(String str);

    public static native void g9();

    public static native void ga();

    public static native void m0(int i, int i2, int i3, int i4, int i5, float f, float f2, int i6, int i7, int i8, int i9, int i10);

    public static native void m1(int i, int i2);

    public static native void m2(int i);

    private void onGrabReleased() {
        gx0 gx0Var = this.b;
        if (gx0Var != null) {
            gx0Var.a.handleGrabReleased();
        }
    }

    private void onGrabStarted(boolean z) {
        gx0 gx0Var = this.a;
        if (gx0Var != null) {
            gx0Var.a.handleGrabStarted(z);
        }
    }

    public static native void p0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    public static native void p1(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2);

    public static native void p2(int i);

    public static native void p3();

    public static native void p4(int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, boolean z);

    public static native void p5(int i);

    public static native void p6();

    public static native void p7(boolean z, int i, float f, float f2, float f3, boolean z2, float f4, float f5, float f6, float f7);

    public static native void p8();

    private native void s0();

    private native void s1();

    public final void a() {
        s0();
    }

    public final void b() {
        s1();
    }
}
