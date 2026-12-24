package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThrottlingProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class s0<T> implements e0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0<T> f24072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24073b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f24076e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue<Pair<InterfaceC1882n<T>, f0>> f24075d = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24074c = 0;

    /* JADX INFO: compiled from: ThrottlingProducer.java */
    private class a extends AbstractC1888u<T, T> {

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.s0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ThrottlingProducer.java */
        class RunnableC0305a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Pair f24078q;

            RunnableC0305a(Pair pair) {
                this.f24078q = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                s0 s0Var = s0.this;
                Pair pair = this.f24078q;
                s0Var.g((InterfaceC1882n) pair.first, (f0) pair.second);
            }
        }

        private void q() {
            Pair pair;
            synchronized (s0.this) {
                try {
                    pair = (Pair) s0.this.f24075d.poll();
                    if (pair == null) {
                        s0.this.f24074c--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair != null) {
                s0.this.f24076e.execute(new RunnableC0305a(pair));
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void g() {
            p().b();
            q();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void h(Throwable th) {
            p().a(th);
            q();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        protected void i(T t10, int i10) {
            p().d(t10, i10);
            if (AbstractC1871c.e(i10)) {
                q();
            }
        }

        private a(InterfaceC1882n<T> interfaceC1882n) {
            super(interfaceC1882n);
        }
    }

    public s0(int i10, Executor executor, e0<T> e0Var) {
        this.f24073b = i10;
        this.f24076e = (Executor) L4.k.g(executor);
        this.f24072a = (e0) L4.k.g(e0Var);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<T> interfaceC1882n, f0 f0Var) {
        boolean z10;
        f0Var.j0().e(f0Var, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i10 = this.f24074c;
                z10 = true;
                if (i10 >= this.f24073b) {
                    this.f24075d.add(Pair.create(interfaceC1882n, f0Var));
                } else {
                    this.f24074c = i10 + 1;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return;
        }
        g(interfaceC1882n, f0Var);
    }

    void g(InterfaceC1882n<T> interfaceC1882n, f0 f0Var) {
        f0Var.j0().j(f0Var, "ThrottlingProducer", null);
        this.f24072a.b(new a(interfaceC1882n), f0Var);
    }
}
