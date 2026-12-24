package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapPrepareProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1878j implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0<P4.a<O5.e>> f23979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23982d;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j$a */
    /* JADX INFO: compiled from: BitmapPrepareProducer.java */
    private static class a extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f23984d;

        a(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, int i10, int i11) {
            super(interfaceC1882n);
            this.f23983c = i10;
            this.f23984d = i11;
        }

        private void q(P4.a<O5.e> aVar) {
            O5.e eVarM0;
            Bitmap bitmapS0;
            int rowBytes;
            if (aVar == null || !aVar.B0() || (eVarM0 = aVar.m0()) == null || eVarM0.getClosed() || !(eVarM0 instanceof O5.f) || (bitmapS0 = ((O5.f) eVarM0).S0()) == null || (rowBytes = bitmapS0.getRowBytes() * bitmapS0.getHeight()) < this.f23983c || rowBytes > this.f23984d) {
                return;
            }
            bitmapS0.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            q(aVar);
            p().d(aVar, i10);
        }
    }

    public C1878j(e0<P4.a<O5.e>> e0Var, int i10, int i11, boolean z10) {
        L4.k.b(Boolean.valueOf(i10 <= i11));
        this.f23979a = (e0) L4.k.g(e0Var);
        this.f23980b = i10;
        this.f23981c = i11;
        this.f23982d = z10;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        if (!f0Var.S() || this.f23982d) {
            this.f23979a.b(new a(interfaceC1882n, this.f23980b, this.f23981c), f0Var);
        } else {
            this.f23979a.b(interfaceC1882n, f0Var);
        }
    }
}
