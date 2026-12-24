package com.facebook.imagepipeline.datasource;

import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.f0;
import com.facebook.imagepipeline.producers.m0;

/* JADX INFO: compiled from: CloseableProducerToDataSourceAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class c<T> extends a<P4.a<T>> {
    private c(e0<P4.a<T>> e0Var, m0 m0Var, Q5.d dVar) {
        super(e0Var, m0Var, dVar);
    }

    public static <T> com.facebook.datasource.c<P4.a<T>> G(e0<P4.a<T>> e0Var, m0 m0Var, Q5.d dVar) {
        if (V5.b.d()) {
            V5.b.a("CloseableProducerToDataSourceAdapter#create");
        }
        c cVar = new c(e0Var, m0Var, dVar);
        if (V5.b.d()) {
            V5.b.b();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.datasource.a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void g(P4.a<T> aVar) {
        P4.a.i0(aVar);
    }

    @Override // com.facebook.datasource.a, com.facebook.datasource.c
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public P4.a<T> getResult() {
        return P4.a.b0((P4.a) super.getResult());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.datasource.a
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void E(P4.a<T> aVar, int i10, f0 f0Var) {
        super.E(P4.a.b0(aVar), i10, f0Var);
    }
}
