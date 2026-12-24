package ads_mobile_sdk;

import android.content.Context;
import android.media.AudioManager;
import defpackage.dq;
import defpackage.h01;
import defpackage.w02;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class dp extends sv {
    public final Context l;
    public final fn m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(Context context, iz0 iz0Var, fn fnVar, defpackage.zq zqVar, w02 w02Var, jd3 jd3Var, i0 i0Var) {
        super(w02Var, zqVar, jd3Var, iz0Var, i0Var);
        context.getClass();
        iz0Var.getClass();
        fnVar.getClass();
        zqVar.getClass();
        w02Var.getClass();
        jd3Var.getClass();
        i0Var.getClass();
        this.l = context;
        this.m = fnVar;
    }

    @Override // defpackage.nh2
    public final d41 f() {
        return d41.p;
    }

    @Override // defpackage.nh2
    public final Object u(dq dqVar) {
        h01 h01Var;
        Double d;
        Double d2;
        double d3;
        AudioManager audioManager = (AudioManager) this.l.getSystemService(AudioManager.class);
        int streamVolume = audioManager.getStreamVolume(3);
        iz0 iz0Var = this.f;
        iz0Var.getClass();
        if (((Boolean) iz0Var.a("gads:normalized_device_volume:enabled", Boolean.FALSE, is.a)).booleanValue()) {
            int streamMinVolume = audioManager.getStreamMinVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMinVolume <= streamVolume && streamVolume <= streamMaxVolume) {
                if (streamMinVolume == streamMaxVolume) {
                    d3 = 1.0d;
                } else {
                    d3 = ((int) (((streamVolume - streamMinVolume) / (streamMaxVolume - streamMinVolume)) * 100.0d)) / 100.0d;
                }
                d2 = new Double(d3);
            } else {
                d2 = new Double(-2.0d);
            }
            h01Var = new h01(new Integer(streamMinVolume), new Integer(streamMaxVolume));
            d = d2;
        } else {
            h01Var = null;
            d = null;
        }
        int mode = audioManager.getMode();
        boolean isMusicActive = audioManager.isMusicActive();
        boolean isSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int ringerMode = audioManager.getRingerMode();
        int streamVolume2 = audioManager.getStreamVolume(2);
        fn fnVar = this.m;
        return new u21(new cp(mode, isMusicActive, isSpeakerphoneOn, streamVolume, h01Var, ringerMode, streamVolume2, fnVar.c, fnVar.d, d));
    }
}
