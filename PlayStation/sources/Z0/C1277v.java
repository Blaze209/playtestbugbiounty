package Z0;

import android.os.Looper;
import android.view.Surface;
import java.util.List;

/* JADX INFO: renamed from: Z0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingPlayer.java */
/* JADX INFO: loaded from: classes.dex */
public class C1277v implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f12386a;

    /* JADX INFO: renamed from: Z0.v$a */
    /* JADX INFO: compiled from: ForwardingPlayer.java */
    private static final class a implements N.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final C1277v f12387q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final N.d f12388u;

        public a(C1277v c1277v, N.d dVar) {
            this.f12387q = c1277v;
            this.f12388u = dVar;
        }

        @Override // Z0.N.d
        public void A(H h10) {
            this.f12388u.A(h10);
        }

        @Override // Z0.N.d
        public void C(int i10) {
            this.f12388u.C(i10);
        }

        @Override // Z0.N.d
        public void D(d0 d0Var) {
            this.f12388u.D(d0Var);
        }

        @Override // Z0.N.d
        public void E(boolean z10) {
            this.f12388u.K(z10);
        }

        @Override // Z0.N.d
        public void F(int i10) {
            this.f12388u.F(i10);
        }

        @Override // Z0.N.d
        public void G(N.e eVar, N.e eVar2, int i10) {
            this.f12388u.G(eVar, eVar2, i10);
        }

        @Override // Z0.N.d
        public void J(C1259c c1259c) {
            this.f12388u.J(c1259c);
        }

        @Override // Z0.N.d
        public void K(boolean z10) {
            this.f12388u.K(z10);
        }

        @Override // Z0.N.d
        public void L(L l10) {
            this.f12388u.L(l10);
        }

        @Override // Z0.N.d
        public void M(float f10) {
            this.f12388u.M(f10);
        }

        @Override // Z0.N.d
        public void N(G g10) {
            this.f12388u.N(g10);
        }

        @Override // Z0.N.d
        public void O(int i10) {
            this.f12388u.O(i10);
        }

        @Override // Z0.N.d
        public void P(A a10, int i10) {
            this.f12388u.P(a10, i10);
        }

        @Override // Z0.N.d
        public void T(boolean z10) {
            this.f12388u.T(z10);
        }

        @Override // Z0.N.d
        public void U(C1270n c1270n) {
            this.f12388u.U(c1270n);
        }

        @Override // Z0.N.d
        public void V(int i10, boolean z10) {
            this.f12388u.V(i10, z10);
        }

        @Override // Z0.N.d
        public void Y(boolean z10, int i10) {
            this.f12388u.Y(z10, i10);
        }

        @Override // Z0.N.d
        public void Z(long j10) {
            this.f12388u.Z(j10);
        }

        @Override // Z0.N.d
        public void a(l0 l0Var) {
            this.f12388u.a(l0Var);
        }

        @Override // Z0.N.d
        public void b0(long j10) {
            this.f12388u.b0(j10);
        }

        @Override // Z0.N.d
        public void e0(N n10, N.c cVar) {
            this.f12388u.e0(this.f12387q, cVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f12387q.equals(aVar.f12387q)) {
                return this.f12388u.equals(aVar.f12388u);
            }
            return false;
        }

        @Override // Z0.N.d
        public void g(p021b1.d dVar) {
            this.f12388u.g(dVar);
        }

        @Override // Z0.N.d
        public void g0() {
            this.f12388u.g0();
        }

        @Override // Z0.N.d
        public void h0(h0 h0Var) {
            this.f12388u.h0(h0Var);
        }

        public int hashCode() {
            return (this.f12387q.hashCode() * 31) + this.f12388u.hashCode();
        }

        @Override // Z0.N.d
        public void j0(Y y10, int i10) {
            this.f12388u.j0(y10, i10);
        }

        @Override // Z0.N.d
        public void l0(N.b bVar) {
            this.f12388u.l0(bVar);
        }

        @Override // Z0.N.d
        public void m0(long j10) {
            this.f12388u.m0(j10);
        }

        @Override // Z0.N.d
        public void n0(boolean z10, int i10) {
            this.f12388u.n0(z10, i10);
        }

        @Override // Z0.N.d
        public void p(int i10) {
            this.f12388u.p(i10);
        }

        @Override // Z0.N.d
        public void q(boolean z10) {
            this.f12388u.q(z10);
        }

        @Override // Z0.N.d
        public void q0(G g10) {
            this.f12388u.q0(g10);
        }

        @Override // Z0.N.d
        public void r(M m10) {
            this.f12388u.r(m10);
        }

        @Override // Z0.N.d
        public void t0(int i10, int i11) {
            this.f12388u.t0(i10, i11);
        }

        @Override // Z0.N.d
        public void u(List<p021b1.a> list) {
            this.f12388u.u(list);
        }

        @Override // Z0.N.d
        public void u0(L l10) {
            this.f12388u.u0(l10);
        }

        @Override // Z0.N.d
        public void w0(boolean z10) {
            this.f12388u.w0(z10);
        }
    }

    public C1277v(N n10) {
        this.f12386a = n10;
    }

    @Override // Z0.N
    public int A() {
        return this.f12386a.A();
    }

    @Override // Z0.N
    public d0 A0() {
        return this.f12386a.A0();
    }

    @Override // Z0.N
    public long B() {
        return this.f12386a.B();
    }

    @Override // Z0.N
    public long B0() {
        return this.f12386a.B0();
    }

    @Override // Z0.N
    public long C() {
        return this.f12386a.C();
    }

    @Override // Z0.N
    @Deprecated
    public void C0(int i10) {
        this.f12386a.C0(i10);
    }

    @Override // Z0.N
    public int D() {
        return this.f12386a.D();
    }

    @Override // Z0.N
    public void D0() {
        this.f12386a.D0();
    }

    @Override // Z0.N
    public l0 E() {
        return this.f12386a.E();
    }

    @Override // Z0.N
    public void E0() {
        this.f12386a.E0();
    }

    @Override // Z0.N
    public void F(N.d dVar) {
        this.f12386a.F(new a(this, dVar));
    }

    @Override // Z0.N
    public void F0() {
        this.f12386a.F0();
    }

    @Override // Z0.N
    public void G(G g10) {
        this.f12386a.G(g10);
    }

    @Override // Z0.N
    public G G0() {
        return this.f12386a.G0();
    }

    @Override // Z0.N
    public void H() {
        this.f12386a.H();
    }

    @Override // Z0.N
    public void H0(int i10, A a10) {
        this.f12386a.H0(i10, a10);
    }

    @Override // Z0.N
    public float I() {
        return this.f12386a.I();
    }

    @Override // Z0.N
    public long I0() {
        return this.f12386a.I0();
    }

    @Override // Z0.N
    public void J() {
        this.f12386a.J();
    }

    @Override // Z0.N
    public long J0() {
        return this.f12386a.J0();
    }

    @Override // Z0.N
    public C1259c K() {
        return this.f12386a.K();
    }

    @Override // Z0.N
    public A K0() {
        return this.f12386a.K0();
    }

    @Override // Z0.N
    public void L(List<A> list, boolean z10) {
        this.f12386a.L(list, z10);
    }

    @Override // Z0.N
    public C1270n M() {
        return this.f12386a.M();
    }

    @Override // Z0.N
    @Deprecated
    public void N() {
        this.f12386a.N();
    }

    @Override // Z0.N
    public void O(int i10, int i11) {
        this.f12386a.O(i10, i11);
    }

    @Override // Z0.N
    public boolean P() {
        return this.f12386a.P();
    }

    @Override // Z0.N
    public boolean P0() {
        return this.f12386a.P0();
    }

    @Override // Z0.N
    public void Q(int i10) {
        this.f12386a.Q(i10);
    }

    @Override // Z0.N
    public boolean Q0() {
        return this.f12386a.Q0();
    }

    @Override // Z0.N
    public int R() {
        return this.f12386a.R();
    }

    @Override // Z0.N
    public void S(int i10, int i11, List<A> list) {
        this.f12386a.S(i10, i11, list);
    }

    @Override // Z0.N
    public boolean S0(int i10) {
        return this.f12386a.S0(i10);
    }

    @Override // Z0.N
    public void T(int i10) {
        this.f12386a.T(i10);
    }

    @Override // Z0.N
    public void U(int i10, int i11) {
        this.f12386a.U(i10, i11);
    }

    @Override // Z0.N
    public boolean U0() {
        return this.f12386a.U0();
    }

    @Override // Z0.N
    public void V(A a10, long j10) {
        this.f12386a.V(a10, j10);
    }

    @Override // Z0.N
    public Looper V0() {
        return this.f12386a.V0();
    }

    @Override // Z0.N
    public void W() {
        this.f12386a.W();
    }

    @Override // Z0.N
    public void X(List<A> list, int i10, long j10) {
        this.f12386a.X(list, i10, j10);
    }

    @Override // Z0.N
    public void Y(boolean z10) {
        this.f12386a.Y(z10);
    }

    @Override // Z0.N
    public void Z(int i10) {
        this.f12386a.Z(i10);
    }

    @Override // Z0.N
    public void a() {
        this.f12386a.a();
    }

    @Override // Z0.N
    public long a0() {
        return this.f12386a.a0();
    }

    @Override // Z0.N
    public int b() {
        return this.f12386a.b();
    }

    @Override // Z0.N
    public void b0(A a10, boolean z10) {
        this.f12386a.b0(a10, z10);
    }

    @Override // Z0.N
    public boolean b1() {
        return this.f12386a.b1();
    }

    @Override // Z0.N
    public void c() {
        this.f12386a.c();
    }

    @Override // Z0.N
    public long c0() {
        return this.f12386a.c0();
    }

    public N c1() {
        return this.f12386a;
    }

    @Override // Z0.N
    public void d(float f10) {
        this.f12386a.d(f10);
    }

    @Override // Z0.N
    public void d0(int i10, List<A> list) {
        this.f12386a.d0(i10, list);
    }

    @Override // Z0.N
    public void e() {
        this.f12386a.e();
    }

    @Override // Z0.N
    public long e0() {
        return this.f12386a.e0();
    }

    @Override // Z0.N
    public void f(int i10) {
        this.f12386a.f(i10);
    }

    @Override // Z0.N
    public void f0() {
        this.f12386a.f0();
    }

    @Override // Z0.N
    public void g0(int i10) {
        this.f12386a.g0(i10);
    }

    @Override // Z0.N
    public int h() {
        return this.f12386a.h();
    }

    @Override // Z0.N
    public h0 h0() {
        return this.f12386a.h0();
    }

    @Override // Z0.N
    public void i(M m10) {
        this.f12386a.i(m10);
    }

    @Override // Z0.N
    public boolean i0() {
        return this.f12386a.i0();
    }

    @Override // Z0.N
    public void j(long j10) {
        this.f12386a.j(j10);
    }

    @Override // Z0.N
    public G j0() {
        return this.f12386a.j0();
    }

    @Override // Z0.N
    public L k() {
        return this.f12386a.k();
    }

    @Override // Z0.N
    public boolean k0() {
        return this.f12386a.k0();
    }

    @Override // Z0.N
    public boolean l() {
        return this.f12386a.l();
    }

    @Override // Z0.N
    public p021b1.d l0() {
        return this.f12386a.l0();
    }

    @Override // Z0.N
    public M m() {
        return this.f12386a.m();
    }

    @Override // Z0.N
    public int m0() {
        return this.f12386a.m0();
    }

    @Override // Z0.N
    public void n(float f10) {
        this.f12386a.n(f10);
    }

    @Override // Z0.N
    public int n0() {
        return this.f12386a.n0();
    }

    @Override // Z0.N
    public int o() {
        return this.f12386a.o();
    }

    @Override // Z0.N
    public void o0(d0 d0Var) {
        this.f12386a.o0(d0Var);
    }

    @Override // Z0.N
    public void p(Surface surface) {
        this.f12386a.p(surface);
    }

    @Override // Z0.N
    @Deprecated
    public void p0(boolean z10) {
        this.f12386a.p0(z10);
    }

    @Override // Z0.N
    public boolean q() {
        return this.f12386a.q();
    }

    @Override // Z0.N
    public void q0(int i10, int i11) {
        this.f12386a.q0(i10, i11);
    }

    @Override // Z0.N
    public long r() {
        return this.f12386a.r();
    }

    @Override // Z0.N
    public void r0(int i10, int i11, int i12) {
        this.f12386a.r0(i10, i11, i12);
    }

    @Override // Z0.N
    public long s() {
        return this.f12386a.s();
    }

    @Override // Z0.N
    public void s0(N.d dVar) {
        this.f12386a.s0(new a(this, dVar));
    }

    @Override // Z0.N
    public void stop() {
        this.f12386a.stop();
    }

    @Override // Z0.N
    public void t(int i10, long j10) {
        this.f12386a.t(i10, j10);
    }

    @Override // Z0.N
    public int t0() {
        return this.f12386a.t0();
    }

    @Override // Z0.N
    public N.b u() {
        return this.f12386a.u();
    }

    @Override // Z0.N
    public void u0(List<A> list) {
        this.f12386a.u0(list);
    }

    @Override // Z0.N
    public void v(boolean z10, int i10) {
        this.f12386a.v(z10, i10);
    }

    @Override // Z0.N
    public long v0() {
        return this.f12386a.v0();
    }

    @Override // Z0.N
    public boolean w() {
        return this.f12386a.w();
    }

    @Override // Z0.N
    public Y w0() {
        return this.f12386a.w0();
    }

    @Override // Z0.N
    public void x() {
        this.f12386a.x();
    }

    @Override // Z0.N
    public boolean x0() {
        return this.f12386a.x0();
    }

    @Override // Z0.N
    public void y(boolean z10) {
        this.f12386a.y(z10);
    }

    @Override // Z0.N
    @Deprecated
    public void y0() {
        this.f12386a.y0();
    }

    @Override // Z0.N
    public void z(C1259c c1259c, boolean z10) {
        this.f12386a.z(c1259c, z10);
    }

    @Override // Z0.N
    public boolean z0() {
        return this.f12386a.z0();
    }
}
