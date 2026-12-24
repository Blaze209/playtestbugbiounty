package Pc;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: ReflectProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class a1 {

    /* JADX INFO: compiled from: ReflectProperties.java */
    public static class a<T> extends b<T> implements Fc.a<T> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Fc.a<T> f7319u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private volatile SoftReference<Object> f7320v;

        public a(T t10, Fc.a<T> aVar) {
            if (aVar == null) {
                d(0);
            }
            this.f7320v = null;
            this.f7319u = aVar;
            if (t10 != null) {
                this.f7320v = new SoftReference<>(a(t10));
            }
        }

        private static /* synthetic */ void d(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // Pc.a1.b, Fc.a
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f7320v;
            if (softReference != null && (obj = softReference.get()) != null) {
                return c(obj);
            }
            T tInvoke = this.f7319u.invoke();
            this.f7320v = new SoftReference<>(a(tInvoke));
            return tInvoke;
        }
    }

    /* JADX INFO: compiled from: ReflectProperties.java */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Object f7321q = new a();

        /* JADX INFO: compiled from: ReflectProperties.java */
        static class a {
            a() {
            }
        }

        protected Object a(T t10) {
            return t10 == null ? f7321q : t10;
        }

        public final T b(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected T c(Object obj) {
            if (obj == f7321q) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    private static /* synthetic */ void a(int i10) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    public static <T> a<T> b(Fc.a<T> aVar) {
        if (aVar == null) {
            a(1);
        }
        return c(null, aVar);
    }

    public static <T> a<T> c(T t10, Fc.a<T> aVar) {
        if (aVar == null) {
            a(0);
        }
        return new a<>(t10, aVar);
    }
}
