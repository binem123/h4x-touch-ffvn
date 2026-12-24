package com.nebula.hnx.adb.activation;

import defpackage.d20;
import defpackage.gu;
import defpackage.iw1;
import defpackage.yw1;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
final class PairingPacketHeader {
    public static final Companion Companion = new Companion(null);
    private final int payload;
    private final byte type;
    private final byte version;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Type {
        private static final /* synthetic */ d20 $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final byte value;
        public static final Type SPAKE2_MSG = new Type("SPAKE2_MSG", 0, (byte) 0);
        public static final Type PEER_INFO = new Type("PEER_INFO", 1, (byte) 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{SPAKE2_MSG, PEER_INFO};
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = iw1.o($values);
        }

        private Type(String str, int i, byte b) {
            this.value = b;
        }

        public static d20 getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final byte getValue() {
            return this.value;
        }
    }

    public PairingPacketHeader(byte b, byte b2, int i) {
        this.version = b;
        this.type = b2;
        this.payload = i;
    }

    public final int getPayload() {
        return this.payload;
    }

    public final byte getType() {
        return this.type;
    }

    public final byte getVersion() {
        return this.version;
    }

    public String toString() {
        return yw1.n("PairingPacketHeader(", toStringShort(), ")");
    }

    public final String toStringShort() {
        byte b = this.version;
        byte b2 = this.type;
        return "version=" + ((int) b) + ", type=" + ((int) b2) + ", payload=" + this.payload;
    }

    public final void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        byteBuffer.put(this.version);
        byteBuffer.put(this.type);
        byteBuffer.putInt(this.payload);
        toStringShort();
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        public final PairingPacketHeader readFrom(ByteBuffer byteBuffer) {
            byteBuffer.getClass();
            byte b = byteBuffer.get();
            byte b2 = byteBuffer.get();
            int i = byteBuffer.getInt();
            if (b < 1 || b > 1) {
                return null;
            }
            if ((b2 != Type.SPAKE2_MSG.getValue() && b2 != Type.PEER_INFO.getValue()) || i <= 0 || i > 16384) {
                return null;
            }
            PairingPacketHeader pairingPacketHeader = new PairingPacketHeader(b, b2, i);
            pairingPacketHeader.toStringShort();
            return pairingPacketHeader;
        }

        private Companion() {
        }
    }
}
