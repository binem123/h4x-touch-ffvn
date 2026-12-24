package com.nebula.hnx.adb.activation.core;

import android.content.AttributionSource;
import android.content.IContentProvider;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class IContentProviderUtils {
    public static Bundle callCompat(IContentProvider iContentProvider, String str, String str2, String str3, String str4, Bundle bundle) throws RemoteException {
        if (Build.VERSION.SDK_INT >= 31) {
            return iContentProvider.call(new AttributionSource.Builder(OsUtils.getUid()).setPackageName(str).build(), str2, str3, str4, bundle);
        }
        return iContentProvider.call(str, (String) null, str2, str3, str4, bundle);
    }
}
