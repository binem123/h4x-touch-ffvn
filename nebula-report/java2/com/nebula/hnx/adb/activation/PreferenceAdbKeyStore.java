package com.nebula.hnx.adb.activation;

import android.content.SharedPreferences;
import android.util.Base64;
import defpackage.wl;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceAdbKeyStore implements AdbKeyStore {
    private final SharedPreferences preference;
    private final String preferenceKey;

    public PreferenceAdbKeyStore(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.preference = sharedPreferences;
        this.preferenceKey = "adbkey";
    }

    @Override // com.nebula.hnx.adb.activation.AdbKeyStore
    public byte[] get() {
        if (this.preference.contains(this.preferenceKey)) {
            return Base64.decode(this.preference.getString(this.preferenceKey, null), 2);
        }
        return null;
    }

    @Override // com.nebula.hnx.adb.activation.AdbKeyStore
    public void put(byte[] bArr) {
        bArr.getClass();
        SharedPreferences.Editor editorEdit = this.preference.edit();
        String str = this.preferenceKey;
        byte[] bArrEncode = Base64.encode(bArr, 2);
        bArrEncode.getClass();
        editorEdit.putString(str, new String(bArrEncode, wl.a));
        editorEdit.apply();
    }
}
