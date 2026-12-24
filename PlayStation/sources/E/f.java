package E;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: HighPriorityExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements Executor {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile Executor f1774u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ExecutorService f1775q = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: compiled from: HighPriorityExecutor.java */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    f() {
    }

    static Executor a() {
        if (f1774u != null) {
            return f1774u;
        }
        synchronized (f.class) {
            try {
                if (f1774u == null) {
                    f1774u = new f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1774u;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1775q.execute(runnable);
    }
}
