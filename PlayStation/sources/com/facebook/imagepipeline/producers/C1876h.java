package com.facebook.imagepipeline.producers;

import android.util.Pair;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapMemoryCacheKeyMultiplexProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1876h extends V<Pair<F4.d, U5.b.c>, P4.a<O5.e>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final I5.k f23972f;

    public C1876h(I5.k kVar, e0 e0Var) {
        super(e0Var, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt");
        this.f23972f = kVar;
    }

    @Override // com.facebook.imagepipeline.producers.V
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public P4.a<O5.e> g(P4.a<O5.e> aVar) {
        return P4.a.b0(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.V
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair<F4.d, U5.b.c> j(f0 f0Var) {
        return Pair.create(this.f23972f.b(f0Var.p(), f0Var.c()), f0Var.v0());
    }
}
