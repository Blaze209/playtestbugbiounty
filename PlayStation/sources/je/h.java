package je;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class h<T> implements com.google.common.util.concurrent.q<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.common.util.concurrent.q<T> f37748q;

    public class a implements com.google.common.util.concurrent.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f37749a;

        public a(h hVar, b bVar) {
            this.f37749a = bVar;
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            this.f37749a.a(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(T t10) {
            this.f37749a.a(null, t10);
        }
    }

    public h(com.google.common.util.concurrent.q<T> qVar) {
        this.f37748q = qVar;
    }

    public <O> h<O> a(com.google.common.util.concurrent.e<T, O> eVar, Executor executor) {
        return new h<>(com.google.common.util.concurrent.k.f(this, eVar, executor));
    }

    public h<T> b(b<T> bVar, Executor executor) {
        com.google.common.util.concurrent.k.a(this, new a(this, bVar), executor);
        return this;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f37748q.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        this.f37748q.d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public T get() {
        return this.f37748q.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f37748q.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f37748q.isDone();
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) {
        return this.f37748q.get(j10, timeUnit);
    }
}
