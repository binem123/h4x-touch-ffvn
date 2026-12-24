package defpackage;

import android.os.Bundle;
import com.nebula.hnx.activity.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class pa implements pa1 {
    public final /* synthetic */ int a;
    public final Object b;

    public pa(xa xaVar) {
        this.a = 1;
        this.b = new LinkedHashSet();
        xaVar.e("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.pa1
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((MainActivity) obj).j();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) obj));
                return bundle2;
        }
    }

    public pa(MainActivity mainActivity) {
        this.a = 0;
        this.b = mainActivity;
    }
}
