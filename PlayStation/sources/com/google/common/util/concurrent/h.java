package com.google.common.util.concurrent;

import T8.AbstractC1088t;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingFuture.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h<V> extends AbstractC1088t implements Future<V> {
    protected h() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return e().cancel(z10);
    }

    protected abstract Future<? extends V> e();

    @Override // java.util.concurrent.Future
    public V get() {
        return e().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return e().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return e().isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return e().get(j10, timeUnit);
    }
}
