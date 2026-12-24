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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class AdbKeyKt {
    public static final int ANDROID_PUBKEY_MODULUS_SIZE = 256;
    public static final int ANDROID_PUBKEY_MODULUS_SIZE_WORDS = 64;
    public static final int RSAPublicKey_Size = 524;
    private static final String TAG = "AdbKey";

    public static final /* synthetic */ byte[] access$adbEncoded(RSAPublicKey rSAPublicKey, String str) {
        return adbEncoded(rSAPublicKey, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] adbEncoded(RSAPublicKey rSAPublicKey, String str) {
        BigInteger bigInteger = BigInteger.ZERO;
        BigInteger bit = bigInteger.setBit(32);
        BigInteger negate = rSAPublicKey.getModulus().remainder(bit).modInverse(bit).negate();
        BigInteger modPow = bigInteger.setBit(2048).modPow(BigInteger.valueOf(2L), rSAPublicKey.getModulus());
        ByteBuffer order = ByteBuffer.allocate(RSAPublicKey_Size).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(64);
        order.putInt(negate.intValue());
        BigInteger modulus = rSAPublicKey.getModulus();
        modulus.getClass();
        for (int i : toAdbEncoded(modulus)) {
            order.putInt(i);
        }
        modPow.getClass();
        for (int i2 : toAdbEncoded(modPow)) {
            order.putInt(i2);
        }
        order.putInt(rSAPublicKey.getPublicExponent().intValue());
        byte[] encode = Base64.encode(order.array(), 2);
        byte[] bytes = yw1.n(" ", str, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(wl.a);
        bytes.getClass();
        byte[] bArr = new byte[encode.length + bytes.length];
        ee.L(encode, bArr, 0, 14);
        ee.L(bytes, bArr, encode.length, 12);
        return bArr;
    }

    private static final int[] toAdbEncoded(BigInteger bigInteger) {
        int[] iArr = new int[64];
        BigInteger bigInteger2 = BigInteger.ZERO;
        BigInteger bit = bigInteger2.setBit(32);
        BigInteger add = bigInteger.add(bigInteger2);
        int i = 0;
        while (i < 64) {
            BigInteger[] divideAndRemainder = add.divideAndRemainder(bit);
            BigInteger bigInteger3 = divideAndRemainder[0];
            iArr[i] = divideAndRemainder[1].intValue();
            i++;
            add = bigInteger3;
        }
        return iArr;
    }
}
