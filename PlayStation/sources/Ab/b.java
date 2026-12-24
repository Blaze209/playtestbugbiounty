package Ab;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: ApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<V, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Future<V> f548a = null;

    public V a(T t10) {
        return g(t10);
    }

    protected abstract V b(T t10, Exception exc);

    protected abstract V c(T t10, V v10);

    protected Future<V> d() {
        return this.f548a;
    }

    protected void f(Future<V> future) {
        this.f548a = future;
    }

    protected abstract V g(T t10);

    public V h(T t10, Exception exc) {
        return b(t10, exc);
    }

    public V i(T t10, V v10) {
        return c(t10, v10);
    }

    protected abstract void j(T t10);

    protected void k(T t10) {
        j(t10);
    }

    public void e(T t10, V v10, Exception exc) {
    }
}
