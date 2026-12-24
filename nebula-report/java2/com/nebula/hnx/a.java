package com.nebula.hnx;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class a implements ICpuStatsCallback {
    public IBinder a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // com.nebula.hnx.ICpuStatsCallback
    public final void onCpuUpdate(float f) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(ICpuStatsCallback.DESCRIPTOR);
            obtain.writeFloat(f);
            this.a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
