package p354x;

import A.AbstractC0616g0;
import A.F0;
import A.G0;
import A.I;
import A.InterfaceC0641t0;
import A.InterfaceC0643u0;
import A.J;
import A.L0;
import A.O0;
import A.Z;
import A.Z0;
import A.e1;
import A.q1;
import A.r1;
import D.s;
import G.m;
import L.N;
import L.W;
import O.d;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p340w0.f;

/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends K0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f48632y = new b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Executor f48633z = E.c.e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f48634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Executor f48635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Z0.b f48636s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AbstractC0616g0 f48637t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private N f48638u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    J0 f48639v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private W f48640w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Z0.c f48641x;

    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements q1.b<r0, O0, a>, InterfaceC0643u0.a<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G0 f48642a;

        public a() {
            this(G0.f0());
        }

        static a f(Z z10) {
            return new a(G0.g0(z10));
        }

        @Override // p354x.E
        public F0 b() {
            return this.f48642a;
        }

        public r0 e() {
            O0 o0C = c();
            InterfaceC0643u0.m(o0C);
            return new r0(o0C);
        }

        @Override // A.q1.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public O0 c() {
            return new O0(L0.d0(this.f48642a));
        }

        public a h(r1.b bVar) {
            b().W(q1.f312C, bVar);
            return this;
        }

        public a i(C c10) {
            b().W(InterfaceC0641t0.f372j, c10);
            return this;
        }

        public a j(boolean z10) {
            b().W(q1.f313D, Integer.valueOf(z10 ? 2 : 1));
            return this;
        }

        public a k(O.c cVar) {
            b().W(InterfaceC0643u0.f386s, cVar);
            return this;
        }

        public a l(int i10) {
            b().W(q1.f320y, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public a m(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            b().W(InterfaceC0643u0.f378k, Integer.valueOf(i10));
            return this;
        }

        public a n(Class<r0> cls) {
            b().W(m.f2671I, cls);
            if (b().h(m.f2670H, null) == null) {
                p(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a o(Range<Integer> range) {
            b().W(q1.f321z, range);
            return this;
        }

        public a p(String str) {
            b().W(m.f2670H, str);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        @Deprecated
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a a(Size size) {
            b().W(InterfaceC0643u0.f382o, size);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a d(int i10) {
            b().W(InterfaceC0643u0.f379l, Integer.valueOf(i10));
            b().W(InterfaceC0643u0.f380m, Integer.valueOf(i10));
            return this;
        }

        private a(G0 g10) {
            this.f48642a = g10;
            Class cls = (Class) g10.h(m.f2671I, null);
            if (cls != null && !cls.equals(r0.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            h(r1.b.PREVIEW);
            n(r0.class);
            Z.a<Integer> aVar = InterfaceC0643u0.f381n;
            if (((Integer) g10.h(aVar, -1)).intValue() == -1) {
                g10.W(aVar, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final O.c f48643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final O0 f48644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C f48645c;

        static {
            O.c cVarA = new O.c.a().d(O.a.f6378c).f(d.f6390c).a();
            f48643a = cVarA;
            C c10 = C.f48429c;
            f48645c = c10;
            f48644b = new a().l(2).m(0).k(cVarA).i(c10).c();
        }

        public O0 a() {
            return f48644b;
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void a(J0 j10);
    }

    r0(O0 o10) {
        super(o10);
        this.f48635r = f48633z;
    }

    private void e0(Z0.b bVar, e1 e1Var) {
        if (this.f48634q != null) {
            bVar.m(this.f48637t, e1Var.b(), q(), o());
        }
        Z0.c cVar = this.f48641x;
        if (cVar != null) {
            cVar.b();
        }
        Z0.c cVar2 = new Z0.c(new Z0.d() { // from class: x.q0
            @Override // A.Z0.d
            public final void a(Z0 z10, Z0.g gVar) {
                this.f48625a.i0(z10, gVar);
            }
        });
        this.f48641x = cVar2;
        bVar.t(cVar2);
    }

    private void f0() {
        Z0.c cVar = this.f48641x;
        if (cVar != null) {
            cVar.b();
            this.f48641x = null;
        }
        AbstractC0616g0 abstractC0616g0 = this.f48637t;
        if (abstractC0616g0 != null) {
            abstractC0616g0.d();
            this.f48637t = null;
        }
        W w10 = this.f48640w;
        if (w10 != null) {
            w10.i();
            this.f48640w = null;
        }
        N n10 = this.f48638u;
        if (n10 != null) {
            n10.i();
            this.f48638u = null;
        }
        this.f48639v = null;
    }

    private Z0.b g0(O0 o10, e1 e1Var) {
        s.b();
        J jH = h();
        Objects.requireNonNull(jH);
        final J j10 = jH;
        f0();
        f.i(this.f48638u == null);
        Matrix matrixW = w();
        boolean zM = j10.m();
        Rect rectH0 = h0(e1Var.e());
        Objects.requireNonNull(rectH0);
        this.f48638u = new N(1, 34, e1Var, matrixW, zM, rectH0, s(j10, D(j10)), e(), r0(j10));
        AbstractC3243k abstractC3243kM = m();
        if (abstractC3243kM != null) {
            this.f48640w = new W(j10, abstractC3243kM.a());
            this.f48638u.e(new Runnable() { // from class: x.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48614q.H();
                }
            });
            N.f fVarJ = N.f.j(this.f48638u);
            N n10 = this.f48640w.m(W.b.c(this.f48638u, Collections.singletonList(fVarJ))).get(fVarJ);
            Objects.requireNonNull(n10);
            n10.e(new Runnable() { // from class: x.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48615q.j0(j10);
                }
            });
            this.f48639v = n10.k(j10);
            this.f48637t = this.f48638u.o();
        } else {
            this.f48638u.e(new Runnable() { // from class: x.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48614q.H();
                }
            });
            J0 j0K = this.f48638u.k(j10);
            this.f48639v = j0K;
            this.f48637t = j0K.m();
        }
        if (this.f48634q != null) {
            m0();
        }
        Z0.b bVarQ = Z0.b.q(o10, e1Var.e());
        b(bVarQ, e1Var);
        bVarQ.y(o10.P());
        if (e1Var.d() != null) {
            bVarQ.g(e1Var.d());
        }
        e0(bVarQ, e1Var);
        return bVarQ;
    }

    private Rect h0(Size size) {
        if (B() != null) {
            return B();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(Z0 z10, Z0.g gVar) {
        if (h() == null) {
            return;
        }
        s0((O0) k(), f());
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(J j10) {
        l0(this.f48638u, j10);
    }

    private void l0(N n10, J j10) {
        s.b();
        if (j10 == h()) {
            n10.v();
        }
    }

    private void m0() {
        n0();
        final c cVar = (c) f.g(this.f48634q);
        final J0 j10 = (J0) f.g(this.f48639v);
        this.f48635r.execute(new Runnable() { // from class: x.p0
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(j10);
            }
        });
    }

    private void n0() {
        J jH = h();
        N n10 = this.f48638u;
        if (jH == null || n10 == null) {
            return;
        }
        n10.D(s(jH, D(jH)), e());
    }

    private boolean r0(J j10) {
        return j10.m() && D(j10);
    }

    private void s0(O0 o10, e1 e1Var) {
        Z0.b bVarG0 = g0(o10, e1Var);
        this.f48636s = bVarG0;
        Y(J.a(new Object[]{bVarG0.o()}));
    }

    @Override // p354x.K0
    public q1.b<?, ?, ?> A(Z z10) {
        return a.f(z10);
    }

    @Override // p354x.K0
    protected q1<?> M(I i10, q1.b<?, ?, ?> bVar) {
        bVar.b().W(InterfaceC0641t0.f370h, 34);
        return bVar.c();
    }

    @Override // p354x.K0
    protected e1 P(Z z10) {
        this.f48636s.g(z10);
        Y(J.a(new Object[]{this.f48636s.o()}));
        return f().g().d(z10).a();
    }

    @Override // p354x.K0
    protected e1 Q(e1 e1Var, e1 e1Var2) {
        s0((O0) k(), e1Var);
        return e1Var;
    }

    @Override // p354x.K0
    public void R() {
        f0();
    }

    @Override // p354x.K0
    public void W(Rect rect) {
        super.W(rect);
        n0();
    }

    @Override // p354x.K0
    public q1<?> l(boolean z10, r1 r1Var) {
        b bVar = f48632y;
        Z zA = r1Var.a(bVar.a().F(), 1);
        if (z10) {
            zA = Z.a0(zA, bVar.a());
        }
        if (zA == null) {
            return null;
        }
        return A(zA).c();
    }

    public void o0(Executor executor, c cVar) {
        s.b();
        if (cVar == null) {
            this.f48634q = null;
            G();
            return;
        }
        this.f48634q = cVar;
        this.f48635r = executor;
        if (g() != null) {
            s0((O0) k(), f());
            H();
        }
        F();
    }

    public void p0(c cVar) {
        o0(f48633z, cVar);
    }

    public void q0(int i10) {
        if (V(i10)) {
            n0();
        }
    }

    public String toString() {
        return "Preview:" + p();
    }

    @Override // p354x.K0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }
}
