package defpackage;

import android.widget.Toast;
import com.nebula.hnx.activity.fragment.b;
import com.nebula.hnx.adb.activation.AdbStarter;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a4 implements AdbStarter.Callback {
    public final /* synthetic */ b a;

    public /* synthetic */ a4(b bVar) {
        this.a = bVar;
    }

    @Override // com.nebula.hnx.adb.activation.AdbStarter.Callback
    public void onResult(boolean z, String str) {
        b bVar = this.a;
        if (bVar.n()) {
            if (z) {
                bVar.a0.postDelayed(new b4(bVar, 2), 20000L);
            } else {
                bVar.N(false);
                Toast.makeText(bVar.J(), str, 1).show();
            }
        }
    }
}
