package D;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Threads.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static void b() {
        p340w0.f.j(d(), "Not in application's main thread");
    }

    private static Handler c() {
        return new Handler(Looper.getMainLooper());
    }

    public static boolean d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Runnable runnable, CountDownLatch countDownLatch) {
        try {
            runnable.run();
        } finally {
            countDownLatch.countDown();
        }
    }

    public static void f(Runnable runnable) {
        if (d()) {
            runnable.run();
        } else {
            p340w0.f.j(c().post(runnable), "Unable to post to main thread");
        }
    }

    public static void g(final Runnable runnable) {
        if (d()) {
            runnable.run();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        p340w0.f.j(c().post(new Runnable() { // from class: D.r
            @Override // java.lang.Runnable
            public final void run() {
                s.e(runnable, countDownLatch);
            }
        }), "Unable to post to main thread");
        try {
            if (countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
            } else {
                throw new IllegalStateException("Timeout to wait main thread execution");
            }
        } catch (InterruptedException e10) {
            throw new l(e10);
        }
    }
}
