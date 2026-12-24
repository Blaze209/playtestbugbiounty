package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddImageTransformMetaDataProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1869a implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0<O5.j> f23926a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AddImageTransformMetaDataProducer.java */
    private static class C0302a extends AbstractC1888u<O5.j, O5.j> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            if (jVar == null) {
                p().d(null, i10);
                return;
            }
            if (!O5.j.T0(jVar)) {
                jVar.b1();
            }
            p().d(jVar, i10);
        }

        private C0302a(InterfaceC1882n<O5.j> interfaceC1882n) {
            super(interfaceC1882n);
        }
    }

    public C1869a(e0<O5.j> e0Var) {
        this.f23926a = e0Var;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        this.f23926a.b(new C0302a(interfaceC1882n), f0Var);
    }
}
