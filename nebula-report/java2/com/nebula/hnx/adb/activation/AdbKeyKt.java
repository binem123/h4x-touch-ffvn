package com.nebula.hnx.adb.activation;

import android.util.Base64;
import defpackage.ee;
import defpackage.wl;
import defpackage.yw1;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.interfaces.RSAPublicKey;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class AdbKeyKt {
    public static final int ANDROID_PUBKEY_MODULUS_SIZE = 256;
    public static final int ANDROID_PUBKEY_MODULUS_SIZE_WORDS = 64;
    public static final int RSAPublicKey_Size = 524;
    private static final String TAG = "AdbKey";

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] adbEncoded(RSAPublicKey rSAPublicKey, String str) {
        BigInteger bigInteger = BigInteger.ZERO;
        BigInteger bit = bigInteger.setBit(32);
        BigInteger bigIntegerNegate = rSAPublicKey.getModulus().remainder(bit).modInverse(bit).negate();
        BigInteger bigIntegerModPow = bigInteger.setBit(2048).modPow(BigInteger.valueOf(2L), rSAPublicKey.getModulus());
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(RSAPublicKey_Size).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(64);
        byteBufferOrder.putInt(bigIntegerNegate.intValue());
        BigInteger modulus = rSAPublicKey.getModulus();
        modulus.getClass();
        for (int i : toAdbEncoded(modulus)) {
            byteBufferOrder.putInt(i);
        }
        bigIntegerModPow.getClass();
        for (int i2 : toAdbEncoded(bigIntegerModPow)) {
            byteBufferOrder.putInt(i2);
        }
        byteBufferOrder.putInt(rSAPublicKey.getPublicExponent().intValue());
        byte[] bArrEncode = Base64.encode(byteBufferOrder.array(), 2);
        byte[] bytes = yw1.n(" ", str, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(wl.a);
        bytes.getClass();
        byte[] bArr = new byte[bArrEncode.length + bytes.length];
        ee.L(bArrEncode, bArr, 0, 14);
        ee.L(bytes, bArr, bArrEncode.length, 12);
        return bArr;
    }

    private static final int[] toAdbEncoded(BigInteger bigInteger) {
        int[] iArr = new int[64];
        BigInteger bigInteger2 = BigInteger.ZERO;
        BigInteger bit = bigInteger2.setBit(32);
        BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
        int i = 0;
        while (i < 64) {
            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerAdd.divideAndRemainder(bit);
            BigInteger bigInteger3 = bigIntegerArrDivideAndRemainder[0];
            iArr[i] = bigIntegerArrDivideAndRemainder[1].intValue();
            i++;
            bigIntegerAdd = bigInteger3;
        }
        return iArr;
    }
}
