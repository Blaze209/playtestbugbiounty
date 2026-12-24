package P;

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
import D.s;
import D.t;
import L.C0838t;
import L.N;
import L.W;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p354x.AbstractC3243k;
import p354x.B;
import p354x.K0;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends K0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private N f6848A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    Z0.b f6849B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    Z0.b f6850C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Z0.c f6851D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f6852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l f6853r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final B f6854s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final B f6855t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private W f6856u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private W f6857v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private M.r f6858w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private N f6859x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private N f6860y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private N f6861z;

    /* JADX INFO: compiled from: StreamSharing.java */
    interface a {
        com.google.common.util.concurrent.q<Void> a(int i10, int i11);
    }

    public h(J j10, J j11, B b10, B b11, Set<K0> set, r1 r1Var) {
        super(o0(set));
        this.f6852q = o0(set);
        this.f6854s = b10;
        this.f6855t = b11;
        this.f6853r = new l(j10, j11, set, r1Var, new a() { // from class: P.f
            @Override // P.h.a
            public final com.google.common.util.concurrent.q a(int i10, int i11) {
                return this.f6841a.w0(i10, i11);
            }
        });
    }

    private void d0(Z0.b bVar, final String str, final String str2, final q1<?> q1Var, final e1 e1Var, final e1 e1Var2) {
        Z0.c cVar = this.f6851D;
        if (cVar != null) {
            cVar.b();
        }
        Z0.c cVar2 = new Z0.c(new Z0.d() { // from class: P.g
            @Override // A.Z0.d
            public final void a(Z0 z10, Z0.g gVar) {
                this.f6842a.v0(str, str2, q1Var, e1Var, e1Var2, z10, gVar);
            }
        });
        this.f6851D = cVar2;
        bVar.t(cVar2);
    }

    private void e0() {
        Z0.c cVar = this.f6851D;
        if (cVar != null) {
            cVar.b();
            this.f6851D = null;
        }
        N n10 = this.f6859x;
        if (n10 != null) {
            n10.i();
            this.f6859x = null;
        }
        N n11 = this.f6860y;
        if (n11 != null) {
            n11.i();
            this.f6860y = null;
        }
        N n12 = this.f6861z;
        if (n12 != null) {
            n12.i();
            this.f6861z = null;
        }
        N n13 = this.f6848A;
        if (n13 != null) {
            n13.i();
            this.f6848A = null;
        }
        W w10 = this.f6857v;
        if (w10 != null) {
            w10.i();
            this.f6857v = null;
        }
        M.r rVar = this.f6858w;
        if (rVar != null) {
            rVar.f();
            this.f6858w = null;
        }
        W w11 = this.f6856u;
        if (w11 != null) {
            w11.i();
            this.f6856u = null;
        }
    }

    private List<Z0> f0(String str, String str2, q1<?> q1Var, e1 e1Var, e1 e1Var2) {
        s.b();
        if (e1Var2 != null) {
            g0(str, str2, q1Var, e1Var, e1Var2);
            h0(str, str2, q1Var, e1Var, e1Var2);
            this.f6858w = p0(h(), t(), e1Var, this.f6854s, this.f6855t);
            Map<K0, M.d> mapB = this.f6853r.B(this.f6861z, this.f6848A, z(), B() != null);
            M.r.c cVarI = this.f6858w.i(M.r.b.d(this.f6861z, this.f6848A, new ArrayList(mapB.values())));
            HashMap map = new HashMap();
            for (Map.Entry<K0, M.d> entry : mapB.entrySet()) {
                map.put(entry.getKey(), cVarI.get(entry.getValue()));
            }
            this.f6853r.M(map);
            return p354x.J.a(new Object[]{this.f6849B.o(), this.f6850C.o()});
        }
        g0(str, str2, q1Var, e1Var, null);
        J jH = h();
        Objects.requireNonNull(jH);
        this.f6857v = t0(jH, e1Var);
        Map<K0, N.f> mapA = this.f6853r.A(this.f6861z, z(), B() != null);
        W.c cVarM = this.f6857v.m(W.b.c(this.f6861z, new ArrayList(mapA.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry<K0, N.f> entry2 : mapA.entrySet()) {
            map2.put(entry2.getKey(), cVarM.get(entry2.getValue()));
        }
        this.f6853r.M(map2);
        return p354x.J.a(new Object[]{this.f6849B.o()});
    }

    private void g0(String str, String str2, q1<?> q1Var, e1 e1Var, e1 e1Var2) {
        Matrix matrixW = w();
        J jH = h();
        Objects.requireNonNull(jH);
        boolean zM = jH.m();
        Rect rectM0 = m0(e1Var.e());
        Objects.requireNonNull(rectM0);
        J jH2 = h();
        Objects.requireNonNull(jH2);
        int iR = r(jH2);
        J jH3 = h();
        Objects.requireNonNull(jH3);
        N n10 = new N(3, 34, e1Var, matrixW, zM, rectM0, iR, -1, D(jH3));
        this.f6859x = n10;
        J jH4 = h();
        Objects.requireNonNull(jH4);
        this.f6861z = s0(n10, jH4);
        Z0.b bVarI0 = i0(this.f6859x, q1Var, e1Var);
        this.f6849B = bVarI0;
        d0(bVarI0, str, str2, q1Var, e1Var, e1Var2);
    }

    private void h0(String str, String str2, q1<?> q1Var, e1 e1Var, e1 e1Var2) {
        Matrix matrixW = w();
        J jT = t();
        Objects.requireNonNull(jT);
        boolean zM = jT.m();
        Rect rectM0 = m0(e1Var2.e());
        Objects.requireNonNull(rectM0);
        J jT2 = t();
        Objects.requireNonNull(jT2);
        int iR = r(jT2);
        J jT3 = t();
        Objects.requireNonNull(jT3);
        N n10 = new N(3, 34, e1Var2, matrixW, zM, rectM0, iR, -1, D(jT3));
        this.f6860y = n10;
        J jT4 = t();
        Objects.requireNonNull(jT4);
        this.f6848A = s0(n10, jT4);
        Z0.b bVarI0 = i0(this.f6860y, q1Var, e1Var2);
        this.f6850C = bVarI0;
        d0(bVarI0, str, str2, q1Var, e1Var, e1Var2);
    }

    private Z0.b i0(N n10, q1<?> q1Var, e1 e1Var) {
        Z0.b bVarQ = Z0.b.q(q1Var, e1Var.e());
        y0(bVarQ);
        x0(e1Var.e(), bVarQ);
        bVarQ.m(n10.o(), e1Var.b(), null, -1);
        bVarQ.j(this.f6853r.D());
        if (e1Var.d() != null) {
            bVarQ.g(e1Var.d());
        }
        b(bVarQ, e1Var);
        return bVarQ;
    }

    public static List<r1.b> j0(K0 k10) {
        ArrayList arrayList = new ArrayList();
        if (u0(k10)) {
            Iterator<K0> it = ((h) k10).l0().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().k().F());
            }
        } else {
            arrayList.add(k10.k().F());
        }
        return arrayList;
    }

    private static int k0(K0 k10) {
        return k10.k().w().p();
    }

    private Rect m0(Size size) {
        return B() != null ? B() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private Rect n0(N n10) {
        return ((AbstractC3243k) p340w0.f.g(m())).h() == 1 ? t.q(n10.s().e()) : n10.n();
    }

    private static j o0(Set<K0> set) {
        F0 f0B = new i().b();
        f0B.W(InterfaceC0641t0.f370h, 34);
        ArrayList arrayList = new ArrayList();
        for (K0 k10 : set) {
            if (k10.k().b(q1.f312C)) {
                arrayList.add(k10.k().F());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        f0B.W(j.f6863L, arrayList);
        f0B.W(InterfaceC0643u0.f381n, 2);
        return new j(L0.d0(f0B));
    }

    private M.r p0(J j10, J j11, e1 e1Var, B b10, B b11) {
        return new M.r(j10, j11, M.o.a.a(e1Var.b(), b10, b11));
    }

    private boolean q0() {
        if (((AbstractC3243k) p340w0.f.g(m())).h() != 1) {
            return false;
        }
        J j10 = (J) p340w0.f.g(h());
        return j10.e() && j10.m();
    }

    private int r0() {
        if (((AbstractC3243k) p340w0.f.g(m())).h() == 1) {
            return r((J) p340w0.f.g(h()));
        }
        return 0;
    }

    private N s0(N n10, J j10) {
        if (m() == null || m().h() == 2 || m().e() == 1) {
            return n10;
        }
        this.f6856u = new W(j10, m().a());
        int iR0 = r0();
        Rect rectN0 = n0(n10);
        N.f fVarI = N.f.i(n10.t(), n10.p(), rectN0, t.f(rectN0, iR0), iR0, q0(), true);
        N n11 = this.f6856u.m(W.b.c(n10, Collections.singletonList(fVarI))).get(fVarI);
        Objects.requireNonNull(n11);
        return n11;
    }

    private W t0(J j10, e1 e1Var) {
        if (m() == null || m().e() != 1) {
            return new W(j10, C0838t.a.a(e1Var.b()));
        }
        W w10 = new W(j10, m().a());
        this.f6856u = w10;
        return w10;
    }

    public static boolean u0(K0 k10) {
        return k10 instanceof h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(String str, String str2, q1 q1Var, e1 e1Var, e1 e1Var2, Z0 z10, Z0.g gVar) {
        if (h() == null) {
            return;
        }
        e0();
        Y(f0(str, str2, q1Var, e1Var, e1Var2));
        H();
        this.f6853r.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.q w0(int i10, int i11) {
        W w10 = this.f6857v;
        return w10 != null ? w10.e().c(i10, i11) : F.n.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void x0(Size size, Z0.b bVar) {
        Iterator<K0> it = l0().iterator();
        while (it.hasNext()) {
            Z0 z0O = Z0.b.q(it.next().k(), size).o();
            bVar.c(z0O.j());
            bVar.a(z0O.n());
            bVar.d(z0O.l());
            bVar.b(z0O.c());
            bVar.g(z0O.f());
        }
    }

    private void y0(Z0.b bVar) {
        Iterator<K0> it = l0().iterator();
        int iE = -1;
        while (it.hasNext()) {
            iE = Z0.e(iE, k0(it.next()));
        }
        if (iE != -1) {
            bVar.z(iE);
        }
    }

    @Override // p354x.K0
    public q1.b<?, ?, ?> A(Z z10) {
        return new i(G0.g0(z10));
    }

    @Override // p354x.K0
    public void K() {
        super.K();
        this.f6853r.p();
    }

    @Override // p354x.K0
    protected q1<?> M(I i10, q1.b<?, ?, ?> bVar) {
        this.f6853r.G(bVar.b());
        return bVar.c();
    }

    @Override // p354x.K0
    public void N() {
        super.N();
        this.f6853r.H();
    }

    @Override // p354x.K0
    public void O() {
        super.O();
        this.f6853r.I();
    }

    @Override // p354x.K0
    protected e1 P(Z z10) {
        this.f6849B.g(z10);
        Y(p354x.J.a(new Object[]{this.f6849B.o()}));
        return f().g().d(z10).a();
    }

    @Override // p354x.K0
    protected e1 Q(e1 e1Var, e1 e1Var2) {
        Y(f0(j(), u(), k(), e1Var, e1Var2));
        F();
        return e1Var;
    }

    @Override // p354x.K0
    public void R() {
        super.R();
        e0();
        this.f6853r.O();
    }

    @Override // p354x.K0
    public q1<?> l(boolean z10, r1 r1Var) {
        Z zA = r1Var.a(this.f6852q.F(), 1);
        if (z10) {
            zA = Z.a0(zA, this.f6852q.p());
        }
        if (zA == null) {
            return null;
        }
        return A(zA).c();
    }

    public Set<K0> l0() {
        return this.f6853r.z();
    }

    @Override // p354x.K0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }
}
