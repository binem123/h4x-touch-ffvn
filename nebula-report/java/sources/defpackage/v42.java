package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v42 extends v92 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    private static final ConcurrentMap<Class<?>, Object> parserOrInstanceMap = new ConcurrentHashMap();
    public l12 b;
    private int memoizedSerializedSize;

    public v42() {
        this.a = 0;
        this.memoizedSerializedSize = -1;
        this.b = l12.f;
    }

    public static v42 c(Class cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = parserOrInstanceMap;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (obj == null) {
            try {
                obj = (v42) ((v42) m72.a.allocateInstance(cls)).d(6);
                if (obj == null) {
                    throw new IllegalStateException();
                }
                concurrentMap.put(cls, obj);
            } catch (InstantiationException e2) {
                throw new IllegalStateException(e2);
            }
        }
        return obj instanceof v42 ? (v42) obj : ((x32) obj).a;
    }

    public static Object e(Method method, v42 v42Var, Object... objArr) {
        try {
            return method.invoke(v42Var, objArr);
        } catch (IllegalAccessException e) {
            cw1.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            cw1.p("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void g(Class cls, v42 v42Var) {
        v42Var.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
        parserOrInstanceMap.put(cls, v42Var);
    }

    public static final boolean h(v42 v42Var) {
        Object objD = v42Var.d(1);
        if (objD != null) {
            if (objD instanceof Byte) {
                byte bByteValue = ((Byte) objD).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            ye2 ye2Var = ye2.b;
            ye2Var.getClass();
            boolean zA = ye2Var.a(v42Var.getClass()).a(v42Var);
            v42Var.d(2);
            return zA;
        }
        return true;
    }

    public static x32 j(Class cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = parserOrInstanceMap;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            c(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            cw1.t("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof x32) {
            return (x32) obj;
        }
        x32 x32Var = new x32((v42) obj);
        return concurrentMap.replace((Class<?>) cls, obj, x32Var) ? x32Var : (x32) concurrentMap.get(cls);
    }

    @Override // defpackage.v92
    public final int a(aa2 aa2Var) {
        int iD;
        int iD2;
        if (k()) {
            if (aa2Var == null) {
                ye2 ye2Var = ye2.b;
                ye2Var.getClass();
                iD2 = ye2Var.a(getClass()).d(this);
            } else {
                iD2 = aa2Var.d(this);
            }
            if (iD2 >= 0) {
                return iD2;
            }
            cw1.t(yw1.k(iD2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize & MEMOIZED_SERIALIZED_SIZE_MASK;
        if (i != MEMOIZED_SERIALIZED_SIZE_MASK) {
            return i;
        }
        if (aa2Var == null) {
            ye2 ye2Var2 = ye2.b;
            ye2Var2.getClass();
            iD = ye2Var2.a(getClass()).d(this);
        } else {
            iD = aa2Var.d(this);
        }
        f(iD);
        return iD;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ye2 ye2Var = ye2.b;
        ye2Var.getClass();
        return ye2Var.a(getClass()).a(this, (v42) obj);
    }

    public final void f(int i) {
        if (i < 0) {
            cw1.t(yw1.k(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & MEMOIZED_SERIALIZED_SIZE_MASK) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final int hashCode() {
        if (k()) {
            ye2 ye2Var = ye2.b;
            ye2Var.getClass();
            return ye2Var.a(getClass()).b(this);
        }
        int i = this.a;
        if (i != 0) {
            return i;
        }
        ye2 ye2Var2 = ye2.b;
        ye2Var2.getClass();
        int iB = ye2Var2.a(getClass()).b(this);
        this.a = iB;
        return iB;
    }

    public final u22 i() {
        return (u22) d(5);
    }

    public final boolean k() {
        return this.memoizedSerializedSize < 0;
    }

    public final void l() {
        ye2 ye2Var = ye2.b;
        ye2Var.getClass();
        ye2Var.a(getClass()).c(this);
        this.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
    }

    public final void m() {
        this.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
    }

    public final v42 n() {
        return (v42) d(4);
    }

    public final u22 o() {
        u22 u22Var = (u22) d(5);
        if (!u22Var.a.getClass().isInstance(this)) {
            cw1.h("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        if (u22Var.a.equals(this)) {
            return u22Var;
        }
        u22Var.b();
        v42 v42Var = u22Var.b;
        ye2 ye2Var = ye2.b;
        ye2Var.getClass();
        ye2Var.a(v42Var.getClass()).a((Object) v42Var, (Object) this);
        return u22Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = x12.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        x12.a(this, sb, 0);
        return sb.toString();
    }
}
