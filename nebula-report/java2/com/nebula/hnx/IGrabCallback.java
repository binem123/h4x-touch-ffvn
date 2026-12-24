package com.nebula.hnx;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public interface IGrabCallback extends IInterface {
    public static final String DESCRIPTOR = "com.nebula.hnx.IGrabCallback";

    void onGrabResult(boolean z) throws RemoteException;

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IGrabCallback {
        static final int TRANSACTION_onGrabResult = 1;

        public Stub() {
            attachInterface(this, IGrabCallback.DESCRIPTOR);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.nebula.hnx.IGrabCallback, com.nebula.hnx.c, java.lang.Object] */
        public static IGrabCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IGrabCallback.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IGrabCallback)) {
                return (IGrabCallback) queryLocalInterface;
            }
            ?? obj = new Object();
            obj.a = iBinder;
            return obj;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IGrabCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IGrabCallback.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            onGrabResult(z);
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
