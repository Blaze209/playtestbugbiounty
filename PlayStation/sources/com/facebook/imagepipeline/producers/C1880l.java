package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchOnSeparateImagesProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1880l implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0<O5.j> f24001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0<O5.j> f24002b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l$a */
    /* JADX INFO: compiled from: BranchOnSeparateImagesProducer.java */
    private class a extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f0 f24003c;

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void h(Throwable th) {
            C1880l.this.f24002b.b(p(), this.f24003c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            U5.b bVarP = this.f24003c.p();
            boolean zE = AbstractC1871c.e(i10);
            boolean zC = w0.c(jVar, bVarP.r());
            if (jVar != null && (zC || bVarP.j())) {
                if (zE && zC) {
                    p().d(jVar, i10);
                } else {
                    p().d(jVar, AbstractC1871c.o(i10, 1));
                }
            }
            if (!zE || zC || bVarP.i()) {
                return;
            }
            O5.j.p(jVar);
            C1880l.this.f24002b.b(p(), this.f24003c);
        }

        private a(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
            super(interfaceC1882n);
            this.f24003c = f0Var;
        }
    }

    public C1880l(e0<O5.j> e0Var, e0<O5.j> e0Var2) {
        this.f24001a = e0Var;
        this.f24002b = e0Var2;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        this.f24001a.b(new a(interfaceC1882n, f0Var), f0Var);
    }
}
