package ads_mobile_sdk;

import ads_mobile_sdk.z11;
import ads_mobile_sdk.z11.a;
import defpackage.cc2;
import defpackage.cw1;
import defpackage.ec2;
import defpackage.xg2;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z11<MessageT extends z11<MessageT, BuilderT>, BuilderT extends a<MessageT, BuilderT>> extends f<MessageT, BuilderT> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    private static final ConcurrentMap<Class<?>, Object> parserOrInstanceMap = new ConcurrentHashMap();
    protected h64 b;
    private int memoizedSerializedSize;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public final class d {
        public static final d a;
        public static final d b;
        public static final d c;
        public static final d d;
        public static final d e;
        public static final d f;
        public static final d g;
        private static final /* synthetic */ d[] h;

        static {
            d dVar = new d("GET_MEMOIZED_IS_INITIALIZED", 0);
            a = dVar;
            d dVar2 = new d("SET_MEMOIZED_IS_INITIALIZED", 1);
            b = dVar2;
            d dVar3 = new d("BUILD_MESSAGE_INFO", 2);
            c = dVar3;
            d dVar4 = new d("NEW_MUTABLE_INSTANCE", 3);
            d = dVar4;
            d dVar5 = new d("NEW_BUILDER", 4);
            e = dVar5;
            d dVar6 = new d("GET_DEFAULT_INSTANCE", 5);
            f = dVar6;
            d dVar7 = new d("GET_PARSER", 6);
            g = dVar7;
            h = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
        }

        public static d[] values() {
            return (d[]) h.clone();
        }
    }

    public z11() {
        this.a = 0;
        this.memoizedSerializedSize = -1;
        this.b = h64.b();
    }

    private static z11 a(z11 z11Var, byte[] bArr, int i, bt0 bt0Var) throws ps1 {
        if (i == 0) {
            return z11Var;
        }
        z11 z11VarT = z11Var.t();
        try {
            k03 k03VarA = k03.a();
            k03VarA.getClass();
            c0 c0VarB = k03VarA.b(z11VarT.getClass());
            vo.a aVar = new vo.a();
            bt0Var.getClass();
            c0VarB.a(z11VarT, bArr, 0, i, aVar);
            c0VarB.c(z11VarT);
            return z11VarT;
        } catch (f64 e) {
            throw new ps1(e.getMessage());
        } catch (ps1 e2) {
            if (e2.a()) {
                throw new ps1(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof ps1) {
                throw ((ps1) e3.getCause());
            }
            throw new ps1(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw ps1.l();
        }
    }

    private static void a$1(z11 z11Var) throws ps1 {
        if (z11Var != null && !a(z11Var, true)) {
            throw new ps1(new f64().getMessage());
        }
    }

    public static <T extends z11<T, ?>> b b(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = parserOrInstanceMap;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            a(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            cw1.t("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof b) {
            return (b) obj;
        }
        b bVar = new b((z11) obj);
        return concurrentMap.replace((Class<?>) cls, obj, bVar) ? bVar : (b) concurrentMap.get(cls);
    }

    public abstract Object a(d dVar, z11 z11Var);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k03 k03VarA = k03.a();
        k03VarA.getClass();
        return k03VarA.b(getClass()).b(this, (z11) obj);
    }

    public final <Message2T extends z11<Message2T, Builder2T>, Builder2T extends a<Message2T, Builder2T>> Builder2T h() {
        return (Builder2T) a(d.e, (z11) null);
    }

    public final int hashCode() {
        if (p()) {
            k03 k03VarA = k03.a();
            k03VarA.getClass();
            return k03VarA.b(getClass()).d(this);
        }
        int i = this.a;
        if (i != 0) {
            return i;
        }
        k03 k03VarA2 = k03.a();
        k03VarA2.getClass();
        int iD = k03VarA2.b(getClass()).d(this);
        this.a = iD;
        return iD;
    }

    public final boolean isInitialized() {
        return a(this, true);
    }

    public final boolean p() {
        return this.memoizedSerializedSize < 0;
    }

    public final void q() {
        k03 k03VarA = k03.a();
        k03VarA.getClass();
        k03VarA.b(getClass()).c(this);
        r();
    }

    public final void r() {
        this.memoizedSerializedSize &= MEMOIZED_SERIALIZED_SIZE_MASK;
    }

    public final MessageT t() {
        return (MessageT) a(d.d, (z11) null);
    }

    public final String toString() {
        return i02.a(this, super.toString());
    }

    public final BuilderT u() {
        BuilderT buildert = (BuilderT) a(d.e, (z11) null);
        buildert.a(this);
        return buildert;
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public abstract class a<MessageT extends z11<MessageT, BuilderT>, BuilderT extends a<MessageT, BuilderT>> implements Cloneable {
        private final MessageT a;
        protected MessageT b;

        public a(MessageT messaget) {
            this.a = messaget;
            if (messaget.p()) {
                cw1.h("Default instance must be immutable.");
                throw null;
            }
            this.b = (MessageT) messaget.t();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void a(Iterable iterable, defpackage.fc2 fc2Var) {
            byte[] bArr = rk1.a;
            iterable.getClass();
            if (iterable instanceof xg2) {
                fc2Var.addAll((Collection) iterable);
                return;
            }
            if (iterable instanceof Collection) {
                int size = ((Collection) iterable).size();
                if (fc2Var instanceof ArrayList) {
                    ((ArrayList) fc2Var).ensureCapacity(fc2Var.size() + size);
                } else if (fc2Var instanceof l03) {
                    l03 l03Var = (l03) fc2Var;
                    l03Var.e(l03Var.size() + size);
                }
            }
            int size2 = fc2Var.size();
            if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
                for (Object obj : iterable) {
                    if (obj == null) {
                        b(fc2Var, size2);
                        throw null;
                    }
                    fc2Var.add(obj);
                }
                return;
            }
            List list = (List) iterable;
            int size3 = list.size();
            for (int i = 0; i < size3; i++) {
                Object obj2 = list.get(i);
                if (obj2 == null) {
                    b(fc2Var, size2);
                    throw null;
                }
                fc2Var.add(obj2);
            }
        }

        public static void b(List list, int i) {
            String strL = defpackage.yw1.l("Element at index ", list.size() - i, " is null.");
            for (int size = list.size() - 1; size >= i; size--) {
                list.remove(size);
            }
            throw new NullPointerException(strL);
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final BuilderT m14clone() {
            BuilderT buildert = (BuilderT) this.a.a(d.e, null);
            boolean zP = this.b.p();
            MessageT messaget = this.b;
            if (zP) {
                messaget.q();
                messaget = this.b;
            }
            buildert.b = messaget;
            return buildert;
        }

        public final void d$4() {
            if (this.b.p()) {
                return;
            }
            MessageT messaget = (MessageT) this.a.t();
            MessageT messaget2 = this.b;
            k03 k03VarA = k03.a();
            k03VarA.getClass();
            k03VarA.b(messaget.getClass()).a(messaget, messaget2);
            this.b = messaget;
        }

        public final MessageT b() {
            boolean zP = this.b.p();
            MessageT messaget = this.b;
            if (zP) {
                messaget.q();
                messaget = this.b;
            }
            if (messaget.isInitialized()) {
                return messaget;
            }
            throw new f64();
        }

        public final void a(z11 z11Var) {
            MessageT messaget = this.a;
            if (z11Var != null && !messaget.getClass().isInstance(z11Var)) {
                cw1.h("mergeFrom(MessageLite) can only merge messages of the same type.");
                return;
            }
            if (messaget.equals(z11Var)) {
                return;
            }
            d$4();
            MessageT messaget2 = this.b;
            k03 k03VarA = k03.a();
            k03VarA.getClass();
            k03VarA.b(messaget2.getClass()).a(messaget2, z11Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public final class b<T extends z11<T, ?>> {
        private final T b;

        static {
            bt0.a();
        }

        public b(T t) {
            this.b = t;
        }

        public final z11 a(FileInputStream fileInputStream, bt0 bt0Var) throws ps1 {
            c00 c00VarA = c00.a(fileInputStream);
            z11 z11VarA = z11.a(this.b, c00VarA, bt0Var);
            c00VarA.a(0);
            if (z11VarA.isInitialized()) {
                return z11VarA;
            }
            throw new ps1(new f64().getMessage());
        }
    }

    public final void b(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & MEMOIZED_SERIALIZED_SIZE_MASK) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            cw1.t(defpackage.yw1.k(i, "serialized size must be non-negative, was "));
        }
    }

    @Override // ads_mobile_sdk.f
    public final int a(c0 c0Var) {
        int iB;
        int iB2;
        if (p()) {
            if (c0Var == null) {
                k03 k03VarA = k03.a();
                k03VarA.getClass();
                iB2 = k03VarA.b(getClass()).b(this);
            } else {
                iB2 = c0Var.b(this);
            }
            if (iB2 >= 0) {
                return iB2;
            }
            cw1.t(defpackage.yw1.k(iB2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & MEMOIZED_SERIALIZED_SIZE_MASK) != MEMOIZED_SERIALIZED_SIZE_MASK) {
            return i & MEMOIZED_SERIALIZED_SIZE_MASK;
        }
        if (c0Var == null) {
            k03 k03VarA2 = k03.a();
            k03VarA2.getClass();
            iB = k03VarA2.b(getClass()).b(this);
        } else {
            iB = c0Var.b(this);
        }
        b(iB);
        return iB;
    }

    public static Object a(Method method, z11 z11Var, Object... objArr) {
        try {
            return method.invoke(z11Var, objArr);
        } catch (IllegalAccessException e) {
            cw1.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    cw1.p("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    private static final <T extends z11<T, ?>> boolean a(T t, boolean z) {
        Object objA = t.a(d.a, null);
        if (objA != null) {
            if (objA instanceof Byte) {
                byte bByteValue = ((Byte) objA).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            k03 k03VarA = k03.a();
            k03VarA.getClass();
            boolean zA = k03VarA.b(t.getClass()).a(t);
            if (z) {
                t.a(d.b, zA ? t : null);
            }
            return zA;
        }
        return true;
    }

    public static cc2 a(cc2 cc2Var) {
        return ((qk1) cc2Var).a(cc2Var.size() * 2);
    }

    public static ec2 a(ec2 ec2Var) {
        return ((mx1) ec2Var).a(ec2Var.size() * 2);
    }

    public static z11 a(sz2 sz2Var, ev evVar) throws ps1 {
        bt0 bt0VarA = bt0.a();
        c00 c00VarG = evVar.g();
        z11 z11VarA = a(sz2Var, c00VarG, bt0VarA);
        c00VarG.a(0);
        a$1(z11VarA);
        a$1(z11VarA);
        return z11VarA;
    }

    public static <T extends z11<T, ?>> T a(T t, InputStream inputStream) throws ps1 {
        T t2 = (T) a(t, c00.a(inputStream), bt0.a());
        a$1(t2);
        return t2;
    }

    public static <T extends z11<T, ?>> T a(T t, byte[] bArr) throws ps1 {
        T t2 = (T) a(t, bArr, bArr.length, bt0.a());
        a$1(t2);
        return t2;
    }

    public static <T extends z11<T, ?>> T a(T t, byte[] bArr, bt0 bt0Var) throws ps1 {
        T t2 = (T) a(t, bArr, bArr.length, bt0Var);
        a$1(t2);
        return t2;
    }

    public static <T extends z11<T, ?>> T a(T t, c00 c00Var, bt0 bt0Var) throws ps1 {
        T t2 = (T) t.t();
        try {
            k03 k03VarA = k03.a();
            k03VarA.getClass();
            c0 c0VarB = k03VarA.b(t2.getClass());
            c0VarB.a(t2, d00.a(c00Var), bt0Var);
            c0VarB.c(t2);
            return t2;
        } catch (f64 e) {
            throw new ps1(e.getMessage());
        } catch (ps1 e2) {
            if (e2.a()) {
                throw new ps1(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof ps1) {
                throw ((ps1) e3.getCause());
            }
            throw new ps1(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof ps1) {
                throw ((ps1) e4.getCause());
            }
            throw e4;
        }
    }

    public static <T extends z11<T, ?>> void a(Class<T> cls, T t) {
        t.r();
        parserOrInstanceMap.put(cls, t);
    }

    @Override // ads_mobile_sdk.f
    public final void a(e00 e00Var) throws IOException {
        k03 k03VarA = k03.a();
        k03VarA.getClass();
        k03VarA.b(getClass()).a((Object) this, f00.a(e00Var));
    }

    public static <T extends z11<?, ?>> T a(Class<T> cls) {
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
            obj = (z11) ((z11) p64.a(cls)).a(d.f, (z11) null);
            if (obj != null) {
                concurrentMap.put(cls, obj);
            } else {
                throw new IllegalStateException();
            }
        }
        if (!(obj instanceof z11)) {
            return (T) ((b) obj).b;
        }
        return (T) obj;
    }
}
