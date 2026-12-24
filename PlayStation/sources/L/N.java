package L;

import A.AbstractC0616g0;
import A.e1;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p354x.J0;
import p354x.y0;

/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: classes.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f5238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f5240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e1 f5243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5245i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J0 f5247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f5248l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5246j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Runnable> f5249m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5250n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<p340w0.a<J0.h>> f5251o = new ArrayList();

    /* JADX INFO: compiled from: SurfaceEdge.java */
    static class a extends AbstractC0616g0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final com.google.common.util.concurrent.q<Surface> f5252o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        androidx.concurrent.futures.c.a<Surface> f5253p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private AbstractC0616g0 f5254q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Q f5255r;

        a(Size size, int i10) {
            super(size, i10);
            this.f5252o = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: L.L
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return this.f5235a.n(aVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object n(androidx.concurrent.futures.c.a aVar) {
            this.f5253p = aVar;
            return "SettableFuture hashCode: " + hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w() {
            Q q10 = this.f5255r;
            if (q10 != null) {
                q10.S();
            }
            if (this.f5254q == null) {
                this.f5253p.d();
            }
        }

        @Override // A.AbstractC0616g0
        public void d() {
            super.d();
            D.s.f(new Runnable() { // from class: L.K
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5234q.w();
                }
            });
        }

        @Override // A.AbstractC0616g0
        protected com.google.common.util.concurrent.q<Surface> r() {
            return this.f5252o;
        }

        boolean v() {
            D.s.b();
            return this.f5254q == null && !m();
        }

        public void x(Q q10) {
            p340w0.f.j(this.f5255r == null, "Consumer can only be linked once.");
            this.f5255r = q10;
        }

        public boolean y(final AbstractC0616g0 abstractC0616g0, Runnable runnable) {
            D.s.b();
            p340w0.f.g(abstractC0616g0);
            AbstractC0616g0 abstractC0616g1 = this.f5254q;
            if (abstractC0616g1 == abstractC0616g0) {
                return false;
            }
            p340w0.f.j(abstractC0616g1 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            p340w0.f.b(h().equals(abstractC0616g0.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), abstractC0616g0.h()));
            p340w0.f.b(i() == abstractC0616g0.i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(abstractC0616g0.i())));
            p340w0.f.j(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f5254q = abstractC0616g0;
            F.n.C(abstractC0616g0.j(), this.f5253p);
            abstractC0616g0.l();
            k().d(new Runnable() { // from class: L.M
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC0616g0.e();
                }
            }, E.c.b());
            abstractC0616g0.f().d(runnable, E.c.e());
            return true;
        }
    }

    public N(int i10, int i11, e1 e1Var, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f5242f = i10;
        this.f5237a = i11;
        this.f5243g = e1Var;
        this.f5238b = matrix;
        this.f5239c = z10;
        this.f5240d = rect;
        this.f5245i = i12;
        this.f5244h = i13;
        this.f5241e = z11;
        this.f5248l = new a(e1Var.e(), i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (this.f5245i != i10) {
            this.f5245i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f5244h != i11) {
            this.f5244h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            B();
        }
    }

    private void B() {
        D.s.b();
        J0.h hVarG = J0.h.g(this.f5240d, this.f5245i, this.f5244h, u(), this.f5238b, this.f5241e);
        J0 j10 = this.f5247k;
        if (j10 != null) {
            j10.F(hVarG);
        }
        Iterator<p340w0.a<J0.h>> it = this.f5251o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarG);
        }
    }

    private void g() {
        p340w0.f.j(!this.f5246j, "Consumer can only be linked once.");
        this.f5246j = true;
    }

    private void h() {
        p340w0.f.j(!this.f5250n, "Edge is already closed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.q x(final a aVar, int i10, y0.a aVar2, y0.a aVar3, Surface surface) {
        p340w0.f.g(surface);
        try {
            aVar.l();
            Q q10 = new Q(surface, t(), i10, this.f5243g.e(), aVar2, aVar3, this.f5238b);
            q10.A().d(new Runnable() { // from class: L.J
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.e();
                }
            }, E.c.b());
            aVar.x(q10);
            return F.n.p(q10);
        } catch (AbstractC0616g0.a e10) {
            return F.n.n(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        if (this.f5250n) {
            return;
        }
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        E.c.e().execute(new Runnable() { // from class: L.I
            @Override // java.lang.Runnable
            public final void run() {
                this.f5232q.y();
            }
        });
    }

    public void C(AbstractC0616g0 abstractC0616g0) {
        D.s.b();
        h();
        a aVar = this.f5248l;
        Objects.requireNonNull(aVar);
        aVar.y(abstractC0616g0, new E(aVar));
    }

    public void D(final int i10, final int i11) {
        D.s.f(new Runnable() { // from class: L.G
            @Override // java.lang.Runnable
            public final void run() {
                this.f5224q.A(i10, i11);
            }
        });
    }

    public void e(Runnable runnable) {
        D.s.b();
        h();
        this.f5249m.add(runnable);
    }

    public void f(p340w0.a<J0.h> aVar) {
        p340w0.f.g(aVar);
        this.f5251o.add(aVar);
    }

    public final void i() {
        D.s.b();
        this.f5248l.d();
        this.f5250n = true;
    }

    public com.google.common.util.concurrent.q<y0> j(final int i10, final y0.a aVar, final y0.a aVar2) {
        D.s.b();
        h();
        g();
        final a aVar3 = this.f5248l;
        return F.n.H(aVar3.j(), new F.a() { // from class: L.H
            @Override // F.a
            public final com.google.common.util.concurrent.q apply(Object obj) {
                return this.f5227a.x(aVar3, i10, aVar, aVar2, (Surface) obj);
            }
        }, E.c.e());
    }

    public J0 k(A.J j10) {
        return l(j10, true);
    }

    public J0 l(A.J j10, boolean z10) {
        D.s.b();
        h();
        J0 j11 = new J0(this.f5243g.e(), j10, z10, this.f5243g.b(), this.f5243g.c(), new Runnable() { // from class: L.D
            @Override // java.lang.Runnable
            public final void run() {
                this.f5221q.z();
            }
        });
        try {
            final AbstractC0616g0 abstractC0616g0M = j11.m();
            a aVar = this.f5248l;
            Objects.requireNonNull(aVar);
            if (aVar.y(abstractC0616g0M, new E(aVar))) {
                com.google.common.util.concurrent.q<Void> qVarK = aVar.k();
                Objects.requireNonNull(abstractC0616g0M);
                qVarK.d(new Runnable() { // from class: L.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC0616g0M.d();
                    }
                }, E.c.b());
            }
            this.f5247k = j11;
            B();
            return j11;
        } catch (AbstractC0616g0.a e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            j11.G();
            throw e11;
        }
    }

    public final void m() {
        D.s.b();
        h();
        this.f5248l.d();
    }

    public Rect n() {
        return this.f5240d;
    }

    public AbstractC0616g0 o() {
        D.s.b();
        h();
        g();
        return this.f5248l;
    }

    public int p() {
        return this.f5237a;
    }

    public int q() {
        return this.f5245i;
    }

    public Matrix r() {
        return this.f5238b;
    }

    public e1 s() {
        return this.f5243g;
    }

    public int t() {
        return this.f5242f;
    }

    public boolean u() {
        return this.f5239c;
    }

    public void v() {
        D.s.b();
        h();
        if (this.f5248l.v()) {
            return;
        }
        this.f5246j = false;
        this.f5248l.d();
        this.f5248l = new a(this.f5243g.e(), this.f5237a);
        Iterator<Runnable> it = this.f5249m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public boolean w() {
        return this.f5241e;
    }
}
