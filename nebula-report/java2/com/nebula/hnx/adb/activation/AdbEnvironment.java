package com.nebula.hnx.adb.activation;

import android.os.SystemProperties;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class AdbEnvironment {
    private static final String[] PROC_NET_TCP = {"/proc/net/tcp", "/proc/net/tcp6"};
    private static final String STATE_LISTEN = "0A";

    private AdbEnvironment() {
    }

    public static int getAdbTcpPort() {
        int readIntProperty = readIntProperty("service.adb.tcp.port");
        if (readIntProperty <= 0) {
            readIntProperty = readIntProperty("persist.adb.tcp.port");
        }
        if (readIntProperty <= 0 && !isTlsSupported()) {
            int tcpPort = NebulaPreferences.getTcpPort();
            if (!Boolean.FALSE.equals(isListening(tcpPort))) {
                return tcpPort;
            }
        }
        return readIntProperty;
    }

    public static Boolean isListening(int i) {
        String format = String.format(Locale.ROOT, ":%04X", Integer.valueOf(i));
        String[] strArr = PROC_NET_TCP;
        int length = strArr.length;
        int i2 = 0;
        boolean z = false;
        while (i2 < length) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(strArr[i2]));
                z = true;
                try {
                    bufferedReader.readLine();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            String[] split = readLine.trim().split("\\s+");
                            if (split.length > 3 && split[1].endsWith(format) && STATE_LISTEN.equals(split[3])) {
                                Boolean bool = Boolean.TRUE;
                                bufferedReader.close();
                                return bool;
                            }
                        } else {
                            bufferedReader.close();
                            break;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException | SecurityException unused) {
            }
        }
        if (z) {
            return Boolean.FALSE;
        }
        return null;
        i2++;
    }

    public static boolean isTlsSupported() {
        return true;
    }

    private static int readIntProperty(String str) {
        try {
            return SystemProperties.getInt(str, -1);
        } catch (Throwable unused) {
            return -1;
        }
    }
}
