package p302t7;

import javax.inject.Provider;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements Provider<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f46795c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider<T> f46796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f46797b = f46795c;

    private a(Provider<T> provider) {
        this.f46796a = provider;
    }

    public static <P extends Provider<T>, T> Provider<T> a(P p10) {
        d.b(p10);
        return p10 instanceof a ? p10 : new a(p10);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == f46795c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t10 = (T) this.f46797b;
        Object obj = f46795c;
        if (t10 == obj) {
            synchronized (this) {
                try {
                    t10 = (T) this.f46797b;
                    if (t10 == obj) {
                        t10 = this.f46796a.get();
                        this.f46797b = b(this.f46797b, t10);
                        this.f46796a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t10;
    }
}
