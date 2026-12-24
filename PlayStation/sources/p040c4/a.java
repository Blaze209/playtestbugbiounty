package p040c4;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GlideExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f22544u = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static volatile int f22545v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ExecutorService f22546q;

    /* JADX INFO: renamed from: c4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideExecutor.java */
    public static final class C0280a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f22547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f22549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f22550d = c.f22561d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f22551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f22552f;

        C0280a(boolean z10) {
            this.f22547a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f22551e)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f22551e);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f22548b, this.f22549c, this.f22552f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new b(this.f22551e, this.f22550d, this.f22547a));
            if (this.f22552f != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public C0280a b(String str) {
            this.f22551e = str;
            return this;
        }

        public C0280a c(int i10) {
            this.f22548b = i10;
            this.f22549c = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f22553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f22554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f22555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22556d;

        /* JADX INFO: renamed from: c4.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0281a extends Thread {
            C0281a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (b.this.f22555c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    b.this.f22554b.a(th);
                }
            }
        }

        b(String str, c cVar, boolean z10) {
            this.f22553a = str;
            this.f22554b = cVar;
            this.f22555c = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C0281a c0281a;
            c0281a = new C0281a(runnable, "glide-" + this.f22553a + "-thread-" + this.f22556d);
            this.f22556d = this.f22556d + 1;
            return c0281a;
        }
    }

    a(ExecutorService executorService) {
        this.f22546q = executorService;
    }

    public static C0280a A() {
        return new C0280a(true).c(1).b("disk-cache");
    }

    public static a D() {
        return A().a();
    }

    public static C0280a I() {
        return new C0280a(false).c(b()).b("source");
    }

    public static a S() {
        return I().a();
    }

    public static a T() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f22544u, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b("source-unlimited", c.f22561d, false)));
    }

    public static int b() {
        if (f22545v == 0) {
            f22545v = Math.min(4, p040c4.b.a());
        }
        return f22545v;
    }

    public static C0280a c() {
        return new C0280a(true).c(b() >= 4 ? 2 : 1).b("animation");
    }

    public static a t() {
        return c().a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f22546q.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f22546q.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f22546q.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f22546q.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f22546q.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f22546q.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f22546q.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f22546q.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f22546q.submit(runnable);
    }

    public String toString() {
        return this.f22546q.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return this.f22546q.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return (T) this.f22546q.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t10) {
        return this.f22546q.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f22546q.submit(callable);
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f22558a = new C0282a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f22559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f22560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f22561d;

        /* JADX INFO: compiled from: GlideExecutor.java */
        class b implements c {
            b() {
            }

            @Override // c4.a.c
            public void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* JADX INFO: renamed from: c4.a$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0283c implements c {
            C0283c() {
            }

            @Override // c4.a.c
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f22559b = bVar;
            f22560c = new C0283c();
            f22561d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: c4.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0282a implements c {
            C0282a() {
            }

            @Override // c4.a.c
            public void a(Throwable th) {
            }
        }
    }
}
