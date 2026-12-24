package com.nebula.hnx;

import android.os.IBinder;
import android.os.Parcel;
import com.nebula.hnx.adb.zone.SensitivityZone;
import com.nebula.hnx.adb.zone.TargetZone;
import com.nebula.hnx.adb.zone.TriggerZone;
import defpackage.pf0;
import defpackage.rf0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements INebulaBinder {
    public IBinder a;

    @Override // com.nebula.hnx.INebulaBinder
    public final void addSensitivityZone(SensitivityZone sensitivityZone) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            if (sensitivityZone != null) {
                parcelObtain.writeInt(1);
                sensitivityZone.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.a.transact(16, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void addTarget(TargetZone targetZone) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            if (targetZone != null) {
                parcelObtain.writeInt(1);
                targetZone.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.a.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void addTriggerZone(TriggerZone triggerZone) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            if (triggerZone != null) {
                parcelObtain.writeInt(1);
                triggerZone.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.a.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final String[] beginLicense(long j) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeLong(j);
            this.a.transact(30, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createStringArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final boolean checkAdbPermissionLimited() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(28, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void clearSensitivityZones() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(19, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void clearSession() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(39, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void clearTargets(int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeInt(i);
            this.a.transact(15, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void clearTriggerZones() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(12, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void destroy() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(29, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final String exec(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final String getDeviceSignature() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(23, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int getPidBinder() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(26, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final double getProtocolVersion() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(24, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readDouble();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int[] getResolution() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createIntArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final long getStartTimeBinder() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(25, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readLong();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int getUidBinder() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(27, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final long licenseEnt(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.a.transact(34, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readLong();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final long[] licenseState() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(33, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.createLongArray();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void memoryBoost(String str, pf0 pf0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(pf0Var);
            this.a.transact(22, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void removeSensitivityZone(int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeInt(i);
            this.a.transact(18, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void removeTarget(int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.a.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void removeTriggerZone(int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeInt(i);
            this.a.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void resetLicense() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(35, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void resetResolution() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(4, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int restoreLicense(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.a.transact(32, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int sessionMode(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.a.transact(38, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void setGameObserverListener(IGameState iGameState) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeStrongInterface(iGameState);
            this.a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void setGlobalSensitivity(boolean z, int i, float f, float f2, float f3, boolean z2, float f4, float f5, float f6, float f7) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeInt(i);
            parcelObtain.writeFloat(f);
            parcelObtain.writeFloat(f2);
            parcelObtain.writeFloat(f3);
            parcelObtain.writeInt(z2 ? 1 : 0);
            parcelObtain.writeFloat(f4);
            parcelObtain.writeFloat(f5);
            parcelObtain.writeFloat(f6);
            parcelObtain.writeFloat(f7);
            this.a.transact(17, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void setResolution(int i, int i2, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            this.a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void startGameObserver(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void startMonitor(rf0 rf0Var, boolean z, int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeStrongInterface(rf0Var);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeInt(i);
            this.a.transact(20, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void startNativeGrab(IGrabCallback iGrabCallback) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeStrongInterface(iGrabCallback);
            this.a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void stopGameObserver() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void stopMonitor() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(21, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final void stopNativeGrab() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int submitLicense(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.a.transact(31, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final String ticketChallenge() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            this.a.transact(36, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.nebula.hnx.INebulaBinder
    public final int verifyTicket(String str, String str2, String str3, String str4) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(INebulaBinder.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            parcelObtain.writeString(str4);
            this.a.transact(37, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
