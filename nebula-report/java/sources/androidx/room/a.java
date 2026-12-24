package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.ai0;
import defpackage.ca1;
import defpackage.e90;
import defpackage.xq0;
import defpackage.zh0;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ ai0 a;

    public a(ai0 ai0Var) {
        this.a = ai0Var;
    }

    public final HashSet a() {
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = this.a.c.query(new xq0("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", null, 12, false));
        while (cursorQuery.moveToNext()) {
            try {
                hashSet.add(Integer.valueOf(cursorQuery.getInt(0)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        if (!hashSet.isEmpty()) {
            this.a.f.f();
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? A;
        Lock closeLock = this.a.c.getCloseLock();
        try {
            try {
                closeLock.lock();
                if (!this.a.a()) {
                    closeLock.unlock();
                    return;
                }
                if (!this.a.d.compareAndSet(true, false)) {
                    closeLock.unlock();
                    return;
                }
                if (this.a.c.inTransaction()) {
                    closeLock.unlock();
                    return;
                }
                WorkDatabase_Impl workDatabase_Impl = this.a.c;
                A = workDatabase_Impl.mWriteAheadLoggingEnabled;
                if (A != 0) {
                    try {
                        e90 e90Var = (e90) workDatabase_Impl.getOpenHelper().j();
                        e90Var.a();
                        try {
                            HashSet hashSetA = a();
                            try {
                                e90Var.f();
                                e90Var.b();
                                A = hashSetA;
                            } catch (Throwable th) {
                                th = th;
                                e90Var.b();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException | IllegalStateException unused) {
                    }
                } else {
                    A = a();
                }
            } catch (Throwable th3) {
                closeLock.unlock();
                throw th3;
            }
        } catch (SQLiteException | IllegalStateException unused2) {
            A = 0;
        }
        closeLock.unlock();
        if (A == 0 || A.isEmpty()) {
            return;
        }
        synchronized (this.a.h) {
            try {
                ca1 ca1Var = (ca1) this.a.h.iterator();
                if (ca1Var.hasNext()) {
                    ((zh0) ((Map.Entry) ca1Var.next()).getValue()).getClass();
                    throw null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
