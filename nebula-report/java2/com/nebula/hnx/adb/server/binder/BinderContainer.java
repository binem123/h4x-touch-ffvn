package com.nebula.hnx.adb.server.binder;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.nebula.hnx.INebulaBinder;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class BinderContainer implements Parcelable {
    public static final Parcelable.Creator<BinderContainer> CREATOR = new Parcelable.Creator<BinderContainer>() { // from class: com.nebula.hnx.adb.server.binder.BinderContainer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BinderContainer createFromParcel(Parcel parcel) {
            return new BinderContainer(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BinderContainer[] newArray(int i) {
            return new BinderContainer[i];
        }
    };
    public INebulaBinder binder;

    public BinderContainer(Parcel parcel) {
        this.binder = INebulaBinder.Stub.asInterface(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        INebulaBinder iNebulaBinder = this.binder;
        if (iNebulaBinder != null) {
            iBinder = iNebulaBinder.asBinder();
        } else {
            iBinder = null;
        }
        parcel.writeStrongBinder(iBinder);
    }

    public BinderContainer(INebulaBinder iNebulaBinder) {
        this.binder = iNebulaBinder;
    }
}
