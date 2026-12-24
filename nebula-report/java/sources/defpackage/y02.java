package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class y02 extends m32 {
    public final rh2 j;
    public final Boolean k;
    public final int l;
    public final /* synthetic */ rh m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y02(rh rhVar, rh2 rh2Var, Boolean bool, int i) {
        super("com.android.vending.billing.IInAppBillingInitializeCallback", 1);
        this.m = rhVar;
        this.j = rh2Var;
        this.k = bool;
        this.l = i;
    }

    @Override // defpackage.m32
    public final boolean e(int i, Parcel parcel) {
        qc2 mx1Var;
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i2 = hi2.a;
        Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(yw1.k(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        if (bundle == null) {
            int i3 = z72.a;
            rh2 rh2Var = this.j;
            ci ciVar = e62.h;
            boolean zBooleanValue = this.k.booleanValue();
            int i4 = this.l;
            this.m.f(0);
            rh2Var.d(ciVar, 122, null, zBooleanValue, i4);
            rh2Var.c(ciVar);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            int i5 = z72.a;
            rh2 rh2Var2 = this.j;
            ci ciVar2 = e62.h;
            boolean zBooleanValue2 = this.k.booleanValue();
            int i6 = this.l;
            this.m.f(0);
            rh2Var2.d(ciVar2, 129, null, zBooleanValue2, i6);
            rh2Var2.c(ciVar2);
            return true;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            rh2 rh2Var3 = this.j;
            int i7 = bundle.getInt("RESPONSE_CODE");
            String string = bundle.getString("DEBUG_MESSAGE", "");
            ci ciVar3 = e62.a;
            ci ciVarC = ti2.c(i7, string);
            boolean zBooleanValue3 = this.k.booleanValue();
            String str = "Response code from Phonesky: " + bundle.getInt("RESPONSE_CODE");
            int i8 = this.l;
            this.m.f(0);
            rh2Var3.d(ciVarC, 130, str, zBooleanValue3, i8);
            rh2Var3.c(ciVarC);
            return true;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            int i9 = z72.a;
            rh2 rh2Var4 = this.j;
            ci ciVar4 = e62.h;
            boolean zBooleanValue4 = this.k.booleanValue();
            int i10 = this.l;
            this.m.f(0);
            rh2Var4.d(ciVar4, 128, null, zBooleanValue4, i10);
            rh2Var4.c(ciVar4);
            return true;
        }
        int i11 = bundle.getInt("BILLING_API_VERSION_KEY");
        rh.u(this.m, i11);
        this.m.k = i11 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                bundle2.getBoolean("DELEGATION_API_ENABLED_KEY");
            } catch (Throwable unused) {
                bundle2.toString();
                int i12 = z72.a;
            }
            try {
                s42.l = bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused2) {
                bundle2.toString();
                int i13 = z72.a;
            }
            try {
                s42.m = bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused3) {
                bundle2.toString();
                int i14 = z72.a;
            }
            try {
                s42.n = bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY");
            } catch (Throwable unused4) {
                bundle2.toString();
                int i15 = z72.a;
            }
            try {
                s42.o = bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK");
            } catch (Throwable unused5) {
                bundle2.toString();
                int i16 = z72.a;
            }
            try {
                s42.p = bundle2.getBoolean("ENABLE_AWAIT_CONCURRENT_RECONNECTIONS_KEY");
            } catch (Throwable unused6) {
                bundle2.toString();
                int i17 = z72.a;
            }
            this.m.E.getClass();
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            int i18 = qc2.c;
            Object[] objArrCopyOf = new Object[4];
            int i19 = 0;
            for (uh1 uh1Var : uh1.values()) {
                if (bundle3.getBoolean(uh1Var.name(), false)) {
                    int length = objArrCopyOf.length;
                    int i20 = i19 + 1;
                    if (i20 < 0) {
                        cw1.h("cannot store more than Integer.MAX_VALUE elements");
                        return false;
                    }
                    if (i20 > length) {
                        length = length + (length >> 1) + 1;
                        if (length < i20) {
                            length = Integer.highestOneBit(i19) << 1;
                        }
                        if (length < 0) {
                            length = Integer.MAX_VALUE;
                        }
                    }
                    if (length > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, length);
                    }
                    objArrCopyOf[i19] = uh1Var;
                    i19 = i20;
                }
            }
            rh rhVar = this.m;
            if (i19 == 0) {
                mx1Var = i72.j;
            } else if (i19 != 1) {
                mx1Var = qc2.i(i19, objArrCopyOf);
                mx1Var.size();
            } else {
                Object obj = objArrCopyOf[0];
                Objects.requireNonNull(obj);
                mx1Var = new mx1(obj);
            }
            rhVar.z = mx1Var;
            if (this.m.f != null) {
                this.m.f.h = this.m.z;
            }
        }
        if (this.m.l < 3) {
            int i21 = z72.a;
            rh2 rh2Var5 = this.j;
            ci ciVar5 = e62.b;
            boolean zBooleanValue5 = this.k.booleanValue();
            int i22 = this.l;
            this.m.f(0);
            rh2Var5.d(ciVar5, 36, null, zBooleanValue5, i22);
            rh2Var5.c(ciVar5);
        } else {
            rh2 rh2Var6 = this.j;
            boolean zBooleanValue6 = this.k.booleanValue();
            int i23 = this.l;
            rh.w(this.m, 0);
            synchronized (this.m.a) {
                try {
                    if (this.m.b != 3) {
                        rh2Var6.b(i23, zBooleanValue6);
                        rh2Var6.c(e62.i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return true;
    }
}
