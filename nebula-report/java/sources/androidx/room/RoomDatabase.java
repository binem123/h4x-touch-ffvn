package androidx.room;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import defpackage.ai0;
import defpackage.cu;
import defpackage.cw1;
import defpackage.d90;
import defpackage.e90;
import defpackage.ei1;
import defpackage.fu1;
import defpackage.gi1;
import defpackage.hi1;
import defpackage.ii1;
import defpackage.j90;
import defpackage.pl1;
import defpackage.xq0;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;

    @Deprecated
    protected List<fu1> mCallbacks;

    @Deprecated
    protected volatile ei1 mDatabase;
    private gi1 mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = new ConcurrentHashMap();
    private final ai0 mInvalidationTracker = createInvalidationTracker();

    private static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && isMainThread()) {
            cw1.t("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inTransaction() || this.mSuspendingTransactionId.get() == null) {
            return;
        }
        cw1.t("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        ei1 ei1VarJ = this.mOpenHelper.j();
        this.mInvalidationTracker.c(ei1VarJ);
        ((e90) ei1VarJ).a();
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            try {
                writeLock.lock();
                this.mInvalidationTracker.getClass();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public ii1 compileStatement(String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return new j90(((e90) this.mOpenHelper.j()).a.compileStatement(str));
    }

    public abstract ai0 createInvalidationTracker();

    public abstract gi1 createOpenHelper(cu cuVar);

    @Deprecated
    public void endTransaction() {
        ((e90) this.mOpenHelper.j()).b();
        if (inTransaction()) {
            return;
        }
        ai0 ai0Var = this.mInvalidationTracker;
        if (ai0Var.d.compareAndSet(false, true)) {
            ai0Var.c.getQueryExecutor().execute(ai0Var.i);
        }
    }

    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    public ai0 getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public gi1 getOpenHelper() {
        return this.mOpenHelper;
    }

    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    public boolean inTransaction() {
        return ((e90) this.mOpenHelper.j()).a.inTransaction();
    }

    public void init(cu cuVar) {
        gi1 gi1VarCreateOpenHelper = createOpenHelper(cuVar);
        this.mOpenHelper = gi1VarCreateOpenHelper;
        boolean z = cuVar.g == 3;
        gi1VarCreateOpenHelper.setWriteAheadLoggingEnabled(z);
        this.mCallbacks = cuVar.e;
        this.mQueryExecutor = cuVar.h;
        this.mTransactionExecutor = new pl1(cuVar.i);
        this.mAllowMainThreadQueries = cuVar.f;
        this.mWriteAheadLoggingEnabled = z;
    }

    public void internalInitInvalidationTracker(ei1 ei1Var) {
        ai0 ai0Var = this.mInvalidationTracker;
        synchronized (ai0Var) {
            try {
                if (ai0Var.e) {
                    return;
                }
                e90 e90Var = (e90) ei1Var;
                e90Var.c("PRAGMA temp_store = MEMORY;");
                e90Var.c("PRAGMA recursive_triggers='ON';");
                e90Var.c("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                ai0Var.c(e90Var);
                ai0Var.f = new j90(e90Var.a.compileStatement("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 "));
                ai0Var.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isOpen() {
        ei1 ei1Var = this.mDatabase;
        return ei1Var != null && ((e90) ei1Var).a.isOpen();
    }

    public Cursor query(hi1 hi1Var, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        gi1 gi1Var = this.mOpenHelper;
        return cancellationSignal != null ? ((e90) gi1Var.j()).a.rawQueryWithFactory(new d90(hi1Var, 1), hi1Var.a(), e90.b, null, cancellationSignal) : ((e90) gi1Var.j()).d(hi1Var);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V vCall = callable.call();
                setTransactionSuccessful();
                endTransaction();
                return vCall;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        ((e90) this.mOpenHelper.j()).f();
    }

    public void runInTransaction(Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public Cursor query(hi1 hi1Var) {
        return query(hi1Var, (CancellationSignal) null);
    }

    public Cursor query(String str, Object[] objArr) {
        return ((e90) this.mOpenHelper.j()).d(new xq0(str, objArr, 12, false));
    }
}
