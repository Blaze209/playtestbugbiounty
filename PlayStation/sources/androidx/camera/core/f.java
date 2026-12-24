package androidx.camera.core;

import A.AbstractC0616g0;
import A.C0637r0;
import A.C0647w0;
import A.F0;
import A.G0;
import A.I;
import A.InterfaceC0641t0;
import A.InterfaceC0643u0;
import A.J;
import A.L0;
import A.Z;
import A.Z0;
import A.e1;
import A.q1;
import A.r1;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.f;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import androidx.camera.core.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p354x.C;
import p354x.K0;

/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends K0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f15087w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Boolean f15088x = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final i f15089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f15090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f15091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Z0.b f15092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AbstractC0616g0 f15093u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Z0.c f15094v;

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public interface a {
        default Size b() {
            return null;
        }

        void c(n nVar);
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class c implements InterfaceC0643u0.a<c>, q1.b<f, C0637r0, c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G0 f15095a;

        public c() {
            this(G0.f0());
        }

        static c f(Z z10) {
            return new c(G0.g0(z10));
        }

        @Override // p354x.E
        public F0 b() {
            return this.f15095a;
        }

        public f e() {
            C0637r0 c0637r0C = c();
            InterfaceC0643u0.m(c0637r0C);
            return new f(c0637r0C);
        }

        @Override // A.q1.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C0637r0 c() {
            return new C0637r0(L0.d0(this.f15095a));
        }

        public c h(int i10) {
            b().W(C0637r0.f326L, Integer.valueOf(i10));
            return this;
        }

        public c i(r1.b bVar) {
            b().W(q1.f312C, bVar);
            return this;
        }

        public c j(Size size) {
            b().W(InterfaceC0643u0.f383p, size);
            return this;
        }

        public c k(C c10) {
            if (!Objects.equals(C.f48430d, c10)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            b().W(InterfaceC0641t0.f372j, c10);
            return this;
        }

        public c l(int i10) {
            b().W(C0637r0.f329O, Integer.valueOf(i10));
            return this;
        }

        public c m(O.c cVar) {
            b().W(InterfaceC0643u0.f386s, cVar);
            return this;
        }

        public c n(int i10) {
            b().W(q1.f320y, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public c o(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            b().W(InterfaceC0643u0.f378k, Integer.valueOf(i10));
            return this;
        }

        public c p(Class<f> cls) {
            b().W(G.m.f2671I, cls);
            if (b().h(G.m.f2670H, null) == null) {
                q(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c q(String str) {
            b().W(G.m.f2670H, str);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        @Deprecated
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c a(Size size) {
            b().W(InterfaceC0643u0.f382o, size);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public c d(int i10) {
            b().W(InterfaceC0643u0.f379l, Integer.valueOf(i10));
            return this;
        }

        private c(G0 g10) {
            this.f15095a = g10;
            Class cls = (Class) g10.h(G.m.f2671I, null);
            if (cls == null || cls.equals(f.class)) {
                i(r1.b.IMAGE_ANALYSIS);
                p(f.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Size f15096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final C f15097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final O.c f15098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final C0637r0 f15099d;

        static {
            Size size = new Size(640, 480);
            f15096a = size;
            C c10 = C.f48430d;
            f15097b = c10;
            O.c cVarA = new O.c.a().d(O.a.f6378c).f(new O.d(K.d.f4506c, 1)).a();
            f15098c = cVarA;
            f15099d = new c().j(size).n(1).o(0).m(cVarA).k(c10).c();
        }

        public C0637r0 a() {
            return f15099d;
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    f(C0637r0 c0637r0) {
        super(c0637r0);
        this.f15090r = new Object();
        if (((C0637r0) k()).b0(0) == 1) {
            this.f15089q = new j();
        } else {
            this.f15089q = new k(c0637r0.X(E.c.c()));
        }
        this.f15089q.t(k0());
        this.f15089q.u(m0());
    }

    private boolean l0(J j10) {
        return m0() && r(j10) % 180 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n0(q qVar, q qVar2) {
        qVar.m();
        if (qVar2 != null) {
            qVar2.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(Z0 z10, Z0.g gVar) {
        if (h() == null) {
            return;
        }
        f0();
        this.f15089q.g();
        Z0.b bVarG0 = g0(j(), (C0637r0) k(), (e1) p340w0.f.g(f()));
        this.f15092t = bVarG0;
        Y(p354x.J.a(new Object[]{bVarG0.o()}));
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List p0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private void t0() {
        J jH = h();
        if (jH != null) {
            this.f15089q.w(r(jH));
        }
    }

    @Override // p354x.K0
    public q1.b<?, ?, ?> A(Z z10) {
        return c.f(z10);
    }

    @Override // p354x.K0
    public void K() {
        this.f15089q.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p354x.K0
    protected q1<?> M(I i10, q1.b<?, ?, ?> bVar) {
        final Size sizeB;
        Boolean boolJ0 = j0();
        boolean zA = i10.t().a(OnePixelShiftQuirk.class);
        i iVar = this.f15089q;
        if (boolJ0 != null) {
            zA = boolJ0.booleanValue();
        }
        iVar.s(zA);
        synchronized (this.f15090r) {
            try {
                a aVar = this.f15091s;
                sizeB = aVar != null ? aVar.b() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sizeB == null) {
            return bVar.c();
        }
        if (i10.p(((Integer) bVar.b().h(InterfaceC0643u0.f379l, 0)).intValue()) % 180 == 90) {
            sizeB = new Size(sizeB.getHeight(), sizeB.getWidth());
        }
        q1 q1VarC = bVar.c();
        Z.a<Size> aVar2 = InterfaceC0643u0.f382o;
        if (!q1VarC.b(aVar2)) {
            bVar.b().W(aVar2, sizeB);
        }
        q1 q1VarC2 = bVar.c();
        Z.a aVar3 = InterfaceC0643u0.f386s;
        if (q1VarC2.b(aVar3)) {
            O.c cVar = (O.c) d().h(aVar3, null);
            O.c.a aVar4 = cVar == null ? new O.c.a() : O.c.a.b(cVar);
            if (cVar == null || cVar.d() == null) {
                aVar4.f(new O.d(sizeB, 1));
            }
            if (cVar == null) {
                aVar4.e(new O.b() { // from class: x.M
                    @Override // O.b
                    public final List a(List list, int i11) {
                        return f.p0(sizeB, list, i11);
                    }
                });
            }
            bVar.b().W(aVar3, aVar4.a());
        }
        return bVar.c();
    }

    @Override // p354x.K0
    protected e1 P(Z z10) {
        this.f15092t.g(z10);
        Y(p354x.J.a(new Object[]{this.f15092t.o()}));
        return f().g().d(z10).a();
    }

    @Override // p354x.K0
    protected e1 Q(e1 e1Var, e1 e1Var2) {
        Z0.b bVarG0 = g0(j(), (C0637r0) k(), e1Var);
        this.f15092t = bVarG0;
        Y(p354x.J.a(new Object[]{bVarG0.o()}));
        return e1Var;
    }

    @Override // p354x.K0
    public void R() {
        f0();
        this.f15089q.j();
    }

    @Override // p354x.K0
    public void U(Matrix matrix) {
        super.U(matrix);
        this.f15089q.x(matrix);
    }

    @Override // p354x.K0
    public void W(Rect rect) {
        super.W(rect);
        this.f15089q.y(rect);
    }

    void f0() {
        D.s.b();
        Z0.c cVar = this.f15094v;
        if (cVar != null) {
            cVar.b();
            this.f15094v = null;
        }
        AbstractC0616g0 abstractC0616g0 = this.f15093u;
        if (abstractC0616g0 != null) {
            abstractC0616g0.d();
            this.f15093u = null;
        }
    }

    Z0.b g0(String str, C0637r0 c0637r0, e1 e1Var) {
        D.s.b();
        Size sizeE = e1Var.e();
        Executor executor = (Executor) p340w0.f.g(c0637r0.X(E.c.c()));
        boolean z10 = true;
        int iI0 = h0() == 1 ? i0() : 4;
        final q qVar = c0637r0.d0() != null ? new q(c0637r0.d0().a(sizeE.getWidth(), sizeE.getHeight(), n(), iI0, 0L)) : new q(o.a(sizeE.getWidth(), sizeE.getHeight(), n(), iI0));
        boolean zL0 = h() != null ? l0(h()) : false;
        int height = zL0 ? sizeE.getHeight() : sizeE.getWidth();
        int width = zL0 ? sizeE.getWidth() : sizeE.getHeight();
        int i10 = k0() == 2 ? 1 : 35;
        boolean z11 = n() == 35 && k0() == 2;
        if (n() != 35 || ((h() == null || r(h()) == 0) && !Boolean.TRUE.equals(j0()))) {
            z10 = false;
        }
        final q qVar2 = (z11 || z10) ? new q(o.a(height, width, i10, qVar.g())) : null;
        if (qVar2 != null) {
            this.f15089q.v(qVar2);
        }
        t0();
        qVar.f(this.f15089q, executor);
        Z0.b bVarQ = Z0.b.q(c0637r0, e1Var.e());
        if (e1Var.d() != null) {
            bVarQ.g(e1Var.d());
        }
        AbstractC0616g0 abstractC0616g0 = this.f15093u;
        if (abstractC0616g0 != null) {
            abstractC0616g0.d();
        }
        C0647w0 c0647w0 = new C0647w0(qVar.a(), sizeE, n());
        this.f15093u = c0647w0;
        c0647w0.k().d(new Runnable() { // from class: x.N
            @Override // java.lang.Runnable
            public final void run() {
                f.n0(qVar, qVar2);
            }
        }, E.c.e());
        b(bVarQ, e1Var);
        bVarQ.m(this.f15093u, e1Var.b(), null, -1);
        Z0.c cVar = this.f15094v;
        if (cVar != null) {
            cVar.b();
        }
        Z0.c cVar2 = new Z0.c(new Z0.d() { // from class: x.O
            @Override // A.Z0.d
            public final void a(Z0 z12, Z0.g gVar) {
                this.f48521a.o0(z12, gVar);
            }
        });
        this.f15094v = cVar2;
        bVarQ.t(cVar2);
        return bVarQ;
    }

    public int h0() {
        return ((C0637r0) k()).b0(0);
    }

    public int i0() {
        return ((C0637r0) k()).c0(6);
    }

    public Boolean j0() {
        return ((C0637r0) k()).e0(f15088x);
    }

    public int k0() {
        return ((C0637r0) k()).f0(1);
    }

    @Override // p354x.K0
    public q1<?> l(boolean z10, r1 r1Var) {
        d dVar = f15087w;
        Z zA = r1Var.a(dVar.a().F(), 1);
        if (z10) {
            zA = Z.a0(zA, dVar.a());
        }
        if (zA == null) {
            return null;
        }
        return A(zA).c();
    }

    public boolean m0() {
        return ((C0637r0) k()).g0(Boolean.FALSE).booleanValue();
    }

    public void r0(Executor executor, final a aVar) {
        synchronized (this.f15090r) {
            try {
                this.f15089q.r(executor, new a() { // from class: x.L
                    @Override // androidx.camera.core.f.a
                    public final void c(n nVar) {
                        aVar.c(nVar);
                    }
                });
                if (this.f15091s == null) {
                    F();
                }
                this.f15091s = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s0(int i10) {
        if (V(i10)) {
            t0();
        }
    }

    public String toString() {
        return "ImageAnalysis:" + p();
    }
}
