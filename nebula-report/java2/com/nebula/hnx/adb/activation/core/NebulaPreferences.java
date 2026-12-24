package com.nebula.hnx.adb.activation.core;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class NebulaPreferences {
    public static final int DEFAULT_TCP_PORT = 5555;
    public static final String KEY_TCP_PORT = "tcp_port";
    public static final String NAME = "settings";
    private static SharedPreferences sPreferences;

    public static SharedPreferences getPreferences() {
        return sPreferences;
    }

    private static Context getSettingsStorageContext(Context context) {
        return new ContextWrapper(context.createDeviceProtectedStorageContext()) { // from class: com.nebula.hnx.adb.activation.core.NebulaPreferences.1
            @Override // android.content.ContextWrapper, android.content.Context
            public SharedPreferences getSharedPreferences(String str, int i) {
                try {
                    return super.getSharedPreferences(str, i);
                } catch (IllegalStateException unused) {
                    return new EmptySharedPreferencesImpl();
                }
            }
        };
    }

    public static int getTcpPort() {
        SharedPreferences sharedPreferences = sPreferences;
        if (sharedPreferences == null) {
            return DEFAULT_TCP_PORT;
        }
        return sharedPreferences.getInt(KEY_TCP_PORT, DEFAULT_TCP_PORT);
    }

    public static void initialize(Context context) {
        if (sPreferences == null) {
            sPreferences = getSettingsStorageContext(context).getSharedPreferences(NAME, 0);
        }
    }

    public static void setTcpPort(int i) {
        SharedPreferences sharedPreferences = sPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt(KEY_TCP_PORT, i).apply();
        }
    }
}
