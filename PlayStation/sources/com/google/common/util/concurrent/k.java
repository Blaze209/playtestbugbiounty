package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends m {

    /* JADX INFO: compiled from: Futures.java */
    private static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Future<V> f28536q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final j<? super V> f28537u;

        a(Future<V> future, j<? super V> jVar) {
            this.f28536q = future;
            this.f28537u = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.f28536q;
            if ((future instanceof X8.a) && (thA = X8.b.a((X8.a) future)) != null) {
                this.f28537u.a(thA);
                return;
            }
            try {
                this.f28537u.onSuccess(k.b(this.f28536q));
            } catch (ExecutionException e10) {
                this.f28537u.a(e10.getCause());
            } catch (Throwable th) {
                this.f28537u.a(th);
            }
        }

        public String toString() {
            return S8.h.b(this).c(this.f28537u).toString();
        }
    }

    public static <V> void a(q<V> qVar, j<? super V> jVar, Executor executor) {
        S8.n.j(jVar);
        qVar.d(new a(qVar, jVar), executor);
    }

    public static <V> V b(Future<V> future) {
        S8.n.r(future.isDone(), "Future was expected to be done: %s", future);
        return (V) z.a(future);
    }

    public static <V> q<V> c(Throwable th) {
        S8.n.j(th);
        return new n.a(th);
    }

    public static <V> q<V> d(V v10) {
        return v10 == null ? (q<V>) n.f28538u : new n(v10);
    }

    public static q<Void> e() {
        return n.f28538u;
    }

    public static <I, O> q<O> f(q<I> qVar, e<? super I, ? extends O> eVar, Executor executor) {
        return d.I(qVar, eVar, executor);
    }
}
