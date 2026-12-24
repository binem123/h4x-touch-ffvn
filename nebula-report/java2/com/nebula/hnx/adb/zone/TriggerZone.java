package com.nebula.hnx.adb.zone;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m4;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class TriggerZone implements Parcelable {
    public static final Parcelable.Creator<TriggerZone> CREATOR = new m4(18);
    public boolean blockTouch;
    public int id;
    public boolean mergeWithActiveSensitivity;
    public Rect rect;

    public TriggerZone(Parcel parcel) {
        boolean z;
        this.blockTouch = true;
        this.mergeWithActiveSensitivity = false;
        this.id = parcel.readInt();
        this.rect = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.blockTouch = z;
        this.mergeWithActiveSensitivity = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeParcelable(this.rect, i);
        parcel.writeByte(this.blockTouch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mergeWithActiveSensitivity ? (byte) 1 : (byte) 0);
    }

    public TriggerZone() {
        this.blockTouch = true;
        this.mergeWithActiveSensitivity = false;
    }
}
