package com.nebula.hnx.adb.zone;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m4;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class SensitivityZone implements Parcelable {
    public static final Parcelable.Creator<SensitivityZone> CREATOR = new m4(13);
    public float acceleration;
    public boolean accelerationEnabled;
    public int id;
    public Rect rect;
    public float stretchMultiplierX;
    public float stretchMultiplierY;

    public SensitivityZone(Parcel parcel) {
        this.accelerationEnabled = false;
        this.stretchMultiplierX = 1.0f;
        this.stretchMultiplierY = 1.0f;
        this.acceleration = 7.0f;
        this.id = parcel.readInt();
        this.rect = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        this.stretchMultiplierX = parcel.readFloat();
        this.stretchMultiplierY = parcel.readFloat();
        this.acceleration = parcel.readFloat();
        this.accelerationEnabled = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeParcelable(this.rect, i);
        parcel.writeFloat(this.stretchMultiplierX);
        parcel.writeFloat(this.stretchMultiplierY);
        parcel.writeFloat(this.acceleration);
        parcel.writeInt(this.accelerationEnabled ? 1 : 0);
    }

    public SensitivityZone() {
        this.accelerationEnabled = false;
        this.stretchMultiplierX = 1.0f;
        this.stretchMultiplierY = 1.0f;
        this.acceleration = 7.0f;
    }
}
