package com.nebula.hnx.adb.activation;

import defpackage.cw1;
import defpackage.o90;
import defpackage.th0;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class AdbClient implements Closeable {
    private final String host;
    private final AdbKey key;
    private DataInputStream plainInputStream;
    private DataOutputStream plainOutputStream;
    private final int port;
    private Socket socket;
    private DataInputStream tlsInputStream;
    private DataOutputStream tlsOutputStream;
    private SSLSocket tlsSocket;
    private boolean useTls;

    public AdbClient(String str, int i, AdbKey adbKey) {
        str.getClass();
        adbKey.getClass();
        this.host = str;
        this.port = i;
        this.key = adbKey;
    }

    private final DataInputStream getInputStream() {
        if (this.useTls) {
            DataInputStream dataInputStream = this.tlsInputStream;
            if (dataInputStream != null) {
                return dataInputStream;
            }
            th0.U("tlsInputStream");
            throw null;
        }
        DataInputStream dataInputStream2 = this.plainInputStream;
        if (dataInputStream2 != null) {
            return dataInputStream2;
        }
        th0.U("plainInputStream");
        throw null;
    }

    private final DataOutputStream getOutputStream() {
        if (this.useTls) {
            DataOutputStream dataOutputStream = this.tlsOutputStream;
            if (dataOutputStream != null) {
                return dataOutputStream;
            }
            th0.U("tlsOutputStream");
            throw null;
        }
        DataOutputStream dataOutputStream2 = this.plainOutputStream;
        if (dataOutputStream2 != null) {
            return dataOutputStream2;
        }
        th0.U("plainOutputStream");
        throw null;
    }

    private final AdbMessage read() {
        byte[] bArr;
        ByteBuffer order = ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN);
        getInputStream().readFully(order.array(), 0, 24);
        int i = order.getInt();
        int i2 = order.getInt();
        int i3 = order.getInt();
        int i4 = order.getInt();
        int i5 = order.getInt();
        int i6 = order.getInt();
        if (i4 >= 0) {
            bArr = new byte[i4];
            getInputStream().readFully(bArr, 0, i4);
        } else {
            bArr = null;
        }
        AdbMessage adbMessage = new AdbMessage(i, i2, i3, i4, i5, i6, bArr);
        adbMessage.validateOrThrow();
        adbMessage.toStringShort();
        return adbMessage;
    }

    private final void write(AdbMessage adbMessage) {
        getOutputStream().write(adbMessage.toByteArray());
        getOutputStream().flush();
        adbMessage.toStringShort();
    }

    public static /* synthetic */ void write$default(AdbClient adbClient, int i, int i2, int i3, byte[] bArr, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            bArr = null;
        }
        adbClient.write(i, i2, i3, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        DataOutputStream dataOutputStream;
        DataInputStream dataInputStream;
        Socket socket;
        DataOutputStream dataOutputStream2;
        DataInputStream dataInputStream2;
        try {
            dataInputStream2 = this.plainInputStream;
        } catch (Throwable unused) {
        }
        if (dataInputStream2 != null) {
            dataInputStream2.close();
            try {
                dataOutputStream2 = this.plainOutputStream;
            } catch (Throwable unused2) {
            }
            if (dataOutputStream2 != null) {
                dataOutputStream2.close();
                try {
                    socket = this.socket;
                } catch (Exception unused3) {
                }
                if (socket != null) {
                    socket.close();
                    if (this.useTls) {
                        try {
                            dataInputStream = this.tlsInputStream;
                        } catch (Throwable unused4) {
                        }
                        if (dataInputStream != null) {
                            dataInputStream.close();
                            try {
                                dataOutputStream = this.tlsOutputStream;
                            } catch (Throwable unused5) {
                            }
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                                try {
                                    SSLSocket sSLSocket = this.tlsSocket;
                                    if (sSLSocket != null) {
                                        sSLSocket.close();
                                        return;
                                    } else {
                                        th0.U("tlsSocket");
                                        throw null;
                                    }
                                } catch (Exception unused6) {
                                    return;
                                }
                            }
                            th0.U("tlsOutputStream");
                            throw null;
                        }
                        th0.U("tlsInputStream");
                        throw null;
                    }
                    return;
                }
                th0.U("socket");
                throw null;
            }
            th0.U("plainOutputStream");
            throw null;
        }
        th0.U("plainInputStream");
        throw null;
    }

    public final void command(String str, o90 o90Var) {
        AdbMessage read;
        int arg0;
        str.getClass();
        write(AdbProtocol.A_OPEN, 1, 0, str);
        AdbMessage read2 = read();
        int command = read2.getCommand();
        if (command != 1163086915) {
            if (command == 1497451343) {
                while (true) {
                    read = read();
                    arg0 = read.getArg0();
                    if (read.getCommand() != 1163154007) {
                        break;
                    }
                    if (read.getData_length() > 0 && o90Var != null) {
                        byte[] data = read.getData();
                        data.getClass();
                        o90Var.invoke(data);
                    }
                    write$default(this, AdbProtocol.A_OKAY, 1, arg0, null, 8, null);
                }
                if (read.getCommand() == 1163086915) {
                    write$default(this, AdbProtocol.A_CLSE, 1, arg0, null, 8, null);
                    return;
                } else {
                    cw1.t("not A_WRTE or A_CLSE");
                    return;
                }
            }
            cw1.t("not A_OKAY or A_CLSE");
            return;
        }
        write$default(this, AdbProtocol.A_CLSE, 1, read2.getArg0(), null, 8, null);
    }

    public final void connect() {
        Socket socket = new Socket(this.host, this.port);
        this.socket = socket;
        socket.setTcpNoDelay(true);
        Socket socket2 = this.socket;
        if (socket2 != null) {
            this.plainInputStream = new DataInputStream(socket2.getInputStream());
            Socket socket3 = this.socket;
            if (socket3 != null) {
                this.plainOutputStream = new DataOutputStream(socket3.getOutputStream());
                write(AdbProtocol.A_CNXN, 16777216, AdbProtocol.A_MAXDATA, "host::");
                AdbMessage read = read();
                if (read.getCommand() == 1397511251) {
                    write$default(this, AdbProtocol.A_STLS, 16777216, 0, null, 8, null);
                    SSLSocketFactory socketFactory = this.key.getSslContext().getSocketFactory();
                    Socket socket4 = this.socket;
                    if (socket4 != null) {
                        Socket createSocket = socketFactory.createSocket(socket4, this.host, this.port, true);
                        createSocket.getClass();
                        SSLSocket sSLSocket = (SSLSocket) createSocket;
                        this.tlsSocket = sSLSocket;
                        sSLSocket.startHandshake();
                        SSLSocket sSLSocket2 = this.tlsSocket;
                        if (sSLSocket2 != null) {
                            this.tlsInputStream = new DataInputStream(sSLSocket2.getInputStream());
                            SSLSocket sSLSocket3 = this.tlsSocket;
                            if (sSLSocket3 != null) {
                                this.tlsOutputStream = new DataOutputStream(sSLSocket3.getOutputStream());
                                this.useTls = true;
                                read = read();
                            } else {
                                th0.U("tlsSocket");
                                throw null;
                            }
                        } else {
                            th0.U("tlsSocket");
                            throw null;
                        }
                    } else {
                        th0.U("socket");
                        throw null;
                    }
                } else if (read.getCommand() == 1213486401) {
                    if (read.getCommand() != 1213486401 && read.getArg0() != 1) {
                        cw1.t("not A_AUTH ADB_AUTH_TOKEN");
                        return;
                    }
                    write(AdbProtocol.A_AUTH, 2, 0, this.key.sign(read.getData()));
                    read = read();
                    if (read.getCommand() != 1314410051) {
                        write(AdbProtocol.A_AUTH, 3, 0, this.key.getAdbPublicKey());
                        read = read();
                    }
                }
                if (read.getCommand() == 1314410051) {
                    return;
                }
                cw1.t("not A_CNXN");
                return;
            }
            th0.U("socket");
            throw null;
        }
        th0.U("socket");
        throw null;
    }

    public final void shellCommand(String str, o90 o90Var) {
        str.getClass();
        command("shell:".concat(str), o90Var);
    }

    private final void write(int i, int i2, int i3, String str) {
        write(new AdbMessage(i, i2, i3, str));
    }

    private final void write(int i, int i2, int i3, byte[] bArr) {
        write(new AdbMessage(i, i2, i3, bArr));
    }
}
