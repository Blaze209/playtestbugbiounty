package p161k1;

import S8.j;
import T8.A;
import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import Z0.C1276u;
import Z0.G;
import Z0.H;
import Z0.L;
import Z0.M;
import Z0.N;
import Z0.Y;
import Z0.d0;
import Z0.h0;
import Z0.l0;
import Z0.r;
import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.exoplayer.C1457h;
import java.io.IOException;
import java.util.List;
import p021b1.d;
import p037c1.C1774a;
import p037c1.C1790q;
import p037c1.InterfaceC1778e;
import p037c1.InterfaceC1787n;
import p037c1.S;
import p146j1.b;
import p146j1.c;
import p176l1.InterfaceC2950y;
import p356x1.B;
import p356x1.C3284y;
import p356x1.D;

/* JADX INFO: renamed from: k1.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultAnalyticsCollector.java */
/* JADX INFO: loaded from: classes.dex */
public class C2899v0 implements InterfaceC2855a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private InterfaceC1787n f37950A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f37951B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1778e f37952q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Y.b f37953u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Y.d f37954v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a f37955w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SparseArray<InterfaceC2858b.a> f37956x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C1790q<InterfaceC2858b> f37957y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private N f37958z;

    /* JADX INFO: renamed from: k1.v0$a */
    /* JADX INFO: compiled from: DefaultAnalyticsCollector.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Y.b f37959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractC1093y<D.b> f37960b = AbstractC1093y.z();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A<D.b, Y> f37961c = A.k();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private D.b f37962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private D.b f37963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private D.b f37964f;

        public a(Y.b bVar) {
            this.f37959a = bVar;
        }

        private void b(A.a<D.b, Y> aVar, D.b bVar, Y y10) {
            if (bVar == null) {
                return;
            }
            if (y10.f(bVar.f48796a) != -1) {
                aVar.f(bVar, y10);
                return;
            }
            Y y11 = this.f37961c.get(bVar);
            if (y11 != null) {
                aVar.f(bVar, y11);
            }
        }

        private static D.b c(N n10, AbstractC1093y<D.b> abstractC1093y, D.b bVar, Y.b bVar2) {
            Y yW0 = n10.w0();
            int iD = n10.D();
            Object objQ = yW0.u() ? null : yW0.q(iD);
            int iF = (n10.q() || yW0.u()) ? -1 : yW0.j(iD, bVar2).f(S.c1(n10.I0()) - bVar2.q());
            for (int i10 = 0; i10 < abstractC1093y.size(); i10++) {
                D.b bVar3 = abstractC1093y.get(i10);
                if (i(bVar3, objQ, n10.q(), n10.m0(), n10.R(), iF)) {
                    return bVar3;
                }
            }
            if (abstractC1093y.isEmpty() && bVar != null) {
                if (i(bVar, objQ, n10.q(), n10.m0(), n10.R(), iF)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean i(D.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (bVar.f48796a.equals(obj)) {
                return (z10 && bVar.f48797b == i10 && bVar.f48798c == i11) || (!z10 && bVar.f48797b == -1 && bVar.f48800e == i12);
            }
            return false;
        }

        private void m(Y y10) {
            A.a<D.b, Y> aVarA = A.a();
            if (this.f37960b.isEmpty()) {
                b(aVarA, this.f37963e, y10);
                if (!j.a(this.f37964f, this.f37963e)) {
                    b(aVarA, this.f37964f, y10);
                }
                if (!j.a(this.f37962d, this.f37963e) && !j.a(this.f37962d, this.f37964f)) {
                    b(aVarA, this.f37962d, y10);
                }
            } else {
                for (int i10 = 0; i10 < this.f37960b.size(); i10++) {
                    b(aVarA, this.f37960b.get(i10), y10);
                }
                if (!this.f37960b.contains(this.f37962d)) {
                    b(aVarA, this.f37962d, y10);
                }
            }
            this.f37961c = aVarA.c();
        }

        public D.b d() {
            return this.f37962d;
        }

        public D.b e() {
            if (this.f37960b.isEmpty()) {
                return null;
            }
            return (D.b) T8.D.d(this.f37960b);
        }

        public Y f(D.b bVar) {
            return this.f37961c.get(bVar);
        }

        public D.b g() {
            return this.f37963e;
        }

        public D.b h() {
            return this.f37964f;
        }

        public void j(N n10) {
            this.f37962d = c(n10, this.f37960b, this.f37963e, this.f37959a);
        }

        public void k(List<D.b> list, D.b bVar, N n10) {
            this.f37960b = AbstractC1093y.v(list);
            if (!list.isEmpty()) {
                this.f37963e = list.get(0);
                this.f37964f = (D.b) C1774a.f(bVar);
            }
            if (this.f37962d == null) {
                this.f37962d = c(n10, this.f37960b, this.f37963e, this.f37959a);
            }
            m(n10.w0());
        }

        public void l(N n10) {
            this.f37962d = c(n10, this.f37960b, this.f37963e, this.f37959a);
            m(n10.w0());
        }
    }

    public C2899v0(InterfaceC1778e interfaceC1778e) {
        this.f37952q = (InterfaceC1778e) C1774a.f(interfaceC1778e);
        this.f37957y = new C1790q<>(S.b0(), interfaceC1778e, new C1790q.b() { // from class: k1.B
            @Override // p037c1.C1790q.b
            public final void a(Object obj, r rVar) {
                C2899v0.X1((InterfaceC2858b) obj, rVar);
            }
        });
        Y.b bVar = new Y.b();
        this.f37953u = bVar;
        this.f37954v = new Y.d();
        this.f37955w = new a(bVar);
        this.f37956x = new SparseArray<>();
    }

    private InterfaceC2858b.a R1(D.b bVar) {
        C1774a.f(this.f37958z);
        Y yF = bVar == null ? null : this.f37955w.f(bVar);
        if (bVar != null && yF != null) {
            return Q1(yF, yF.l(bVar.f48796a, this.f37953u).f12002c, bVar);
        }
        int iN0 = this.f37958z.n0();
        Y yW0 = this.f37958z.w0();
        if (iN0 >= yW0.t()) {
            yW0 = Y.f11991a;
        }
        return Q1(yW0, iN0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R2(InterfaceC2858b.a aVar, int i10, N.e eVar, N.e eVar2, InterfaceC2858b interfaceC2858b) {
        interfaceC2858b.p(aVar, i10);
        interfaceC2858b.O(aVar, eVar, eVar2, i10);
    }

    private InterfaceC2858b.a S1() {
        return R1(this.f37955w.e());
    }

    private InterfaceC2858b.a T1(int i10, D.b bVar) {
        C1774a.f(this.f37958z);
        if (bVar != null) {
            return this.f37955w.f(bVar) != null ? R1(bVar) : Q1(Y.f11991a, i10, bVar);
        }
        Y yW0 = this.f37958z.w0();
        if (i10 >= yW0.t()) {
            yW0 = Y.f11991a;
        }
        return Q1(yW0, i10, null);
    }

    private InterfaceC2858b.a U1() {
        return R1(this.f37955w.g());
    }

    private InterfaceC2858b.a V1() {
        return R1(this.f37955w.h());
    }

    private InterfaceC2858b.a W1(L l10) {
        D.b bVar;
        return (!(l10 instanceof C1457h) || (bVar = ((C1457h) l10).f17816H) == null) ? P1() : R1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b2(InterfaceC2858b.a aVar, String str, long j10, long j11, InterfaceC2858b interfaceC2858b) {
        interfaceC2858b.m0(aVar, str, j10);
        interfaceC2858b.A(aVar, str, j11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e3(InterfaceC2858b.a aVar, String str, long j10, long j11, InterfaceC2858b interfaceC2858b) {
        interfaceC2858b.M(aVar, str, j10);
        interfaceC2858b.G(aVar, str, j11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k3(InterfaceC2858b.a aVar, l0 l0Var, InterfaceC2858b interfaceC2858b) {
        interfaceC2858b.r0(aVar, l0Var);
        interfaceC2858b.k0(aVar, l0Var.f12248a, l0Var.f12249b, l0Var.f12250c, l0Var.f12251d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n3(N n10, InterfaceC2858b interfaceC2858b, r rVar) {
        interfaceC2858b.i0(n10, new InterfaceC2858b.C0426b(rVar, this.f37956x));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o3() {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 1028, new C1790q.a() { // from class: k1.Z
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).m(aVarP1);
            }
        });
        this.f37957y.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v2(InterfaceC2858b.a aVar, int i10, InterfaceC2858b interfaceC2858b) {
        interfaceC2858b.X(aVar);
        interfaceC2858b.g(aVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z2(InterfaceC2858b.a aVar, boolean z10, InterfaceC2858b interfaceC2858b) {
        interfaceC2858b.s(aVar, z10);
        interfaceC2858b.y(aVar, z10);
    }

    @Override // Z0.N.d
    public final void A(final H h10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 28, new C1790q.a() { // from class: k1.p
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).a0(aVarP1, h10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void B(final long j10, final int i10) {
        final InterfaceC2858b.a aVarU1 = U1();
        p3(aVarU1, 1021, new C1790q.a() { // from class: k1.C
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).b(aVarU1, j10, i10);
            }
        });
    }

    @Override // Z0.N.d
    public final void C(final int i10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 6, new C1790q.a() { // from class: k1.t
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).Z(aVarP1, i10);
            }
        });
    }

    @Override // Z0.N.d
    public void D(final d0 d0Var) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 19, new C1790q.a() { // from class: k1.t0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).F(aVarP1, d0Var);
            }
        });
    }

    @Override // Z0.N.d
    public final void G(final N.e eVar, final N.e eVar2, final int i10) {
        if (i10 == 1) {
            this.f37951B = false;
        }
        this.f37955w.j((N) C1774a.f(this.f37958z));
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 11, new C1790q.a() { // from class: k1.N
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                C2899v0.R2(aVarP1, i10, eVar, eVar2, (InterfaceC2858b) obj);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void H(List<D.b> list, D.b bVar) {
        this.f37955w.k(list, bVar, (N) C1774a.f(this.f37958z));
    }

    @Override // p356x1.K
    public final void I(int i10, D.b bVar, final B b10) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1005, new C1790q.a() { // from class: k1.j0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).K(aVarT1, b10);
            }
        });
    }

    @Override // Z0.N.d
    public final void J(final C1259c c1259c) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 20, new C1790q.a() { // from class: k1.o
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).q0(aVarV1, c1259c);
            }
        });
    }

    @Override // Z0.N.d
    public final void K(final boolean z10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 3, new C1790q.a() { // from class: k1.e
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                C2899v0.z2(aVarP1, z10, (InterfaceC2858b) obj);
            }
        });
    }

    @Override // Z0.N.d
    public final void L(final L l10) {
        final InterfaceC2858b.a aVarW1 = W1(l10);
        p3(aVarW1, 10, new C1790q.a() { // from class: k1.D
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).d0(aVarW1, l10);
            }
        });
    }

    @Override // Z0.N.d
    public final void M(final float f10) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 22, new C1790q.a() { // from class: k1.j
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).l0(aVarV1, f10);
            }
        });
    }

    @Override // Z0.N.d
    public void N(final G g10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 15, new C1790q.a() { // from class: k1.I
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).b0(aVarP1, g10);
            }
        });
    }

    @Override // Z0.N.d
    public final void O(final int i10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 4, new C1790q.a() { // from class: k1.F
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).w0(aVarP1, i10);
            }
        });
    }

    @Override // Z0.N.d
    public final void P(final Z0.A a10, final int i10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 1, new C1790q.a() { // from class: k1.i
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).c0(aVarP1, a10, i10);
            }
        });
    }

    protected final InterfaceC2858b.a P1() {
        return R1(this.f37955w.d());
    }

    @Override // C1.d.a
    public final void Q(final int i10, final long j10, final long j11) {
        final InterfaceC2858b.a aVarS1 = S1();
        p3(aVarS1, 1006, new C1790q.a() { // from class: k1.n
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).a(aVarS1, i10, j10, j11);
            }
        });
    }

    protected final InterfaceC2858b.a Q1(Y y10, int i10, D.b bVar) {
        D.b bVar2 = y10.u() ? null : bVar;
        long jB = this.f37952q.b();
        boolean z10 = y10.equals(this.f37958z.w0()) && i10 == this.f37958z.n0();
        long jC = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z10) {
                jC = this.f37958z.c0();
            } else if (!y10.u()) {
                jC = y10.r(i10, this.f37954v).c();
            }
        } else if (z10 && this.f37958z.m0() == bVar2.f48797b && this.f37958z.R() == bVar2.f48798c) {
            jC = this.f37958z.I0();
        }
        return new InterfaceC2858b.a(jB, y10, i10, bVar2, jC, this.f37958z.w0(), this.f37958z.n0(), this.f37955w.d(), this.f37958z.I0(), this.f37958z.s());
    }

    @Override // p356x1.K
    public final void R(int i10, D.b bVar, final C3284y c3284y, final B b10, final IOException iOException, final boolean z10) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1003, new C1790q.a() { // from class: k1.c0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).o(aVarT1, c3284y, b10, iOException, z10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void S() {
        if (this.f37951B) {
            return;
        }
        final InterfaceC2858b.a aVarP1 = P1();
        this.f37951B = true;
        p3(aVarP1, -1, new C1790q.a() { // from class: k1.L
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).h0(aVarP1);
            }
        });
    }

    @Override // Z0.N.d
    public final void T(final boolean z10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 9, new C1790q.a() { // from class: k1.W
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).x0(aVarP1, z10);
            }
        });
    }

    @Override // Z0.N.d
    public void U(final C1270n c1270n) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 29, new C1790q.a() { // from class: k1.G
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).k(aVarP1, c1270n);
            }
        });
    }

    @Override // Z0.N.d
    public void V(final int i10, final boolean z10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 30, new C1790q.a() { // from class: k1.x
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).q(aVarP1, i10, z10);
            }
        });
    }

    @Override // p356x1.K
    public final void W(int i10, D.b bVar, final C3284y c3284y, final B b10) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1000, new C1790q.a() { // from class: k1.a0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).x(aVarT1, c3284y, b10);
            }
        });
    }

    @Override // p356x1.K
    public final void X(int i10, D.b bVar, final C3284y c3284y, final B b10) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1001, new C1790q.a() { // from class: k1.h0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).H(aVarT1, c3284y, b10);
            }
        });
    }

    @Override // Z0.N.d
    public final void Y(final boolean z10, final int i10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, -1, new C1790q.a() { // from class: k1.m
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).s0(aVarP1, z10, i10);
            }
        });
    }

    @Override // Z0.N.d
    public void Z(final long j10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 16, new C1790q.a() { // from class: k1.r0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).r(aVarP1, j10);
            }
        });
    }

    @Override // Z0.N.d
    public final void a(final l0 l0Var) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 25, new C1790q.a() { // from class: k1.K
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                C2899v0.k3(aVarV1, l0Var, (InterfaceC2858b) obj);
            }
        });
    }

    @Override // p221o1.t
    public final void a0(int i10, D.b bVar) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1026, new C1790q.a() { // from class: k1.m0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).n(aVarT1);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public void b(final InterfaceC2950y.a aVar) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1031, new C1790q.a() { // from class: k1.n0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).W(aVarV1, aVar);
            }
        });
    }

    @Override // Z0.N.d
    public void b0(final long j10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 17, new C1790q.a() { // from class: k1.d
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).i(aVarP1, j10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public void c(final InterfaceC2950y.a aVar) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1032, new C1790q.a() { // from class: k1.q0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).B(aVarV1, aVar);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public void c0(final N n10, Looper looper) {
        C1774a.h(this.f37958z == null || this.f37955w.f37960b.isEmpty());
        this.f37958z = (N) C1774a.f(n10);
        this.f37950A = this.f37952q.e(looper, null);
        this.f37957y = this.f37957y.e(looper, new C1790q.b() { // from class: k1.l
            @Override // p037c1.C1790q.b
            public final void a(Object obj, r rVar) {
                this.f37905a.n3(n10, (InterfaceC2858b) obj, rVar);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void d(final Exception exc) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1014, new C1790q.a() { // from class: k1.U
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).o0(aVarV1, exc);
            }
        });
    }

    @Override // p221o1.t
    public final void d0(int i10, D.b bVar, final int i11) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1022, new C1790q.a() { // from class: k1.e0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                C2899v0.v2(aVarT1, i11, (InterfaceC2858b) obj);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void e(final String str) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1019, new C1790q.a() { // from class: k1.u
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).e0(aVarV1, str);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void f(final String str, final long j10, final long j11) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1016, new C1790q.a() { // from class: k1.T
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                C2899v0.e3(aVarV1, str, j11, j10, (InterfaceC2858b) obj);
            }
        });
    }

    @Override // Z0.N.d
    public void g(final d dVar) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 27, new C1790q.a() { // from class: k1.V
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).v(aVarP1, dVar);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void h(final C1276u c1276u, final c cVar) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1017, new C1790q.a() { // from class: k1.H
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).d(aVarV1, c1276u, cVar);
            }
        });
    }

    @Override // Z0.N.d
    public void h0(final h0 h0Var) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 2, new C1790q.a() { // from class: k1.y
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).z(aVarP1, h0Var);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void i(final b bVar) {
        final InterfaceC2858b.a aVarU1 = U1();
        p3(aVarU1, 1020, new C1790q.a() { // from class: k1.J
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).N(aVarU1, bVar);
            }
        });
    }

    @Override // p221o1.t
    public final void i0(int i10, D.b bVar) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1023, new C1790q.a() { // from class: k1.p0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).h(aVarT1);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void j(final C1276u c1276u, final c cVar) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1009, new C1790q.a() { // from class: k1.M
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).u(aVarV1, c1276u, cVar);
            }
        });
    }

    @Override // Z0.N.d
    public final void j0(Y y10, final int i10) {
        this.f37955w.l((N) C1774a.f(this.f37958z));
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 0, new C1790q.a() { // from class: k1.h
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).l(aVarP1, i10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void k(final b bVar) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1015, new C1790q.a() { // from class: k1.O
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).t0(aVarV1, bVar);
            }
        });
    }

    @Override // p221o1.t
    public final void k0(int i10, D.b bVar, final Exception exc) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1024, new C1790q.a() { // from class: k1.f0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).j(aVarT1, exc);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void l(final String str) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1012, new C1790q.a() { // from class: k1.f
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).S(aVarV1, str);
            }
        });
    }

    @Override // Z0.N.d
    public void l0(final N.b bVar) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 13, new C1790q.a() { // from class: k1.g
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).E(aVarP1, bVar);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void m(final String str, final long j10, final long j11) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1008, new C1790q.a() { // from class: k1.s
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                C2899v0.b2(aVarV1, str, j11, j10, (InterfaceC2858b) obj);
            }
        });
    }

    @Override // Z0.N.d
    public void m0(final long j10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 18, new C1790q.a() { // from class: k1.s0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).e(aVarP1, j10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void n(final b bVar) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1007, new C1790q.a() { // from class: k1.u0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).V(aVarV1, bVar);
            }
        });
    }

    @Override // Z0.N.d
    public final void n0(final boolean z10, final int i10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 5, new C1790q.a() { // from class: k1.z
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).v0(aVarP1, z10, i10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void o(final int i10, final long j10) {
        final InterfaceC2858b.a aVarU1 = U1();
        p3(aVarU1, 1018, new C1790q.a() { // from class: k1.v
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).z0(aVarU1, i10, j10);
            }
        });
    }

    @Override // p221o1.t
    public final void o0(int i10, D.b bVar) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1025, new C1790q.a() { // from class: k1.o0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).u0(aVarT1);
            }
        });
    }

    @Override // Z0.N.d
    public final void p(final int i10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 8, new C1790q.a() { // from class: k1.Q
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).n0(aVarP1, i10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public void p0(InterfaceC2858b interfaceC2858b) {
        C1774a.f(interfaceC2858b);
        this.f37957y.c(interfaceC2858b);
    }

    protected final void p3(InterfaceC2858b.a aVar, int i10, C1790q.a<InterfaceC2858b> aVar2) {
        this.f37956x.put(i10, aVar);
        this.f37957y.l(i10, aVar2);
    }

    @Override // Z0.N.d
    public final void q(final boolean z10) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 23, new C1790q.a() { // from class: k1.l0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).t(aVarV1, z10);
            }
        });
    }

    @Override // Z0.N.d
    public void q0(final G g10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 14, new C1790q.a() { // from class: k1.g0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).P(aVarP1, g10);
            }
        });
    }

    @Override // Z0.N.d
    public final void r(final M m10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 12, new C1790q.a() { // from class: k1.c
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).f(aVarP1, m10);
            }
        });
    }

    @Override // p356x1.K
    public final void r0(int i10, D.b bVar, final C3284y c3284y, final B b10) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1002, new C1790q.a() { // from class: k1.d0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).T(aVarT1, c3284y, b10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public void release() {
        ((InterfaceC1787n) C1774a.j(this.f37950A)).c(new Runnable() { // from class: k1.P
            @Override // java.lang.Runnable
            public final void run() {
                this.f37823q.o3();
            }
        });
    }

    @Override // p356x1.K
    public final void s(int i10, D.b bVar, final B b10) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1004, new C1790q.a() { // from class: k1.Y
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).I(aVarT1, b10);
            }
        });
    }

    @Override // p221o1.t
    public final void s0(int i10, D.b bVar) {
        final InterfaceC2858b.a aVarT1 = T1(i10, bVar);
        p3(aVarT1, 1027, new C1790q.a() { // from class: k1.k0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).Q(aVarT1);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void t(final Object obj, final long j10) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 26, new C1790q.a() { // from class: k1.i0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj2) {
                ((InterfaceC2858b) obj2).C(aVarV1, obj, j10);
            }
        });
    }

    @Override // Z0.N.d
    public final void t0(final int i10, final int i11) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 24, new C1790q.a() { // from class: k1.X
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).U(aVarV1, i10, i11);
            }
        });
    }

    @Override // Z0.N.d
    public void u(final List<p021b1.a> list) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 27, new C1790q.a() { // from class: k1.A
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).w(aVarP1, list);
            }
        });
    }

    @Override // Z0.N.d
    public void u0(final L l10) {
        final InterfaceC2858b.a aVarW1 = W1(l10);
        p3(aVarW1, 10, new C1790q.a() { // from class: k1.w
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).c(aVarW1, l10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void v(final long j10) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1010, new C1790q.a() { // from class: k1.q
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).p0(aVarV1, j10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public void v0(InterfaceC2858b interfaceC2858b) {
        this.f37957y.k(interfaceC2858b);
    }

    @Override // p161k1.InterfaceC2855a
    public final void w(final Exception exc) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1029, new C1790q.a() { // from class: k1.S
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).D(aVarV1, exc);
            }
        });
    }

    @Override // Z0.N.d
    public void w0(final boolean z10) {
        final InterfaceC2858b.a aVarP1 = P1();
        p3(aVarP1, 7, new C1790q.a() { // from class: k1.r
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).Y(aVarP1, z10);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void x(final Exception exc) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1030, new C1790q.a() { // from class: k1.k
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).L(aVarV1, exc);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void y(final b bVar) {
        final InterfaceC2858b.a aVarU1 = U1();
        p3(aVarU1, 1013, new C1790q.a() { // from class: k1.E
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).R(aVarU1, bVar);
            }
        });
    }

    @Override // p161k1.InterfaceC2855a
    public final void z(final int i10, final long j10, final long j11) {
        final InterfaceC2858b.a aVarV1 = V1();
        p3(aVarV1, 1011, new C1790q.a() { // from class: k1.b0
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((InterfaceC2858b) obj).j0(aVarV1, i10, j10, j11);
            }
        });
    }

    @Override // Z0.N.d
    public void g0() {
    }

    @Override // Z0.N.d
    public void E(boolean z10) {
    }

    @Override // Z0.N.d
    public void F(int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X1(InterfaceC2858b interfaceC2858b, r rVar) {
    }

    @Override // Z0.N.d
    public void e0(N n10, N.c cVar) {
    }
}
