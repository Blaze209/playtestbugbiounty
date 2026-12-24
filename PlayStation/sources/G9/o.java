package G9;

import M7.C0860j;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3404b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3403a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f3405c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f3406d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        synchronized (this.f3403a) {
            try {
                if (this.f3405c.isEmpty()) {
                    this.f3404b = false;
                } else {
                    I i10 = (I) this.f3405c.remove();
                    f(i10.f3343a, i10.f3344b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: G9.G
                @Override // java.lang.Runnable
                public final void run() {
                    K k10 = new K(this.f3341q, null);
                    try {
                        runnable.run();
                        k10.close();
                    } catch (Throwable th) {
                        try {
                            k10.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            e();
        }
    }

    public void a() {
        C0860j.o(Thread.currentThread().equals(this.f3406d.get()));
    }

    public void b(Executor executor, Runnable runnable) {
        synchronized (this.f3403a) {
            try {
                if (this.f3404b) {
                    this.f3405c.add(new I(executor, runnable, null));
                } else {
                    this.f3404b = true;
                    f(executor, runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
