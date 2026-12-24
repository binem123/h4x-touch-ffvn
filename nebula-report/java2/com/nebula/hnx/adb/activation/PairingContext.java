package com.nebula.hnx.adb.activation;

import defpackage.gu;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
final class PairingContext {
    public static final Companion Companion = new Companion(null);
    private final byte[] msg;
    private final long nativePtr;

    private PairingContext(long j) {
        this.nativePtr = j;
        this.msg = nativeMsg(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeConstructor(boolean z, byte[] bArr);

    private final native byte[] nativeDecrypt(long j, byte[] bArr);

    private final native void nativeDestroy(long j);

    private final native byte[] nativeEncrypt(long j, byte[] bArr);

    private final native boolean nativeInitCipher(long j, byte[] bArr);

    private final native byte[] nativeMsg(long j);

    public final byte[] decrypt(byte[] bArr) {
        bArr.getClass();
        return nativeDecrypt(this.nativePtr, bArr);
    }

    public final void destroy() {
        nativeDestroy(this.nativePtr);
    }

    public final byte[] encrypt(byte[] bArr) {
        bArr.getClass();
        return nativeEncrypt(this.nativePtr, bArr);
    }

    public final byte[] getMsg() {
        return this.msg;
    }

    public final boolean initCipher(byte[] bArr) {
        bArr.getClass();
        return nativeInitCipher(this.nativePtr, bArr);
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        private final long nativeConstructor(boolean z, byte[] bArr) {
            return PairingContext.nativeConstructor(z, bArr);
        }

        public final PairingContext create(byte[] bArr) {
            bArr.getClass();
            long jNativeConstructor = nativeConstructor(true, bArr);
            gu guVar = null;
            if (jNativeConstructor != 0) {
                return new PairingContext(jNativeConstructor, guVar);
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PairingContext(long j, gu guVar) {
        this(j);
    }
}
