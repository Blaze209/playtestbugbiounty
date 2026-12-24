package Z4;

import I5.x;
import L4.i;
import L4.k;
import L4.n;
import O5.l;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p105g5.C2338a;
import p105g5.InterfaceC2340c;
import p105g5.p;
import p105g5.r;

/* JADX INFO: compiled from: PipelineDraweeController.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends p057d5.a<P4.a<O5.e>, l> {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Class<?> f12732M = e.class;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final N5.a f12733A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final L4.f<N5.a> f12734B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final x<F4.d, O5.e> f12735C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private F4.d f12736D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private n<com.facebook.datasource.c<P4.a<O5.e>>> f12737E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f12738F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private L4.f<N5.a> f12739G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p008a5.a f12740H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Set<Q5.e> f12741I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private U5.b f12742J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private U5.b[] f12743K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private U5.b f12744L;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Resources f12745z;

    public e(Resources resources, p041c5.a aVar, N5.a aVar2, Executor executor, x<F4.d, O5.e> xVar, L4.f<N5.a> fVar) {
        super(aVar, executor, null, null);
        this.f12745z = resources;
        this.f12733A = new a(resources, aVar2);
        this.f12734B = fVar;
        this.f12735C = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p k0(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof p) {
            return (p) drawable;
        }
        if (drawable instanceof InterfaceC2340c) {
            return k0(((InterfaceC2340c) drawable).s());
        }
        if (drawable instanceof C2338a) {
            C2338a c2338a = (C2338a) drawable;
            int iD = c2338a.d();
            for (int i10 = 0; i10 < iD; i10++) {
                p pVarK0 = k0(c2338a.b(i10));
                if (pVarK0 != null) {
                    return pVarK0;
                }
            }
        }
        return null;
    }

    private void q0(n<com.facebook.datasource.c<P4.a<O5.e>>> nVar) {
        this.f12737E = nVar;
        u0(null);
    }

    private Drawable t0(L4.f<N5.a> fVar, O5.e eVar) {
        Drawable drawableA;
        if (fVar == null) {
            return null;
        }
        for (N5.a aVar : fVar) {
            if (aVar.b(eVar) && (drawableA = aVar.a(eVar)) != null) {
                return drawableA;
            }
        }
        return null;
    }

    private void u0(O5.e eVar) {
        if (this.f12738F) {
            if (r() == null) {
                p073e5.a aVar = new p073e5.a();
                j(new p089f5.a(aVar));
                a0(aVar);
            }
            if (r() instanceof p073e5.a) {
                B0(eVar, (p073e5.a) r());
            }
        }
    }

    public void A0(boolean z10) {
        this.f12738F = z10;
    }

    protected void B0(O5.e eVar, p073e5.a aVar) {
        p pVarK0;
        aVar.j(v());
        p150j5.b bVarB = b();
        r rVarA = null;
        if (bVarB != null && (pVarK0 = k0(bVarB.e())) != null) {
            rVarA = pVarK0.getMScaleType();
        }
        aVar.m(rVarA);
        String strM0 = m0();
        if (strM0 != null) {
            aVar.b("cc", strM0);
        }
        if (eVar == null) {
            aVar.i();
        } else {
            aVar.k(eVar.getWidth(), eVar.getHeight());
            aVar.l(eVar.q());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p057d5.a
    protected void P(Drawable drawable) {
        if (drawable instanceof Y4.a) {
            ((Y4.a) drawable).a();
        }
    }

    @Override // p057d5.a, p150j5.a
    public void f(p150j5.b bVar) {
        super.f(bVar);
        u0(null);
    }

    public synchronized void i0(Q5.e eVar) {
        try {
            if (this.f12741I == null) {
                this.f12741I = new HashSet();
            }
            this.f12741I.add(eVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.a
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public Drawable l(P4.a<O5.e> aVar) {
        try {
            if (V5.b.d()) {
                V5.b.a("PipelineDraweeController#createDrawable");
            }
            k.i(P4.a.L0(aVar));
            O5.e eVarM0 = aVar.m0();
            u0(eVarM0);
            Drawable drawableT0 = t0(this.f12739G, eVarM0);
            if (drawableT0 != null) {
                if (V5.b.d()) {
                    V5.b.b();
                }
                return drawableT0;
            }
            Drawable drawableT1 = t0(this.f12734B, eVarM0);
            if (drawableT1 != null) {
                if (V5.b.d()) {
                    V5.b.b();
                }
                return drawableT1;
            }
            Drawable drawableA = this.f12733A.a(eVarM0);
            if (drawableA != null) {
                if (V5.b.d()) {
                    V5.b.b();
                }
                return drawableA;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + eVarM0);
        } catch (Throwable th) {
            if (V5.b.d()) {
                V5.b.b();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.a
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public P4.a<O5.e> n() {
        F4.d dVar;
        if (V5.b.d()) {
            V5.b.a("PipelineDraweeController#getCachedImage");
        }
        try {
            x<F4.d, O5.e> xVar = this.f12735C;
            if (xVar != null && (dVar = this.f12736D) != null) {
                P4.a<O5.e> aVar = xVar.get(dVar);
                if (aVar == null || aVar.m0().I0().a()) {
                    return aVar;
                }
                aVar.close();
                return null;
            }
            return null;
        } finally {
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    protected String m0() {
        Object objO = o();
        if (objO == null) {
            return null;
        }
        return objO.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.a
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public int x(P4.a<O5.e> aVar) {
        if (aVar != null) {
            return aVar.v0();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.a
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public l y(P4.a<O5.e> aVar) {
        k.i(P4.a.L0(aVar));
        return aVar.m0().l();
    }

    public synchronized Q5.e p0() {
        Set<Q5.e> set = this.f12741I;
        if (set == null) {
            return null;
        }
        return new Q5.c(set);
    }

    public void r0(n<com.facebook.datasource.c<P4.a<O5.e>>> nVar, String str, F4.d dVar, Object obj, L4.f<N5.a> fVar) {
        if (V5.b.d()) {
            V5.b.a("PipelineDraweeController#initialize");
        }
        super.D(str, obj);
        q0(nVar);
        this.f12736D = dVar;
        z0(fVar);
        u0(null);
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    @Override // p057d5.a
    protected com.facebook.datasource.c<P4.a<O5.e>> s() {
        if (V5.b.d()) {
            V5.b.a("PipelineDraweeController#getDataSource");
        }
        if (M4.a.w(2)) {
            M4.a.y(f12732M, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        com.facebook.datasource.c<P4.a<O5.e>> cVar = this.f12737E.get();
        if (V5.b.d()) {
            V5.b.b();
        }
        return cVar;
    }

    protected synchronized void s0(p345w5.g gVar, p057d5.b<f, U5.b, P4.a<O5.e>, l> bVar) {
        try {
            p008a5.a aVar = this.f12740H;
            if (aVar != null) {
                aVar.f();
            }
            if (gVar != null) {
                if (this.f12740H == null) {
                    this.f12740H = new p008a5.a(AwakeTimeSinceBootClock.get(), this);
                }
                this.f12740H.c(gVar);
                this.f12740H.g(true);
            }
            this.f12742J = bVar.o();
            this.f12743K = bVar.n();
            this.f12744L = bVar.p();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p057d5.a
    public String toString() {
        return i.b(this).b("super", super.toString()).b("dataSourceSupplier", this.f12737E).toString();
    }

    @Override // p057d5.a
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public Map<String, Object> K(l lVar) {
        if (lVar == null) {
            return null;
        }
        return lVar.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.a
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void M(String str, P4.a<O5.e> aVar) {
        super.M(str, aVar);
        synchronized (this) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p057d5.a
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void R(P4.a<O5.e> aVar) {
        P4.a.i0(aVar);
    }

    public synchronized void y0(Q5.e eVar) {
        Set<Q5.e> set = this.f12741I;
        if (set == null) {
            return;
        }
        set.remove(eVar);
    }

    @Override // p057d5.a
    protected Uri z() {
        return p345w5.l.a(this.f12742J, this.f12744L, this.f12743K, U5.b.f9466A);
    }

    public void z0(L4.f<N5.a> fVar) {
        this.f12739G = fVar;
    }
}
