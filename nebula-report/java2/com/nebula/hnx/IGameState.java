package com.nebula.hnx;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public interface IGameState extends IInterface {
    public static final String DESCRIPTOR = "com.nebula.hnx.IGameState";

    void onGameClosed(String str) throws RemoteException;

    void onGameOpened(String str) throws RemoteException;

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static abstract class Stub extends Binder implements IGameState {
        static final int TRANSACTION_onGameClosed = 2;
        static final int TRANSACTION_onGameOpened = 1;

        public Stub() {
            attachInterface(this, IGameState.DESCRIPTOR);
        }

        public static IGameState asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IGameState.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGameState)) {
                return (IGameState) iInterfaceQueryLocalInterface;
            }
            b bVar = new b();
            bVar.a = iBinder;
            return bVar;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IGameState.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IGameState.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onGameOpened(parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onGameClosed(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
