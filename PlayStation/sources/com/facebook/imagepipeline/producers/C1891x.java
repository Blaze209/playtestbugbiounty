package com.facebook.imagepipeline.producers;

import K5.InterfaceC0776c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskCacheWriteProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1891x implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4.n<InterfaceC0776c> f24099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f24100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<O5.j> f24101c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.x$a */
    /* JADX INFO: compiled from: DiskCacheWriteProducer.java */
    private static class a extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f24102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final L4.n<InterfaceC0776c> f24103d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final I5.k f24104e;

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            this.f24102c.j0().e(this.f24102c, "DiskCacheWriteProducer");
            if (AbstractC1871c.f(i10) || jVar == null || AbstractC1871c.m(i10, 10) || jVar.T() == B5.c.f970d) {
                this.f24102c.j0().j(this.f24102c, "DiskCacheWriteProducer", null);
                p().d(jVar, i10);
                return;
            }
            U5.b bVarP = this.f24102c.p();
            F4.d dVarC = this.f24104e.c(bVarP, this.f24102c.c());
            InterfaceC0776c interfaceC0776c = this.f24103d.get();
            I5.j jVarA = C1889v.a(bVarP, interfaceC0776c.b(), interfaceC0776c.c(), interfaceC0776c.a());
            if (jVarA != null) {
                jVarA.p(dVarC, jVar);
                this.f24102c.j0().j(this.f24102c, "DiskCacheWriteProducer", null);
                p().d(jVar, i10);
                return;
            }
            this.f24102c.j0().k(this.f24102c, "DiskCacheWriteProducer", new C1889v.a("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarP.c().ordinal()).toString()), null);
            p().d(jVar, i10);
        }

        private a(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var, L4.n<InterfaceC0776c> nVar, I5.k kVar) {
            super(interfaceC1882n);
            this.f24102c = f0Var;
            this.f24103d = nVar;
            this.f24104e = kVar;
        }
    }

    public C1891x(L4.n<InterfaceC0776c> nVar, I5.k kVar, e0<O5.j> e0Var) {
        this.f24099a = nVar;
        this.f24100b = kVar;
        this.f24101c = e0Var;
    }

    private void c(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        if (f0Var.v0().d() >= U5.b.c.DISK_CACHE.d()) {
            f0Var.D("disk", "nil-result_write");
            interfaceC1882n.d(null, 1);
        } else {
            if (f0Var.p().y(32)) {
                interfaceC1882n = new a(interfaceC1882n, f0Var, this.f24099a, this.f24100b);
            }
            this.f24101c.b(interfaceC1882n, f0Var);
        }
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        c(interfaceC1882n, f0Var);
    }
}
