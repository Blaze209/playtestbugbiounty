package J4;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: StatefulRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<T> implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final AtomicInteger f4195q = new AtomicInteger(0);

    public void a() {
        if (this.f4195q.compareAndSet(0, 2)) {
            d();
        }
    }

    protected abstract void b(T t10);

    protected abstract T c();

    protected abstract void d();

    protected abstract void e(Exception exc);

    protected abstract void f(T t10);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4195q.compareAndSet(0, 1)) {
            try {
                T tC = c();
                this.f4195q.set(3);
                try {
                    f(tC);
                } finally {
                    b(tC);
                }
            } catch (Exception e10) {
                this.f4195q.set(4);
                e(e10);
            }
        }
    }
}
