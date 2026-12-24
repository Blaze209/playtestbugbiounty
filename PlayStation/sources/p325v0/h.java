package p325v0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f47752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47753b;

        /* JADX INFO: renamed from: v0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestExecutor.java */
        private static class C0555a extends Thread {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f47754q;

            C0555a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f47754q = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f47754q);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f47752a = str;
            this.f47753b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0555a(runnable, this.f47752a, this.f47753b);
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class b<T> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Callable<T> f47755q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private p340w0.a<T> f47756u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Handler f47757v;

        /* JADX INFO: compiled from: RequestExecutor.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p340w0.a f47758q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Object f47759u;

            a(p340w0.a aVar, Object obj) {
                this.f47758q = aVar;
                this.f47759u = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f47758q.accept(this.f47759u);
            }
        }

        b(Handler handler, Callable<T> callable, p340w0.a<T> aVar) {
            this.f47755q = callable;
            this.f47756u = aVar;
            this.f47757v = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f47755q.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f47757v.post(new a(this.f47756u, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static <T> void b(Executor executor, Callable<T> callable, p340w0.a<T> aVar) {
        executor.execute(new b(p325v0.b.a(), callable, aVar));
    }

    static <T> T c(ExecutorService executorService, Callable<T> callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
