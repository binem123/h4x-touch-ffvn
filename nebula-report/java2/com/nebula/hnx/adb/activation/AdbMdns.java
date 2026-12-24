package com.nebula.hnx.adb.activation;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import defpackage.fp;
import defpackage.gu;
import defpackage.lo2;
import defpackage.nn;
import defpackage.sn;
import defpackage.th0;
import defpackage.vy0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class AdbMdns {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "AdbMdns";
    public static final String TLS_CONNECT = "_adb-tls-connect._tcp";
    public static final String TLS_PAIRING = "_adb-tls-pairing._tcp";
    private final DiscoveryListener listener;
    private final NsdManager nsdManager;
    private final vy0 observer;
    private boolean registered;
    private boolean running;
    private String serviceName;
    private final String serviceType;

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class DiscoveryListener implements NsdManager.DiscoveryListener {
        private final AdbMdns adbMdns;

        public DiscoveryListener(AdbMdns adbMdns) {
            adbMdns.getClass();
            this.adbMdns = adbMdns;
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onDiscoveryStarted(String str) {
            str.getClass();
            this.adbMdns.onDiscoveryStart();
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onDiscoveryStopped(String str) {
            str.getClass();
            this.adbMdns.onDiscoveryStop();
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
            nsdServiceInfo.getClass();
            nsdServiceInfo.getServiceName();
            this.adbMdns.onServiceFound(nsdServiceInfo);
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
            nsdServiceInfo.getClass();
            nsdServiceInfo.getServiceName();
            this.adbMdns.onServiceLost(nsdServiceInfo);
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onStartDiscoveryFailed(String str, int i) {
            str.getClass();
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onStopDiscoveryFailed(String str, int i) {
            str.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class ResolveListener implements NsdManager.ResolveListener {
        private final AdbMdns adbMdns;

        public ResolveListener(AdbMdns adbMdns) {
            adbMdns.getClass();
            this.adbMdns = adbMdns;
        }

        @Override // android.net.nsd.NsdManager.ResolveListener
        public void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i) {
            nsdServiceInfo.getClass();
        }

        @Override // android.net.nsd.NsdManager.ResolveListener
        public void onServiceResolved(NsdServiceInfo nsdServiceInfo) throws SocketException {
            nsdServiceInfo.getClass();
            this.adbMdns.onServiceResolved(nsdServiceInfo);
        }
    }

    public AdbMdns(Context context, String str, vy0 vy0Var) {
        context.getClass();
        str.getClass();
        vy0Var.getClass();
        this.serviceType = str;
        this.observer = vy0Var;
        this.listener = new DiscoveryListener(this);
        Object systemService = context.getSystemService((Class<Object>) NsdManager.class);
        systemService.getClass();
        this.nsdManager = (NsdManager) systemService;
    }

    private final boolean isPortAvailable(int i) {
        try {
            ServerSocket serverSocket = new ServerSocket();
            try {
                serverSocket.bind(new InetSocketAddress("127.0.0.1", i), 1);
                serverSocket.close();
                return false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    lo2.g(serverSocket, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDiscoveryStart() {
        this.registered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDiscoveryStop() {
        this.registered = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        this.nsdManager.resolveService(nsdServiceInfo, new ResolveListener(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        if (th0.g(nsdServiceInfo.getServiceName(), this.serviceName)) {
            this.observer.onChanged(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) throws SocketException {
        if (this.running) {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            networkInterfaces.getClass();
            Iterator it = new fp(new sn(2, new nn(networkInterfaces))).iterator();
            while (it.hasNext()) {
                Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it.next()).getInetAddresses();
                inetAddresses.getClass();
                Iterator it2 = new fp(new sn(2, new nn(inetAddresses))).iterator();
                while (it2.hasNext()) {
                    if (th0.g(nsdServiceInfo.getHost().getHostAddress(), ((InetAddress) it2.next()).getHostAddress())) {
                        if (isPortAvailable(nsdServiceInfo.getPort())) {
                            this.serviceName = nsdServiceInfo.getServiceName();
                            this.observer.onChanged(Integer.valueOf(nsdServiceInfo.getPort()));
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        if (this.registered) {
            return;
        }
        this.nsdManager.discoverServices(this.serviceType, 1, this.listener);
    }

    public final void stop() {
        if (this.running) {
            this.running = false;
            if (this.registered) {
                this.nsdManager.stopServiceDiscovery(this.listener);
            }
        }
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
