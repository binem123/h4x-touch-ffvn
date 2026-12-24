package com.nebula.hnx.adb.activation;

import android.security.keystore.KeyGenParameterSpec;
import com.nebula.hnx.adb.activation.AdbKey;
import defpackage.a92;
import defpackage.cj1;
import defpackage.cv;
import defpackage.cw1;
import defpackage.e30;
import defpackage.ee;
import defpackage.em0;
import defpackage.eu;
import defpackage.ev1;
import defpackage.gu;
import defpackage.id;
import defpackage.ih1;
import defpackage.j30;
import defpackage.k;
import defpackage.k30;
import defpackage.kz;
import defpackage.m;
import defpackage.m90;
import defpackage.o9;
import defpackage.q;
import defpackage.r5;
import defpackage.rc0;
import defpackage.rk1;
import defpackage.rp1;
import defpackage.t12;
import defpackage.th0;
import defpackage.th1;
import defpackage.u;
import defpackage.uv;
import defpackage.wl;
import defpackage.x;
import defpackage.xp;
import defpackage.zi0;
import defpackage.zk;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509ExtendedTrustManager;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class AdbKey {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final String ENCRYPTION_KEY_ALIAS = "_adbkey_encryption_key_";
    private static final int IV_SIZE_IN_BYTES = 12;
    private static final int TAG_SIZE_IN_BYTES = 16;
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private final AdbKeyStore adbKeyStore;
    private final em0 adbPublicKey$delegate;
    private final X509Certificate certificate;
    private final Key encryptionKey;
    private final RSAPrivateKey privateKey;
    private final RSAPublicKey publicKey;
    private final em0 sslContext$delegate;
    public static final Companion Companion = new Companion(null);
    private static final byte[] PADDING = {0, 1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 48, 33, 48, 9, 6, 5, 43, 14, 3, 2, 26, 5, 0, 4, 20};

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, vz0] */
    /* JADX WARN: Type inference failed for: r5v5, types: [pp1, java.lang.Object] */
    public AdbKey(AdbKeyStore adbKeyStore, final String str) {
        o9 d;
        xp xpVar;
        uv uvVar;
        o9 o9Var;
        ev1 ev1Var;
        rp1 rp1Var;
        ev1 ev1Var2;
        th1 th1Var;
        m mVar;
        j30 j30Var;
        j30 a;
        adbKeyStore.getClass();
        str.getClass();
        this.adbKeyStore = adbKeyStore;
        Key orCreateEncryptionKey = getOrCreateEncryptionKey();
        if (orCreateEncryptionKey != null) {
            this.encryptionKey = orCreateEncryptionKey;
            RSAPrivateKey orCreatePrivateKey = getOrCreatePrivateKey();
            this.privateKey = orCreatePrivateKey;
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(orCreatePrivateKey.getModulus(), RSAKeyGenParameterSpec.F4));
            generatePublic.getClass();
            RSAPublicKey rSAPublicKey = (RSAPublicKey) generatePublic;
            this.publicKey = rSAPublicKey;
            ?? obj = new Object();
            try {
                cv cvVar = zi0.b;
                if (zi0.a.contains(ih1.f("SHA256withRSA"))) {
                    String algorithm = orCreatePrivateKey.getAlgorithm();
                    cvVar.getClass();
                    d = cv.d(algorithm);
                } else {
                    cvVar.getClass();
                    d = cv.d("SHA256withRSA");
                }
                Signature a2 = obj.a(d);
                a2.initSign(orCreatePrivateKey);
                xp idVar = new id(a2, d);
                idVar = (orCreatePrivateKey.getModulus().bitLength() + 7) / 8 > 0 ? new rc0(4, idVar) : idVar;
                ev1 ev1Var3 = new ev1();
                BigInteger bigInteger = BigInteger.ONE;
                Date date = new Date(0L);
                Date date2 = new Date(2461449600000L);
                Locale locale = Locale.ROOT;
                ev1 ev1Var4 = new ev1();
                th1 l = th1.l(rSAPublicKey.getEncoded());
                rk1 rk1Var = new rk1(date);
                rk1 rk1Var2 = new rk1(date2);
                ?? obj2 = new Object();
                obj2.a = new m();
                obj2.c = ev1Var3;
                obj2.d = rk1Var;
                obj2.e = rk1Var2;
                obj2.f = ev1Var4;
                obj2.g = l;
                k30 k30Var = new k30();
                o9 f = idVar.f();
                obj2.b = f;
                if (!k30Var.b.isEmpty()) {
                    e30 e30Var = (e30) k30Var.a.get(e30.h);
                    if (e30Var != null) {
                        try {
                            u r = u.r(e30Var.c.a);
                            if (r != null) {
                                uvVar = new uv(x.w(r));
                            } else {
                                uvVar = null;
                            }
                            cj1 a3 = obj2.a();
                            j30 a4 = k30Var.a();
                            uvVar.getClass();
                            m mVar2 = uvVar.a;
                            o9 o9Var2 = uvVar.b;
                            if (o9Var2 != null && o9Var2.equals(a3.d)) {
                                o9Var = null;
                            } else {
                                o9Var = o9Var2;
                            }
                            ev1 ev1Var5 = uvVar.c;
                            if (ev1Var5 != null && ev1Var5.equals(a3.e)) {
                                ev1Var = null;
                            } else {
                                ev1Var = ev1Var5;
                            }
                            rp1 rp1Var2 = uvVar.d;
                            if (rp1Var2 != null && rp1Var2.equals(a3.f)) {
                                rp1Var = null;
                            } else {
                                rp1Var = rp1Var2;
                            }
                            ev1 ev1Var6 = uvVar.e;
                            if (ev1Var6 != null && ev1Var6.equals(a3.g)) {
                                ev1Var2 = null;
                            } else {
                                ev1Var2 = ev1Var6;
                            }
                            th1 th1Var2 = uvVar.f;
                            j30 j30Var2 = uvVar.g;
                            if (j30Var2 != null) {
                                k30 k30Var2 = new k30();
                                xpVar = idVar;
                                Enumeration elements = a4.b.elements();
                                while (true) {
                                    boolean hasMoreElements = elements.hasMoreElements();
                                    Enumeration enumeration = elements;
                                    Vector vector = k30Var2.b;
                                    if (hasMoreElements) {
                                        th1 th1Var3 = th1Var2;
                                        q qVar = (q) enumeration.nextElement();
                                        m mVar3 = mVar2;
                                        if (e30.h.q(qVar)) {
                                            mVar2 = mVar3;
                                            elements = enumeration;
                                            th1Var2 = th1Var3;
                                        } else {
                                            e30 e30Var2 = (e30) j30Var2.a.get(qVar);
                                            j30 j30Var3 = j30Var2;
                                            if (e30Var2 != null && !e30Var2.equals((e30) a4.a.get(qVar))) {
                                                q qVar2 = e30Var2.a;
                                                Hashtable hashtable = k30Var2.a;
                                                if (!hashtable.containsKey(qVar2)) {
                                                    vector.addElement(qVar2);
                                                    hashtable.put(qVar2, e30Var2);
                                                } else {
                                                    k.h("extension ", qVar2, " already added");
                                                    throw null;
                                                }
                                            }
                                            mVar2 = mVar3;
                                            elements = enumeration;
                                            th1Var2 = th1Var3;
                                            j30Var2 = j30Var3;
                                        }
                                    } else {
                                        th1Var = th1Var2;
                                        mVar = mVar2;
                                        if (vector.isEmpty()) {
                                            a = null;
                                        } else {
                                            a = k30Var2.a();
                                        }
                                        j30Var = a;
                                    }
                                }
                            } else {
                                xpVar = idVar;
                                th1Var = th1Var2;
                                mVar = mVar2;
                                j30Var = j30Var2;
                            }
                            try {
                                k30Var.b(e30.h, e30Var.b, new uv(mVar, o9Var, ev1Var, rp1Var, ev1Var2, th1Var, j30Var, uvVar.h));
                            } catch (IOException e) {
                                throw t12.B("unable to replace deltaCertificateDescriptor", e);
                            }
                        } catch (IOException e2) {
                            kz.h(e2, "can't convert extension: ");
                            throw null;
                        }
                    } else {
                        xpVar = idVar;
                    }
                    j30 a5 = k30Var.a();
                    obj2.h = a5;
                    e30 e30Var3 = (e30) a5.a.get(e30.e);
                    if (e30Var3 != null && e30Var3.b) {
                        obj2.i = true;
                    }
                } else {
                    xpVar = idVar;
                }
                try {
                    cj1 a6 = obj2.a();
                    OutputStream a7 = xpVar.a();
                    a6.c().o(a7);
                    a7.close();
                    zk u = a92.u(a6, f, xpVar.m());
                    j30 j30Var4 = u.b.k;
                    Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(u.i()));
                    generateCertificate.getClass();
                    this.certificate = (X509Certificate) generateCertificate;
                    this.privateKey.toString();
                    this.adbPublicKey$delegate = eu.B(new m90() { // from class: q5
                        @Override // defpackage.m90
                        public final Object invoke() {
                            byte[] adbPublicKey_delegate$lambda$0;
                            adbPublicKey_delegate$lambda$0 = AdbKey.adbPublicKey_delegate$lambda$0(AdbKey.this, str);
                            return adbPublicKey_delegate$lambda$0;
                        }
                    });
                    this.sslContext$delegate = eu.B(new r5(0, this));
                    return;
                } catch (IOException e3) {
                    throw t12.A("cannot produce certificate signature", e3);
                }
            } catch (GeneralSecurityException e4) {
                throw new Exception("cannot create signer: " + e4.getMessage(), e4);
            }
        }
        cw1.t("Failed to generate encryption key with AndroidKeyManager.");
        throw null;
    }

    public static final byte[] adbPublicKey_delegate$lambda$0(AdbKey adbKey, String str) {
        byte[] adbEncoded;
        adbEncoded = AdbKeyKt.adbEncoded(adbKey.publicKey, str);
        return adbEncoded;
    }

    private final byte[] decrypt(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            return null;
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, this.encryptionKey, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    private final byte[] encrypt(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            return null;
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, this.encryptionKey);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.nebula.hnx.adb.activation.AdbKey$keyManager$1] */
    private final AdbKey$keyManager$1 getKeyManager() {
        return new X509ExtendedKeyManager() { // from class: com.nebula.hnx.adb.activation.AdbKey$keyManager$1
            private final String alias = "key";

            @Override // javax.net.ssl.X509KeyManager
            public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
                strArr.getClass();
                Arrays.toString(strArr).getClass();
                if (principalArr != null) {
                    Arrays.toString(principalArr).getClass();
                }
                for (String str : strArr) {
                    if (th0.g(str, "RSA")) {
                        return this.alias;
                    }
                }
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
                str.getClass();
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public X509Certificate[] getCertificateChain(String str) {
                X509Certificate x509Certificate;
                if (th0.g(str, this.alias)) {
                    x509Certificate = AdbKey.this.certificate;
                    return new X509Certificate[]{x509Certificate};
                }
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public String[] getClientAliases(String str, Principal[] principalArr) {
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public PrivateKey getPrivateKey(String str) {
                RSAPrivateKey rSAPrivateKey;
                if (th0.g(str, this.alias)) {
                    rSAPrivateKey = AdbKey.this.privateKey;
                    return rSAPrivateKey;
                }
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public String[] getServerAliases(String str, Principal[] principalArr) {
                str.getClass();
                return null;
            }
        };
    }

    private final Key getOrCreateEncryptionKey() {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
        keyStore.load(null);
        Key key = keyStore.getKey(ENCRYPTION_KEY_ALIAS, null);
        if (key == null) {
            KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(ENCRYPTION_KEY_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(AdbKeyKt.ANDROID_PUBKEY_MODULUS_SIZE).build();
            build.getClass();
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEYSTORE);
            keyGenerator.init(build);
            return keyGenerator.generateKey();
        }
        return key;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final RSAPrivateKey getOrCreatePrivateKey() {
        RSAPrivateKey rSAPrivateKey;
        byte[] bArr = new byte[16];
        byte[] bytes = "adbkey".getBytes(wl.a);
        bytes.getClass();
        ee.L(bytes, bArr, 0, 14);
        byte[] bArr2 = this.adbKeyStore.get();
        if (bArr2 != null) {
            try {
                PrivateKey generatePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(decrypt(bArr2, bArr)));
                generatePrivate.getClass();
                rSAPrivateKey = (RSAPrivateKey) generatePrivate;
            } catch (Exception unused) {
            }
            if (rSAPrivateKey == null) {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator.initialize(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4));
                PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
                privateKey.getClass();
                rSAPrivateKey = (RSAPrivateKey) privateKey;
                byte[] encoded = rSAPrivateKey.getEncoded();
                encoded.getClass();
                byte[] encrypt = encrypt(encoded, bArr);
                if (encrypt != null) {
                    this.adbKeyStore.put(encrypt);
                }
            }
            return rSAPrivateKey;
        }
        rSAPrivateKey = null;
        if (rSAPrivateKey == null) {
        }
        return rSAPrivateKey;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.nebula.hnx.adb.activation.AdbKey$trustManager$1] */
    private final AdbKey$trustManager$1 getTrustManager() {
        return new X509ExtendedTrustManager() { // from class: com.nebula.hnx.adb.activation.AdbKey$trustManager$1
            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }

            @Override // javax.net.ssl.X509ExtendedTrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) {
            }

            @Override // javax.net.ssl.X509ExtendedTrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) {
            }

            @Override // javax.net.ssl.X509ExtendedTrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) {
            }

            @Override // javax.net.ssl.X509ExtendedTrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            }
        };
    }

    public static final SSLContext sslContext_delegate$lambda$2(AdbKey adbKey) {
        Object newInstance = Class.forName("com.android.org.conscrypt.OpenSSLProvider").getDeclaredConstructor(null).newInstance(null);
        newInstance.getClass();
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", (Provider) newInstance);
        sSLContext.init(new AdbKey$keyManager$1[]{adbKey.getKeyManager()}, new AdbKey$trustManager$1[]{adbKey.getTrustManager()}, new SecureRandom());
        return sSLContext;
    }

    public final byte[] getAdbPublicKey() {
        return (byte[]) this.adbPublicKey$delegate.getValue();
    }

    public final SSLContext getSslContext() {
        Object value = this.sslContext$delegate.getValue();
        value.getClass();
        return (SSLContext) value;
    }

    public final byte[] sign(byte[] bArr) {
        Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
        cipher.init(1, this.privateKey);
        cipher.update(PADDING);
        byte[] doFinal = cipher.doFinal(bArr);
        doFinal.getClass();
        return doFinal;
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        private Companion() {
        }
    }
}
