package com.facebook.imagepipeline.producers;

import I5.C0748d;
import K5.InterfaceC0776c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapProbeProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1879k implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I5.x<F4.d, O4.h> f23987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L4.n<InterfaceC0776c> f23988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I5.k f23989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e0<P4.a<O5.e>> f23990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0748d<F4.d> f23991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0748d<F4.d> f23992f;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k$a */
    /* JADX INFO: compiled from: BitmapProbeProducer.java */
    private static class a extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f23993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final I5.x<F4.d, O4.h> f23994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final L4.n<InterfaceC0776c> f23995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final I5.k f23996f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C0748d<F4.d> f23997g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final C0748d<F4.d> f23998h;

        public a(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var, I5.x<F4.d, O4.h> xVar, L4.n<InterfaceC0776c> nVar, I5.k kVar, C0748d<F4.d> c0748d, C0748d<F4.d> c0748d2) {
            super(interfaceC1882n);
            this.f23993c = f0Var;
            this.f23994d = xVar;
            this.f23995e = nVar;
            this.f23996f = kVar;
            this.f23997g = c0748d;
            this.f23998h = c0748d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            boolean zD;
            try {
                if (V5.b.d()) {
                    V5.b.a("BitmapProbeProducer#onNewResultImpl");
                }
                if (!AbstractC1871c.f(i10) && aVar != null && !AbstractC1871c.m(i10, 8)) {
                    U5.b bVarP = this.f23993c.p();
                    F4.d dVarC = this.f23996f.c(bVarP, this.f23993c.c());
                    String str = (String) this.f23993c.T("origin");
                    if (str != null && str.equals("memory_bitmap")) {
                        if (this.f23993c.A().getExperiments().getIsEncodedMemoryCacheProbingEnabled() && !this.f23997g.b(dVarC)) {
                            this.f23994d.c(dVarC);
                            this.f23997g.a(dVarC);
                        }
                        if (this.f23993c.A().getExperiments().getIsDiskCacheProbingEnabled() && !this.f23998h.b(dVarC)) {
                            boolean z10 = bVarP.c() == U5.b.EnumC0134b.SMALL;
                            InterfaceC0776c interfaceC0776c = this.f23995e.get();
                            (z10 ? interfaceC0776c.b() : interfaceC0776c.c()).f(dVarC);
                            this.f23998h.a(dVarC);
                        }
                    }
                    p().d(aVar, i10);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                p().d(aVar, i10);
            } finally {
                if (V5.b.d()) {
                    V5.b.b();
                }
            }
        }
    }

    public C1879k(I5.x<F4.d, O4.h> xVar, L4.n<InterfaceC0776c> nVar, I5.k kVar, C0748d<F4.d> c0748d, C0748d<F4.d> c0748d2, e0<P4.a<O5.e>> e0Var) {
        this.f23987a = xVar;
        this.f23988b = nVar;
        this.f23989c = kVar;
        this.f23991e = c0748d;
        this.f23992f = c0748d2;
        this.f23990d = e0Var;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        try {
            if (V5.b.d()) {
                V5.b.a("BitmapProbeProducer#produceResults");
            }
            h0 h0VarJ0 = f0Var.j0();
            h0VarJ0.e(f0Var, c());
            a aVar = new a(interfaceC1882n, f0Var, this.f23987a, this.f23988b, this.f23989c, this.f23991e, this.f23992f);
            h0VarJ0.j(f0Var, "BitmapProbeProducer", null);
            if (V5.b.d()) {
                V5.b.a("mInputProducer.produceResult");
            }
            this.f23990d.b(aVar, f0Var);
            if (V5.b.d()) {
                V5.b.b();
            }
        } finally {
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    protected String c() {
        return "BitmapProbeProducer";
    }
}
