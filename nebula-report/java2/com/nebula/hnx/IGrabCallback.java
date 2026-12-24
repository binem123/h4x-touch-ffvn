package com.nebula.hnx;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public interface IGrabCallback extends IInterface {
    public static final String DESCRIPTOR = "com.nebula.hnx.IGrabCallback";

    void onGrabResult(boolean z) throws RemoteException;

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static abstract class Stub extends Binder implements IGrabCallback {
        static final int TRANSACTION_onGrabResult = 1;

        public Stub() {
            attachInterface(this, IGrabCallback.DESCRIPTOR);
        }

        public static IGrabCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGrabCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGrabCallback)) {
                return (IGrabCallback) iInterfaceQueryLocalInterface;
            }
            c cVar = new c();
            cVar.a = iBinder;
            return cVar;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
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
            onGrabResult(parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
