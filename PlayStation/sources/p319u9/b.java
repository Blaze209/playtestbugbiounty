package p319u9;

import android.annotation.SuppressLint;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PoolableExecutors.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p319u9.a f47523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile p319u9.a f47524b;

    /* JADX INFO: renamed from: u9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PoolableExecutors.java */
    private static class C0549b implements p319u9.a {
        private C0549b() {
        }

        @Override // p319u9.a
        public ExecutorService a(ThreadFactory threadFactory, c cVar) {
            return b(1, threadFactory, cVar);
        }

        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService b(int i10, ThreadFactory threadFactory, c cVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0549b c0549b = new C0549b();
        f47523a = c0549b;
        f47524b = c0549b;
    }

    public static p319u9.a a() {
        return f47524b;
    }
}
