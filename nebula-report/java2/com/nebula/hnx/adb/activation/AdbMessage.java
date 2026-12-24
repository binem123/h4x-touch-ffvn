package com.nebula.hnx.adb.activation;

import defpackage.cw1;
import defpackage.gu;
import defpackage.wl;
import defpackage.yw1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class AdbMessage {
    public static final Companion Companion = new Companion(null);
    public static final int HEADER_LENGTH = 24;
    private final int arg0;
    private final int arg1;
    private final int command;
    private final byte[] data;
    private final int data_crc32;
    private final int data_length;
    private final int magic;

    public AdbMessage(int i, int i2, int i3, byte[] bArr) {
        this(i, i2, i3, bArr != null ? bArr.length : 0, Companion.crc32(bArr), (int) (((long) i) ^ 4294967295L), bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AdbMessage.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AdbMessage adbMessage = (AdbMessage) obj;
        if (this.command != adbMessage.command || this.arg0 != adbMessage.arg0 || this.arg1 != adbMessage.arg1 || this.data_length != adbMessage.data_length || this.data_crc32 != adbMessage.data_crc32 || this.magic != adbMessage.magic) {
            return false;
        }
        byte[] bArr = this.data;
        byte[] bArr2 = adbMessage.data;
        if (bArr != null) {
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (bArr2 != null) {
            return false;
        }
        return true;
    }

    public final int getArg0() {
        return this.arg0;
    }

    public final int getArg1() {
        return this.arg1;
    }

    public final int getCommand() {
        return this.command;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final int getData_crc32() {
        return this.data_crc32;
    }

    public final int getData_length() {
        return this.data_length;
    }

    public final int getMagic() {
        return this.magic;
    }

    public int hashCode() {
        int i = ((((((((((this.command * 31) + this.arg0) * 31) + this.arg1) * 31) + this.data_length) * 31) + this.data_crc32) * 31) + this.magic) * 31;
        byte[] bArr = this.data;
        return i + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final byte[] toByteArray() {
        byte[] bArr = this.data;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((bArr != null ? bArr.length : 0) + 24);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(this.command);
        byteBufferAllocate.putInt(this.arg0);
        byteBufferAllocate.putInt(this.arg1);
        byteBufferAllocate.putInt(this.data_length);
        byteBufferAllocate.putInt(this.data_crc32);
        byteBufferAllocate.putInt(this.magic);
        byte[] bArr2 = this.data;
        if (bArr2 != null) {
            byteBufferAllocate.put(bArr2);
        }
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        return bArrArray;
    }

    public String toString() {
        return yw1.n("AdbMessage(", toStringShort(), ")");
    }

    public final String toStringShort() {
        String strValueOf;
        String string;
        int i = this.command;
        switch (i) {
            case AdbProtocol.A_SYNC /* 1129208147 */:
                strValueOf = "A_SYNC";
                break;
            case AdbProtocol.A_CLSE /* 1163086915 */:
                strValueOf = "A_CLSE";
                break;
            case AdbProtocol.A_WRTE /* 1163154007 */:
                strValueOf = "A_WRTE";
                break;
            case AdbProtocol.A_AUTH /* 1213486401 */:
                strValueOf = "A_AUTH";
                break;
            case AdbProtocol.A_OPEN /* 1313165391 */:
                strValueOf = "A_OPEN";
                break;
            case AdbProtocol.A_CNXN /* 1314410051 */:
                strValueOf = "A_CNXN";
                break;
            case AdbProtocol.A_STLS /* 1397511251 */:
                strValueOf = "A_STLS";
                break;
            case AdbProtocol.A_OKAY /* 1497451343 */:
                strValueOf = "A_OKAY";
                break;
            default:
                strValueOf = String.valueOf(i);
                break;
        }
        int i2 = this.arg0;
        int i3 = this.arg1;
        int i4 = this.data_length;
        int i5 = this.data_crc32;
        int i6 = this.magic;
        byte[] bArr = this.data;
        if (bArr != null) {
            string = Arrays.toString(bArr);
            string.getClass();
        } else {
            string = null;
        }
        return "command=" + strValueOf + ", arg0=" + i2 + ", arg1=" + i3 + ", data_length=" + i4 + ", data_crc32=" + i5 + ", magic=" + i6 + ", data=" + string;
    }

    public final boolean validate() {
        if (this.command != (~this.magic)) {
            return false;
        }
        return this.data_length == 0 || Companion.crc32(this.data) == this.data_crc32;
    }

    public final void validateOrThrow() {
        if (validate()) {
            return;
        }
        cw1.h(yw1.m("bad message ", toStringShort()));
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int crc32(byte[] bArr) {
            if (bArr == null) {
                return 0;
            }
            int length = bArr.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                byte b = bArr[i2];
                i = b >= 0 ? i + b : b + 256 + i;
            }
            return i;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdbMessage(int i, int i2, int i3, String str) {
        str.getClass();
        byte[] bytes = str.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(wl.a);
        bytes.getClass();
        this(i, i2, i3, bytes);
    }

    public AdbMessage(int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.command = i;
        this.arg0 = i2;
        this.arg1 = i3;
        this.data_length = i4;
        this.data_crc32 = i5;
        this.magic = i6;
        this.data = bArr;
    }
}
