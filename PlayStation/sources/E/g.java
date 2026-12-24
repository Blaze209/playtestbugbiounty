package E;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IoExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements Executor {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile Executor f1777u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ExecutorService f1778q = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: IoExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f1779a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f1779a.getAndIncrement())));
            return thread;
        }
    }

    g() {
    }

    static Executor a() {
        if (f1777u != null) {
            return f1777u;
        }
        synchronized (g.class) {
            try {
                if (f1777u == null) {
                    f1777u = new g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1777u;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1778q.execute(runnable);
    }
}
