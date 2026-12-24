package p029b9;

import p199m9.b;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: classes2.dex */
public class w<T> implements b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f22026c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f22027a = f22026c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile b<T> f22028b;

    public w(b<T> bVar) {
        this.f22028b = bVar;
    }

    @Override // p199m9.b
    public T get() {
        T t10 = (T) this.f22027a;
        Object obj = f22026c;
        if (t10 == obj) {
            synchronized (this) {
                try {
                    t10 = (T) this.f22027a;
                    if (t10 == obj) {
                        t10 = this.f22028b.get();
                        this.f22027a = t10;
                        this.f22028b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t10;
    }
}
