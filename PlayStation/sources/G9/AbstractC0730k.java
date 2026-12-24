package G9;

import M7.C0860j;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p213n8.AbstractC3011a;
import p213n8.AbstractC3022l;
import p213n8.C3012b;
import p213n8.C3023m;
import p213n8.C3025o;

/* JADX INFO: renamed from: G9.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0730k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f3361b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f3362c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final o f3360a = new o();

    public <T> AbstractC3022l<T> a(final Executor executor, final Callable<T> callable, final AbstractC3011a abstractC3011a) {
        C0860j.o(this.f3361b.get() > 0);
        if (abstractC3011a.a()) {
            return C3025o.d();
        }
        final C3012b c3012b = new C3012b();
        final C3023m c3023m = new C3023m(c3012b.b());
        this.f3360a.b(new Executor() { // from class: G9.z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e10) {
                    if (abstractC3011a.a()) {
                        c3012b.a();
                    } else {
                        c3023m.b(e10);
                    }
                    throw e10;
                }
            }
        }, new Runnable() { // from class: G9.A
            @Override // java.lang.Runnable
            public final void run() {
                this.f3334q.h(abstractC3011a, c3012b, callable, c3023m);
            }
        });
        return c3023m.a();
    }

    public boolean b() {
        return this.f3362c.get();
    }

    public abstract void c();

    public void d() {
        this.f3361b.incrementAndGet();
    }

    protected abstract void e();

    public void f(Executor executor) {
        g(executor);
    }

    public AbstractC3022l<Void> g(Executor executor) {
        C0860j.o(this.f3361b.get() > 0);
        final C3023m c3023m = new C3023m();
        this.f3360a.b(executor, new Runnable() { // from class: G9.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f3418q.i(c3023m);
            }
        });
        return c3023m.a();
    }

    final /* synthetic */ void h(AbstractC3011a abstractC3011a, C3012b c3012b, Callable callable, C3023m c3023m) {
        try {
            if (abstractC3011a.a()) {
                c3012b.a();
                return;
            }
            try {
                if (!this.f3362c.get()) {
                    c();
                    this.f3362c.set(true);
                }
                if (abstractC3011a.a()) {
                    c3012b.a();
                    return;
                }
                Object objCall = callable.call();
                if (abstractC3011a.a()) {
                    c3012b.a();
                } else {
                    c3023m.c(objCall);
                }
            } catch (RuntimeException e10) {
                throw new C9.a("Internal error has occurred when executing ML Kit tasks", 13, e10);
            }
        } catch (Exception e11) {
            if (abstractC3011a.a()) {
                c3012b.a();
            } else {
                c3023m.b(e11);
            }
        }
    }

    final /* synthetic */ void i(C3023m c3023m) {
        int iDecrementAndGet = this.f3361b.decrementAndGet();
        C0860j.o(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            e();
            this.f3362c.set(false);
        }
        p060d8.B.a();
        c3023m.c(null);
    }
}
