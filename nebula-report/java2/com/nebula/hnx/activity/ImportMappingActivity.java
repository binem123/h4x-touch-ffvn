package com.nebula.hnx.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import defpackage.d3;
import defpackage.id;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class ImportMappingActivity extends Activity {
    public static final /* synthetic */ int d = 0;
    public final ExecutorService a = Executors.newSingleThreadExecutor();
    public final Handler b = new Handler(Looper.getMainLooper());
    public id c;

    @Override // android.app.Activity
    public final void onBackPressed() {
        Dialog dialog;
        id idVar = this.c;
        if (idVar != null && (dialog = (Dialog) idVar.b) != null && dialog.isShowing()) {
            this.c.u();
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri uri;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            uri = intent.getData();
        } else {
            uri = null;
        }
        if (uri == null) {
            finish();
        } else {
            this.a.execute(new d3(17, this, uri));
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Dialog dialog;
        super.onDestroy();
        id idVar = this.c;
        if (idVar != null && (dialog = (Dialog) idVar.b) != null && dialog.isShowing()) {
            this.c.u();
        }
        this.a.shutdownNow();
    }
}
