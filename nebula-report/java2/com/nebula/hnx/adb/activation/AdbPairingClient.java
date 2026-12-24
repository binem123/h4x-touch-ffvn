package com.nebula.hnx.adb.activation;

import com.android.org.conscrypt.Conscrypt;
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
import java.io.IOException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public enum State {
        Ready,
        ExchangingMsgs,
        ExchangingPeerInfo,
        Stopped;

        private static final /* synthetic */ d20 $ENTRIES = iw1.o(values());

        public static d20 getEntries() {
            return $ENTRIES;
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

    private final boolean doExchangeMsgs() throws IOException {
        PairingContext pairingContext = this.pairingContext;
        if (pairingContext == null) {
            th0.U("pairingContext");
            throw null;
        }
        byte[] msg = pairingContext.getMsg();
        int length = msg.length;
        PairingPacketHeader.Type type = PairingPacketHeader.Type.SPAKE2_MSG;
        writeHeader(createHeader(type, length), msg);
        PairingPacketHeader header = readHeader();
        if (header == null || header.getType() != type.getValue()) {
            return false;
        }
        byte[] bArr = new byte[header.getPayload()];
        DataInputStream dataInputStream = this.inputStream;
        if (dataInputStream == null) {
            th0.U("inputStream");
            throw null;
        }
        dataInputStream.readFully(bArr);
        PairingContext pairingContext2 = this.pairingContext;
        if (pairingContext2 != null) {
            return pairingContext2.initCipher(bArr);
        }
        th0.U("pairingContext");
        throw null;
    }

    private final boolean doExchangePeerInfo() throws AdbInvalidPairingCodeException, IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(8192).order(ByteOrder.BIG_ENDIAN);
        PeerInfo peerInfo = this.peerInfo;
        byteBufferOrder.getClass();
        peerInfo.writeTo(byteBufferOrder);
        PairingContext pairingContext = this.pairingContext;
        if (pairingContext == null) {
            th0.U("pairingContext");
            throw null;
        }
        byte[] bArrArray = byteBufferOrder.array();
        bArrArray.getClass();
        byte[] bArrEncrypt = pairingContext.encrypt(bArrArray);
        if (bArrEncrypt == null) {
            return false;
        }
        PairingPacketHeader.Type type = PairingPacketHeader.Type.PEER_INFO;
        writeHeader(createHeader(type, bArrEncrypt.length), bArrEncrypt);
        PairingPacketHeader header = readHeader();
        if (header == null || header.getType() != type.getValue()) {
            return false;
        }
        byte[] bArr = new byte[header.getPayload()];
        DataInputStream dataInputStream = this.inputStream;
        if (dataInputStream == null) {
            th0.U("inputStream");
            throw null;
        }
        dataInputStream.readFully(bArr);
        PairingContext pairingContext2 = this.pairingContext;
        if (pairingContext2 == null) {
            th0.U("pairingContext");
            throw null;
        }
        byte[] bArrDecrypt = pairingContext2.decrypt(bArr);
        if (bArrDecrypt == null) {
            throw new AdbInvalidPairingCodeException();
        }
        if (bArrDecrypt.length != 8192) {
            return false;
        }
        PeerInfo.Companion companion = PeerInfo.Companion;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecrypt);
        byteBufferWrap.getClass();
        companion.readFrom(byteBufferWrap).toString();
        return true;
    }

    private final PairingPacketHeader readHeader() throws IOException {
        byte[] bArr = new byte[6];
        DataInputStream dataInputStream = this.inputStream;
        if (dataInputStream == null) {
            th0.U("inputStream");
            throw null;
        }
        dataInputStream.readFully(bArr);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        PairingPacketHeader.Companion companion = PairingPacketHeader.Companion;
        byteBufferOrder.getClass();
        return companion.readFrom(byteBufferOrder);
    }

    private final void setupTlsConnection() throws IOException {
        Socket socket = new Socket(this.host, this.port);
        this.socket = socket;
        socket.setTcpNoDelay(true);
        SSLSocketFactory socketFactory = this.key.getSslContext().getSocketFactory();
        Socket socket2 = this.socket;
        if (socket2 == null) {
            th0.U("socket");
            throw null;
        }
        Socket socketCreateSocket = socketFactory.createSocket(socket2, this.host, this.port, true);
        socketCreateSocket.getClass();
        SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
        sSLSocket.startHandshake();
        this.inputStream = new DataInputStream(sSLSocket.getInputStream());
        this.outputStream = new DataOutputStream(sSLSocket.getOutputStream());
        byte[] bytes = this.pairCode.getBytes(wl.a);
        bytes.getClass();
        byte[] bArrExportKeyingMaterial = Conscrypt.exportKeyingMaterial(sSLSocket, "adb-label\u0000", (byte[]) null, 64);
        byte[] bArr = new byte[this.pairCode.length() + bArrExportKeyingMaterial.length];
        ee.L(bytes, bArr, 0, 14);
        ee.L(bArrExportKeyingMaterial, bArr, bytes.length, 12);
        PairingContext pairingContextCreate = PairingContext.Companion.create(bArr);
        if (pairingContextCreate != null) {
            this.pairingContext = pairingContextCreate;
        } else {
            cw1.t("Unable to create PairingContext.");
        }
    }

    private final void writeHeader(PairingPacketHeader pairingPacketHeader, byte[] bArr) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.getClass();
        pairingPacketHeader.writeTo(byteBufferOrder);
        DataOutputStream dataOutputStream = this.outputStream;
        if (dataOutputStream == null) {
            th0.U("outputStream");
            throw null;
        }
        dataOutputStream.write(byteBufferOrder.array());
        DataOutputStream dataOutputStream2 = this.outputStream;
        if (dataOutputStream2 == null) {
            th0.U("outputStream");
            throw null;
        }
        dataOutputStream2.write(bArr);
        int length = bArr.length;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            DataInputStream dataInputStream = this.inputStream;
            if (dataInputStream == null) {
                th0.U("inputStream");
                throw null;
            }
            dataInputStream.close();
            try {
                DataOutputStream dataOutputStream = this.outputStream;
                if (dataOutputStream == null) {
                    th0.U("outputStream");
                    throw null;
                }
                dataOutputStream.close();
                try {
                    Socket socket = this.socket;
                    if (socket == null) {
                        th0.U("socket");
                        throw null;
                    }
                    socket.close();
                    if (this.state != State.Ready) {
                        PairingContext pairingContext = this.pairingContext;
                        if (pairingContext != null) {
                            pairingContext.destroy();
                        } else {
                            th0.U("pairingContext");
                            throw null;
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    public final boolean start() throws IOException {
        setupTlsConnection();
        this.state = State.ExchangingMsgs;
        if (!doExchangeMsgs()) {
            this.state = State.Stopped;
            return false;
        }
        this.state = State.ExchangingPeerInfo;
        if (doExchangePeerInfo()) {
            this.state = State.Stopped;
            return true;
        }
        this.state = State.Stopped;
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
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
