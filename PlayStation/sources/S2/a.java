package S2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AndroidExecutors.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f7880b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f7882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f7883e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7884a = new b();

    /* JADX INFO: compiled from: AndroidExecutors.java */
    private static class b implements Executor {
        private b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f7881c = iAvailableProcessors;
        f7882d = iAvailableProcessors + 1;
        f7883e = (iAvailableProcessors * 2) + 1;
    }

    private a() {
    }

    @SuppressLint({"NewApi"})
    public static void a(ThreadPoolExecutor threadPoolExecutor, boolean z10) {
        threadPoolExecutor.allowCoreThreadTimeOut(z10);
    }

    public static ExecutorService b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f7882d, f7883e, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        a(threadPoolExecutor, true);
        return threadPoolExecutor;
    }

    public static Executor c() {
        return f7880b.f7884a;
    }
}
