package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: PostprocessedBitmapMemoryCacheProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class b0 implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I5.x<F4.d, O5.e> f23927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f23928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<P4.a<O5.e>> f23929c;

    /* JADX INFO: compiled from: PostprocessedBitmapMemoryCacheProducer.java */
    public static class a extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final F4.d f23930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f23931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final I5.x<F4.d, O5.e> f23932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f23933f;

        public a(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, F4.d dVar, boolean z10, I5.x<F4.d, O5.e> xVar, boolean z11) {
            super(interfaceC1882n);
            this.f23930c = dVar;
            this.f23931d = z10;
            this.f23932e = xVar;
            this.f23933f = z11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            if (aVar == null) {
                if (AbstractC1871c.e(i10)) {
                    p().d(null, i10);
                }
            } else if (!AbstractC1871c.f(i10) || this.f23931d) {
                P4.a<O5.e> aVarF = this.f23933f ? this.f23932e.f(this.f23930c, aVar) : null;
                try {
                    p().c(1.0f);
                    InterfaceC1882n<P4.a<O5.e>> interfaceC1882nP = p();
                    if (aVarF != null) {
                        aVar = aVarF;
                    }
                    interfaceC1882nP.d(aVar, i10);
                } finally {
                    P4.a.i0(aVarF);
                }
            }
        }
    }

    public b0(I5.x<F4.d, O5.e> xVar, I5.k kVar, e0<P4.a<O5.e>> e0Var) {
        this.f23927a = xVar;
        this.f23928b = kVar;
        this.f23929c = e0Var;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        h0 h0VarJ0 = f0Var.j0();
        U5.b bVarP = f0Var.p();
        Object objC = f0Var.c();
        U5.d dVarL = bVarP.l();
        if (dVarL == null || dVarL.c() == null) {
            this.f23929c.b(interfaceC1882n, f0Var);
            return;
        }
        h0VarJ0.e(f0Var, c());
        F4.d dVarA = this.f23928b.a(bVarP, objC);
        P4.a<O5.e> aVar = f0Var.p().y(1) ? this.f23927a.get(dVarA) : null;
        if (aVar == null) {
            a aVar2 = new a(interfaceC1882n, dVarA, dVarL instanceof U5.e, this.f23927a, f0Var.p().y(2));
            h0VarJ0.j(f0Var, c(), h0VarJ0.g(f0Var, c()) ? L4.g.of("cached_value_found", "false") : null);
            this.f23929c.b(aVar2, f0Var);
        } else {
            h0VarJ0.j(f0Var, c(), h0VarJ0.g(f0Var, c()) ? L4.g.of("cached_value_found", "true") : null);
            h0VarJ0.c(f0Var, "PostprocessedBitmapMemoryCacheProducer", true);
            f0Var.D("memory_bitmap", "postprocessed");
            interfaceC1882n.c(1.0f);
            interfaceC1882n.d(aVar, 1);
            aVar.close();
        }
    }

    protected String c() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
