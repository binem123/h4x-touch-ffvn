package defpackage;

import android.database.sqlite.SQLiteException;
import androidx.room.a;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class ai0 {
    public static final String[] j = {"UPDATE", "DELETE", "INSERT"};
    public final String[] b;
    public final WorkDatabase_Impl c;
    public volatile j90 f;
    public final yh0 g;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public volatile boolean e = false;
    public final ga1 h = new ga1();
    public final a i = new a(this);
    public final HashMap a = new HashMap();

    public ai0(WorkDatabase_Impl workDatabase_Impl, HashMap hashMap, HashMap hashMap2, String... strArr) {
        this.c = workDatabase_Impl;
        this.g = new yh0(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap());
        int length = strArr.length;
        this.b = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.a.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) hashMap.get(strArr[i]);
            String[] strArr2 = this.b;
            if (str2 != null) {
                strArr2[i] = str2.toLowerCase(locale);
            } else {
                strArr2[i] = lowerCase;
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap hashMap3 = this.a;
                hashMap3.put(lowerCase3, hashMap3.get(lowerCase2));
            }
        }
    }

    public final boolean a() {
        if (this.c.isOpen()) {
            if (!this.e) {
                this.c.getOpenHelper().j();
            }
            if (!this.e) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(ei1 ei1Var, int i) {
        e90 e90Var = (e90) ei1Var;
        e90Var.c(yw1.l("INSERT OR IGNORE INTO room_table_modification_log VALUES(", i, ", 0)"));
        String str = this.b[i];
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = j[i2];
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            yw1.q(sb, str, "_", str2, "`");
            yw1.q(sb, " AFTER ", str2, " ON `", str);
            yw1.q(sb, "` BEGIN UPDATE ", "room_table_modification_log", " SET ", "invalidated");
            yw1.q(sb, " = 1", " WHERE ", "table_id", " = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            e90Var.c(sb.toString());
        }
    }

    public final void c(ei1 ei1Var) {
        if (((e90) ei1Var).a.inTransaction()) {
            return;
        }
        while (true) {
            try {
                Lock closeLock = this.c.getCloseLock();
                closeLock.lock();
                try {
                    int[] a = this.g.a();
                    if (a == null) {
                        closeLock.unlock();
                        return;
                    }
                    int length = a.length;
                    e90 e90Var = (e90) ei1Var;
                    e90Var.a();
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = a[i];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    String str = this.b[i];
                                    StringBuilder sb = new StringBuilder();
                                    String[] strArr = j;
                                    for (int i3 = 0; i3 < 3; i3++) {
                                        String str2 = strArr[i3];
                                        sb.setLength(0);
                                        sb.append("DROP TRIGGER IF EXISTS ");
                                        sb.append("`");
                                        sb.append("room_table_modification_trigger_");
                                        sb.append(str);
                                        sb.append("_");
                                        sb.append(str2);
                                        sb.append("`");
                                        ((e90) ei1Var).c(sb.toString());
                                    }
                                }
                            } else {
                                b(ei1Var, i);
                            }
                        } catch (Throwable th) {
                            e90Var.b();
                            throw th;
                        }
                    }
                    e90Var.f();
                    e90Var.b();
                    yh0 yh0Var = this.g;
                    synchronized (yh0Var) {
                        yh0Var.e = false;
                    }
                    closeLock.unlock();
                } catch (Throwable th2) {
                    closeLock.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException unused) {
                return;
            }
        }
    }
}
