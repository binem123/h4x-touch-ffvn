package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class jj2 extends m32 implements yc0, zc0 {
    public static final ti2 q = lj2.a;
    public final Context j;
    public final Handler k;
    public final ti2 l;
    public final Set m;
    public final p7 n;
    public he1 o;
    public aj2 p;

    public jj2(Context context, ak2 ak2Var, p7 p7Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 2);
        this.j = context;
        this.k = ak2Var;
        this.n = p7Var;
        this.m = (Set) p7Var.b;
        this.l = q;
    }

    @Override // defpackage.m32
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        switch (i) {
            case 3:
                ej2.b(parcel);
                break;
            case 4:
                ej2.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                ej2.b(parcel);
                break;
            case 7:
                ej2.b(parcel);
                break;
            case 8:
                uj2 uj2Var = (uj2) ej2.a(parcel, uj2.CREATOR);
                ej2.b(parcel);
                this.k.post(new d02(this, uj2Var, 18, z));
                break;
            case 9:
                ej2.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.yc0
    public final void onConnected() {
        GoogleSignInAccount googleSignInAccountA;
        he1 he1Var = this.o;
        he1Var.getClass();
        boolean z = false;
        try {
            try {
                he1Var.d.getClass();
                Account account = new Account("<<default account>>", "com.google");
                if ("<<default account>>".equals(account.name)) {
                    Context context = he1Var.getContext();
                    ReentrantLock reentrantLock = ch1.c;
                    a92.q(context);
                    ReentrantLock reentrantLock2 = ch1.c;
                    reentrantLock2.lock();
                    try {
                        ch1 ch1Var = ch1.d;
                        if (ch1Var == null) {
                            ch1Var = new ch1(context.getApplicationContext());
                            ch1.d = ch1Var;
                        }
                        reentrantLock2.unlock();
                        String strA = ch1Var.a("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(strA)) {
                            String strA2 = ch1Var.a("googleSignInAccount:" + strA);
                            if (strA2 != null) {
                                try {
                                    googleSignInAccountA = GoogleSignInAccount.a(strA2);
                                } catch (JSONException unused) {
                                    googleSignInAccountA = null;
                                }
                            }
                        }
                        googleSignInAccountA = null;
                    } catch (Throwable th) {
                        reentrantLock2.unlock();
                        throw th;
                    }
                } else {
                    googleSignInAccountA = null;
                }
                Integer num = he1Var.f;
                a92.q(num);
                zj2 zj2Var = new zj2(2, account, num.intValue(), googleSignInAccountA);
                nj2 nj2Var = (nj2) he1Var.getService();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(nj2Var.c);
                int i = ej2.a;
                parcelObtain.writeInt(1);
                int iF = vv0.F(20293, parcelObtain);
                vv0.E(parcelObtain, 1, 4);
                parcelObtain.writeInt(1);
                vv0.z(parcelObtain, 2, zj2Var, 0);
                vv0.G(iF, parcelObtain);
                parcelObtain.writeStrongBinder(this);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    nj2Var.b.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            } catch (RemoteException unused2) {
                this.k.post(new d02(this, new uj2(1, new dp(8, null, null), null), 18, z));
            }
        } catch (RemoteException unused3) {
        }
    }

    @Override // defpackage.zc0
    public final void onConnectionFailed(dp dpVar) {
        this.p.a(dpVar);
    }

    @Override // defpackage.yc0
    public final void onConnectionSuspended(int i) {
        aj2 aj2Var = this.p;
        yi2 yi2Var = (yi2) aj2Var.f.j.get(aj2Var.b);
        if (yi2Var != null) {
            if (yi2Var.i) {
                yi2Var.m(new dp(17, null, null));
            } else {
                yi2Var.onConnectionSuspended(i);
            }
        }
    }
}
