package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: SwallowResultProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class o0<T> implements e0<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0<T> f24025a;

    /* JADX INFO: compiled from: SwallowResultProducer.java */
    class a extends AbstractC1888u<T, Void> {
        a(InterfaceC1882n interfaceC1882n) {
            super(interfaceC1882n);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        protected void i(T t10, int i10) {
            if (AbstractC1871c.e(i10)) {
                p().d(null, i10);
            }
        }
    }

    public o0(e0<T> e0Var) {
        this.f24025a = e0Var;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<Void> interfaceC1882n, f0 f0Var) {
        this.f24025a.b(new a(interfaceC1882n), f0Var);
    }
}
