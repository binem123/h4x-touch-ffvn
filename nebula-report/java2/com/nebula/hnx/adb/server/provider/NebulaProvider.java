package com.nebula.hnx.adb.server.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.server.binder.BinderContainer;
import com.nebula.hnx.adb.server.service.NebulaUserService;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class NebulaProvider extends ContentProvider {
    public static final String EXTRA_BINDER = "com.nebula.hnx.extra.BINDER";
    public static final String METHOD_SEND_BINDER = "sendBinder";
    private static final String TAG = "NebulaProvider";

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        INebulaBinder iNebulaBinder;
        if (!METHOD_SEND_BINDER.equals(str)) {
            return null;
        }
        if (bundle == null) {
            return Bundle.EMPTY;
        }
        bundle.setClassLoader(BinderContainer.class.getClassLoader());
        BinderContainer binderContainer = (BinderContainer) bundle.getParcelable("com.nebula.hnx.extra.BINDER");
        if (binderContainer == null || (iNebulaBinder = binderContainer.binder) == null) {
            return Bundle.EMPTY;
        }
        NebulaUserService.onBinderReceived(iNebulaBinder);
        Binder.getCallingPid();
        Binder.getCallingUid();
        return Bundle.EMPTY;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
