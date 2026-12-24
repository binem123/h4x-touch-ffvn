package com.nebula.hnx.adb.activation;

import defpackage.d20;
import defpackage.gu;
import defpackage.iw1;
import defpackage.yw1;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
final class PeerInfo {
    public static final Companion Companion = new Companion(null);
    private final byte[] data;
    private final byte type;

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public enum Type {
        ADB_RSA_PUB_KEY((byte) 0),
        ADB_DEVICE_GUID((byte) 0);

        private static final /* synthetic */ d20 $ENTRIES = iw1.o(values());
        private final byte value;

        Type(byte b) {
            this.value = b;
        }

        public static d20 getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    public PeerInfo(byte b, byte[] bArr) {
        bArr.getClass();
        this.type = b;
        byte[] bArr2 = new byte[8191];
        this.data = bArr2;
        int length = bArr.length;
        System.arraycopy(bArr, 0, bArr2, 0, length <= 8191 ? length : 8191);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final byte getType() {
        return this.type;
    }

    public String toString() {
        return yw1.n("PeerInfo(", toStringShort(), ")");
    }

    public final String toStringShort() {
        byte b = this.type;
        String string = Arrays.toString(this.data);
        string.getClass();
        return "type=" + ((int) b) + ", data=" + string;
    }

    public final void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        byteBuffer.put(this.type);
        byteBuffer.put(this.data);
        toStringShort();
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        public final PeerInfo readFrom(ByteBuffer byteBuffer) {
            byteBuffer.getClass();
            byte b = byteBuffer.get();
            byte[] bArr = new byte[8191];
            byteBuffer.get(bArr);
            return new PeerInfo(b, bArr);
        }

        private Companion() {
        }
    }
}
