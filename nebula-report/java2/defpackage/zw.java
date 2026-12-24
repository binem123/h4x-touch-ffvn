package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Window;
import android.widget.TextView;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class zw {
    public final /* synthetic */ cx a;
    public final /* synthetic */ int b;

    public /* synthetic */ zw(cx cxVar, int i) {
        this.a = cxVar;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [p7, java.lang.Object] */
    public void a(int i, or orVar) {
        int i2 = this.b;
        cx cxVar = this.a;
        if (i2 == cxVar.k && !cxVar.f()) {
            if (i == 0 && orVar != null) {
                Handler handler = cxVar.d;
                handler.removeCallbacksAndMessages(null);
                cxVar.l = orVar;
                cxVar.m = 1;
                cxVar.n = false;
                cxVar.o = false;
                cxVar.p = false;
                cxVar.q = false;
                long j = 0;
                cxVar.r = 0L;
                cxVar.s = 0;
                cxVar.c();
                int i3 = cxVar.k;
                Activity activity = cxVar.a;
                zw zwVar = new zw(cxVar, i3);
                ?? obj = new Object();
                obj.a = activity;
                obj.b = zwVar;
                cxVar.f = obj;
                or orVar2 = cxVar.l;
                if (orVar2 != null) {
                    j = Math.max(0L, orVar2.e - cxVar.d());
                }
                double d = orVar.c;
                double d2 = orVar.d;
                if (!activity.isFinishing() && !activity.isDestroyed() && !obj.h()) {
                    Dialog dialog = new Dialog(activity);
                    obj.c = dialog;
                    dialog.setContentView(R.layout.dialog_claim_rewards);
                    ((Dialog) obj.c).setCancelable(false);
                    obj.d = (TextView) ((Dialog) obj.c).findViewById(R.id.txt_count_duration);
                    obj.e = (TextView) ((Dialog) obj.c).findViewById(R.id.txt_claim_title);
                    obj.f = (TextView) ((Dialog) obj.c).findViewById(R.id.txt_claim_desc);
                    TextView textView = (TextView) ((Dialog) obj.c).findViewById(R.id.txt_reward_ad);
                    TextView textView2 = (TextView) ((Dialog) obj.c).findViewById(R.id.txt_reward_no_ad);
                    textView.setText(activity.getString(R.string.credit_cost_format, pr.b(d)));
                    textView2.setText(activity.getString(R.string.credit_cost_format, pr.b(d2)));
                    obj.n(j);
                    ((Dialog) obj.c).findViewById(R.id.btn_cancel).setOnClickListener(new d4(3, (Object) obj));
                    Window window = ((Dialog) obj.c).getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        window.getAttributes().windowAnimations = R.style.CommonDialogAnimation;
                        nc0.b(window, 0.9f);
                    }
                    ((Dialog) obj.c).show();
                }
                handler.post(cxVar.t);
                return;
            }
            cxVar.j(i);
            si siVar = cxVar.e;
            if (siVar != null && siVar.isShowing()) {
                cxVar.a();
            }
        }
    }
}
