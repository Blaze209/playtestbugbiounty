package F;

import com.google.common.util.concurrent.q;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FutureChain.java */
/* JADX INFO: loaded from: classes.dex */
public class d<V> implements q<V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final q<V> f2114q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.concurrent.futures.c.a<V> f2115u;

    /* JADX INFO: compiled from: FutureChain.java */
    class a implements androidx.concurrent.futures.c.InterfaceC0194c<V> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0194c
        public Object a(androidx.concurrent.futures.c.a<V> aVar) {
            p340w0.f.j(d.this.f2115u == null, "The result can only set once!");
            d.this.f2115u = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    d(q<V> qVar) {
        this.f2114q = (q) p340w0.f.g(qVar);
    }

    public static <V> d<V> a(q<V> qVar) {
        return qVar instanceof d ? (d) qVar : new d<>(qVar);
    }

    boolean b(V v10) {
        androidx.concurrent.futures.c.a<V> aVar = this.f2115u;
        if (aVar != null) {
            return aVar.c(v10);
        }
        return false;
    }

    boolean c(Throwable th) {
        androidx.concurrent.futures.c.a<V> aVar = this.f2115u;
        if (aVar != null) {
            return aVar.f(th);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f2114q.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        this.f2114q.d(runnable, executor);
    }

    public final <T> d<T> e(p189m.a<? super V, T> aVar, Executor executor) {
        return (d) n.G(this, aVar, executor);
    }

    public final <T> d<T> f(F.a<? super V, T> aVar, Executor executor) {
        return (d) n.H(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f2114q.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f2114q.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f2114q.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f2114q.get(j10, timeUnit);
    }

    d() {
        this.f2114q = androidx.concurrent.futures.c.a(new a());
    }
}
