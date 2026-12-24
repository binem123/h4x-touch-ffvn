package defpackage;

import android.widget.LinearLayout;
import com.nebula.hnx.activity.fragment.a;
import com.nebula.hnx.activity.fragment.c;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zg b;

    public /* synthetic */ c3(zg zgVar, int i) {
        this.a = i;
        this.b = zgVar;
    }

    public final void a(ya0 ya0Var) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i = this.a;
        zg zgVar = this.b;
        switch (i) {
            case 0:
                a aVar = (a) zgVar;
                if (aVar.n() && aVar.E != null) {
                    int iY = i82.y(ya0Var.a);
                    if (iY != 1) {
                        int i2 = 0;
                        if (iY != 3) {
                            d3 d3Var = aVar.n0;
                            if (d3Var != null && (linearLayout2 = aVar.a0) != null) {
                                linearLayout2.removeCallbacks(d3Var);
                            }
                            d3 d3Var2 = new d3(i2, aVar, ya0Var);
                            aVar.n0 = d3Var2;
                            if (!aVar.o0) {
                                aVar.o0 = true;
                                aVar.a0.postDelayed(d3Var2, 3000L);
                            } else {
                                aVar.a0.post(d3Var2);
                            }
                            break;
                        } else {
                            String str = (String) ya0Var.e;
                            if (aVar.n() && aVar.E != null) {
                                d3 d3Var3 = aVar.n0;
                                if (d3Var3 != null && (linearLayout = aVar.a0) != null) {
                                    linearLayout.removeCallbacks(d3Var3);
                                }
                                aVar.n0 = null;
                                aVar.c0.c();
                                aVar.c0.setVisibility(8);
                                aVar.a0.setVisibility(8);
                                aVar.d0.setVisibility(0);
                                aVar.f0.setText(str);
                                break;
                            }
                        }
                    } else {
                        aVar.N();
                        break;
                    }
                }
                break;
            default:
                c cVar = (c) zgVar;
                if (cVar.k0) {
                    cVar.O();
                }
                break;
        }
    }
}
