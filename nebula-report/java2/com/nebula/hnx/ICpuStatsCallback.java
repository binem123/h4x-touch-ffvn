package com.nebula.hnx;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public interface ICpuStatsCallback extends IInterface {
    public static final String DESCRIPTOR = "com.nebula.hnx.ICpuStatsCallback";

    void onCpuUpdate(float f) throws RemoteException;

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ICpuStatsCallback {
        static final int TRANSACTION_onCpuUpdate = 1;

        public Stub() {
            attachInterface(this, ICpuStatsCallback.DESCRIPTOR);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.nebula.hnx.a, java.lang.Object, com.nebula.hnx.ICpuStatsCallback] */
        public static ICpuStatsCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ICpuStatsCallback.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof ICpuStatsCallback)) {
                return (ICpuStatsCallback) queryLocalInterface;
            }
            ?? obj = new Object();
            obj.a = iBinder;
            return obj;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ICpuStatsCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ICpuStatsCallback.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onCpuUpdate(parcel.readFloat());
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
