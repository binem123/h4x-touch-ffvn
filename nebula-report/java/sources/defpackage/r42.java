package defpackage;

import android.os.BadParcelableException;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class r42 extends m32 {
    public final ob2 j;

    public r42(ob2 ob2Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", 1);
        this.j = ob2Var;
    }

    @Override // defpackage.m32
    public final boolean e(int i, Parcel parcel) {
        if (i != 1) {
            return false;
        }
        int i2 = parcel.readInt();
        int i3 = hi2.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(yw1.k(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        this.j.a(Integer.valueOf(i2));
        return true;
    }
}
