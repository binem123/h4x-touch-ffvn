package com.nebula.hnx.adb.activation;

import defpackage.cw1;
import defpackage.gu;
import defpackage.wl;
import defpackage.yw1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AdbMessage(int i, int i2, int i3, byte[] bArr) {
        this(i, i2, i3, r0, Companion.crc32(bArr), (int) (i ^ 4294967295L), bArr);
        int i4;
        if (bArr != null) {
            i4 = bArr.length;
        } else {
            i4 = 0;
        }
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!AdbMessage.class.equals(cls)) {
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
        int i;
        int i2 = ((((((((((this.command * 31) + this.arg0) * 31) + this.arg1) * 31) + this.data_length) * 31) + this.data_crc32) * 31) + this.magic) * 31;
        byte[] bArr = this.data;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final byte[] toByteArray() {
        int i;
        byte[] bArr = this.data;
        if (bArr != null) {
            i = bArr.length;
        } else {
            i = 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i + 24);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(this.command);
        allocate.putInt(this.arg0);
        allocate.putInt(this.arg1);
        allocate.putInt(this.data_length);
        allocate.putInt(this.data_crc32);
        allocate.putInt(this.magic);
        byte[] bArr2 = this.data;
        if (bArr2 != null) {
            allocate.put(bArr2);
        }
        byte[] array = allocate.array();
        array.getClass();
        return array;
    }

    public String toString() {
        return yw1.n("AdbMessage(", toStringShort(), ")");
    }

    public final String toStringShort() {
        String str;
        String str2;
        int i = this.command;
        switch (i) {
            case AdbProtocol.A_SYNC /* 1129208147 */:
                str = "A_SYNC";
                break;
            case AdbProtocol.A_CLSE /* 1163086915 */:
                str = "A_CLSE";
                break;
            case AdbProtocol.A_WRTE /* 1163154007 */:
                str = "A_WRTE";
                break;
            case AdbProtocol.A_AUTH /* 1213486401 */:
                str = "A_AUTH";
                break;
            case AdbProtocol.A_OPEN /* 1313165391 */:
                str = "A_OPEN";
                break;
            case AdbProtocol.A_CNXN /* 1314410051 */:
                str = "A_CNXN";
                break;
            case AdbProtocol.A_STLS /* 1397511251 */:
                str = "A_STLS";
                break;
            case AdbProtocol.A_OKAY /* 1497451343 */:
                str = "A_OKAY";
                break;
            default:
                str = String.valueOf(i);
                break;
        }
        int i2 = this.arg0;
        int i3 = this.arg1;
        int i4 = this.data_length;
        int i5 = this.data_crc32;
        int i6 = this.magic;
        byte[] bArr = this.data;
        if (bArr != null) {
            str2 = Arrays.toString(bArr);
            str2.getClass();
        } else {
            str2 = null;
        }
        return "command=" + str + ", arg0=" + i2 + ", arg1=" + i3 + ", data_length=" + i4 + ", data_crc32=" + i5 + ", magic=" + i6 + ", data=" + str2;
    }

    public final boolean validate() {
        if (this.command != (~this.magic)) {
            return false;
        }
        if (this.data_length != 0 && Companion.crc32(this.data) != this.data_crc32) {
            return false;
        }
        return true;
    }

    public final void validateOrThrow() {
        if (validate()) {
            return;
        }
        cw1.h(yw1.m("bad message ", toStringShort()));
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int crc32(byte[] bArr) {
            if (bArr == null) {
                return 0;
            }
            int i = 0;
            for (byte b : bArr) {
                if (b >= 0) {
                    i += b;
                } else {
                    i = b + 256 + i;
                }
            }
            return i;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AdbMessage(int i, int i2, int i3, String str) {
        this(i, i2, i3, r5);
        str.getClass();
        byte[] bytes = str.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(wl.a);
        bytes.getClass();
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
