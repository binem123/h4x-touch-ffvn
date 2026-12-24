package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class fy1 extends dh {
    @Override // defpackage.dh
    public final IInterface createServiceInterface(IBinder iBinder) {
        iBinder.getClass();
        int i = my1.j;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
        return iInterfaceQueryLocalInterface instanceof oz1 ? (oz1) iInterfaceQueryLocalInterface : new nx1(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", 1);
    }

    @Override // defpackage.dh
    public final int getMinApkVersion() {
        return 243300000;
    }

    @Override // defpackage.dh
    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    @Override // defpackage.dh
    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.START";
    }
}
