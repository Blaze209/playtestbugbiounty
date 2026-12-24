package J4;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ScheduledFutureImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class f<V> implements RunnableFuture<V>, ScheduledFuture<V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f4193q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final FutureTask<V> f4194u;

    public f(Handler handler, Callable<V> callable) {
        this.f4193q = handler;
        this.f4194u = new FutureTask<>(callable);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f4194u.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f4194u.get();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f4194u.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f4194u.isDone();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        this.f4194u.run();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f4194u.get(j10, timeUnit);
    }

    public f(Handler handler, Runnable runnable, V v10) {
        this.f4193q = handler;
        this.f4194u = new FutureTask<>(runnable, v10);
    }
}
