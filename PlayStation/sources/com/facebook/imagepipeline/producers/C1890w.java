package com.facebook.imagepipeline.producers;

import K5.InterfaceC0776c;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskCacheReadProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1890w implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4.n<InterfaceC0776c> f24089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f24090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<O5.j> f24091c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w$a */
    /* JADX INFO: compiled from: DiskCacheReadProducer.java */
    class a implements S2.d<O5.j, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f24092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0 f24093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1882n f24094c;

        a(h0 h0Var, f0 f0Var, InterfaceC1882n interfaceC1882n) {
            this.f24092a = h0Var;
            this.f24093b = f0Var;
            this.f24094c = interfaceC1882n;
        }

        @Override // S2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(S2.f<O5.j> fVar) {
            if (C1890w.f(fVar)) {
                this.f24092a.d(this.f24093b, "DiskCacheProducer", null);
                this.f24094c.b();
            } else if (fVar.n()) {
                this.f24092a.k(this.f24093b, "DiskCacheProducer", fVar.i(), null);
                C1890w.this.f24091c.b(this.f24094c, this.f24093b);
            } else {
                O5.j jVarJ = fVar.j();
                if (jVarJ != null) {
                    h0 h0Var = this.f24092a;
                    f0 f0Var = this.f24093b;
                    h0Var.j(f0Var, "DiskCacheProducer", C1890w.e(h0Var, f0Var, true, jVarJ.j0()));
                    this.f24092a.c(this.f24093b, "DiskCacheProducer", true);
                    this.f24093b.i0("disk");
                    this.f24094c.c(1.0f);
                    this.f24094c.d(jVarJ, 1);
                    jVarJ.close();
                } else {
                    h0 h0Var2 = this.f24092a;
                    f0 f0Var2 = this.f24093b;
                    h0Var2.j(f0Var2, "DiskCacheProducer", C1890w.e(h0Var2, f0Var2, false, 0));
                    C1890w.this.f24091c.b(this.f24094c, this.f24093b);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w$b */
    /* JADX INFO: compiled from: DiskCacheReadProducer.java */
    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f24096a;

        b(AtomicBoolean atomicBoolean) {
            this.f24096a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f24096a.set(true);
        }
    }

    public C1890w(L4.n<InterfaceC0776c> nVar, I5.k kVar, e0<O5.j> e0Var) {
        this.f24089a = nVar;
        this.f24090b = kVar;
        this.f24091c = e0Var;
    }

    static Map<String, String> e(h0 h0Var, f0 f0Var, boolean z10, int i10) {
        if (h0Var.g(f0Var, "DiskCacheProducer")) {
            return z10 ? L4.g.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : L4.g.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(S2.f<?> fVar) {
        return fVar.l() || (fVar.n() && (fVar.i() instanceof CancellationException));
    }

    private void g(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        if (f0Var.v0().d() < U5.b.c.DISK_CACHE.d()) {
            this.f24091c.b(interfaceC1882n, f0Var);
        } else {
            f0Var.D("disk", "nil-result_read");
            interfaceC1882n.d(null, 1);
        }
    }

    private S2.d<O5.j, Void> h(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        return new a(f0Var.j0(), f0Var, interfaceC1882n);
    }

    private void i(AtomicBoolean atomicBoolean, f0 f0Var) {
        f0Var.t(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        U5.b bVarP = f0Var.p();
        if (!f0Var.p().y(16)) {
            g(interfaceC1882n, f0Var);
            return;
        }
        f0Var.j0().e(f0Var, "DiskCacheProducer");
        F4.d dVarC = this.f24090b.c(bVarP, f0Var.c());
        InterfaceC0776c interfaceC0776c = this.f24089a.get();
        I5.j jVarA = C1889v.a(bVarP, interfaceC0776c.b(), interfaceC0776c.c(), interfaceC0776c.a());
        if (jVarA != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            jVarA.m(dVarC, atomicBoolean).e(h(interfaceC1882n, f0Var));
            i(atomicBoolean, f0Var);
        } else {
            f0Var.j0().k(f0Var, "DiskCacheProducer", new C1889v.a("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarP.c().ordinal()).toString()), null);
            g(interfaceC1882n, f0Var);
        }
    }
}
