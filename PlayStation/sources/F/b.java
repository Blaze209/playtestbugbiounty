package F;

import com.google.common.util.concurrent.q;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ChainingListenableFuture.java */
/* JADX INFO: loaded from: classes.dex */
class b<I, O> extends d<O> implements Runnable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private F.a<? super I, ? extends O> f2107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final BlockingQueue<Boolean> f2108w = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CountDownLatch f2109x = new CountDownLatch(1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private q<? extends I> f2110y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    volatile q<? extends O> f2111z;

    /* JADX INFO: compiled from: ChainingListenableFuture.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f2112q;

        a(q qVar) {
            this.f2112q = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    b.this.b(n.m(this.f2112q));
                } catch (CancellationException unused) {
                    b.this.cancel(false);
                } catch (ExecutionException e10) {
                    b.this.c(e10.getCause());
                }
            } finally {
                b.this.f2111z = null;
            }
        }
    }

    b(F.a<? super I, ? extends O> aVar, q<? extends I> qVar) {
        this.f2107v = (F.a) p340w0.f.g(aVar);
        this.f2110y = (q) p340w0.f.g(qVar);
    }

    private void g(Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    private <E> void h(BlockingQueue<E> blockingQueue, E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E i(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z10 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }

    @Override // F.d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        h(this.f2108w, Boolean.valueOf(z10));
        g(this.f2110y, z10);
        g(this.f2111z, z10);
        return true;
    }

    @Override // F.d, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            q<? extends I> qVar = this.f2110y;
            if (qVar != null) {
                qVar.get();
            }
            this.f2109x.await();
            q<? extends O> qVar2 = this.f2111z;
            if (qVar2 != null) {
                qVar2.get();
            }
        }
        return (O) super.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [F.a<? super I, ? extends O>, com.google.common.util.concurrent.q<? extends I>] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r10 = (F.a<? super I, ? extends O>) null;
        try {
            try {
                try {
                    try {
                        try {
                            q<? extends O> qVarApply = this.f2107v.apply(n.m(this.f2110y));
                            this.f2111z = qVarApply;
                            if (!isCancelled()) {
                                qVarApply.d(new a(qVarApply), E.c.b());
                            } else {
                                qVarApply.cancel(((Boolean) i(this.f2108w)).booleanValue());
                                this.f2111z = null;
                            }
                        } catch (Exception e10) {
                            c(e10);
                        }
                    } catch (Error e11) {
                        c(e11);
                    }
                } finally {
                    this.f2107v = null;
                    this.f2110y = null;
                    this.f2109x.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e12) {
                c(e12.getCause());
            }
        } catch (UndeclaredThrowableException e13) {
            c(e13.getCause());
        }
    }

    @Override // F.d, java.util.concurrent.Future
    public O get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            q<? extends I> qVar = this.f2110y;
            if (qVar != null) {
                long jNanoTime = System.nanoTime();
                qVar.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f2109x.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                q<? extends O> qVar2 = this.f2111z;
                if (qVar2 != null) {
                    qVar2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j10, timeUnit);
    }
}
