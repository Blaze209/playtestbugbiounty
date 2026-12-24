package com.facebook.imagepipeline.producers;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseConsumer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1871c<T> implements InterfaceC1882n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23934a = false;

    public static boolean e(int i10) {
        return (i10 & 1) == 1;
    }

    public static boolean f(int i10) {
        return !e(i10);
    }

    public static boolean m(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public static boolean n(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static int o(int i10, int i11) {
        return i10 & (~i11);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC1882n
    public synchronized void a(Throwable th) {
        if (this.f23934a) {
            return;
        }
        this.f23934a = true;
        try {
            h(th);
        } catch (Exception e10) {
            k(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC1882n
    public synchronized void b() {
        if (this.f23934a) {
            return;
        }
        this.f23934a = true;
        try {
            g();
        } catch (Exception e10) {
            k(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC1882n
    public synchronized void c(float f10) {
        if (this.f23934a) {
            return;
        }
        try {
            j(f10);
        } catch (Exception e10) {
            k(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC1882n
    public synchronized void d(T t10, int i10) {
        if (this.f23934a) {
            return;
        }
        this.f23934a = e(i10);
        try {
            i(t10, i10);
        } catch (Exception e10) {
            k(e10);
        }
    }

    protected abstract void g();

    protected abstract void h(Throwable th);

    protected abstract void i(T t10, int i10);

    protected abstract void j(float f10);

    protected void k(Exception exc) {
        M4.a.N(getClass(), "unhandled exception", exc);
    }

    @SuppressLint({"WrongConstant"})
    public static int l(boolean z10) {
        return z10 ? 1 : 0;
    }
}
