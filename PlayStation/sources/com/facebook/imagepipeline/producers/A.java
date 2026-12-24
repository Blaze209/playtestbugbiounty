package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: EncodedMemoryCacheProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class A implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I5.x<F4.d, O4.h> f23780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f23781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<O5.j> f23782c;

    /* JADX INFO: compiled from: EncodedMemoryCacheProducer.java */
    private static class a extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final I5.x<F4.d, O4.h> f23783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final F4.d f23784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f23785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f23786f;

        public a(InterfaceC1882n<O5.j> interfaceC1882n, I5.x<F4.d, O4.h> xVar, F4.d dVar, boolean z10, boolean z11) {
            super(interfaceC1882n);
            this.f23783c = xVar;
            this.f23784d = dVar;
            this.f23785e = z10;
            this.f23786f = z11;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            try {
                if (V5.b.d()) {
                    V5.b.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!AbstractC1871c.f(i10) && jVar != null && !AbstractC1871c.m(i10, 10) && jVar.T() != B5.c.f970d) {
                    P4.a<O4.h> aVarA = jVar.A();
                    if (aVarA != null) {
                        try {
                            P4.a<O4.h> aVarF = (this.f23786f && this.f23785e) ? this.f23783c.f(this.f23784d, aVarA) : null;
                            P4.a.i0(aVarA);
                            if (aVarF != null) {
                                try {
                                    O5.j jVar2 = new O5.j(aVarF);
                                    jVar2.t(jVar);
                                    P4.a.i0(aVarF);
                                    try {
                                        p().c(1.0f);
                                        p().d(jVar2, i10);
                                        O5.j.p(jVar2);
                                        if (V5.b.d()) {
                                            V5.b.b();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        O5.j.p(jVar2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    P4.a.i0(aVarF);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            P4.a.i0(aVarA);
                            throw th3;
                        }
                    }
                    p().d(jVar, i10);
                    if (V5.b.d()) {
                        V5.b.b();
                        return;
                    }
                    return;
                }
                p().d(jVar, i10);
                if (V5.b.d()) {
                    V5.b.b();
                }
            } catch (Throwable th4) {
                if (V5.b.d()) {
                    V5.b.b();
                }
                throw th4;
            }
        }
    }

    public A(I5.x<F4.d, O4.h> xVar, I5.k kVar, e0<O5.j> e0Var) {
        this.f23780a = xVar;
        this.f23781b = kVar;
        this.f23782c = e0Var;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        try {
            if (V5.b.d()) {
                V5.b.a("EncodedMemoryCacheProducer#produceResults");
            }
            h0 h0VarJ0 = f0Var.j0();
            h0VarJ0.e(f0Var, "EncodedMemoryCacheProducer");
            F4.d dVarC = this.f23781b.c(f0Var.p(), f0Var.c());
            P4.a<O4.h> aVar = f0Var.p().y(4) ? this.f23780a.get(dVarC) : null;
            try {
                if (aVar != null) {
                    O5.j jVar = new O5.j(aVar);
                    try {
                        h0VarJ0.j(f0Var, "EncodedMemoryCacheProducer", h0VarJ0.g(f0Var, "EncodedMemoryCacheProducer") ? L4.g.of("cached_value_found", "true") : null);
                        h0VarJ0.c(f0Var, "EncodedMemoryCacheProducer", true);
                        f0Var.i0("memory_encoded");
                        interfaceC1882n.c(1.0f);
                        interfaceC1882n.d(jVar, 1);
                        O5.j.p(jVar);
                        P4.a.i0(aVar);
                        if (V5.b.d()) {
                            V5.b.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        O5.j.p(jVar);
                        throw th;
                    }
                }
                if (f0Var.v0().d() < U5.b.c.ENCODED_MEMORY_CACHE.d()) {
                    a aVar2 = new a(interfaceC1882n, this.f23780a, dVarC, f0Var.p().y(8), f0Var.A().getExperiments().getIsEncodedCacheEnabled());
                    h0VarJ0.j(f0Var, "EncodedMemoryCacheProducer", h0VarJ0.g(f0Var, "EncodedMemoryCacheProducer") ? L4.g.of("cached_value_found", "false") : null);
                    this.f23782c.b(aVar2, f0Var);
                    P4.a.i0(aVar);
                    if (V5.b.d()) {
                        V5.b.b();
                        return;
                    }
                    return;
                }
                h0VarJ0.j(f0Var, "EncodedMemoryCacheProducer", h0VarJ0.g(f0Var, "EncodedMemoryCacheProducer") ? L4.g.of("cached_value_found", "false") : null);
                h0VarJ0.c(f0Var, "EncodedMemoryCacheProducer", false);
                f0Var.D("memory_encoded", "nil-result");
                interfaceC1882n.d(null, 1);
                P4.a.i0(aVar);
                if (V5.b.d()) {
                    V5.b.b();
                }
            } catch (Throwable th2) {
                P4.a.i0(aVar);
                throw th2;
            }
        } catch (Throwable th3) {
            if (V5.b.d()) {
                V5.b.b();
            }
            throw th3;
        }
    }
}
