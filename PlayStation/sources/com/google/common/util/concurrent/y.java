package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: TrustedListenableFutureTask.java */
/* JADX INFO: loaded from: classes2.dex */
class y<V> extends g.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile o<?> f28553A;

    /* JADX INFO: compiled from: TrustedListenableFutureTask.java */
    private final class a extends o<V> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final Callable<V> f28554v;

        a(Callable<V> callable) {
            this.f28554v = (Callable) S8.n.j(callable);
        }

        @Override // com.google.common.util.concurrent.o
        void a(Throwable th) {
            y.this.F(th);
        }

        @Override // com.google.common.util.concurrent.o
        void b(V v10) {
            y.this.E(v10);
        }

        @Override // com.google.common.util.concurrent.o
        final boolean d() {
            return y.this.isDone();
        }

        @Override // com.google.common.util.concurrent.o
        V e() {
            return this.f28554v.call();
        }

        @Override // com.google.common.util.concurrent.o
        String f() {
            return this.f28554v.toString();
        }
    }

    y(Callable<V> callable) {
        this.f28553A = new a(callable);
    }

    static <V> y<V> I(Runnable runnable, V v10) {
        return new y<>(Executors.callable(runnable, v10));
    }

    static <V> y<V> J(Callable<V> callable) {
        return new y<>(callable);
    }

    @Override // com.google.common.util.concurrent.a
    protected String B() {
        o<?> oVar = this.f28553A;
        if (oVar == null) {
            return super.B();
        }
        return "task=[" + oVar + "]";
    }

    @Override // com.google.common.util.concurrent.a
    protected void p() {
        o<?> oVar;
        super.p();
        if (H() && (oVar = this.f28553A) != null) {
            oVar.c();
        }
        this.f28553A = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        o<?> oVar = this.f28553A;
        if (oVar != null) {
            oVar.run();
        }
        this.f28553A = null;
    }
}
