package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jw implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Window b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jw(Window window, si siVar) {
        this.a = 4;
        this.b = window;
        this.c = siVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i = this.a;
        final int i2 = 1;
        Window window = this.b;
        Object obj = this.c;
        final int i3 = 0;
        switch (i) {
            case 0:
                ik ikVar = (ik) obj;
                ikVar.getClass();
                bw1.v(window, false);
                final FrameLayout frameLayout = (FrameLayout) ((si) ikVar.c).findViewById(R.id.design_bottom_sheet);
                if (frameLayout != null) {
                    ih0.l(frameLayout);
                    View decorView = window.getDecorView();
                    zy0 zy0Var = new zy0() { // from class: lw
                        @Override // defpackage.zy0
                        public final au1 l(View view, au1 au1Var) {
                            int i4 = i3;
                            FrameLayout frameLayout2 = frameLayout;
                            switch (i4) {
                                case 0:
                                    xt1 xt1Var = au1Var.a;
                                    frameLayout2.setPadding(frameLayout2.getPaddingLeft(), frameLayout2.getPaddingTop(), frameLayout2.getPaddingRight(), Math.max(xt1Var.h(8).d - xt1Var.h(519).d, 0));
                                    break;
                                default:
                                    xt1 xt1Var2 = au1Var.a;
                                    frameLayout2.setPadding(frameLayout2.getPaddingLeft(), frameLayout2.getPaddingTop(), frameLayout2.getPaddingRight(), Math.max(xt1Var2.h(8).d - xt1Var2.h(519).d, 0));
                                    break;
                            }
                            return au1Var;
                        }
                    };
                    WeakHashMap weakHashMap = ar1.a;
                    tq1.b(decorView, zy0Var);
                }
                break;
            case 1:
                bc bcVar = (bc) obj;
                bcVar.getClass();
                bw1.v(window, false);
                FrameLayout frameLayout2 = (FrameLayout) ((si) bcVar.c).findViewById(R.id.design_bottom_sheet);
                View viewFindViewById = ((si) bcVar.c).findViewById(R.id.displayQualityRoot);
                if (frameLayout2 != null && viewFindViewById != null) {
                    ih0.l(frameLayout2);
                    BottomSheetBehavior.B(frameLayout2).K(3);
                    BottomSheetBehavior.B(frameLayout2).K = true;
                    int paddingBottom = viewFindViewById.getPaddingBottom();
                    View decorView2 = window.getDecorView();
                    pw pwVar = new pw(viewFindViewById, paddingBottom, 0);
                    WeakHashMap weakHashMap2 = ar1.a;
                    tq1.b(decorView2, pwVar);
                    window.getDecorView().requestApplyInsets();
                    break;
                }
                break;
            case 2:
                uh uhVar = (uh) obj;
                uhVar.getClass();
                bw1.v(window, false);
                final FrameLayout frameLayout3 = (FrameLayout) ((si) uhVar.c).findViewById(R.id.design_bottom_sheet);
                if (frameLayout3 != null) {
                    ih0.l(frameLayout3);
                    View decorView3 = window.getDecorView();
                    zy0 zy0Var2 = new zy0() { // from class: lw
                        @Override // defpackage.zy0
                        public final au1 l(View view, au1 au1Var) {
                            int i4 = i2;
                            FrameLayout frameLayout4 = frameLayout3;
                            switch (i4) {
                                case 0:
                                    xt1 xt1Var = au1Var.a;
                                    frameLayout4.setPadding(frameLayout4.getPaddingLeft(), frameLayout4.getPaddingTop(), frameLayout4.getPaddingRight(), Math.max(xt1Var.h(8).d - xt1Var.h(519).d, 0));
                                    break;
                                default:
                                    xt1 xt1Var2 = au1Var.a;
                                    frameLayout4.setPadding(frameLayout4.getPaddingLeft(), frameLayout4.getPaddingTop(), frameLayout4.getPaddingRight(), Math.max(xt1Var2.h(8).d - xt1Var2.h(519).d, 0));
                                    break;
                            }
                            return au1Var;
                        }
                    };
                    WeakHashMap weakHashMap3 = ar1.a;
                    tq1.b(decorView3, zy0Var2);
                }
                break;
            case 3:
                id idVar = (id) obj;
                bw1.v(window, false);
                FrameLayout frameLayout4 = (FrameLayout) ((si) idVar.d).findViewById(R.id.design_bottom_sheet);
                View viewFindViewById2 = ((si) idVar.d).findViewById(R.id.paymentMethodRoot);
                if (frameLayout4 != null && viewFindViewById2 != null) {
                    ih0.l(frameLayout4);
                    BottomSheetBehavior.B(frameLayout4).K(3);
                    BottomSheetBehavior.B(frameLayout4).K = true;
                    int paddingBottom2 = viewFindViewById2.getPaddingBottom();
                    View decorView4 = window.getDecorView();
                    pw pwVar2 = new pw(viewFindViewById2, paddingBottom2, 1);
                    WeakHashMap weakHashMap4 = ar1.a;
                    tq1.b(decorView4, pwVar2);
                    window.getDecorView().requestApplyInsets();
                    break;
                }
                break;
            case 4:
                si siVar = (si) obj;
                bw1.v(window, false);
                FrameLayout frameLayout5 = (FrameLayout) siVar.findViewById(R.id.design_bottom_sheet);
                View viewFindViewById3 = siVar.findViewById(R.id.rechargeRoot);
                if (frameLayout5 != null && viewFindViewById3 != null) {
                    ih0.l(frameLayout5);
                    BottomSheetBehavior.B(frameLayout5).K(3);
                    BottomSheetBehavior.B(frameLayout5).K = true;
                    int paddingBottom3 = viewFindViewById3.getPaddingBottom();
                    View decorView5 = window.getDecorView();
                    pw pwVar3 = new pw(viewFindViewById3, paddingBottom3, 2);
                    WeakHashMap weakHashMap5 = ar1.a;
                    tq1.b(decorView5, pwVar3);
                    window.getDecorView().requestApplyInsets();
                    break;
                }
                break;
            default:
                ex exVar = (ex) obj;
                bw1.v(window, false);
                View viewFindViewById4 = ((si) exVar.d).findViewById(R.id.design_bottom_sheet);
                if (viewFindViewById4 != null) {
                    ih0.l(viewFindViewById4);
                    if (exVar.c) {
                        BottomSheetBehavior bottomSheetBehaviorB = BottomSheetBehavior.B(viewFindViewById4);
                        bottomSheetBehaviorB.L = false;
                        bottomSheetBehaviorB.K(3);
                    }
                    View decorView6 = window.getDecorView();
                    t5 t5Var = new t5(7, viewFindViewById4);
                    WeakHashMap weakHashMap6 = ar1.a;
                    tq1.b(decorView6, t5Var);
                }
                break;
        }
    }

    public /* synthetic */ jw(Object obj, Window window, int i) {
        this.a = i;
        this.c = obj;
        this.b = window;
    }
}
