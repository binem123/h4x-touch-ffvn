package com.nebula.hnx.adb.zone;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m4;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class TargetZone implements Parcelable {
    public static final Parcelable.Creator<TargetZone> CREATOR = new m4(17);
    public static final int MODE_DOUBLE_TAP = 2;
    public static final int MODE_RELEASE_TO_TAP = 3;
    public static final int MODE_REPEAT_TAP = 1;
    public static final int MODE_TAP = 0;
    public float clickDuration;
    public float clickInterval;
    public int doubleTapGap;
    public int doubleTapGapJitter;
    public int durationJitter;
    public int id;
    public int intervalJitter;
    public int randomRange;
    public int tapMode;
    public int triggerId;
    public int x;
    public int y;

    public TargetZone(Parcel parcel) {
        this.tapMode = 1;
        this.doubleTapGap = 60;
        this.doubleTapGapJitter = 10;
        this.clickDuration = 30.0f;
        this.clickInterval = 30.0f;
        this.randomRange = 5;
        this.durationJitter = 10;
        this.intervalJitter = 10;
        this.id = parcel.readInt();
        this.triggerId = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.clickDuration = parcel.readFloat();
        this.clickInterval = parcel.readFloat();
        this.randomRange = parcel.readInt();
        this.durationJitter = parcel.readInt();
        this.intervalJitter = parcel.readInt();
        this.tapMode = parcel.readInt();
        this.doubleTapGap = parcel.readInt();
        this.doubleTapGapJitter = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeInt(this.triggerId);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeFloat(this.clickDuration);
        parcel.writeFloat(this.clickInterval);
        parcel.writeInt(this.randomRange);
        parcel.writeInt(this.durationJitter);
        parcel.writeInt(this.intervalJitter);
        parcel.writeInt(this.tapMode);
        parcel.writeInt(this.doubleTapGap);
        parcel.writeInt(this.doubleTapGapJitter);
    }

    public TargetZone() {
        this.tapMode = 1;
        this.doubleTapGap = 60;
        this.doubleTapGapJitter = 10;
        this.clickDuration = 30.0f;
        this.clickInterval = 30.0f;
        this.randomRange = 5;
        this.durationJitter = 10;
        this.intervalJitter = 10;
    }
}
