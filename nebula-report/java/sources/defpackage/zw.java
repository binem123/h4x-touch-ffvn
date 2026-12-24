package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Window;
import android.widget.TextView;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zw {
    public final /* synthetic */ cx a;
    public final /* synthetic */ int b;

    public /* synthetic */ zw(cx cxVar, int i) {
        this.a = cxVar;
        this.b = i;
    }

    public void a(int i, or orVar) {
        int i2 = this.b;
        cx cxVar = this.a;
        if (i2 != cxVar.k || cxVar.f()) {
            return;
        }
        if (i != 0 || orVar == null) {
            cxVar.j(i);
            si siVar = cxVar.e;
            if (siVar == null || !siVar.isShowing()) {
                return;
            }
            cxVar.a();
            return;
        }
        Handler handler = cxVar.d;
        handler.removeCallbacksAndMessages(null);
        cxVar.l = orVar;
        cxVar.m = 1;
        cxVar.n = false;
        cxVar.o = false;
        cxVar.p = false;
        cxVar.q = false;
        cxVar.r = 0L;
        cxVar.s = 0;
        cxVar.c();
        int i3 = cxVar.k;
        Activity activity = cxVar.a;
        zw zwVar = new zw(cxVar, i3);
        p7 p7Var = new p7();
        p7Var.a = activity;
        p7Var.b = zwVar;
        cxVar.f = p7Var;
        or orVar2 = cxVar.l;
        long jMax = orVar2 != null ? Math.max(0L, orVar2.e - cxVar.d()) : 0L;
        double d = orVar.c;
        double d2 = orVar.d;
        if (!activity.isFinishing() && !activity.isDestroyed() && !p7Var.h()) {
            Dialog dialog = new Dialog(activity);
            p7Var.c = dialog;
            dialog.setContentView(R.layout.dialog_claim_rewards);
            ((Dialog) p7Var.c).setCancelable(false);
            p7Var.d = (TextView) ((Dialog) p7Var.c).findViewById(R.id.txt_count_duration);
            p7Var.e = (TextView) ((Dialog) p7Var.c).findViewById(R.id.txt_claim_title);
            p7Var.f = (TextView) ((Dialog) p7Var.c).findViewById(R.id.txt_claim_desc);
            TextView textView = (TextView) ((Dialog) p7Var.c).findViewById(R.id.txt_reward_ad);
            TextView textView2 = (TextView) ((Dialog) p7Var.c).findViewById(R.id.txt_reward_no_ad);
            textView.setText(activity.getString(R.string.credit_cost_format, pr.b(d)));
            textView2.setText(activity.getString(R.string.credit_cost_format, pr.b(d2)));
            p7Var.n(jMax);
            ((Dialog) p7Var.c).findViewById(R.id.btn_cancel).setOnClickListener(new d4(3, p7Var));
            Window window = ((Dialog) p7Var.c).getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.getAttributes().windowAnimations = R.style.CommonDialogAnimation;
                nc0.b(window, 0.9f);
            }
            ((Dialog) p7Var.c).show();
        }
        handler.post(cxVar.t);
    }
}
