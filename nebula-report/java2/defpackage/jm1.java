package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.nebula.hnx.activity.service.MainForegroundService;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class jm1 {
    public final WindowManager a;
    public final View b;
    public final gm1 c;
    public final nj1 d;
    public final TextView e;
    public final RecyclerView f;
    public final View g;
    public boolean h;
    public boolean i;
    public final Context j;

    public jm1(final MainForegroundService mainForegroundService, gm1 gm1Var, final zb1 zb1Var, final boolean z, id idVar) {
        WindowManager windowManager = (WindowManager) mainForegroundService.getSystemService("window");
        this.a = windowManager;
        this.j = mainForegroundService;
        this.c = gm1Var;
        this.h = gm1Var.f;
        this.i = gm1Var.e;
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService, R.style.Theme_NebulaX)).inflate(R.layout.overlay_settings_trigger, (ViewGroup) null);
        this.b = viewInflate;
        boolean z2 = (zb1Var == null || z) ? false : true;
        this.e = (TextView) viewInflate.findViewById(R.id.title_target_count);
        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(R.id.switch_block_touch);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.recycler_targets);
        this.f = recyclerView;
        this.g = viewInflate.findViewById(R.id.label_empty_targets);
        View viewFindViewById = viewInflate.findViewById(R.id.layout_trigger_sensitivity);
        final RadioButton radioButton = (RadioButton) viewInflate.findViewById(R.id.radio_triggers_sensitivity);
        final RadioButton radioButton2 = (RadioButton) viewInflate.findViewById(R.id.radio_hide_sensitivity_triggers);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.btn_add_target);
        View view = (View) radioButton.getParent();
        View view2 = (View) radioButton2.getParent();
        if (!z2) {
            this.i = false;
        }
        ((TextView) viewInflate.findViewById(R.id.label_edit_selected)).setText(mainForegroundService.getString(R.string.konfigurasi_trigger) + gm1Var.a);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.btn_close);
        switchCompat.setChecked(this.h);
        switchCompat.setOnCheckedChangeListener(new n50(1, this, viewFindViewById));
        viewFindViewById.setVisibility(this.h ? 8 : 0);
        radioButton.setEnabled(z2);
        radioButton.setChecked(this.i && z2);
        radioButton2.setEnabled(z2);
        radioButton2.setChecked(z2 && zb1Var.h);
        view.setOnClickListener(new View.OnClickListener() { // from class: hm1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                boolean z3 = z;
                Context context = mainForegroundService;
                if (z3) {
                    Toast.makeText(context, R.string.sensitivity_global_not_supported, 0).show();
                } else {
                    if (zb1Var == null) {
                        Toast.makeText(context, R.string.sensitivity_zone_not_found, 0).show();
                        return;
                    }
                    RadioButton radioButton3 = radioButton;
                    radioButton3.setChecked(!radioButton3.isChecked());
                    this.a.i = radioButton3.isChecked();
                }
            }
        });
        view2.setOnClickListener(new View.OnClickListener() { // from class: im1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                boolean z3 = z;
                Context context = mainForegroundService;
                if (z3) {
                    Toast.makeText(context, R.string.sensitivity_global_not_supported, 0).show();
                    return;
                }
                zb1 zb1Var2 = zb1Var;
                if (zb1Var2 == null) {
                    Toast.makeText(context, R.string.sensitivity_zone_not_found, 0).show();
                    return;
                }
                RadioButton radioButton3 = radioButton2;
                radioButton3.setChecked(!radioButton3.isChecked());
                zb1Var2.h = radioButton3.isChecked();
            }
        });
        linearLayout.setOnClickListener(new y61(this, gm1Var, idVar, mainForegroundService));
        nj1 nj1Var = new nj1(gm1Var.g, new va1(this, idVar, gm1Var));
        this.d = nj1Var;
        recyclerView.setLayoutManager(new LinearLayoutManager(mainForegroundService));
        recyclerView.setAdapter(nj1Var);
        a();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(viewInflate, layoutParams);
        linearLayout2.setOnClickListener(new sa0(4, this, gm1Var, idVar));
    }

    public final void a() {
        String string = this.j.getString(R.string.total_target_d);
        gm1 gm1Var = this.c;
        this.e.setText(String.format(string, Integer.valueOf(gm1Var.g.size())));
        boolean zIsEmpty = gm1Var.g.isEmpty();
        this.g.setVisibility(zIsEmpty ? 0 : 8);
        this.f.setVisibility(zIsEmpty ? 8 : 0);
    }
}
