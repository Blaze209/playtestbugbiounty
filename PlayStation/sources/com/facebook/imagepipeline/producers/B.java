package com.facebook.imagepipeline.producers;

import I5.C0748d;
import K5.InterfaceC0776c;

/* JADX INFO: compiled from: EncodedProbeProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class B implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4.n<InterfaceC0776c> f23787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f23788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<O5.j> f23789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0748d<F4.d> f23790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0748d<F4.d> f23791e;

    /* JADX INFO: compiled from: EncodedProbeProducer.java */
    private static class a extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f23792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final L4.n<InterfaceC0776c> f23793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final I5.k f23794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C0748d<F4.d> f23795f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C0748d<F4.d> f23796g;

        public a(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var, L4.n<InterfaceC0776c> nVar, I5.k kVar, C0748d<F4.d> c0748d, C0748d<F4.d> c0748d2) {
            super(interfaceC1882n);
            this.f23792c = f0Var;
            this.f23793d = nVar;
            this.f23794e = kVar;
            this.f23795f = c0748d;
            this.f23796g = c0748d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            boolean zD;
            try {
                if (V5.b.d()) {
                    V5.b.a("EncodedProbeProducer#onNewResultImpl");
                }
                if (!AbstractC1871c.f(i10) && jVar != null && !AbstractC1871c.m(i10, 10) && jVar.T() != B5.c.f970d) {
                    U5.b bVarP = this.f23792c.p();
                    F4.d dVarC = this.f23794e.c(bVarP, this.f23792c.c());
                    this.f23795f.a(dVarC);
                    if ("memory_encoded".equals(this.f23792c.T("origin"))) {
                        if (!this.f23796g.b(dVarC)) {
                            boolean z10 = bVarP.c() == U5.b.EnumC0134b.SMALL;
                            InterfaceC0776c interfaceC0776c = this.f23793d.get();
                            (z10 ? interfaceC0776c.b() : interfaceC0776c.c()).f(dVarC);
                            this.f23796g.a(dVarC);
                        }
                    } else if ("disk".equals(this.f23792c.T("origin"))) {
                        this.f23796g.a(dVarC);
                    }
                    p().d(jVar, i10);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                p().d(jVar, i10);
            } finally {
                if (V5.b.d()) {
                    V5.b.b();
                }
            }
        }
    }

    public B(L4.n<InterfaceC0776c> nVar, I5.k kVar, C0748d c0748d, C0748d c0748d2, e0<O5.j> e0Var) {
        this.f23787a = nVar;
        this.f23788b = kVar;
        this.f23790d = c0748d;
        this.f23791e = c0748d2;
        this.f23789c = e0Var;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        try {
            if (V5.b.d()) {
                V5.b.a("EncodedProbeProducer#produceResults");
            }
            h0 h0VarJ0 = f0Var.j0();
            h0VarJ0.e(f0Var, c());
            a aVar = new a(interfaceC1882n, f0Var, this.f23787a, this.f23788b, this.f23790d, this.f23791e);
            h0VarJ0.j(f0Var, "EncodedProbeProducer", null);
            if (V5.b.d()) {
                V5.b.a("mInputProducer.produceResult");
            }
            this.f23789c.b(aVar, f0Var);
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
        return "EncodedProbeProducer";
    }
}
