package p354x;

import A.H;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p340w0.f;

/* JADX INFO: renamed from: x.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC3247m implements Executor {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ThreadFactory f48609v = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f48610q = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ThreadPoolExecutor f48611u = b();

    /* JADX INFO: renamed from: x.m$a */
    /* JADX INFO: compiled from: CameraExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f48612a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f48612a.getAndIncrement())));
            return thread;
        }
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f48609v);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: x.l
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                C3236g0.c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    void c() {
        synchronized (this.f48610q) {
            try {
                if (!this.f48611u.isShutdown()) {
                    this.f48611u.shutdown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(H h10) {
        ThreadPoolExecutor threadPoolExecutor;
        f.g(h10);
        synchronized (this.f48610q) {
            try {
                if (this.f48611u.isShutdown()) {
                    this.f48611u = b();
                }
                threadPoolExecutor = this.f48611u;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, h10.a().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f.g(runnable);
        synchronized (this.f48610q) {
            this.f48611u.execute(runnable);
        }
    }
}
