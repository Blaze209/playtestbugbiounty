package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ForwardingListenableFuture.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i<V> extends h<V> implements q<V> {

    /* JADX INFO: compiled from: ForwardingListenableFuture.java */
    public static abstract class a<V> extends i<V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final q<V> f28535q;

        protected a(q<V> qVar) {
            this.f28535q = (q) S8.n.j(qVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.h
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final q<V> e() {
            return this.f28535q;
        }
    }

    protected i() {
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        b().d(runnable, executor);
    }

    /* JADX INFO: renamed from: h */
    protected abstract q<? extends V> b();
}
