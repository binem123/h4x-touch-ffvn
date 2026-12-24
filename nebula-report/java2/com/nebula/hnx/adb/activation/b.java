package com.nebula.hnx.adb.activation;

import com.nebula.hnx.adb.activation.AdbStarter;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdbStarter.WirelessSession b;

    public /* synthetic */ b(AdbStarter.WirelessSession wirelessSession, int i) {
        this.a = i;
        this.b = wirelessSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        AdbStarter.WirelessSession wirelessSession = this.b;
        switch (i) {
            case 0:
                wirelessSession.startDiscovery();
                return;
            case 1:
                wirelessSession.cancel();
                return;
            case 2:
                AdbStarter.WirelessSession.a(wirelessSession);
                return;
            case 3:
                AdbStarter.WirelessSession.d(wirelessSession);
                return;
            default:
                AdbStarter.WirelessSession.b(wirelessSession);
                return;
        }
    }
}
