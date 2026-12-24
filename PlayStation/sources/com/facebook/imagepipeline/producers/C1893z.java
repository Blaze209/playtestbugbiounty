package com.facebook.imagepipeline.producers;

import android.util.Pair;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EncodedCacheKeyMultiplexProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1893z extends V<Pair<F4.d, U5.b.c>, O5.j> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final I5.k f24105f;

    public C1893z(I5.k kVar, boolean z10, e0 e0Var) {
        super(e0Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", z10);
        this.f24105f = kVar;
    }

    @Override // com.facebook.imagepipeline.producers.V
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public O5.j g(O5.j jVar) {
        return O5.j.c(jVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.V
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair<F4.d, U5.b.c> j(f0 f0Var) {
        return Pair.create(this.f24105f.c(f0Var.p(), f0Var.c()), f0Var.v0());
    }
}
