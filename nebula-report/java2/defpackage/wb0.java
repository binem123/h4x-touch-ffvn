package defpackage;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import java.util.Locale;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class wb0 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ rc0 d;

    public wb0(bc bcVar, View view, View view2, TextView textView, rc0 rc0Var) {
        this.a = view;
        this.b = view2;
        this.c = textView;
        this.d = rc0Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int min;
        if (z) {
            int i2 = cn0.m;
            int i3 = 0;
            if (i2 < 0) {
                min = 0;
            } else {
                min = Math.min(i2, 3);
            }
            if (min == 0) {
                i3 = 50;
            }
            if (i < i3) {
                seekBar.setProgress(i3);
                i = i3;
            }
        }
        View view = this.a;
        View view2 = this.b;
        TextView textView = this.c;
        float f = i;
        float f2 = f / 100.0f;
        view.setAlpha(f2);
        view2.setAlpha(f2);
        textView.setText(String.format(Locale.US, "%.1f", Float.valueOf(f)));
        ((yq0) this.d.b).a(f2);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
