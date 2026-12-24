package com.nebula.hnx.adb.activation;

import com.android.org.conscrypt.Conscrypt;
import com.nebula.hnx.adb.activation.PairingPacketHeader;
import com.nebula.hnx.adb.activation.PeerInfo;
import defpackage.cw1;
import defpackage.d20;
import defpackage.ee;
import defpackage.gu;
import defpackage.iw1;
import defpackage.th0;
import defpackage.wl;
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
public final class AdbPairingClient implements Closeable {
    public static final Companion Companion = new Companion(null);
    private final String host;
    private DataInputStream inputStream;
    private final AdbKey key;
    private DataOutputStream outputStream;
    private final String pairCode;
    private PairingContext pairingContext;
    private final PeerInfo peerInfo;
    private final int port;
    private Socket socket;
    private State state;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class State {
        private static final /* synthetic */ d20 $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State Ready = new State("Ready", 0);
        public static final State ExchangingMsgs = new State("ExchangingMsgs", 1);
        public static final State ExchangingPeerInfo = new State("ExchangingPeerInfo", 2);
        public static final State Stopped = new State("Stopped", 3);

        private static final /* synthetic */ State[] $values() {
            return new State[]{Ready, ExchangingMsgs, ExchangingPeerInfo, Stopped};
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = iw1.o($values);
        }

        private State(String str, int i) {
        }

        public static d20 getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    static {
        System.loadLibrary("adb");
    }

    public AdbPairingClient(String str, int i, String str2, AdbKey adbKey) {
        str.getClass();
        str2.getClass();
        adbKey.getClass();
        this.host = str;
        this.port = i;
        this.pairCode = str2;
        this.key = adbKey;
        this.peerInfo = new PeerInfo(PeerInfo.Type.ADB_RSA_PUB_KEY.getValue(), adbKey.getAdbPublicKey());
        this.state = State.Ready;
    }

    public static final native boolean available();

    private final PairingPacketHeader createHeader(PairingPacketHeader.Type type, int i) {
        return new PairingPacketHeader((byte) 1, type.getValue(), i);
    }

    private final boolean doExchangeMsgs() {
        PairingContext pairingContext = this.pairingContext;
        if (pairingContext != null) {
            byte[] msg = pairingContext.getMsg();
            int length = msg.length;
            PairingPacketHeader.Type type = PairingPacketHeader.Type.SPAKE2_MSG;
            writeHeader(createHeader(type, length), msg);
            PairingPacketHeader readHeader = readHeader();
            if (readHeader == null || readHeader.getType() != type.getValue()) {
                return false;
            }
            byte[] bArr = new byte[readHeader.getPayload()];
            DataInputStream dataInputStream = this.inputStream;
            if (dataInputStream != null) {
                dataInputStream.readFully(bArr);
                PairingContext pairingContext2 = this.pairingContext;
                if (pairingContext2 != null) {
                    if (!pairingContext2.initCipher(bArr)) {
                        return false;
                    }
                    return true;
                }
                th0.U("pairingContext");
                throw null;
            }
            th0.U("inputStream");
            throw null;
        }
        th0.U("pairingContext");
        throw null;
    }

    private final boolean doExchangePeerInfo() {
        ByteBuffer order = ByteBuffer.allocate(8192).order(ByteOrder.BIG_ENDIAN);
        PeerInfo peerInfo = this.peerInfo;
        order.getClass();
        peerInfo.writeTo(order);
        PairingContext pairingContext = this.pairingContext;
        if (pairingContext != null) {
            byte[] array = order.array();
            array.getClass();
            byte[] encrypt = pairingContext.encrypt(array);
            if (encrypt == null) {
                return false;
            }
            PairingPacketHeader.Type type = PairingPacketHeader.Type.PEER_INFO;
            writeHeader(createHeader(type, encrypt.length), encrypt);
            PairingPacketHeader readHeader = readHeader();
            if (readHeader == null || readHeader.getType() != type.getValue()) {
                return false;
            }
            byte[] bArr = new byte[readHeader.getPayload()];
            DataInputStream dataInputStream = this.inputStream;
            if (dataInputStream != null) {
                dataInputStream.readFully(bArr);
                PairingContext pairingContext2 = this.pairingContext;
                if (pairingContext2 != null) {
                    byte[] decrypt = pairingContext2.decrypt(bArr);
                    if (decrypt != null) {
                        if (decrypt.length != 8192) {
                            return false;
                        }
                        PeerInfo.Companion companion = PeerInfo.Companion;
                        ByteBuffer wrap = ByteBuffer.wrap(decrypt);
                        wrap.getClass();
                        companion.readFrom(wrap).toString();
                        return true;
                    }
                    throw new AdbInvalidPairingCodeException();
                }
                th0.U("pairingContext");
                throw null;
            }
            th0.U("inputStream");
            throw null;
        }
        th0.U("pairingContext");
        throw null;
    }

    private final PairingPacketHeader readHeader() {
        byte[] bArr = new byte[6];
        DataInputStream dataInputStream = this.inputStream;
        if (dataInputStream != null) {
            dataInputStream.readFully(bArr);
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            PairingPacketHeader.Companion companion = PairingPacketHeader.Companion;
            order.getClass();
            return companion.readFrom(order);
        }
        th0.U("inputStream");
        throw null;
    }

    private final void setupTlsConnection() {
        Socket socket = new Socket(this.host, this.port);
        this.socket = socket;
        socket.setTcpNoDelay(true);
        SSLSocketFactory socketFactory = this.key.getSslContext().getSocketFactory();
        Socket socket2 = this.socket;
        if (socket2 != null) {
            Socket createSocket = socketFactory.createSocket(socket2, this.host, this.port, true);
            createSocket.getClass();
            SSLSocket sSLSocket = (SSLSocket) createSocket;
            sSLSocket.startHandshake();
            this.inputStream = new DataInputStream(sSLSocket.getInputStream());
            this.outputStream = new DataOutputStream(sSLSocket.getOutputStream());
            byte[] bytes = this.pairCode.getBytes(wl.a);
            bytes.getClass();
            byte[] exportKeyingMaterial = Conscrypt.exportKeyingMaterial(sSLSocket, "adb-label\u0000", (byte[]) null, 64);
            byte[] bArr = new byte[this.pairCode.length() + exportKeyingMaterial.length];
            ee.L(bytes, bArr, 0, 14);
            ee.L(exportKeyingMaterial, bArr, bytes.length, 12);
            PairingContext create = PairingContext.Companion.create(bArr);
            if (create != null) {
                this.pairingContext = create;
                return;
            } else {
                cw1.t("Unable to create PairingContext.");
                return;
            }
        }
        th0.U("socket");
        throw null;
    }

    private final void writeHeader(PairingPacketHeader pairingPacketHeader, byte[] bArr) {
        ByteBuffer order = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN);
        order.getClass();
        pairingPacketHeader.writeTo(order);
        DataOutputStream dataOutputStream = this.outputStream;
        if (dataOutputStream != null) {
            dataOutputStream.write(order.array());
            DataOutputStream dataOutputStream2 = this.outputStream;
            if (dataOutputStream2 != null) {
                dataOutputStream2.write(bArr);
                int length = bArr.length;
                return;
            } else {
                th0.U("outputStream");
                throw null;
            }
        }
        th0.U("outputStream");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Socket socket;
        DataOutputStream dataOutputStream;
        DataInputStream dataInputStream;
        try {
            dataInputStream = this.inputStream;
        } catch (Throwable unused) {
        }
        if (dataInputStream != null) {
            dataInputStream.close();
            try {
                dataOutputStream = this.outputStream;
            } catch (Throwable unused2) {
            }
            if (dataOutputStream != null) {
                dataOutputStream.close();
                try {
                    socket = this.socket;
                } catch (Exception unused3) {
                }
                if (socket != null) {
                    socket.close();
                    if (this.state != State.Ready) {
                        PairingContext pairingContext = this.pairingContext;
                        if (pairingContext != null) {
                            pairingContext.destroy();
                            return;
                        } else {
                            th0.U("pairingContext");
                            throw null;
                        }
                    }
                    return;
                }
                th0.U("socket");
                throw null;
            }
            th0.U("outputStream");
            throw null;
        }
        th0.U("inputStream");
        throw null;
    }

    public final boolean start() {
        setupTlsConnection();
        this.state = State.ExchangingMsgs;
        if (!doExchangeMsgs()) {
            this.state = State.Stopped;
            return false;
        }
        this.state = State.ExchangingPeerInfo;
        if (!doExchangePeerInfo()) {
            this.state = State.Stopped;
            return false;
        }
        this.state = State.Stopped;
        return true;
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        public final boolean available() {
            return AdbPairingClient.available();
        }

        private Companion() {
        }
    }
}
