package defpackage;

import android.widget.Toast;
import com.nebula.hnx.activity.fragment.a;
import java.util.ArrayList;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ai b;

    public /* synthetic */ xh(ai aiVar, int i) {
        this.a = i;
        this.b = aiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = 0;
        ai aiVar = this.b;
        switch (i) {
            case 0:
                ArrayList j = aiVar.j();
                int size = j.size();
                while (i2 < size) {
                    Object obj = j.get(i2);
                    i2++;
                    ((f3) obj).a.Q();
                }
                return;
            case 1:
                ArrayList j2 = aiVar.j();
                int size2 = j2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = j2.get(i3);
                    i3++;
                    a aVar = ((f3) obj2).a;
                    if (aVar.n()) {
                        Toast.makeText(aVar.J(), R.string.billing_vip_active, 0).show();
                    }
                }
                return;
            default:
                if (aiVar.b.D()) {
                    aiVar.h();
                    return;
                } else {
                    aiVar.i = true;
                    aiVar.b();
                    return;
                }
        }
    }
}
