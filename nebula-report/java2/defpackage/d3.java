package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.TouchDelegate;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.nebula.hnx.IGameState;
import com.nebula.hnx.activity.ImportMappingActivity;
import com.nebula.hnx.activity.fragment.a;
import com.nebula.hnx.activity.fragment.b;
import com.nebula.hnx.activity.fragment.c;
import com.nebula.hnx.activity.fragment.d;
import com.nebula.hnx.activity.service.MainForegroundService;
import com.nebula.hnx.adb.activation.AdbStarter;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.chromium.net.R;
import org.json.JSONObject;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class d3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d3(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x04af, code lost:
    
        if (r9 == 0) goto L230;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:230:0x0454. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [or] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String l;
        String str;
        int i;
        long j = 1000;
        int i2 = 5;
        int i3 = 4;
        int i4 = 7;
        Object obj = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        final int i5 = 1;
        final int i6 = 0;
        switch (this.a) {
            case 0:
                a aVar = (a) this.b;
                ya0 ya0Var = (ya0) this.c;
                aVar.n0 = null;
                if (aVar.n() && aVar.E != null) {
                    aVar.c0.c();
                    aVar.c0.setVisibility(8);
                    aVar.d0.setVisibility(8);
                    aVar.a0.setVisibility(0);
                    aVar.P();
                    int i7 = ya0Var.b;
                    String str2 = (String) ya0Var.d;
                    if (i7 > 0) {
                        TextView textView = aVar.X;
                        if (str2 != null) {
                            textView.setVisibility(0);
                            aVar.X.setText(str2);
                        } else {
                            textView.setVisibility(8);
                        }
                        aVar.Z.setVisibility(0);
                        aVar.Y.setVisibility(8);
                        TextView textView2 = aVar.W;
                        int i8 = ya0Var.b;
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3) {
                                    l = aVar.l(R.string.nebula_free);
                                } else {
                                    l = aVar.l(R.string.nebula_elite);
                                }
                            } else {
                                l = aVar.l(R.string.nebula_plus);
                            }
                        } else {
                            l = aVar.l(R.string.nebula_starter);
                        }
                        textView2.setText(l);
                        aVar.b0.setVisibility(0);
                        return;
                    }
                    aVar.W.setText(aVar.l(R.string.nebula_free));
                    aVar.X.setVisibility(8);
                    aVar.Z.setVisibility(8);
                    aVar.b0.setVisibility(8);
                    aVar.Y.setVisibility(0);
                    return;
                }
                return;
            case 1:
                j4 j4Var = (j4) this.b;
                Throwable th = (Throwable) this.c;
                b bVar = j4Var.a;
                if (bVar.n()) {
                    bVar.N(false);
                    Context J = bVar.J();
                    StringBuilder sb = new StringBuilder("Pairing error: ");
                    if (th != null) {
                        str = th.getMessage();
                    } else {
                        str = "unknown";
                    }
                    sb.append(str);
                    Toast.makeText(J, sb.toString(), 1).show();
                    return;
                }
                return;
            case 2:
                AdbStarter.lambda$post$5((AdbStarter.Callback) this.b, (AdbStarter.Result) this.c);
                return;
            case 3:
                ((d9) this.b).s((gg0) this.c);
                return;
            case 4:
                bb bbVar = (bb) this.b;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    bbVar.a();
                }
            case 5:
                ro roVar = (ro) this.b;
                roVar.a.a(new io((iz0) this.c, roVar));
                return;
            case 6:
                ((pr) this.b).h((ArrayList) this.c);
                return;
            case 7:
                pr prVar = (pr) this.b;
                Runnable runnable = (Runnable) this.c;
                try {
                    prVar.a("/credit/balance", null);
                } catch (Exception e) {
                    e.toString();
                }
                if (runnable != null) {
                    prVar.c.post(runnable);
                    return;
                }
                return;
            case 8:
                pr prVar2 = (pr) this.b;
                zw zwVar = (zw) this.c;
                prVar2.getClass();
                int i9 = 5;
                int i10 = 1;
                while (i10 <= 3) {
                    try {
                        JSONObject a = prVar2.a("/credit/wait/start", obj);
                        String optString = a.optString("result", "");
                        optString.getClass();
                        char c = 65535;
                        switch (optString.hashCode()) {
                            case -1375399816:
                                if (optString.equals("TOO_EARLY")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case 2524:
                                if (optString.equals("OK")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 2169487:
                                if (optString.equals("FULL")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 236517227:
                                if (optString.equals("COOLDOWN")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 1563061752:
                                if (optString.equals("NO_SESSION")) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case 2012901275:
                                if (optString.equals("DENIED")) {
                                    c = 5;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                i9 = 2;
                                break;
                            case 1:
                                i9 = 0;
                                break;
                            case 2:
                                i9 = 3;
                                break;
                            case 3:
                                i9 = 4;
                                break;
                            case 4:
                                i9 = 1;
                                break;
                            case 5:
                                i9 = 6;
                                break;
                            default:
                                i9 = 5;
                                break;
                        }
                        if (i9 == 0) {
                            obj = pr.g(a);
                            break;
                        }
                        i2 = i9;
                        i9 = i2;
                    } catch (Exception e2) {
                        e2.toString();
                        if (pr.e(e2) && i10 != 3) {
                            SystemClock.sleep(i10 * 1000);
                            i10++;
                            obj = obj;
                        }
                    }
                    prVar2.c.post(new c9(zwVar, i9, obj, 3));
                    return;
                    break;
                }
                prVar2.c.post(new c9(zwVar, i9, obj, 3));
                return;
            case 9:
                zw zwVar2 = (zw) this.b;
                kr krVar = (kr) this.c;
                int i11 = krVar.a;
                cx cxVar = zwVar2.a;
                Handler handler = cxVar.d;
                pr prVar3 = cxVar.b;
                int i12 = zwVar2.b;
                int i13 = cxVar.k;
                if (i12 == i13 && (i = cxVar.m) != 5) {
                    cxVar.p = false;
                    bx bxVar = cxVar.c;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 5) {
                                    cxVar.e();
                                    cxVar.j(i11);
                                    return;
                                }
                                cxVar.q = true;
                                if (cxVar.d() + 2000 <= 65000) {
                                    handler.postDelayed(new f4(cxVar.k, i3, cxVar), 2000L);
                                    return;
                                }
                                cxVar.e();
                                prVar3.b.execute(new d3(i4, prVar3, z4 ? 1 : 0));
                                cxVar.k(R.string.server_unavailable);
                                return;
                            }
                            if (cxVar.o) {
                                int i14 = cxVar.s;
                                if (i14 < 5) {
                                    cxVar.s = i14 + 1;
                                    handler.postDelayed(new f4(i13, i3, cxVar), 1000L);
                                    return;
                                } else {
                                    cxVar.e();
                                    prVar3.b.execute(new d3(i4, prVar3, z3 ? 1 : 0));
                                    cxVar.k(R.string.server_unavailable);
                                    return;
                                }
                            }
                            if (i != 3) {
                                cxVar.m = 3;
                                cxVar.r = SystemClock.elapsedRealtime();
                                p7 p7Var = cxVar.f;
                                if (p7Var != null) {
                                    String string = cxVar.a.getString(R.string.verifying_ad);
                                    if (p7Var.h()) {
                                        ((TextView) p7Var.d).setText("…");
                                        ((TextView) p7Var.e).setText(string);
                                    }
                                }
                            }
                            if (SystemClock.elapsedRealtime() - cxVar.r >= 10000) {
                                j = 3000;
                            }
                            if (cxVar.d() + j <= 65000) {
                                handler.postDelayed(new f4(cxVar.k, i3, cxVar), j);
                                return;
                            }
                            cxVar.e();
                            prVar3.b.execute(new d3(i4, prVar3, z2 ? 1 : 0));
                            cxVar.k(R.string.claim_verify_failed);
                            return;
                        }
                        cxVar.e();
                        if (cxVar.q) {
                            prVar3.b.execute(new d3(i4, prVar3, z ? 1 : 0));
                        }
                        cxVar.k(R.string.claim_session_expired);
                        return;
                    }
                    cxVar.e();
                    if (!cxVar.f()) {
                        bxVar.c(krVar.b);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ol1 ol1Var = (ol1) this.b;
                c9 c9Var = (c9) this.c;
                ol1Var.l();
                c9Var.run();
                return;
            case 11:
                ((ff2) this.c).accept((ck1) ((v71) this.b).b);
                return;
            case 12:
                l40 l40Var = (l40) this.b;
                String str3 = (String) this.c;
                m40 m40Var = l40Var.a;
                if (m40Var.l) {
                    m40Var.i.setText(m40.c(str3));
                    return;
                }
                return;
            case 13:
                c cVar = (c) this.b;
                View view = (View) this.c;
                if (cVar.n() && cVar.E != null) {
                    Rect rect = new Rect();
                    cVar.a0.getHitRect(rect);
                    int i15 = (int) (view.getResources().getDisplayMetrics().density * 12.0f);
                    rect.top -= i15;
                    rect.bottom += i15;
                    rect.left -= i15;
                    rect.right += i15;
                    view.setTouchDelegate(new TouchDelegate(rect, cVar.a0));
                    return;
                }
                return;
            case 14:
                String str4 = (String) this.b;
                Context context = (Context) this.c;
                gb0.c.remove(str4);
                if (gb0.a(context, str4)) {
                    gb0.e.add(str4);
                    return;
                }
                return;
            case 15:
                ((rb0) this.b).accept((u9) this.c);
                return;
            case 16:
                qb0 qb0Var = (qb0) this.b;
                String str5 = (String) this.c;
                qb0Var.Z = false;
                if (!qb0Var.X && qb0Var.a >= 7) {
                    Context J2 = qb0Var.J();
                    int i16 = qb0Var.W;
                    Intent launchIntentForPackage = J2.getPackageManager().getLaunchIntentForPackage(str5);
                    if (launchIntentForPackage == null) {
                        Toast.makeText(qb0Var.J(), R.string.game_space_launch_failed, 0).show();
                        return;
                    }
                    Intent intent = new Intent(J2, (Class<?>) MainForegroundService.class);
                    intent.putExtra("com.nebula.hnx.extra.PACKAGE_NAME", str5);
                    intent.putExtra("com.nebula.hnx.extra.GAME_MODE", i16);
                    J2.startForegroundService(intent);
                    J2.startActivity(launchIntentForPackage);
                    pr c2 = pr.c(J2);
                    synchronized (c2.l) {
                        c2.l.clear();
                    }
                    qb0Var.Y = true;
                    return;
                }
                return;
            case 17:
                final ImportMappingActivity importMappingActivity = (ImportMappingActivity) this.b;
                Handler handler2 = importMappingActivity.b;
                Uri uri = (Uri) this.c;
                int i17 = ImportMappingActivity.d;
                int i18 = 18;
                try {
                    InputStream openInputStream = importMappingActivity.getContentResolver().openInputStream(uri);
                    try {
                        if (openInputStream != null) {
                            StringBuilder sb2 = new StringBuilder();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openInputStream, StandardCharsets.UTF_8));
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine != null) {
                                    sb2.append(readLine);
                                } else {
                                    String sb3 = sb2.toString();
                                    openInputStream.close();
                                    try {
                                        JSONObject jSONObject = new JSONObject(sb3);
                                        handler2.post(new d3(i18, importMappingActivity, new ng0(importMappingActivity, jSONObject, jSONObject.optString("package", null))));
                                        return;
                                    } catch (Exception unused) {
                                        handler2.post(new d3(i18, importMappingActivity, new Runnable() { // from class: mg0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i19 = i5;
                                                ImportMappingActivity importMappingActivity2 = importMappingActivity;
                                                switch (i19) {
                                                    case 0:
                                                        int i20 = ImportMappingActivity.d;
                                                        Toast.makeText(importMappingActivity2, R.string.failed_read_file, 0).show();
                                                        importMappingActivity2.finish();
                                                        return;
                                                    default:
                                                        int i21 = ImportMappingActivity.d;
                                                        Toast.makeText(importMappingActivity2, R.string.invalid_file, 0).show();
                                                        importMappingActivity2.finish();
                                                        return;
                                                }
                                            }
                                        }));
                                        return;
                                    }
                                }
                            }
                        } else {
                            throw new IllegalStateException("stream null");
                        }
                    } finally {
                    }
                } catch (Exception unused2) {
                    handler2.post(new d3(i18, importMappingActivity, new Runnable() { // from class: mg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i19 = i6;
                            ImportMappingActivity importMappingActivity2 = importMappingActivity;
                            switch (i19) {
                                case 0:
                                    int i20 = ImportMappingActivity.d;
                                    Toast.makeText(importMappingActivity2, R.string.failed_read_file, 0).show();
                                    importMappingActivity2.finish();
                                    return;
                                default:
                                    int i21 = ImportMappingActivity.d;
                                    Toast.makeText(importMappingActivity2, R.string.invalid_file, 0).show();
                                    importMappingActivity2.finish();
                                    return;
                            }
                        }
                    }));
                    return;
                }
            case 18:
                ImportMappingActivity importMappingActivity2 = (ImportMappingActivity) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i19 = ImportMappingActivity.d;
                if (!importMappingActivity2.isFinishing() && !importMappingActivity2.isDestroyed()) {
                    runnable2.run();
                    return;
                }
                return;
            case 19:
                ((rp) this.b).accept((ck1) this.c);
                return;
            case 20:
                ii0 ii0Var = (ii0) this.b;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) this.c;
                bv bvVar = ii0Var.b;
                xj xjVar = ii0Var.a;
                bvVar.h(xjVar);
                try {
                    xjVar.a(eu.t(assetFileDescriptor, false));
                    return;
                } catch (IOException | UnsupportedOperationException e3) {
                    xjVar.b(new Exception("Retrieving result failed: " + e3.getMessage()));
                    return;
                } catch (wm0 e4) {
                    if (e4.getMessage() != null) {
                        xjVar.b(new Exception(e4.getMessage()));
                        return;
                    } else {
                        xjVar.b(new Exception());
                        return;
                    }
                }
            case 21:
                ((Context) this.b).unbindService((vi0) this.c);
                return;
            case 22:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.b;
                JobParameters jobParameters = (JobParameters) this.c;
                int i20 = JobInfoSchedulerService.a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 23:
                ArrayList arrayList = (ArrayList) this.b;
                ya0 ya0Var2 = (ya0) this.c;
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    try {
                        ((c3) obj2).a(ya0Var2);
                    } catch (Throwable unused3) {
                    }
                }
                return;
            case 24:
                ((c3) this.b).a((ya0) this.c);
                return;
            case 25:
                ((zm0) this.b).e((Exception) this.c);
                return;
            case 26:
                d dVar = (d) this.b;
                dVar.W.setText((String) this.c);
                dVar.W.animate().alpha(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            case 27:
                ((vq0) this.b).a.V.setText((String) this.c);
                return;
            case 28:
                gs0 gs0Var = (gs0) this.b;
                String str6 = (String) this.c;
                if (gs0Var.n()) {
                    gs0Var.O(false);
                    if (str6 == null) {
                        Toast.makeText(gs0Var.J(), R.string.successfully_exported_mapping, 0).show();
                        return;
                    } else {
                        Toast.makeText(gs0Var.J(), gs0Var.k().getString(R.string.failed_export_mapping, str6), 0).show();
                        return;
                    }
                }
                return;
            default:
                xy0 xy0Var = (xy0) this.b;
                String str7 = (String) this.c;
                synchronized (xy0Var) {
                    try {
                        xy0Var.i = null;
                        if (!xy0Var.f.isEmpty() || !xy0Var.g.isEmpty()) {
                            i5 = 0;
                        }
                        if (xy0Var.b && i5 != 0 && xy0Var.c != null && xy0Var.c.equals(str7)) {
                            xy0Var.b = false;
                            IGameState iGameState = xy0Var.d;
                            if (iGameState != null) {
                                try {
                                    iGameState.onGameClosed(str7);
                                } catch (RemoteException unused4) {
                                    xy0Var.d = null;
                                }
                            }
                        }
                    } finally {
                    }
                }
                return;
        }
    }
}
