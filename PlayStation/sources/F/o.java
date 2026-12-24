package F;

import com.google.common.util.concurrent.q;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p354x.C3236g0;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes.dex */
abstract class o<V> implements q<V> {

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static class a<V> extends o<V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Throwable f2144q;

        a(Throwable th) {
            this.f2144q = th;
        }

        @Override // F.o, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f2144q);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f2144q + "]]";
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        b(Throwable th) {
            super(th);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class c<V> extends o<V> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final o<Object> f2145u = new c(null);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final V f2146q;

        c(V v10) {
            this.f2146q = v10;
        }

        @Override // F.o, java.util.concurrent.Future
        public V get() {
            return this.f2146q;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f2146q + "]]";
        }
    }

    o() {
    }

    public static <V> q<V> b() {
        return c.f2145u;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        p340w0.f.g(runnable);
        p340w0.f.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            C3236g0.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public abstract V get();

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        p340w0.f.g(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
