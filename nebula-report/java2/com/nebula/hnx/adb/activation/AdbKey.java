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
import defpackage.pp1;
import defpackage.q;
import defpackage.qi0;
import defpackage.r5;
import defpackage.rc0;
import defpackage.rk1;
import defpackage.rp1;
import defpackage.t12;
import defpackage.th0;
import defpackage.th1;
import defpackage.u;
import defpackage.uv;
import defpackage.vz0;
import defpackage.wl;
import defpackage.x;
import defpackage.xp;
import defpackage.zi0;
import defpackage.zk;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyManagementException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Vector;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.GCMParameterSpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509ExtendedTrustManager;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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

    public AdbKey(AdbKeyStore adbKeyStore, final String str) throws InvalidKeySpecException, IllegalBlockSizeException, IOException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException, BadPaddingException, NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, qi0, InvalidKeyException, NoSuchProviderException, ShortBufferException {
        o9 o9VarD;
        th1 th1Var;
        m mVar;
        j30 j30VarA;
        adbKeyStore.getClass();
        str.getClass();
        this.adbKeyStore = adbKeyStore;
        Key orCreateEncryptionKey = getOrCreateEncryptionKey();
        if (orCreateEncryptionKey == null) {
            cw1.t("Failed to generate encryption key with AndroidKeyManager.");
            throw null;
        }
        this.encryptionKey = orCreateEncryptionKey;
        RSAPrivateKey orCreatePrivateKey = getOrCreatePrivateKey();
        this.privateKey = orCreatePrivateKey;
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(orCreatePrivateKey.getModulus(), RSAKeyGenParameterSpec.F4));
        publicKeyGeneratePublic.getClass();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKeyGeneratePublic;
        this.publicKey = rSAPublicKey;
        vz0 vz0Var = new vz0();
        try {
            cv cvVar = zi0.b;
            if (zi0.a.contains(ih1.f("SHA256withRSA"))) {
                String algorithm = orCreatePrivateKey.getAlgorithm();
                cvVar.getClass();
                o9VarD = cv.d(algorithm);
            } else {
                cvVar.getClass();
                o9VarD = cv.d("SHA256withRSA");
            }
            Signature signatureA = vz0Var.a(o9VarD);
            signatureA.initSign(orCreatePrivateKey);
            xp idVar = new id(signatureA, o9VarD);
            idVar = (orCreatePrivateKey.getModulus().bitLength() + 7) / 8 > 0 ? new rc0(4, idVar) : idVar;
            ev1 ev1Var = new ev1();
            BigInteger bigInteger = BigInteger.ONE;
            Date date = new Date(0L);
            Date date2 = new Date(2461449600000L);
            Locale locale = Locale.ROOT;
            ev1 ev1Var2 = new ev1();
            th1 th1VarL = th1.l(rSAPublicKey.getEncoded());
            rk1 rk1Var = new rk1(date);
            rk1 rk1Var2 = new rk1(date2);
            pp1 pp1Var = new pp1();
            pp1Var.a = new m();
            pp1Var.c = ev1Var;
            pp1Var.d = rk1Var;
            pp1Var.e = rk1Var2;
            pp1Var.f = ev1Var2;
            pp1Var.g = th1VarL;
            k30 k30Var = new k30();
            o9 o9VarF = idVar.f();
            pp1Var.b = o9VarF;
            if (k30Var.b.isEmpty()) {
                idVar = idVar;
            } else {
                e30 e30Var = (e30) k30Var.a.get(e30.h);
                if (e30Var != null) {
                    try {
                        u uVarR = u.r(e30Var.c.a);
                        uv uvVar = uVarR != null ? new uv(x.w(uVarR)) : null;
                        cj1 cj1VarA = pp1Var.a();
                        j30 j30VarA2 = k30Var.a();
                        uvVar.getClass();
                        m mVar2 = uvVar.a;
                        o9 o9Var = uvVar.b;
                        o9 o9Var2 = (o9Var == null || !o9Var.equals(cj1VarA.d)) ? o9Var : null;
                        ev1 ev1Var3 = uvVar.c;
                        ev1 ev1Var4 = (ev1Var3 == null || !ev1Var3.equals(cj1VarA.e)) ? ev1Var3 : null;
                        rp1 rp1Var = uvVar.d;
                        rp1 rp1Var2 = (rp1Var == null || !rp1Var.equals(cj1VarA.f)) ? rp1Var : null;
                        ev1 ev1Var5 = uvVar.e;
                        ev1 ev1Var6 = (ev1Var5 == null || !ev1Var5.equals(cj1VarA.g)) ? ev1Var5 : null;
                        th1 th1Var2 = uvVar.f;
                        j30 j30Var = uvVar.g;
                        if (j30Var != null) {
                            k30 k30Var2 = new k30();
                            Enumeration enumerationElements = j30VarA2.b.elements();
                            while (true) {
                                boolean zHasMoreElements = enumerationElements.hasMoreElements();
                                enumerationElements = enumerationElements;
                                Vector vector = k30Var2.b;
                                if (!zHasMoreElements) {
                                    th1Var = th1Var2;
                                    mVar = mVar2;
                                    j30VarA = vector.isEmpty() ? null : k30Var2.a();
                                    break;
                                }
                                th1Var2 = th1Var2;
                                q qVar = (q) enumerationElements.nextElement();
                                mVar2 = mVar2;
                                if (!e30.h.q(qVar)) {
                                    e30 e30Var2 = (e30) j30Var.a.get(qVar);
                                    j30 j30Var2 = j30Var;
                                    if (e30Var2 != null && !e30Var2.equals((e30) j30VarA2.a.get(qVar))) {
                                        q qVar2 = e30Var2.a;
                                        Hashtable hashtable = k30Var2.a;
                                        if (hashtable.containsKey(qVar2)) {
                                            k.h("extension ", qVar2, " already added");
                                            throw null;
                                        }
                                        vector.addElement(qVar2);
                                        hashtable.put(qVar2, e30Var2);
                                    }
                                    j30Var = j30Var2;
                                }
                            }
                        } else {
                            th1Var = th1Var2;
                            mVar = mVar2;
                            j30VarA = j30Var;
                        }
                        try {
                            k30Var.b(e30.h, e30Var.b, new uv(mVar, o9Var2, ev1Var4, rp1Var2, ev1Var6, th1Var, j30VarA, uvVar.h));
                        } catch (IOException e) {
                            throw t12.B("unable to replace deltaCertificateDescriptor", e);
                        }
                    } catch (IOException e2) {
                        kz.h(e2, "can't convert extension: ");
                        throw null;
                    }
                } else {
                    idVar = idVar;
                }
                j30 j30VarA3 = k30Var.a();
                pp1Var.h = j30VarA3;
                e30 e30Var3 = (e30) j30VarA3.a.get(e30.e);
                if (e30Var3 != null && e30Var3.b) {
                    pp1Var.i = true;
                }
            }
            try {
                cj1 cj1VarA2 = pp1Var.a();
                OutputStream outputStreamA = idVar.a();
                cj1VarA2.c().o(outputStreamA);
                outputStreamA.close();
                zk zkVarU = a92.u(cj1VarA2, o9VarF, idVar.m());
                j30 j30Var3 = zkVarU.b.k;
                Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(zkVarU.i()));
                certificateGenerateCertificate.getClass();
                this.certificate = (X509Certificate) certificateGenerateCertificate;
                this.privateKey.toString();
                this.adbPublicKey$delegate = eu.B(new m90() { // from class: q5
                    @Override // defpackage.m90
                    public final Object invoke() {
                        return AdbKey.adbPublicKey_delegate$lambda$0(this.a, str);
                    }
                });
                this.sslContext$delegate = eu.B(new r5(0, this));
            } catch (IOException e3) {
                throw t12.A("cannot produce certificate signature", e3);
            }
        } catch (GeneralSecurityException e4) {
            throw new qi0("cannot create signer: " + e4.getMessage(), e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] adbPublicKey_delegate$lambda$0(AdbKey adbKey, String str) {
        return AdbKeyKt.adbEncoded(adbKey.publicKey, str);
    }

    private final byte[] decrypt(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr.length < 28) {
            return null;
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, this.encryptionKey, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    private final byte[] encrypt(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, ShortBufferException {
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
                if (th0.g(str, this.alias)) {
                    return new X509Certificate[]{this.this$0.certificate};
                }
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public String[] getClientAliases(String str, Principal[] principalArr) {
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public PrivateKey getPrivateKey(String str) {
                if (th0.g(str, this.alias)) {
                    return this.this$0.privateKey;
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

    private final Key getOrCreateEncryptionKey() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
        keyStore.load(null);
        Key key = keyStore.getKey(ENCRYPTION_KEY_ALIAS, null);
        if (key != null) {
            return key;
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(ENCRYPTION_KEY_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(AdbKeyKt.ANDROID_PUBKEY_MODULUS_SIZE).build();
        keyGenParameterSpecBuild.getClass();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEYSTORE);
        keyGenerator.init(keyGenParameterSpecBuild);
        return keyGenerator.generateKey();
    }

    private final RSAPrivateKey getOrCreatePrivateKey() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        RSAPrivateKey rSAPrivateKey;
        byte[] bArr = new byte[16];
        byte[] bytes = "adbkey".getBytes(wl.a);
        bytes.getClass();
        ee.L(bytes, bArr, 0, 14);
        byte[] bArr2 = this.adbKeyStore.get();
        if (bArr2 != null) {
            try {
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(decrypt(bArr2, bArr)));
                privateKeyGeneratePrivate.getClass();
                rSAPrivateKey = (RSAPrivateKey) privateKeyGeneratePrivate;
            } catch (Exception unused) {
                rSAPrivateKey = null;
            }
        } else {
            rSAPrivateKey = null;
        }
        if (rSAPrivateKey == null) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4));
            PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
            privateKey.getClass();
            rSAPrivateKey = (RSAPrivateKey) privateKey;
            byte[] encoded = rSAPrivateKey.getEncoded();
            encoded.getClass();
            byte[] bArrEncrypt = encrypt(encoded, bArr);
            if (bArrEncrypt != null) {
                this.adbKeyStore.put(bArrEncrypt);
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final SSLContext sslContext_delegate$lambda$2(AdbKey adbKey) throws IllegalAccessException, NoSuchAlgorithmException, InstantiationException, KeyManagementException, InvocationTargetException {
        Object objNewInstance = Class.forName("com.android.org.conscrypt.OpenSSLProvider").getDeclaredConstructor(null).newInstance(null);
        objNewInstance.getClass();
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", (Provider) objNewInstance);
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

    public final byte[] sign(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
        cipher.init(1, this.privateKey);
        cipher.update(PADDING);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        private Companion() {
        }
    }
}
