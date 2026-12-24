package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class fy1 extends dh {
    @Override // defpackage.dh
    public final IInterface createServiceInterface(IBinder iBinder) {
        iBinder.getClass();
        int i = my1.j;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
        if (queryLocalInterface instanceof oz1) {
            return (oz1) queryLocalInterface;
        }
        return new q92(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", 1);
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
