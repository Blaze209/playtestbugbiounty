package E;

import android.os.Process;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AudioExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile Executor f1757u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ExecutorService f1758q = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: AudioExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f1759a = new AtomicInteger(0);

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Runnable runnable) {
            Process.setThreadPriority(-16);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: E.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a.b(runnable);
                }
            });
            thread.setName(String.format(Locale.US, "CameraX-camerax_audio_%d", Integer.valueOf(this.f1759a.getAndIncrement())));
            return thread;
        }
    }

    static Executor a() {
        if (f1757u != null) {
            return f1757u;
        }
        synchronized (b.class) {
            try {
                if (f1757u == null) {
                    f1757u = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1757u;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1758q.execute(runnable);
    }
}
