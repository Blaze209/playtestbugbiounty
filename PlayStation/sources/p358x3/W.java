package p358x3;

import K3.d;
import K3.e;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes.dex */
public class W<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f49339e = Executors.newCachedThreadPool(new e());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<P<T>> f49340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<P<Throwable>> f49341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f49342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile U<T> f49343d;

    /* JADX INFO: compiled from: LottieTask.java */
    private static class a<T> extends FutureTask<U<T>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private W<T> f49344q;

        a(W<T> w10, Callable<U<T>> callable) {
            super(callable);
            this.f49344q = w10;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f49344q.l(get());
                } catch (InterruptedException | ExecutionException e10) {
                    this.f49344q.l(new U(e10));
                }
            } finally {
                this.f49344q = null;
            }
        }
    }

    public W(Callable<U<T>> callable) {
        this(callable, false);
    }

    private synchronized void f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f49341b);
        if (arrayList.isEmpty()) {
            d.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((P) it.next()).onResult(th);
        }
    }

    private void g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            h();
        } else {
            this.f49342c.post(new Runnable() { // from class: x3.V
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49338q.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        U<T> u10 = this.f49343d;
        if (u10 == null) {
            return;
        }
        if (u10.b() != null) {
            i(u10.b());
        } else {
            f(u10.a());
        }
    }

    private synchronized void i(T t10) {
        Iterator it = new ArrayList(this.f49340a).iterator();
        while (it.hasNext()) {
            ((P) it.next()).onResult(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(U<T> u10) {
        if (this.f49343d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f49343d = u10;
        g();
    }

    public synchronized W<T> c(P<Throwable> p10) {
        try {
            U<T> u10 = this.f49343d;
            if (u10 != null && u10.a() != null) {
                p10.onResult(u10.a());
            }
            this.f49341b.add(p10);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized W<T> d(P<T> p10) {
        try {
            U<T> u10 = this.f49343d;
            if (u10 != null && u10.b() != null) {
                p10.onResult(u10.b());
            }
            this.f49340a.add(p10);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public U<T> e() {
        return this.f49343d;
    }

    public synchronized W<T> j(P<Throwable> p10) {
        this.f49341b.remove(p10);
        return this;
    }

    public synchronized W<T> k(P<T> p10) {
        this.f49340a.remove(p10);
        return this;
    }

    public W(T t10) {
        this.f49340a = new LinkedHashSet(1);
        this.f49341b = new LinkedHashSet(1);
        this.f49342c = new Handler(Looper.getMainLooper());
        this.f49343d = null;
        l(new U<>(t10));
    }

    W(Callable<U<T>> callable, boolean z10) {
        this.f49340a = new LinkedHashSet(1);
        this.f49341b = new LinkedHashSet(1);
        this.f49342c = new Handler(Looper.getMainLooper());
        this.f49343d = null;
        if (z10) {
            try {
                l(callable.call());
                return;
            } catch (Throwable th) {
                l(new U<>(th));
                return;
            }
        }
        f49339e.execute(new a(this, callable));
    }
}
