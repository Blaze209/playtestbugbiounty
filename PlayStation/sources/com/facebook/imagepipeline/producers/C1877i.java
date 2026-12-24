package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapMemoryCacheProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1877i implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I5.x<F4.d, O5.e> f23973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f23974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<P4.a<O5.e>> f23975c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i$a */
    /* JADX INFO: compiled from: BitmapMemoryCacheProducer.java */
    class a extends AbstractC1888u<P4.a<O5.e>, P4.a<O5.e>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ F4.d f23976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f23977d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1882n interfaceC1882n, F4.d dVar, boolean z10) {
            super(interfaceC1882n);
            this.f23976c = dVar;
            this.f23977d = z10;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(P4.a<O5.e> aVar, int i10) {
            P4.a<O5.e> aVar2;
            try {
                if (V5.b.d()) {
                    V5.b.a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zE = AbstractC1871c.e(i10);
                if (aVar == null) {
                    if (zE) {
                        p().d(null, i10);
                    }
                    if (V5.b.d()) {
                        V5.b.b();
                        return;
                    }
                    return;
                }
                if (!aVar.m0().E1() && !AbstractC1871c.n(i10, 8)) {
                    if (!zE && (aVar2 = C1877i.this.f23973a.get(this.f23976c)) != null) {
                        try {
                            O5.o oVarI0 = aVar.m0().I0();
                            O5.o oVarI1 = aVar2.m0().I0();
                            if (oVarI1.a() || oVarI1.c() >= oVarI0.c()) {
                                p().d(aVar2, i10);
                                P4.a.i0(aVar2);
                                if (V5.b.d()) {
                                    V5.b.b();
                                    return;
                                }
                                return;
                            }
                            P4.a.i0(aVar2);
                        } catch (Throwable th) {
                            P4.a.i0(aVar2);
                            throw th;
                        }
                    }
                    P4.a<O5.e> aVarF = this.f23977d ? C1877i.this.f23973a.f(this.f23976c, aVar) : null;
                    if (zE) {
                        try {
                            p().c(1.0f);
                        } catch (Throwable th2) {
                            P4.a.i0(aVarF);
                            throw th2;
                        }
                    }
                    InterfaceC1882n<P4.a<O5.e>> interfaceC1882nP = p();
                    if (aVarF != null) {
                        aVar = aVarF;
                    }
                    interfaceC1882nP.d(aVar, i10);
                    P4.a.i0(aVarF);
                    if (V5.b.d()) {
                        V5.b.b();
                        return;
                    }
                    return;
                }
                p().d(aVar, i10);
                if (V5.b.d()) {
                    V5.b.b();
                }
            } catch (Throwable th3) {
                if (V5.b.d()) {
                    V5.b.b();
                }
                throw th3;
            }
        }
    }

    public C1877i(I5.x<F4.d, O5.e> xVar, I5.k kVar, e0<P4.a<O5.e>> e0Var) {
        this.f23973a = xVar;
        this.f23974b = kVar;
        this.f23975c = e0Var;
    }

    private static void f(O5.k kVar, f0 f0Var) {
        f0Var.I(kVar.getExtras());
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        boolean zD;
        try {
            if (V5.b.d()) {
                V5.b.a("BitmapMemoryCacheProducer#produceResults");
            }
            h0 h0VarJ0 = f0Var.j0();
            h0VarJ0.e(f0Var, e());
            F4.d dVarB = this.f23974b.b(f0Var.p(), f0Var.c());
            P4.a<O5.e> aVar = f0Var.p().y(1) ? this.f23973a.get(dVarB) : null;
            if (aVar != null) {
                f(aVar.m0(), f0Var);
                boolean zA = aVar.m0().I0().a();
                if (zA) {
                    h0VarJ0.j(f0Var, e(), h0VarJ0.g(f0Var, e()) ? L4.g.of("cached_value_found", "true") : null);
                    h0VarJ0.c(f0Var, e(), true);
                    f0Var.D("memory_bitmap", d());
                    interfaceC1882n.c(1.0f);
                }
                interfaceC1882n.d(aVar, AbstractC1871c.l(zA));
                aVar.close();
                if (zA) {
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (f0Var.v0().d() >= U5.b.c.BITMAP_MEMORY_CACHE.d()) {
                h0VarJ0.j(f0Var, e(), h0VarJ0.g(f0Var, e()) ? L4.g.of("cached_value_found", "false") : null);
                h0VarJ0.c(f0Var, e(), false);
                f0Var.D("memory_bitmap", d());
                interfaceC1882n.d(null, 1);
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            InterfaceC1882n<P4.a<O5.e>> interfaceC1882nG = g(interfaceC1882n, dVarB, f0Var.p().y(2));
            h0VarJ0.j(f0Var, e(), h0VarJ0.g(f0Var, e()) ? L4.g.of("cached_value_found", "false") : null);
            if (V5.b.d()) {
                V5.b.a("mInputProducer.produceResult");
            }
            this.f23975c.b(interfaceC1882nG, f0Var);
            if (V5.b.d()) {
                V5.b.b();
            }
        } finally {
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    protected String d() {
        return "pipe_bg";
    }

    protected String e() {
        return "BitmapMemoryCacheProducer";
    }

    protected InterfaceC1882n<P4.a<O5.e>> g(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, F4.d dVar, boolean z10) {
        return new a(interfaceC1882n, dVar, z10);
    }
}
