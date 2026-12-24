package Z3;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements m, b4.h.a, p.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f12594i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f12595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f12596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p024b4.h f12597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f12598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f12599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f12600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f12601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Z3.a f12602h;

    /* JADX INFO: compiled from: Engine.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f12603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p340w0.d<h<?>> f12604b = p299t4.a.d(150, new C0174a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12605c;

        /* JADX INFO: renamed from: Z3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0174a implements t4.a.d<h<?>> {
            C0174a() {
            }

            @Override // t4.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h<?> create() {
                a aVar = a.this;
                return new h<>(aVar.f12603a, aVar.f12604b);
            }
        }

        a(h.e eVar) {
            this.f12603a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.e eVar, Object obj, n nVar, X3.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, X3.m<?>> map, boolean z10, boolean z11, boolean z12, X3.i iVar, h.b<R> bVar) {
            h hVar2 = (h) p284s4.j.d(this.f12604b.b());
            int i12 = this.f12605c;
            this.f12605c = i12 + 1;
            return hVar2.t(eVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z12, iVar, bVar, i12);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p040c4.a f12607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p040c4.a f12608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p040c4.a f12609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final p040c4.a f12610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final m f12611e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final p.a f12612f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final p340w0.d<l<?>> f12613g = p299t4.a.d(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements t4.a.d<l<?>> {
            a() {
            }

            @Override // t4.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l<?> create() {
                b bVar = b.this;
                return new l<>(bVar.f12607a, bVar.f12608b, bVar.f12609c, bVar.f12610d, bVar.f12611e, bVar.f12612f, bVar.f12613g);
            }
        }

        b(p040c4.a aVar, p040c4.a aVar2, p040c4.a aVar3, p040c4.a aVar4, m mVar, p.a aVar5) {
            this.f12607a = aVar;
            this.f12608b = aVar2;
            this.f12609c = aVar3;
            this.f12610d = aVar4;
            this.f12611e = mVar;
            this.f12612f = aVar5;
        }

        <R> l<R> a(X3.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((l) p284s4.j.d(this.f12613g.b())).l(fVar, z10, z11, z12, z13);
        }

        void b() {
            p284s4.e.c(this.f12607a);
            p284s4.e.c(this.f12608b);
            p284s4.e.c(this.f12609c);
            p284s4.e.c(this.f12610d);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p024b4.a.InterfaceC0274a f12615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile p024b4.a f12616b;

        c(p024b4.a.InterfaceC0274a interfaceC0274a) {
            this.f12615a = interfaceC0274a;
        }

        @Override // Z3.h.e
        public p024b4.a a() {
            if (this.f12616b == null) {
                synchronized (this) {
                    try {
                        if (this.f12616b == null) {
                            this.f12616b = this.f12615a.b();
                        }
                        if (this.f12616b == null) {
                            this.f12616b = new p024b4.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f12616b;
        }

        synchronized void b() {
            if (this.f12616b == null) {
                return;
            }
            this.f12616b.clear();
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l<?> f12617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.request.i f12618b;

        d(com.bumptech.glide.request.i iVar, l<?> lVar) {
            this.f12618b = iVar;
            this.f12617a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f12617a.r(this.f12618b);
            }
        }
    }

    public k(p024b4.h hVar, p024b4.a.InterfaceC0274a interfaceC0274a, p040c4.a aVar, p040c4.a aVar2, p040c4.a aVar3, p040c4.a aVar4, boolean z10) {
        this(hVar, interfaceC0274a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private p<?> f(X3.f fVar) {
        v<?> vVarE = this.f12597c.e(fVar);
        if (vVarE == null) {
            return null;
        }
        return vVarE instanceof p ? (p) vVarE : new p<>(vVarE, true, true, fVar, this);
    }

    private p<?> h(X3.f fVar) {
        p<?> pVarE = this.f12602h.e(fVar);
        if (pVarE != null) {
            pVarE.c();
        }
        return pVarE;
    }

    private p<?> i(X3.f fVar) {
        p<?> pVarF = f(fVar);
        if (pVarF != null) {
            pVarF.c();
            this.f12602h.a(fVar, pVarF);
        }
        return pVarF;
    }

    private p<?> j(n nVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        p<?> pVarH = h(nVar);
        if (pVarH != null) {
            if (f12594i) {
                k("Loaded resource from active resources", j10, nVar);
            }
            return pVarH;
        }
        p<?> pVarI = i(nVar);
        if (pVarI == null) {
            return null;
        }
        if (f12594i) {
            k("Loaded resource from cache", j10, nVar);
        }
        return pVarI;
    }

    private static void k(String str, long j10, X3.f fVar) {
        Log.v("Engine", str + " in " + p284s4.f.a(j10) + "ms, key: " + fVar);
    }

    private <R> d n(com.bumptech.glide.e eVar, Object obj, X3.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, X3.m<?>> map, boolean z10, boolean z11, X3.i iVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor, n nVar, long j10) {
        l<?> lVarA = this.f12595a.a(nVar, z15);
        if (lVarA != null) {
            lVarA.a(iVar2, executor);
            if (f12594i) {
                k("Added to existing load", j10, nVar);
            }
            return new d(iVar2, lVarA);
        }
        l<R> lVarA2 = this.f12598d.a(nVar, z12, z13, z14, z15);
        h<R> hVarA = this.f12601g.a(eVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z15, iVar, lVarA2);
        this.f12595a.c(nVar, lVarA2);
        lVarA2.a(iVar2, executor);
        lVarA2.s(hVarA);
        if (f12594i) {
            k("Started new load", j10, nVar);
        }
        return new d(iVar2, lVarA2);
    }

    @Override // Z3.p.a
    public void a(X3.f fVar, p<?> pVar) {
        this.f12602h.d(fVar);
        if (pVar.e()) {
            this.f12597c.c(fVar, pVar);
        } else {
            this.f12599e.a(pVar, false);
        }
    }

    @Override // Z3.m
    public synchronized void b(l<?> lVar, X3.f fVar) {
        this.f12595a.d(fVar, lVar);
    }

    @Override // b4.h.a
    public void c(v<?> vVar) {
        this.f12599e.a(vVar, true);
    }

    @Override // Z3.m
    public synchronized void d(l<?> lVar, X3.f fVar, p<?> pVar) {
        if (pVar != null) {
            try {
                if (pVar.e()) {
                    this.f12602h.a(fVar, pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12595a.d(fVar, lVar);
    }

    public void e() {
        this.f12600f.a().clear();
    }

    public <R> d g(com.bumptech.glide.e eVar, Object obj, X3.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, X3.m<?>> map, boolean z10, boolean z11, X3.i iVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor) {
        long jB = f12594i ? p284s4.f.b() : 0L;
        n nVarA = this.f12596b.a(obj, fVar, i10, i11, map, cls, cls2, iVar);
        synchronized (this) {
            try {
                p<?> pVarJ = j(nVarA, z12, jB);
                if (pVarJ == null) {
                    return n(eVar, obj, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, iVar, z12, z13, z14, z15, iVar2, executor, nVarA, jB);
                }
                iVar2.c(pVarJ, X3.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(v<?> vVar) {
        if (!(vVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) vVar).f();
    }

    public void m() {
        this.f12598d.b();
        this.f12600f.b();
        this.f12602h.g();
    }

    k(p024b4.h hVar, p024b4.a.InterfaceC0274a interfaceC0274a, p040c4.a aVar, p040c4.a aVar2, p040c4.a aVar3, p040c4.a aVar4, s sVar, o oVar, Z3.a aVar5, b bVar, a aVar6, y yVar, boolean z10) {
        this.f12597c = hVar;
        c cVar = new c(interfaceC0274a);
        this.f12600f = cVar;
        Z3.a aVar7 = aVar5 == null ? new Z3.a(z10) : aVar5;
        this.f12602h = aVar7;
        aVar7.f(this);
        this.f12596b = oVar == null ? new o() : oVar;
        this.f12595a = sVar == null ? new s() : sVar;
        this.f12598d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f12601g = aVar6 == null ? new a(cVar) : aVar6;
        this.f12599e = yVar == null ? new y() : yVar;
        hVar.d(this);
    }
}
