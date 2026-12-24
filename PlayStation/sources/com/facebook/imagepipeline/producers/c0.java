package com.facebook.imagepipeline.producers;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PostprocessorProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class c0 implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0<P4.a<O5.e>> f23935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H5.d f23936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f23937c;

    /* JADX INFO: compiled from: PostprocessorProducer.java */
    private class a extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h0 f23938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f0 f23939d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final U5.d f23940e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f23941f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private P4.a<O5.e> f23942g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f23943h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f23944i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f23945j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PostprocessorProducer.java */
        class C0303a extends C1874f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c0 f23947a;

            C0303a(c0 c0Var) {
                this.f23947a = c0Var;
            }

            @Override // com.facebook.imagepipeline.producers.g0
            public void a() {
                a.this.C();
            }
        }

        /* JADX INFO: compiled from: PostprocessorProducer.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                P4.a aVar;
                int i10;
                synchronized (a.this) {
                    aVar = a.this.f23942g;
                    i10 = a.this.f23943h;
                    a.this.f23942g = null;
                    a.this.f23944i = false;
                }
                if (P4.a.L0(aVar)) {
                    try {
                        a.this.z(aVar, i10);
                        P4.a.i0(aVar);
                    } catch (Throwable th) {
                        P4.a.i0(aVar);
                        throw th;
                    }
                }
                a.this.x();
            }
        }

        public a(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, h0 h0Var, U5.d dVar, f0 f0Var) {
            super(interfaceC1882n);
            this.f23942g = null;
            this.f23943h = 0;
            this.f23944i = false;
            this.f23945j = false;
            this.f23938c = h0Var;
            this.f23940e = dVar;
            this.f23939d = f0Var;
            f0Var.t(new C0303a(c0.this));
        }

        private Map<String, String> A(h0 h0Var, f0 f0Var, U5.d dVar) {
            if (h0Var.g(f0Var, "PostprocessorProducer")) {
                return L4.g.of("Postprocessor", dVar.getName());
            }
            return null;
        }

        private synchronized boolean B() {
            return this.f23941f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C() {
            if (y()) {
                p().b();
            }
        }

        private void D(Throwable th) {
            if (y()) {
                p().a(th);
            }
        }

        private void E(P4.a<O5.e> aVar, int i10) {
            boolean zE = AbstractC1871c.e(i10);
            if ((zE || B()) && !(zE && y())) {
                return;
            }
            p().d(aVar, i10);
        }

        private P4.a<O5.e> G(O5.e eVar) {
            O5.f fVar = (O5.f) eVar;
            P4.a<Bitmap> aVarA = this.f23940e.a(fVar.S0(), c0.this.f23936b);
            try {
                O5.f fVarO0 = O5.f.O0(aVarA, eVar.I0(), fVar.Z(), fVar.I1());
                fVarO0.I(fVar.getExtras());
                return P4.a.T0(fVarO0);
            } finally {
                P4.a.i0(aVarA);
            }
        }

        private synchronized boolean H() {
            if (this.f23941f || !this.f23944i || this.f23945j || !P4.a.L0(this.f23942g)) {
                return false;
            }
            this.f23945j = true;
            return true;
        }

        private boolean I(O5.e eVar) {
            return eVar instanceof O5.f;
        }

        private void J() {
            c0.this.f23937c.execute(new b());
        }

        private void K(P4.a<O5.e> aVar, int i10) {
            synchronized (this) {
                try {
                    if (this.f23941f) {
                        return;
                    }
                    P4.a<O5.e> aVar2 = this.f23942g;
                    this.f23942g = P4.a.b0(aVar);
                    this.f23943h = i10;
                    this.f23944i = true;
                    boolean zH = H();
                    P4.a.i0(aVar2);
                    if (zH) {
                        J();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x() {
            boolean zH;
            synchronized (this) {
                this.f23945j = false;
                zH = H();
            }
            if (zH) {
                J();
            }
        }

        private boolean y() {
            synchronized (this) {
                try {
                    if (this.f23941f) {
                        return false;
                    }
                    P4.a<O5.e> aVar = this.f23942g;
                    this.f23942g = null;
                    this.f23941f = true;
                    P4.a.i0(aVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(P4.a<O5.e> aVar, int i10) {
            L4.k.b(Boolean.valueOf(P4.a.L0(aVar)));
            if (!I(aVar.m0())) {
                E(aVar, i10);
                return;
            }
            this.f23938c.e(this.f23939d, "PostprocessorProducer");
            try {
                try {
                    P4.a<O5.e> aVarG = G(aVar.m0());
                    h0 h0Var = this.f23938c;
                    f0 f0Var = this.f23939d;
                    h0Var.j(f0Var, "PostprocessorProducer", A(h0Var, f0Var, this.f23940e));
                    E(aVarG, i10);
                    P4.a.i0(aVarG);
                } catch (Exception e10) {
                    h0 h0Var2 = this.f23938c;
                    f0 f0Var2 = this.f23939d;
                    h0Var2.k(f0Var2, "PostprocessorProducer", e10, A(h0Var2, f0Var2, this.f23940e));
                    D(e10);
                    P4.a.i0(null);
                }
            } catch (Throwable th) {
                P4.a.i0(null);
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            if (P4.a.L0(aVar)) {
                K(aVar, i10);
            } else if (AbstractC1871c.e(i10)) {
                E(null, i10);
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void g() {
            C();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void h(Throwable th) {
            D(th);
        }
    }

    /* JADX INFO: compiled from: PostprocessorProducer.java */
    class b extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> implements U5.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f23950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private P4.a<O5.e> f23951d;

        /* JADX INFO: compiled from: PostprocessorProducer.java */
        class a extends C1874f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c0 f23953a;

            a(c0 c0Var) {
                this.f23953a = c0Var;
            }

            @Override // com.facebook.imagepipeline.producers.g0
            public void a() {
                if (b.this.r()) {
                    b.this.p().b();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r() {
            synchronized (this) {
                try {
                    if (this.f23950c) {
                        return false;
                    }
                    P4.a<O5.e> aVar = this.f23951d;
                    this.f23951d = null;
                    this.f23950c = true;
                    P4.a.i0(aVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void t(P4.a<O5.e> aVar) {
            synchronized (this) {
                try {
                    if (this.f23950c) {
                        return;
                    }
                    P4.a<O5.e> aVar2 = this.f23951d;
                    this.f23951d = P4.a.b0(aVar);
                    P4.a.i0(aVar2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @SuppressLint({"WrongConstant"})
        private void u() {
            synchronized (this) {
                try {
                    if (this.f23950c) {
                        return;
                    }
                    P4.a<O5.e> aVarB0 = P4.a.b0(this.f23951d);
                    try {
                        p().d(aVarB0, 0);
                    } finally {
                        P4.a.i0(aVarB0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void g() {
            if (r()) {
                p().b();
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void h(Throwable th) {
            if (r()) {
                p().a(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            if (AbstractC1871c.f(i10)) {
                return;
            }
            t(aVar);
            u();
        }

        private b(a aVar, U5.e eVar, f0 f0Var) {
            super(aVar);
            this.f23950c = false;
            this.f23951d = null;
            eVar.b(this);
            f0Var.t(new a(c0.this));
        }
    }

    /* JADX INFO: compiled from: PostprocessorProducer.java */
    class c extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            if (AbstractC1871c.f(i10)) {
                return;
            }
            p().d(aVar, i10);
        }

        private c(a aVar) {
            super(aVar);
        }
    }

    public c0(e0<P4.a<O5.e>> e0Var, H5.d dVar, Executor executor) {
        this.f23935a = (e0) L4.k.g(e0Var);
        this.f23936b = dVar;
        this.f23937c = (Executor) L4.k.g(executor);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        h0 h0VarJ0 = f0Var.j0();
        U5.d dVarL = f0Var.p().l();
        L4.k.g(dVarL);
        a aVar = new a(interfaceC1882n, h0VarJ0, dVarL, f0Var);
        this.f23935a.b(dVarL instanceof U5.e ? new b(aVar, (U5.e) dVarL, f0Var) : new c(aVar), f0Var);
    }
}
