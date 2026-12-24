package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes2.dex */
class n<V> implements q<V> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final q<?> f28538u = new n(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final p f28539v = new p(n.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final V f28540q;

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class a<V> extends com.google.common.util.concurrent.a.j<V> {
        a(Throwable th) {
            F(th);
        }
    }

    n(V v10) {
        this.f28540q = v10;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        S8.n.k(runnable, "Runnable was null.");
        S8.n.k(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f28539v.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f28540q;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f28540q + "]]";
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        S8.n.j(timeUnit);
        return get();
    }
}
