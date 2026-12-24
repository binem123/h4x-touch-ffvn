package com.nebula.hnx.adb.server.binder;

import android.os.Parcel;
import android.os.Parcelable;
import com.nebula.hnx.INebulaBinder;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
        INebulaBinder iNebulaBinder = this.binder;
        parcel.writeStrongBinder(iNebulaBinder != null ? iNebulaBinder.asBinder() : null);
    }

    public BinderContainer(INebulaBinder iNebulaBinder) {
        this.binder = iNebulaBinder;
    }
}
