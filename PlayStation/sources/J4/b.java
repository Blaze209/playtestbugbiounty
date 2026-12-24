package J4;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ConstrainedExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends AbstractExecutorService {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Class<?> f4183A = b.class;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f4184q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Executor f4185u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile int f4186v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final BlockingQueue<Runnable> f4187w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final a f4188x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicInteger f4189y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicInteger f4190z;

    /* JADX INFO: compiled from: ConstrainedExecutorService.java */
    private class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Runnable runnable = (Runnable) b.this.f4187w.poll();
                if (runnable != null) {
                    runnable.run();
                } else {
                    M4.a.y(b.f4183A, "%s: Worker has nothing to run", b.this.f4184q);
                }
            } finally {
                int iDecrementAndGet = b.this.f4189y.decrementAndGet();
                if (b.this.f4187w.isEmpty()) {
                    M4.a.z(b.f4183A, "%s: worker finished; %d workers left", b.this.f4184q, Integer.valueOf(iDecrementAndGet));
                } else {
                    b.this.I();
                }
            }
        }

        private a() {
        }
    }

    public b(String str, int i10, Executor executor, BlockingQueue<Runnable> blockingQueue) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("max concurrency must be > 0");
        }
        this.f4184q = str;
        this.f4185u = executor;
        this.f4186v = i10;
        this.f4187w = blockingQueue;
        this.f4188x = new a();
        this.f4189y = new AtomicInteger(0);
        this.f4190z = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        int i10 = this.f4189y.get();
        while (i10 < this.f4186v) {
            int i11 = i10 + 1;
            if (this.f4189y.compareAndSet(i10, i11)) {
                M4.a.A(f4183A, "%s: starting worker %d of %d", this.f4184q, Integer.valueOf(i11), Integer.valueOf(this.f4186v));
                this.f4185u.execute(this.f4188x);
                return;
            } else {
                M4.a.y(f4183A, "%s: race in startWorkerIfNeeded; retrying", this.f4184q);
                i10 = this.f4189y.get();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable parameter is null");
        }
        if (!this.f4187w.offer(runnable)) {
            throw new RejectedExecutionException(this.f4184q + " queue is full, size=" + this.f4187w.size());
        }
        int size = this.f4187w.size();
        int i10 = this.f4190z.get();
        if (size > i10 && this.f4190z.compareAndSet(i10, size)) {
            M4.a.z(f4183A, "%s: max pending work in queue = %d", this.f4184q, Integer.valueOf(size));
        }
        I();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
