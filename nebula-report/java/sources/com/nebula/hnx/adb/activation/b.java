package com.nebula.hnx.adb.activation;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
                break;
            case 1:
                wirelessSession.cancel();
                break;
            case 2:
                wirelessSession.onTimeout();
                break;
            case 3:
                wirelessSession.lambda$cancel$2();
                break;
            default:
                wirelessSession.stopMdns();
                break;
        }
    }
}
