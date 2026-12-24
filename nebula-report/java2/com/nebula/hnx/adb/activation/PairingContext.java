package com.nebula.hnx.adb.activation;

import defpackage.gu;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class PairingContext {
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

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        private final long nativeConstructor(boolean z, byte[] bArr) {
            return PairingContext.nativeConstructor(z, bArr);
        }

        public final PairingContext create(byte[] bArr) {
            bArr.getClass();
            long nativeConstructor = nativeConstructor(true, bArr);
            gu guVar = null;
            if (nativeConstructor == 0) {
                return null;
            }
            return new PairingContext(nativeConstructor, guVar);
        }

        private Companion() {
        }
    }

    public /* synthetic */ PairingContext(long j, gu guVar) {
        this(j);
    }
}
