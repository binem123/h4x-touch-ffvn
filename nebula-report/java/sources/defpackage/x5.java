package defpackage;

import android.content.Context;
import com.nebula.hnx.adb.activation.AdbStarter;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ AdbStarter.Callback c;

    public /* synthetic */ x5(Context context, AdbStarter.Callback callback, int i) {
        this.a = i;
        this.b = context;
        this.c = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AdbStarter.lambda$startAdbTcp$2(this.b, this.c);
                break;
            default:
                AdbStarter.lambda$stopAdbTcp$3(this.b, this.c);
                break;
        }
    }
}
