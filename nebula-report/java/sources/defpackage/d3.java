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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d3(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [or] */
    @Override // java.lang.Runnable
    public final void run() {
        String strL;
        int i;
        int i2 = 4;
        int i3 = 7;
        Object objG = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        final int i4 = 1;
        final int i5 = 0;
        switch (this.a) {
            case 0:
                a aVar = (a) this.b;
                ya0 ya0Var = (ya0) this.c;
                aVar.n0 = null;
                if (!aVar.n() || aVar.E == null) {
                    return;
                }
                aVar.c0.c();
                aVar.c0.setVisibility(8);
                aVar.d0.setVisibility(8);
                aVar.a0.setVisibility(0);
                aVar.P();
                int i6 = ya0Var.b;
                String str = (String) ya0Var.d;
                if (i6 <= 0) {
                    aVar.W.setText(aVar.l(R.string.nebula_free));
                    aVar.X.setVisibility(8);
                    aVar.Z.setVisibility(8);
                    aVar.b0.setVisibility(8);
                    aVar.Y.setVisibility(0);
                    return;
                }
                TextView textView = aVar.X;
                if (str != null) {
                    textView.setVisibility(0);
                    aVar.X.setText(str);
                } else {
                    textView.setVisibility(8);
                }
                aVar.Z.setVisibility(0);
                aVar.Y.setVisibility(8);
                TextView textView2 = aVar.W;
                int i7 = ya0Var.b;
                if (i7 == 1) {
                    strL = aVar.l(R.string.nebula_starter);
                } else if (i7 != 2) {
                    strL = i7 != 3 ? aVar.l(R.string.nebula_free) : aVar.l(R.string.nebula_elite);
                } else {
                    strL = aVar.l(R.string.nebula_plus);
                }
                textView2.setText(strL);
                aVar.b0.setVisibility(0);
                return;
            case 1:
                j4 j4Var = (j4) this.b;
                Throwable th = (Throwable) this.c;
                b bVar = j4Var.a;
                if (bVar.n()) {
                    bVar.N(false);
                    Context contextJ = bVar.J();
                    StringBuilder sb = new StringBuilder("Pairing error: ");
                    sb.append(th != null ? th.getMessage() : "unknown");
                    Toast.makeText(contextJ, sb.toString(), 1).show();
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
                    break;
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
                int i8 = 5;
                int i9 = 1;
                while (i9 <= 3) {
                    try {
                        JSONObject jSONObjectA = prVar2.a("/credit/wait/start", objG);
                        String strOptString = jSONObjectA.optString("result", "");
                        strOptString.getClass();
                        switch (strOptString) {
                            case "TOO_EARLY":
                                i8 = 2;
                                break;
                            case "OK":
                                i8 = 0;
                                break;
                            case "FULL":
                                i8 = 3;
                                break;
                            case "COOLDOWN":
                                i8 = 4;
                                break;
                            case "NO_SESSION":
                                i8 = 1;
                                break;
                            case "DENIED":
                                i8 = 6;
                                break;
                            default:
                                i8 = 5;
                                break;
                        }
                        i8 = (i8 == 0 && (objG = pr.g(jSONObjectA)) == 0) ? 5 : i8;
                    } catch (Exception e2) {
                        e2.toString();
                        if (pr.e(e2) && i9 != 3) {
                            SystemClock.sleep(((long) i9) * 1000);
                            i9++;
                            objG = objG;
                        }
                    }
                    prVar2.c.post(new c9(zwVar, i8, objG, 3));
                    return;
                }
                prVar2.c.post(new c9(zwVar, i8, objG, 3));
                return;
            case 9:
                zw zwVar2 = (zw) this.b;
                kr krVar = (kr) this.c;
                int i10 = krVar.a;
                cx cxVar = zwVar2.a;
                Handler handler = cxVar.d;
                pr prVar3 = cxVar.b;
                int i11 = zwVar2.b;
                int i12 = cxVar.k;
                if (i11 != i12 || (i = cxVar.m) == 5) {
                    return;
                }
                cxVar.p = false;
                bx bxVar = cxVar.c;
                if (i10 == 0) {
                    cxVar.e();
                    if (cxVar.f()) {
                        return;
                    }
                    bxVar.c(krVar.b);
                    return;
                }
                if (i10 == 1) {
                    cxVar.e();
                    if (cxVar.q) {
                        prVar3.b.execute(new d3(i3, prVar3, z ? 1 : 0));
                    }
                    cxVar.k(R.string.claim_session_expired);
                    return;
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        cxVar.e();
                        cxVar.j(i10);
                        return;
                    }
                    cxVar.q = true;
                    if (cxVar.d() + 2000 <= 65000) {
                        handler.postDelayed(new f4(cxVar.k, i2, cxVar), 2000L);
                        return;
                    }
                    cxVar.e();
                    prVar3.b.execute(new d3(i3, prVar3, z4 ? 1 : 0));
                    cxVar.k(R.string.server_unavailable);
                    return;
                }
                if (cxVar.o) {
                    int i13 = cxVar.s;
                    if (i13 < 5) {
                        cxVar.s = i13 + 1;
                        handler.postDelayed(new f4(i12, i2, cxVar), 1000L);
                        return;
                    } else {
                        cxVar.e();
                        prVar3.b.execute(new d3(i3, prVar3, z3 ? 1 : 0));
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
                long j = SystemClock.elapsedRealtime() - cxVar.r >= 10000 ? 3000L : 1000L;
                if (cxVar.d() + j <= 65000) {
                    handler.postDelayed(new f4(cxVar.k, i2, cxVar), j);
                    return;
                }
                cxVar.e();
                prVar3.b.execute(new d3(i3, prVar3, z2 ? 1 : 0));
                cxVar.k(R.string.claim_verify_failed);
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
                String str2 = (String) this.c;
                m40 m40Var = l40Var.a;
                if (m40Var.l) {
                    m40Var.i.setText(m40.c(str2));
                    return;
                }
                return;
            case 13:
                c cVar = (c) this.b;
                View view = (View) this.c;
                if (!cVar.n() || cVar.E == null) {
                    return;
                }
                Rect rect = new Rect();
                cVar.a0.getHitRect(rect);
                int i14 = (int) (view.getResources().getDisplayMetrics().density * 12.0f);
                rect.top -= i14;
                rect.bottom += i14;
                rect.left -= i14;
                rect.right += i14;
                view.setTouchDelegate(new TouchDelegate(rect, cVar.a0));
                return;
            case 14:
                String str3 = (String) this.b;
                Context context = (Context) this.c;
                gb0.c.remove(str3);
                if (gb0.a(context, str3)) {
                    gb0.e.add(str3);
                    return;
                }
                return;
            case 15:
                ((rb0) this.b).accept((u9) this.c);
                return;
            case 16:
                qb0 qb0Var = (qb0) this.b;
                String str4 = (String) this.c;
                qb0Var.Z = false;
                if (qb0Var.X || qb0Var.a < 7) {
                    return;
                }
                Context contextJ2 = qb0Var.J();
                int i15 = qb0Var.W;
                Intent launchIntentForPackage = contextJ2.getPackageManager().getLaunchIntentForPackage(str4);
                if (launchIntentForPackage == null) {
                    Toast.makeText(qb0Var.J(), R.string.game_space_launch_failed, 0).show();
                    return;
                }
                Intent intent = new Intent(contextJ2, (Class<?>) MainForegroundService.class);
                intent.putExtra("com.nebula.hnx.extra.PACKAGE_NAME", str4);
                intent.putExtra("com.nebula.hnx.extra.GAME_MODE", i15);
                contextJ2.startForegroundService(intent);
                contextJ2.startActivity(launchIntentForPackage);
                pr prVarC = pr.c(contextJ2);
                synchronized (prVarC.l) {
                    prVarC.l.clear();
                    break;
                }
                qb0Var.Y = true;
                return;
            case 17:
                final ImportMappingActivity importMappingActivity = (ImportMappingActivity) this.b;
                Handler handler2 = importMappingActivity.b;
                Uri uri = (Uri) this.c;
                int i16 = ImportMappingActivity.d;
                int i17 = 18;
                try {
                    InputStream inputStreamOpenInputStream = importMappingActivity.getContentResolver().openInputStream(uri);
                    try {
                        if (inputStreamOpenInputStream == null) {
                            throw new IllegalStateException("stream null");
                        }
                        StringBuilder sb2 = new StringBuilder();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, StandardCharsets.UTF_8));
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                String string2 = sb2.toString();
                                inputStreamOpenInputStream.close();
                                try {
                                    JSONObject jSONObject = new JSONObject(string2);
                                    handler2.post(new d3(i17, importMappingActivity, new ng0(importMappingActivity, jSONObject, jSONObject.optString("package", null))));
                                    return;
                                } catch (Exception unused) {
                                    handler2.post(new d3(i17, importMappingActivity, new Runnable() { // from class: mg0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i18 = i4;
                                            ImportMappingActivity importMappingActivity2 = importMappingActivity;
                                            switch (i18) {
                                                case 0:
                                                    int i19 = ImportMappingActivity.d;
                                                    Toast.makeText(importMappingActivity2, R.string.failed_read_file, 0).show();
                                                    importMappingActivity2.finish();
                                                    break;
                                                default:
                                                    int i20 = ImportMappingActivity.d;
                                                    Toast.makeText(importMappingActivity2, R.string.invalid_file, 0).show();
                                                    importMappingActivity2.finish();
                                                    break;
                                            }
                                        }
                                    }));
                                    return;
                                }
                            }
                            sb2.append(line);
                        }
                    } catch (Throwable th2) {
                        if (inputStreamOpenInputStream == null) {
                            throw th2;
                        }
                        try {
                            inputStreamOpenInputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Exception unused2) {
                    handler2.post(new d3(i17, importMappingActivity, new Runnable() { // from class: mg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i18 = i5;
                            ImportMappingActivity importMappingActivity2 = importMappingActivity;
                            switch (i18) {
                                case 0:
                                    int i19 = ImportMappingActivity.d;
                                    Toast.makeText(importMappingActivity2, R.string.failed_read_file, 0).show();
                                    importMappingActivity2.finish();
                                    break;
                                default:
                                    int i20 = ImportMappingActivity.d;
                                    Toast.makeText(importMappingActivity2, R.string.invalid_file, 0).show();
                                    importMappingActivity2.finish();
                                    break;
                            }
                        }
                    }));
                    return;
                }
                break;
            case 18:
                ImportMappingActivity importMappingActivity2 = (ImportMappingActivity) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i18 = ImportMappingActivity.d;
                if (importMappingActivity2.isFinishing() || importMappingActivity2.isDestroyed()) {
                    return;
                }
                runnable2.run();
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
                    xjVar.b(new qi0("Retrieving result failed: " + e3.getMessage()));
                    return;
                } catch (wm0 e4) {
                    if (e4.getMessage() != null) {
                        xjVar.b(new r20(e4.getMessage()));
                        return;
                    } else {
                        xjVar.b(new r20());
                        return;
                    }
                }
            case 21:
                ((Context) this.b).unbindService((vi0) this.c);
                return;
            case 22:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.b;
                JobParameters jobParameters = (JobParameters) this.c;
                int i19 = JobInfoSchedulerService.a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 23:
                ArrayList arrayList = (ArrayList) this.b;
                ya0 ya0Var2 = (ya0) this.c;
                int size = arrayList.size();
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    ((c3) obj).a(ya0Var2);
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
                String str5 = (String) this.c;
                if (gs0Var.n()) {
                    gs0Var.O(false);
                    if (str5 == null) {
                        Toast.makeText(gs0Var.J(), R.string.successfully_exported_mapping, 0).show();
                        return;
                    } else {
                        Toast.makeText(gs0Var.J(), gs0Var.k().getString(R.string.failed_export_mapping, str5), 0).show();
                        return;
                    }
                }
                return;
            default:
                xy0 xy0Var = (xy0) this.b;
                String str6 = (String) this.c;
                synchronized (xy0Var) {
                    try {
                        xy0Var.i = null;
                        if (!xy0Var.f.isEmpty() || !xy0Var.g.isEmpty()) {
                            i4 = 0;
                        }
                        if (xy0Var.b && i4 != 0 && xy0Var.c != null && xy0Var.c.equals(str6)) {
                            xy0Var.b = false;
                            IGameState iGameState = xy0Var.d;
                            if (iGameState != null) {
                                try {
                                    iGameState.onGameClosed(str6);
                                } catch (RemoteException unused3) {
                                    xy0Var.d = null;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }
}
