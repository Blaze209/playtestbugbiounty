package F;

import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p189m.a<?, ?> f2137a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* JADX INFO: compiled from: Futures.java */
    class a<I, O> implements F.a<I, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p189m.a f2138a;

        a(p189m.a aVar) {
            this.f2138a = aVar;
        }

        @Override // F.a
        public q<O> apply(I i10) {
            return n.p(this.f2138a.apply(i10));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: Futures.java */
    class c<I> implements F.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f2139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p189m.a f2140b;

        c(androidx.concurrent.futures.c.a aVar, p189m.a aVar2) {
            this.f2139a = aVar;
            this.f2140b = aVar2;
        }

        @Override // F.c
        public void a(Throwable th) {
            this.f2139a.f(th);
        }

        @Override // F.c
        public void onSuccess(I i10) {
            try {
                this.f2139a.c(this.f2140b.apply(i10));
            } catch (Throwable th) {
                this.f2139a.f(th);
            }
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f2141q;

        d(q qVar) {
            this.f2141q = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2141q.cancel(true);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class e<V> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Future<V> f2142q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final F.c<? super V> f2143u;

        e(Future<V> future, F.c<? super V> cVar) {
            this.f2142q = future;
            this.f2143u = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f2143u.onSuccess(n.l(this.f2142q));
            } catch (Error e10) {
                e = e10;
                this.f2143u.a(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f2143u.a(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.f2143u.a(e12);
                } else {
                    this.f2143u.a(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f2143u;
        }
    }

    public static <V> q<V> A(final long j10, final ScheduledExecutorService scheduledExecutorService, final V v10, final boolean z10, final q<V> qVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: F.g
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.v(qVar, scheduledExecutorService, v10, z10, j10, aVar);
            }
        });
    }

    public static <V> q<V> B(final q<V> qVar) {
        p340w0.f.g(qVar);
        return qVar.isDone() ? qVar : androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: F.j
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.w(qVar, aVar);
            }
        });
    }

    public static <V> void C(q<V> qVar, androidx.concurrent.futures.c.a<V> aVar) {
        D(qVar, f2137a, aVar, E.c.b());
    }

    public static <I, O> void D(q<I> qVar, p189m.a<? super I, ? extends O> aVar, androidx.concurrent.futures.c.a<O> aVar2, Executor executor) {
        E(true, qVar, aVar, aVar2, executor);
    }

    private static <I, O> void E(boolean z10, q<I> qVar, p189m.a<? super I, ? extends O> aVar, androidx.concurrent.futures.c.a<O> aVar2, Executor executor) {
        p340w0.f.g(qVar);
        p340w0.f.g(aVar);
        p340w0.f.g(aVar2);
        p340w0.f.g(executor);
        j(qVar, new c(aVar2, aVar), executor);
        if (z10) {
            aVar2.a(new d(qVar), E.c.b());
        }
    }

    public static <V> q<List<V>> F(Collection<? extends q<? extends V>> collection) {
        return new p(new ArrayList(collection), false, E.c.b());
    }

    public static <I, O> q<O> G(q<I> qVar, p189m.a<? super I, ? extends O> aVar, Executor executor) {
        p340w0.f.g(aVar);
        return H(qVar, new a(aVar), executor);
    }

    public static <I, O> q<O> H(q<I> qVar, F.a<? super I, ? extends O> aVar, Executor executor) {
        F.b bVar = new F.b(aVar, qVar);
        qVar.d(bVar, executor);
        return bVar;
    }

    public static <V> q<Void> I(final q<V> qVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: F.e
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.y(qVar, aVar);
            }
        });
    }

    public static <V> void j(q<V> qVar, F.c<? super V> cVar, Executor executor) {
        p340w0.f.g(cVar);
        qVar.d(new e(qVar, cVar), executor);
    }

    public static <V> q<List<V>> k(Collection<? extends q<? extends V>> collection) {
        return new p(new ArrayList(collection), true, E.c.b());
    }

    public static <V> V l(Future<V> future) {
        p340w0.f.j(future.isDone(), "Future was expected to be done, " + future);
        return (V) m(future);
    }

    public static <V> V m(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    public static <V> q<V> n(Throwable th) {
        return new o.a(th);
    }

    public static <V> ScheduledFuture<V> o(Throwable th) {
        return new o.b(th);
    }

    public static <V> q<V> p(V v10) {
        return v10 == null ? o.b() : new o.c(v10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean q(androidx.concurrent.futures.c.a aVar, q qVar, long j10) {
        return Boolean.valueOf(aVar.f(new TimeoutException("Future[" + qVar + "] is not done within " + j10 + " ms.")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object s(final q qVar, ScheduledExecutorService scheduledExecutorService, final long j10, final androidx.concurrent.futures.c.a aVar) {
        C(qVar, aVar);
        if (!qVar.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: F.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return n.q(aVar, qVar, j10);
                }
            }, j10, TimeUnit.MILLISECONDS);
            qVar.d(new Runnable() { // from class: F.m
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, E.c.b());
        }
        return "TimeoutFuture[" + qVar + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(androidx.concurrent.futures.c.a aVar, Object obj, boolean z10, q qVar) {
        aVar.c(obj);
        if (z10) {
            qVar.cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v(final q qVar, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, long j10, final androidx.concurrent.futures.c.a aVar) {
        C(qVar, aVar);
        if (!qVar.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: F.h
                @Override // java.lang.Runnable
                public final void run() {
                    n.t(aVar, obj, z10, qVar);
                }
            }, j10, TimeUnit.MILLISECONDS);
            qVar.d(new Runnable() { // from class: F.i
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, E.c.b());
        }
        return "TimeoutFuture[" + qVar + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object w(q qVar, androidx.concurrent.futures.c.a aVar) {
        E(false, qVar, f2137a, aVar, E.c.b());
        return "nonCancellationPropagating[" + qVar + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object y(q qVar, final androidx.concurrent.futures.c.a aVar) {
        qVar.d(new Runnable() { // from class: F.f
            @Override // java.lang.Runnable
            public final void run() {
                aVar.c(null);
            }
        }, E.c.b());
        return "transformVoidFuture [" + qVar + "]";
    }

    public static <V> q<V> z(final long j10, final ScheduledExecutorService scheduledExecutorService, final q<V> qVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: F.k
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.s(qVar, scheduledExecutorService, j10, aVar);
            }
        });
    }

    /* JADX INFO: compiled from: Futures.java */
    class b implements p189m.a<Object, Object> {
        b() {
        }

        @Override // p189m.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
