package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class v00 {
    public static final Object j = new Object();
    public static volatile v00 k;
    public final ReentrantReadWriteLock a;
    public final ae b;
    public volatile int c;
    public final Handler d;
    public final r00 e;
    public final u00 f;
    public final j00 g;
    public final int h;
    public final nu i;

    public v00(q60 q60Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        u00 u00Var = (u00) q60Var.b;
        this.f = u00Var;
        int i = q60Var.a;
        this.h = i;
        this.i = (nu) q60Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new ae();
        this.g = new j00(9);
        r00 r00Var = new r00(this);
        this.e = r00Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                u00Var.a(new q00(r00Var));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static v00 a() {
        v00 v00Var;
        synchronized (j) {
            try {
                v00Var = k;
                if (!(v00Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v00Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.h == 1)) {
            cw1.t("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            r00 r00Var = this.e;
            v00 v00Var = r00Var.a;
            try {
                v00Var.f.a(new q00(r00Var));
            } catch (Throwable th) {
                v00Var.d(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new bk(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0097 A[Catch: all -> 0x0079, TryCatch #3 {all -> 0x0079, blocks: (B:35:0x0051, B:38:0x0056, B:40:0x005a, B:42:0x0067, B:49:0x0086, B:51:0x0090, B:53:0x0093, B:55:0x0097, B:57:0x00a7, B:58:0x00aa), top: B:109:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7 A[Catch: all -> 0x0079, TryCatch #3 {all -> 0x0079, blocks: (B:35:0x0051, B:38:0x0056, B:40:0x005a, B:42:0x0067, B:49:0x0086, B:51:0x0090, B:53:0x0093, B:55:0x0097, B:57:0x00a7, B:58:0x00aa), top: B:109:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fd  */
    public final CharSequence e(CharSequence charSequence, int i, int i2) throws Throwable {
        CharSequence charSequence2;
        Throwable th;
        int i3;
        int i4;
        do1[] do1VarArr;
        int i5;
        int spanStart;
        boolean z = false;
        ro1 ro1Var = null;
        if (!(b() == 1)) {
            cw1.t("Not initialized yet");
            return null;
        }
        if (i < 0) {
            cw1.h("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            cw1.h("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            cw1.h("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            cw1.h("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            cw1.h("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        id idVar = this.e.b;
        idVar.getClass();
        boolean z2 = charSequence instanceof rf1;
        if (z2) {
            ((rf1) charSequence).a();
        }
        if (z2) {
            ro1Var = new ro1((Spannable) charSequence);
            if (ro1Var != null) {
                for (do1 do1Var : do1VarArr) {
                    spanStart = ro1Var.b.getSpanStart(do1Var);
                    int spanEnd = ro1Var.b.getSpanEnd(do1Var);
                    if (spanStart != i2) {
                        ro1Var.removeSpan(do1Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((rf1) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    ro1Var = new ro1((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((rf1) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, do1.class) <= i2) {
                ro1Var = new ro1();
                ro1Var.a = false;
                ro1Var.b = new SpannableString(charSequence);
            }
            if (ro1Var != null && (do1VarArr = (do1[]) ro1Var.b.getSpans(i, i2, do1.class)) != null && do1VarArr.length > 0) {
                while (i5 < r2) {
                    spanStart = ro1Var.b.getSpanStart(do1Var);
                    int spanEnd2 = ro1Var.b.getSpanEnd(do1Var);
                    if (spanStart != i2) {
                        ro1Var.removeSpan(do1Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4 || i3 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        ro1 ro1Var2 = (ro1) idVar.I(charSequence2, i3, i4, Integer.MAX_VALUE, false, new bc(ro1Var, (j00) idVar.b, 18, z));
                        if (ro1Var2 != null) {
                            Spannable spannable = ro1Var2.b;
                            if (z2) {
                                ((rf1) charSequence2).b();
                            }
                            return spannable;
                        }
                        if (!z2) {
                            return charSequence2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        if (!z2) {
                            throw th;
                        }
                        ((rf1) charSequence2).b();
                        throw th;
                    }
                } catch (Throwable th4) {
                    charSequence2 = charSequence;
                    th = th4;
                }
            }
            ((rf1) charSequence2).b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((rf1) charSequence2).b();
        throw th;
    }

    public final void f(t00 t00Var) {
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new bk(Arrays.asList(t00Var), this.c, (Throwable) null));
            } else {
                this.b.add(t00Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
