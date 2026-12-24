package com.nebula.hnx;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.nebula.hnx.adb.zone.SensitivityZone;
import com.nebula.hnx.adb.zone.TargetZone;
import com.nebula.hnx.adb.zone.TriggerZone;
import defpackage.of0;
import defpackage.pf0;
import defpackage.qf0;
import defpackage.rf0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public interface INebulaBinder extends IInterface {
    public static final String DESCRIPTOR = "com.nebula.hnx.INebulaBinder";

    void addSensitivityZone(SensitivityZone sensitivityZone) throws RemoteException;

    void addTarget(TargetZone targetZone) throws RemoteException;

    void addTriggerZone(TriggerZone triggerZone) throws RemoteException;

    String[] beginLicense(long j) throws RemoteException;

    boolean checkAdbPermissionLimited() throws RemoteException;

    void clearSensitivityZones() throws RemoteException;

    void clearSession() throws RemoteException;

    void clearTargets(int i) throws RemoteException;

    void clearTriggerZones() throws RemoteException;

    void destroy() throws RemoteException;

    String exec(String str) throws RemoteException;

    String getDeviceSignature() throws RemoteException;

    int getPidBinder() throws RemoteException;

    double getProtocolVersion() throws RemoteException;

    int[] getResolution() throws RemoteException;

    long getStartTimeBinder() throws RemoteException;

    int getUidBinder() throws RemoteException;

    long licenseEnt(String str) throws RemoteException;

    long[] licenseState() throws RemoteException;

    void memoryBoost(String str, pf0 pf0Var) throws RemoteException;

    void removeSensitivityZone(int i) throws RemoteException;

    void removeTarget(int i, int i2) throws RemoteException;

    void removeTriggerZone(int i) throws RemoteException;

    void resetLicense() throws RemoteException;

    void resetResolution() throws RemoteException;

    int restoreLicense(String str, String str2) throws RemoteException;

    int sessionMode(String str) throws RemoteException;

    void setGameObserverListener(IGameState iGameState) throws RemoteException;

    void setGlobalSensitivity(boolean z, int i, float f, float f2, float f3, boolean z2, float f4, float f5, float f6, float f7) throws RemoteException;

    void setResolution(int i, int i2, int i3) throws RemoteException;

    void startGameObserver(String str) throws RemoteException;

    void startMonitor(rf0 rf0Var, boolean z, int i) throws RemoteException;

    void startNativeGrab(IGrabCallback iGrabCallback) throws RemoteException;

    void stopGameObserver() throws RemoteException;

    void stopMonitor() throws RemoteException;

    void stopNativeGrab() throws RemoteException;

    int submitLicense(String str, String str2) throws RemoteException;

    String ticketChallenge() throws RemoteException;

    int verifyTicket(String str, String str2, String str3, String str4) throws RemoteException;

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static abstract class Stub extends Binder implements INebulaBinder {
        static final int TRANSACTION_addSensitivityZone = 16;
        static final int TRANSACTION_addTarget = 13;
        static final int TRANSACTION_addTriggerZone = 10;
        static final int TRANSACTION_beginLicense = 30;
        static final int TRANSACTION_checkAdbPermissionLimited = 28;
        static final int TRANSACTION_clearSensitivityZones = 19;
        static final int TRANSACTION_clearSession = 39;
        static final int TRANSACTION_clearTargets = 15;
        static final int TRANSACTION_clearTriggerZones = 12;
        static final int TRANSACTION_destroy = 29;
        static final int TRANSACTION_exec = 1;
        static final int TRANSACTION_getDeviceSignature = 23;
        static final int TRANSACTION_getPidBinder = 26;
        static final int TRANSACTION_getProtocolVersion = 24;
        static final int TRANSACTION_getResolution = 3;
        static final int TRANSACTION_getStartTimeBinder = 25;
        static final int TRANSACTION_getUidBinder = 27;
        static final int TRANSACTION_licenseEnt = 34;
        static final int TRANSACTION_licenseState = 33;
        static final int TRANSACTION_memoryBoost = 22;
        static final int TRANSACTION_removeSensitivityZone = 18;
        static final int TRANSACTION_removeTarget = 14;
        static final int TRANSACTION_removeTriggerZone = 11;
        static final int TRANSACTION_resetLicense = 35;
        static final int TRANSACTION_resetResolution = 4;
        static final int TRANSACTION_restoreLicense = 32;
        static final int TRANSACTION_sessionMode = 38;
        static final int TRANSACTION_setGameObserverListener = 9;
        static final int TRANSACTION_setGlobalSensitivity = 17;
        static final int TRANSACTION_setResolution = 2;
        static final int TRANSACTION_startGameObserver = 7;
        static final int TRANSACTION_startMonitor = 20;
        static final int TRANSACTION_startNativeGrab = 5;
        static final int TRANSACTION_stopGameObserver = 8;
        static final int TRANSACTION_stopMonitor = 21;
        static final int TRANSACTION_stopNativeGrab = 6;
        static final int TRANSACTION_submitLicense = 31;
        static final int TRANSACTION_ticketChallenge = 36;
        static final int TRANSACTION_verifyTicket = 37;

        public Stub() {
            attachInterface(this, INebulaBinder.DESCRIPTOR);
        }

        public static INebulaBinder asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(INebulaBinder.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof INebulaBinder)) {
                return (INebulaBinder) iInterfaceQueryLocalInterface;
            }
            d dVar = new d();
            dVar.a = iBinder;
            return dVar;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(INebulaBinder.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(INebulaBinder.DESCRIPTOR);
                return true;
            }
            pf0 pf0Var = null;
            rf0 rf0Var = null;
            switch (i) {
                case 1:
                    String strExec = exec(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strExec);
                    return true;
                case 2:
                    setResolution(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3:
                    int[] resolution = getResolution();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(resolution);
                    return true;
                case 4:
                    resetResolution();
                    return true;
                case 5:
                    startNativeGrab(IGrabCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    stopNativeGrab();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    startGameObserver(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    stopGameObserver();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    setGameObserverListener(IGameState.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    addTriggerZone(parcel.readInt() != 0 ? TriggerZone.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    removeTriggerZone(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    clearTriggerZones();
                    parcel2.writeNoException();
                    return true;
                case 13:
                    addTarget(parcel.readInt() != 0 ? TargetZone.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 14:
                    removeTarget(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    clearTargets(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    addSensitivityZone(parcel.readInt() != 0 ? SensitivityZone.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    boolean z = parcel.readInt() != 0;
                    int i3 = parcel.readInt();
                    float f = parcel.readFloat();
                    boolean z2 = false;
                    float f2 = parcel.readFloat();
                    float f3 = parcel.readFloat();
                    if (parcel.readInt() != 0) {
                        z2 = true;
                    }
                    setGlobalSensitivity(z, i3, f, f2, f3, z2, parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    removeSensitivityZone(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    clearSensitivityZones();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.nebula.hnx.IMonitorListener");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rf0)) {
                            qf0 qf0Var = new qf0();
                            qf0Var.a = strongBinder;
                            rf0Var = qf0Var;
                        } else {
                            rf0Var = (rf0) iInterfaceQueryLocalInterface;
                        }
                    }
                    startMonitor(rf0Var, parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    stopMonitor();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    String string = parcel.readString();
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.nebula.hnx.IMemoryBoostCallback");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof pf0)) {
                            of0 of0Var = new of0();
                            of0Var.a = strongBinder2;
                            pf0Var = of0Var;
                        } else {
                            pf0Var = (pf0) iInterfaceQueryLocalInterface2;
                        }
                    }
                    memoryBoost(string, pf0Var);
                    parcel2.writeNoException();
                    return true;
                case 23:
                    String deviceSignature = getDeviceSignature();
                    parcel2.writeNoException();
                    parcel2.writeString(deviceSignature);
                    return true;
                case 24:
                    double protocolVersion = getProtocolVersion();
                    parcel2.writeNoException();
                    parcel2.writeDouble(protocolVersion);
                    return true;
                case 25:
                    long startTimeBinder = getStartTimeBinder();
                    parcel2.writeNoException();
                    parcel2.writeLong(startTimeBinder);
                    return true;
                case 26:
                    int pidBinder = getPidBinder();
                    parcel2.writeNoException();
                    parcel2.writeInt(pidBinder);
                    return true;
                case 27:
                    int uidBinder = getUidBinder();
                    parcel2.writeNoException();
                    parcel2.writeInt(uidBinder);
                    return true;
                case 28:
                    boolean zCheckAdbPermissionLimited = checkAdbPermissionLimited();
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckAdbPermissionLimited ? 1 : 0);
                    return true;
                case 29:
                    destroy();
                    parcel2.writeNoException();
                    return true;
                case 30:
                    String[] strArrBeginLicense = beginLicense(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeStringArray(strArrBeginLicense);
                    return true;
                case 31:
                    int iSubmitLicense = submitLicense(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSubmitLicense);
                    return true;
                case 32:
                    int iRestoreLicense = restoreLicense(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRestoreLicense);
                    return true;
                case 33:
                    long[] jArrLicenseState = licenseState();
                    parcel2.writeNoException();
                    parcel2.writeLongArray(jArrLicenseState);
                    return true;
                case 34:
                    long jLicenseEnt = licenseEnt(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeLong(jLicenseEnt);
                    return true;
                case 35:
                    resetLicense();
                    parcel2.writeNoException();
                    return true;
                case 36:
                    String strTicketChallenge = ticketChallenge();
                    parcel2.writeNoException();
                    parcel2.writeString(strTicketChallenge);
                    return true;
                case 37:
                    int iVerifyTicket = verifyTicket(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iVerifyTicket);
                    return true;
                case 38:
                    int iSessionMode = sessionMode(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSessionMode);
                    return true;
                case 39:
                    clearSession();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
