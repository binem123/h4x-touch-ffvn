package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class q42 implements ServiceConnection {
    public final /* synthetic */ l52 a;

    public q42(l52 l52Var) {
        this.a = l52Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sd2 rb2Var;
        z72.g("BillingClientTesting", "Billing Override Service connected.");
        l52 l52Var = this.a;
        int i = pc2.j;
        if (iBinder == null) {
            rb2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            rb2Var = iInterfaceQueryLocalInterface instanceof sd2 ? (sd2) iInterfaceQueryLocalInterface : new rb2(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", 0);
        }
        l52Var.K = rb2Var;
        this.a.J = 2;
        l52 l52Var2 = this.a;
        z62 z62VarC = s82.c(20, hz1.b);
        Objects.requireNonNull(z62VarC, "ApiSuccess should not be null");
        th2 th2Var = l52Var2.h;
        th2Var.getClass();
        try {
            th2Var.j(z62VarC, th2Var.b);
        } catch (Throwable unused) {
            int i2 = z72.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i = z72.a;
        this.a.K = null;
        this.a.J = 0;
    }
}
