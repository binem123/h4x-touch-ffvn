package com.nebula.hnx.adb.activation;

import android.os.SystemProperties;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class AdbEnvironment {
    private static final String[] PROC_NET_TCP = {"/proc/net/tcp", "/proc/net/tcp6"};
    private static final String STATE_LISTEN = "0A";

    private AdbEnvironment() {
    }

    public static int getAdbTcpPort() {
        int intProperty = readIntProperty("service.adb.tcp.port");
        if (intProperty <= 0) {
            intProperty = readIntProperty("persist.adb.tcp.port");
        }
        if (intProperty <= 0 && !isTlsSupported()) {
            int tcpPort = NebulaPreferences.getTcpPort();
            if (!Boolean.FALSE.equals(isListening(tcpPort))) {
                return tcpPort;
            }
        }
        return intProperty;
    }

    public static Boolean isListening(int i) {
        String str = String.format(Locale.ROOT, ":%04X", Integer.valueOf(i));
        boolean z = false;
        for (String str2 : PROC_NET_TCP) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(str2));
                z = true;
                try {
                    bufferedReader.readLine();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            break;
                        }
                        String[] strArrSplit = line.trim().split("\\s+");
                        if (strArrSplit.length > 3 && strArrSplit[1].endsWith(str) && STATE_LISTEN.equals(strArrSplit[3])) {
                            Boolean bool = Boolean.TRUE;
                            bufferedReader.close();
                            return bool;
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
