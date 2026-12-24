package P;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.F0;
import A.InterfaceC0641t0;
import A.InterfaceC0643u0;
import A.InterfaceC0652z;
import A.J;
import A.Z0;
import A.e1;
import A.q1;
import A.r1;
import D.s;
import D.t;
import L.N;
import android.graphics.Rect;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p354x.C;
import p354x.C3236g0;
import p354x.K0;
import p354x.X;
import p354x.r0;

/* JADX INFO: compiled from: VirtualCameraAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class l implements K0.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Set<q1<?>> f6870B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Map<K0, q1<?>> f6871C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final b f6872D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private b f6873E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Set<K0> f6874q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final r1 f6878x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final J f6879y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final J f6880z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Map<K0, N> f6875u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map<K0, k> f6876v = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Map<K0, Boolean> f6877w = new HashMap();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AbstractC0633p f6869A = t();

    /* JADX INFO: compiled from: VirtualCameraAdapter.java */
    class a extends AbstractC0633p {
        a() {
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            super.b(i10, interfaceC0652z);
            Iterator<K0> it = l.this.f6874q.iterator();
            while (it.hasNext()) {
                l.L(interfaceC0652z, it.next().x(), i10);
            }
        }
    }

    l(J j10, J j11, Set<K0> set, r1 r1Var, h.a aVar) {
        this.f6879y = j10;
        this.f6880z = j11;
        this.f6878x = r1Var;
        this.f6874q = set;
        Map<K0, q1<?>> mapN = N(j10, set, r1Var);
        this.f6871C = mapN;
        HashSet hashSet = new HashSet(mapN.values());
        this.f6870B = hashSet;
        this.f6872D = new b(j10, hashSet);
        if (j11 != null) {
            this.f6873E = new b(j11, hashSet);
        }
        for (K0 k10 : set) {
            this.f6877w.put(k10, Boolean.FALSE);
            this.f6876v.put(k10, new k(j10, this, aVar));
        }
    }

    private static int C(Set<q1<?>> set) {
        Iterator<q1<?>> it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().L(0));
        }
        return iMax;
    }

    private N E(K0 k10) {
        N n10 = this.f6875u.get(k10);
        Objects.requireNonNull(n10);
        return n10;
    }

    private boolean F(K0 k10) {
        Boolean bool = this.f6877w.get(k10);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    private static Range<Integer> K(Set<q1<?>> set) {
        Range<Integer> rangeIntersect = e1.f190a;
        Iterator<q1<?>> it = set.iterator();
        while (it.hasNext()) {
            Range<Integer> rangeI = it.next().I(rangeIntersect);
            if (e1.f190a.equals(rangeIntersect)) {
                rangeIntersect = rangeI;
            } else {
                try {
                    rangeIntersect = rangeIntersect.intersect(rangeI);
                } catch (IllegalArgumentException unused) {
                    C3236g0.a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeIntersect + " <<>> " + rangeI);
                    return rangeIntersect.extend(rangeI);
                }
            }
        }
        return rangeIntersect;
    }

    static void L(InterfaceC0652z interfaceC0652z, Z0 z10, int i10) {
        Iterator<AbstractC0633p> it = z10.j().iterator();
        while (it.hasNext()) {
            it.next().b(i10, new m(z10.k().j(), interfaceC0652z));
        }
    }

    private static Map<K0, q1<?>> N(J j10, Set<K0> set, r1 r1Var) {
        HashMap map = new HashMap();
        for (K0 k10 : set) {
            map.put(k10, k10.E(j10.q(), null, k10.l(true, r1Var)));
        }
        return map;
    }

    private N.f s(K0 k10, b bVar, J j10, N n10, int i10, boolean z10) {
        int iP = j10.d().p(i10);
        boolean zL = t.l(n10.r());
        q1<?> q1Var = this.f6871C.get(k10);
        Objects.requireNonNull(q1Var);
        Pair<Rect, Size> pairS = bVar.s(q1Var, n10.n(), t.g(n10.r()), z10);
        Rect rect = (Rect) pairS.first;
        Size size = (Size) pairS.second;
        int iW = w(k10, this.f6879y);
        k kVar = this.f6876v.get(k10);
        Objects.requireNonNull(kVar);
        kVar.p(iW);
        int iV = t.v((n10.q() + iW) - iP);
        return N.f.h(y(k10), v(k10), rect, t.p(size, iV), iV, k10.D(j10) ^ zL);
    }

    private static void u(N n10, AbstractC0616g0 abstractC0616g0, Z0 z10) {
        n10.v();
        try {
            n10.C(abstractC0616g0);
        } catch (AbstractC0616g0.a unused) {
            if (z10.d() != null) {
                z10.d().a(z10, Z0.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    private static int v(K0 k10) {
        return k10 instanceof X ? 256 : 34;
    }

    private int w(K0 k10, J j10) {
        return j10.d().p(((InterfaceC0643u0) k10.k()).Y(0));
    }

    static AbstractC0616g0 x(K0 k10) {
        List<AbstractC0616g0> listO = k10 instanceof X ? k10.x().o() : k10.x().k().i();
        p340w0.f.i(listO.size() <= 1);
        if (listO.size() == 1) {
            return listO.get(0);
        }
        return null;
    }

    private static int y(K0 k10) {
        if (k10 instanceof r0) {
            return 1;
        }
        return k10 instanceof X ? 4 : 2;
    }

    Map<K0, N.f> A(N n10, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (K0 k10 : this.f6874q) {
            map.put(k10, s(k10, this.f6872D, this.f6879y, n10, i10, z10));
        }
        return map;
    }

    Map<K0, M.d> B(N n10, N n11, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (K0 k10 : this.f6874q) {
            N.f fVarS = s(k10, this.f6872D, this.f6879y, n10, i10, z10);
            b bVar = this.f6873E;
            J j10 = this.f6880z;
            Objects.requireNonNull(j10);
            map.put(k10, M.d.c(fVarS, s(k10, bVar, j10, n11, i10, z10)));
        }
        return map;
    }

    AbstractC0633p D() {
        return this.f6869A;
    }

    void G(F0 f10) {
        f10.W(InterfaceC0643u0.f387t, this.f6872D.o(f10));
        f10.W(q1.f320y, Integer.valueOf(C(this.f6870B)));
        C cD = P.a.d(this.f6870B);
        if (cD == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        f10.W(InterfaceC0641t0.f372j, cD);
        f10.W(q1.f321z, K(this.f6870B));
        for (K0 k10 : this.f6874q) {
            if (k10.k().G() != 0) {
                f10.W(q1.f314E, Integer.valueOf(k10.k().G()));
            }
            if (k10.k().P() != 0) {
                f10.W(q1.f313D, Integer.valueOf(k10.k().P()));
            }
        }
    }

    void H() {
        for (K0 k10 : this.f6874q) {
            k10.N();
            k10.L();
        }
    }

    void I() {
        Iterator<K0> it = this.f6874q.iterator();
        while (it.hasNext()) {
            it.next().O();
        }
    }

    void J() {
        s.b();
        Iterator<K0> it = this.f6874q.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
    }

    void M(Map<K0, N> map) {
        this.f6875u.clear();
        this.f6875u.putAll(map);
        for (Map.Entry<K0, N> entry : this.f6875u.entrySet()) {
            K0 key = entry.getKey();
            N value = entry.getValue();
            key.W(value.n());
            key.U(value.r());
            key.Z(value.s(), null);
            key.I();
        }
    }

    void O() {
        for (K0 k10 : this.f6874q) {
            k kVar = this.f6876v.get(k10);
            Objects.requireNonNull(kVar);
            k10.X(kVar);
        }
    }

    @Override // x.K0.b
    public void b(K0 k10) {
        s.b();
        if (F(k10)) {
            N nE = E(k10);
            AbstractC0616g0 abstractC0616g0X = x(k10);
            if (abstractC0616g0X != null) {
                u(nE, abstractC0616g0X, k10.x());
            } else {
                nE.m();
            }
        }
    }

    @Override // x.K0.b
    public void f(K0 k10) {
        AbstractC0616g0 abstractC0616g0X;
        s.b();
        N nE = E(k10);
        if (F(k10) && (abstractC0616g0X = x(k10)) != null) {
            u(nE, abstractC0616g0X, k10.x());
        }
    }

    @Override // x.K0.b
    public void g(K0 k10) {
        s.b();
        if (F(k10)) {
            return;
        }
        this.f6877w.put(k10, Boolean.TRUE);
        AbstractC0616g0 abstractC0616g0X = x(k10);
        if (abstractC0616g0X != null) {
            u(E(k10), abstractC0616g0X, k10.x());
        }
    }

    @Override // x.K0.b
    public void n(K0 k10) {
        s.b();
        if (F(k10)) {
            this.f6877w.put(k10, Boolean.FALSE);
            E(k10).m();
        }
    }

    void p() {
        for (K0 k10 : this.f6874q) {
            k kVar = this.f6876v.get(k10);
            Objects.requireNonNull(kVar);
            k10.c(kVar, null, null, k10.l(true, this.f6878x));
        }
    }

    AbstractC0633p t() {
        return new a();
    }

    Set<K0> z() {
        return this.f6874q;
    }
}
