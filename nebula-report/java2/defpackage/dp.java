package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class dp extends b2 {
    public final int d;
    public final int e;
    public final PendingIntent f;
    public final String g;
    public final Integer h;
    public static final dp i = new dp(0, null, null);
    public static final Parcelable.Creator<dp> CREATOR = new bk2(2);

    public dp(int i2, int i3, PendingIntent pendingIntent, String str, Integer num) {
        this.d = i2;
        this.e = i3;
        this.f = pendingIntent;
        this.g = str;
        this.h = num;
    }

    public static String a(int i2) {
        if (i2 != 99) {
            if (i2 != 1500) {
                switch (i2) {
                    case -1:
                        return "UNKNOWN";
                    case 0:
                        return "SUCCESS";
                    case 1:
                        return "SERVICE_MISSING";
                    case 2:
                        return "SERVICE_VERSION_UPDATE_REQUIRED";
                    case 3:
                        return "SERVICE_DISABLED";
                    case 4:
                        return "SIGN_IN_REQUIRED";
                    case 5:
                        return "INVALID_ACCOUNT";
                    case 6:
                        return "RESOLUTION_REQUIRED";
                    case 7:
                        return "NETWORK_ERROR";
                    case 8:
                        return "INTERNAL_ERROR";
                    case 9:
                        return "SERVICE_INVALID";
                    case 10:
                        return "DEVELOPER_ERROR";
                    case 11:
                        return "LICENSE_CHECK_FAILED";
                    default:
                        switch (i2) {
                            case 13:
                                return "CANCELED";
                            case 14:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case 16:
                                return "API_UNAVAILABLE";
                            case 17:
                                return "SIGN_IN_FAILED";
                            case 18:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case 21:
                                return "API_VERSION_UPDATE_REQUIRED";
                            case 22:
                                return "RESOLUTION_ACTIVITY_NOT_FOUND";
                            case 23:
                                return "API_DISABLED";
                            case 24:
                                return "API_DISABLED_FOR_CONNECTION";
                            case 25:
                                return "API_INSTALL_REQUIRED";
                            default:
                                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 20);
                                sb.append("UNKNOWN_ERROR_CODE(");
                                sb.append(i2);
                                sb.append(")");
                                return sb.toString();
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dp)) {
            return false;
        }
        dp dpVar = (dp) obj;
        if (this.e == dpVar.e && th0.s(this.f, dpVar.f) && th0.s(this.g, dpVar.g) && th0.s(this.h, dpVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.e), this.f, this.g, this.h});
    }

    public final String toString() {
        xq0 xq0Var = new xq0(this);
        xq0Var.f(a(this.e), "statusCode");
        xq0Var.f(this.f, "resolution");
        xq0Var.f(this.g, "message");
        xq0Var.f(this.h, "clientMethodKey");
        return xq0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int F = vv0.F(20293, parcel);
        vv0.E(parcel, 1, 4);
        parcel.writeInt(this.d);
        vv0.E(parcel, 2, 4);
        parcel.writeInt(this.e);
        vv0.z(parcel, 3, this.f, i2);
        vv0.A(parcel, 4, this.g);
        Integer num = this.h;
        if (num != null) {
            vv0.E(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        vv0.G(F, parcel);
    }

    public dp(int i2, PendingIntent pendingIntent, String str) {
        this(1, i2, pendingIntent, str, null);
    }
}
