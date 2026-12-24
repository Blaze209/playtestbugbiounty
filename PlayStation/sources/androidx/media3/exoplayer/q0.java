package androidx.media3.exoplayer;

import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p037c1.C1774a;
import p037c1.InterfaceC1787n;
import p161k1.B1;
import p161k1.InterfaceC2855a;
import p356x1.C3284y;
import p356x1.C3285z;

/* JADX INFO: compiled from: MediaSourceList.java */
/* JADX INFO: loaded from: classes.dex */
final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B1 f18058a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f18062e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC2855a f18065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC1787n f18066i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p085f1.H f18069l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p356x1.d0 f18067j = new x1.d0.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<p356x1.C, c> f18060c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Object, c> f18061d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f18059b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<c, b> f18063f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<c> f18064g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSourceList.java */
    final class a implements p356x1.K, p221o1.t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f18070q;

        public a(c cVar) {
            this.f18070q = cVar;
        }

        private Pair<Integer, x1.D.b> J(int i10, x1.D.b bVar) {
            x1.D.b bVar2 = null;
            if (bVar != null) {
                x1.D.b bVarN = q0.n(this.f18070q, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(q0.s(this.f18070q, i10)), bVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void K(Pair pair, p356x1.B b10) {
            q0.this.f18065h.s(((Integer) pair.first).intValue(), (x1.D.b) pair.second, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void L(Pair pair) {
            q0.this.f18065h.i0(((Integer) pair.first).intValue(), (x1.D.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void M(Pair pair) {
            q0.this.f18065h.a0(((Integer) pair.first).intValue(), (x1.D.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void N(Pair pair) {
            q0.this.f18065h.o0(((Integer) pair.first).intValue(), (x1.D.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void O(Pair pair, int i10) {
            q0.this.f18065h.d0(((Integer) pair.first).intValue(), (x1.D.b) pair.second, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void P(Pair pair, Exception exc) {
            q0.this.f18065h.k0(((Integer) pair.first).intValue(), (x1.D.b) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(Pair pair) {
            q0.this.f18065h.s0(((Integer) pair.first).intValue(), (x1.D.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void T(Pair pair, C3284y c3284y, p356x1.B b10) {
            q0.this.f18065h.r0(((Integer) pair.first).intValue(), (x1.D.b) pair.second, c3284y, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void U(Pair pair, C3284y c3284y, p356x1.B b10) {
            q0.this.f18065h.X(((Integer) pair.first).intValue(), (x1.D.b) pair.second, c3284y, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void V(Pair pair, C3284y c3284y, p356x1.B b10, IOException iOException, boolean z10) {
            q0.this.f18065h.R(((Integer) pair.first).intValue(), (x1.D.b) pair.second, c3284y, b10, iOException, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Y(Pair pair, C3284y c3284y, p356x1.B b10) {
            q0.this.f18065h.W(((Integer) pair.first).intValue(), (x1.D.b) pair.second, c3284y, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Z(Pair pair, p356x1.B b10) {
            q0.this.f18065h.I(((Integer) pair.first).intValue(), (x1.D.b) C1774a.f((x1.D.b) pair.second), b10);
        }

        @Override // p356x1.K
        public void I(int i10, x1.D.b bVar, final p356x1.B b10) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17779q.Z(pairJ, b10);
                    }
                });
            }
        }

        @Override // p356x1.K
        public void R(int i10, x1.D.b bVar, final C3284y c3284y, final p356x1.B b10, final IOException iOException, final boolean z10) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18049q.V(pairJ, c3284y, b10, iOException, z10);
                    }
                });
            }
        }

        @Override // p356x1.K
        public void W(int i10, x1.D.b bVar, final C3284y c3284y, final p356x1.B b10) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18027q.Y(pairJ, c3284y, b10);
                    }
                });
            }
        }

        @Override // p356x1.K
        public void X(int i10, x1.D.b bVar, final C3284y c3284y, final p356x1.B b10) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18039q.U(pairJ, c3284y, b10);
                    }
                });
            }
        }

        @Override // p221o1.t
        public void a0(int i10, x1.D.b bVar) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18055q.M(pairJ);
                    }
                });
            }
        }

        @Override // p221o1.t
        public void d0(int i10, x1.D.b bVar, final int i11) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18044q.O(pairJ, i11);
                    }
                });
            }
        }

        @Override // p221o1.t
        public void i0(int i10, x1.D.b bVar) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17803q.L(pairJ);
                    }
                });
            }
        }

        @Override // p221o1.t
        public void k0(int i10, x1.D.b bVar, final Exception exc) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18022q.P(pairJ, exc);
                    }
                });
            }
        }

        @Override // p221o1.t
        public void o0(int i10, x1.D.b bVar) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17795q.N(pairJ);
                    }
                });
            }
        }

        @Override // p356x1.K
        public void r0(int i10, x1.D.b bVar, final C3284y c3284y, final p356x1.B b10) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17818q.T(pairJ, c3284y, b10);
                    }
                });
            }
        }

        @Override // p356x1.K
        public void s(int i10, x1.D.b bVar, final p356x1.B b10) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18032q.K(pairJ, b10);
                    }
                });
            }
        }

        @Override // p221o1.t
        public void s0(int i10, x1.D.b bVar) {
            final Pair<Integer, x1.D.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                q0.this.f18066i.c(new Runnable() { // from class: androidx.media3.exoplayer.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18036q.Q(pairJ);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p356x1.D f18072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x1.D.c f18073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f18074c;

        public b(p356x1.D d10, x1.D.c cVar, a aVar) {
            this.f18072a = d10;
            this.f18073b = cVar;
            this.f18074c = aVar;
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    static final class c implements c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p356x1.A f18075a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f18078d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f18079e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<x1.D.b> f18077c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f18076b = new Object();

        public c(p356x1.D d10, boolean z10) {
            this.f18075a = new p356x1.A(d10, z10);
        }

        @Override // androidx.media3.exoplayer.c0
        public Object a() {
            return this.f18076b;
        }

        @Override // androidx.media3.exoplayer.c0
        public Z0.Y b() {
            return this.f18075a.a0();
        }

        public void c(int i10) {
            this.f18078d = i10;
            this.f18079e = false;
            this.f18077c.clear();
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    public interface d {
        void c();
    }

    public q0(d dVar, InterfaceC2855a interfaceC2855a, InterfaceC1787n interfaceC1787n, B1 b10) {
        this.f18058a = b10;
        this.f18062e = dVar;
        this.f18065h = interfaceC2855a;
        this.f18066i = interfaceC1787n;
    }

    private void C(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVarRemove = this.f18059b.remove(i12);
            this.f18061d.remove(cVarRemove.f18076b);
            g(i12, -cVarRemove.f18075a.a0().t());
            cVarRemove.f18079e = true;
            if (this.f18068k) {
                v(cVarRemove);
            }
        }
    }

    private void g(int i10, int i11) {
        while (i10 < this.f18059b.size()) {
            this.f18059b.get(i10).f18078d += i11;
            i10++;
        }
    }

    private void j(c cVar) {
        b bVar = this.f18063f.get(cVar);
        if (bVar != null) {
            bVar.f18072a.a(bVar.f18073b);
        }
    }

    private void k() {
        Iterator<c> it = this.f18064g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f18077c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f18064g.add(cVar);
        b bVar = this.f18063f.get(cVar);
        if (bVar != null) {
            bVar.f18072a.s(bVar.f18073b);
        }
    }

    private static Object m(Object obj) {
        return p146j1.a.A(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x1.D.b n(c cVar, x1.D.b bVar) {
        for (int i10 = 0; i10 < cVar.f18077c.size(); i10++) {
            if (cVar.f18077c.get(i10).f48799d == bVar.f48799d) {
                return bVar.a(p(cVar, bVar.f48796a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return p146j1.a.B(obj);
    }

    private static Object p(c cVar, Object obj) {
        return p146j1.a.D(cVar.f18076b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i10) {
        return i10 + cVar.f18078d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(p356x1.D d10, Z0.Y y10) {
        this.f18062e.c();
    }

    private void v(c cVar) {
        if (cVar.f18079e && cVar.f18077c.isEmpty()) {
            b bVar = (b) C1774a.f(this.f18063f.remove(cVar));
            bVar.f18072a.g(bVar.f18073b);
            bVar.f18072a.t(bVar.f18074c);
            bVar.f18072a.h(bVar.f18074c);
            this.f18064g.remove(cVar);
        }
    }

    private void y(c cVar) {
        p356x1.A a10 = cVar.f18075a;
        x1.D.c cVar2 = new x1.D.c() { // from class: androidx.media3.exoplayer.d0
            @Override // x1.D.c
            public final void a(p356x1.D d10, Z0.Y y10) {
                this.f17603a.u(d10, y10);
            }
        };
        a aVar = new a(cVar);
        this.f18063f.put(cVar, new b(a10, cVar2, aVar));
        a10.d(p037c1.S.F(), aVar);
        a10.i(p037c1.S.F(), aVar);
        a10.r(cVar2, this.f18069l, this.f18058a);
    }

    public void A(p356x1.C c10) {
        c cVar = (c) C1774a.f(this.f18060c.remove(c10));
        cVar.f18075a.e(c10);
        cVar.f18077c.remove(((C3285z) c10).f49185q);
        if (!this.f18060c.isEmpty()) {
            k();
        }
        v(cVar);
    }

    public Z0.Y B(int i10, int i11, p356x1.d0 d0Var) {
        C1774a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        this.f18067j = d0Var;
        C(i10, i11);
        return i();
    }

    public Z0.Y D(List<c> list, p356x1.d0 d0Var) {
        C(0, this.f18059b.size());
        return f(this.f18059b.size(), list, d0Var);
    }

    public Z0.Y E(p356x1.d0 d0Var) {
        int iR = r();
        if (d0Var.getLength() != iR) {
            d0Var = d0Var.g().e(0, iR);
        }
        this.f18067j = d0Var;
        return i();
    }

    public Z0.Y F(int i10, int i11, List<Z0.A> list) {
        C1774a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        C1774a.a(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            this.f18059b.get(i12).f18075a.u(list.get(i12 - i10));
        }
        return i();
    }

    public Z0.Y f(int i10, List<c> list, p356x1.d0 d0Var) {
        if (!list.isEmpty()) {
            this.f18067j = d0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = this.f18059b.get(i11 - 1);
                    cVar.c(cVar2.f18078d + cVar2.f18075a.a0().t());
                } else {
                    cVar.c(0);
                }
                g(i11, cVar.f18075a.a0().t());
                this.f18059b.add(i11, cVar);
                this.f18061d.put(cVar.f18076b, cVar);
                if (this.f18068k) {
                    y(cVar);
                    if (this.f18060c.isEmpty()) {
                        this.f18064g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public p356x1.C h(x1.D.b bVar, C1.b bVar2, long j10) {
        Object objO = o(bVar.f48796a);
        x1.D.b bVarA = bVar.a(m(bVar.f48796a));
        c cVar = (c) C1774a.f(this.f18061d.get(objO));
        l(cVar);
        cVar.f18077c.add(bVarA);
        C3285z c3285zX = cVar.f18075a.b(bVarA, bVar2, j10);
        this.f18060c.put(c3285zX, cVar);
        k();
        return c3285zX;
    }

    public Z0.Y i() {
        if (this.f18059b.isEmpty()) {
            return Z0.Y.f11991a;
        }
        int iT = 0;
        for (int i10 = 0; i10 < this.f18059b.size(); i10++) {
            c cVar = this.f18059b.get(i10);
            cVar.f18078d = iT;
            iT += cVar.f18075a.a0().t();
        }
        return new t0(this.f18059b, this.f18067j);
    }

    public p356x1.d0 q() {
        return this.f18067j;
    }

    public int r() {
        return this.f18059b.size();
    }

    public boolean t() {
        return this.f18068k;
    }

    public Z0.Y w(int i10, int i11, int i12, p356x1.d0 d0Var) {
        C1774a.a(i10 >= 0 && i10 <= i11 && i11 <= r() && i12 >= 0);
        this.f18067j = d0Var;
        if (i10 == i11 || i10 == i12) {
            return i();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int iT = this.f18059b.get(iMin).f18078d;
        p037c1.S.b1(this.f18059b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = this.f18059b.get(iMin);
            cVar.f18078d = iT;
            iT += cVar.f18075a.a0().t();
            iMin++;
        }
        return i();
    }

    public void x(p085f1.H h10) {
        C1774a.h(!this.f18068k);
        this.f18069l = h10;
        for (int i10 = 0; i10 < this.f18059b.size(); i10++) {
            c cVar = this.f18059b.get(i10);
            y(cVar);
            this.f18064g.add(cVar);
        }
        this.f18068k = true;
    }

    public void z() {
        for (b bVar : this.f18063f.values()) {
            try {
                bVar.f18072a.g(bVar.f18073b);
            } catch (RuntimeException e10) {
                p037c1.r.e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f18072a.t(bVar.f18074c);
            bVar.f18072a.h(bVar.f18074c);
        }
        this.f18063f.clear();
        this.f18064g.clear();
        this.f18068k = false;
    }
}
