package Z0;

import T8.AbstractC1093y;
import java.util.List;

/* JADX INFO: renamed from: Z0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasePlayer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1263g implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Y.d f12203a = new Y.d();

    protected AbstractC1263g() {
    }

    private int e1() {
        int iH = h();
        if (iH == 1) {
            return 0;
        }
        return iH;
    }

    private void f1(int i10) {
        h1(-1, -9223372036854775807L, i10, false);
    }

    private void g1(int i10) {
        h1(n0(), -9223372036854775807L, i10, true);
    }

    private void i1(long j10, int i10) {
        h1(n0(), j10, i10, false);
    }

    private void j1(int i10, int i11) {
        h1(i10, -9223372036854775807L, i11, false);
    }

    private void k1(int i10) {
        int iC1 = c1();
        if (iC1 == -1) {
            f1(i10);
        } else if (iC1 == n0()) {
            g1(i10);
        } else {
            j1(iC1, i10);
        }
    }

    private void l1(long j10, int i10) {
        long jI0 = I0() + j10;
        long jV0 = v0();
        if (jV0 != -9223372036854775807L) {
            jI0 = Math.min(jI0, jV0);
        }
        i1(Math.max(jI0, 0L), i10);
    }

    private void m1(int i10) {
        int iD1 = d1();
        if (iD1 == -1) {
            f1(i10);
        } else if (iD1 == n0()) {
            g1(i10);
        } else {
            j1(iD1, i10);
        }
    }

    @Override // Z0.N
    public final int A() {
        long jE0 = e0();
        long jV0 = v0();
        if (jE0 == -9223372036854775807L || jV0 == -9223372036854775807L) {
            return 0;
        }
        if (jV0 == 0) {
            return 100;
        }
        return p037c1.S.s((int) ((jE0 * 100) / jV0), 0, 100);
    }

    @Override // Z0.N
    public final long C() {
        Y yW0 = w0();
        if (yW0.u()) {
            return -9223372036854775807L;
        }
        return yW0.r(n0(), this.f12203a).e();
    }

    @Override // Z0.N
    public final void D0() {
        if (w0().u() || q()) {
            f1(9);
            return;
        }
        if (i0()) {
            k1(9);
        } else if (b1() && U0()) {
            j1(n0(), 9);
        } else {
            f1(9);
        }
    }

    @Override // Z0.N
    public final void E0() {
        l1(a0(), 12);
    }

    @Override // Z0.N
    public final void F0() {
        l1(-J0(), 11);
    }

    @Override // Z0.N
    public final void H() {
        m1(6);
    }

    @Override // Z0.N
    public final void H0(int i10, A a10) {
        S(i10, i10 + 1, AbstractC1093y.A(a10));
    }

    @Override // Z0.N
    public final void J() {
        j1(n0(), 4);
    }

    @Override // Z0.N
    public final A K0() {
        Y yW0 = w0();
        if (yW0.u()) {
            return null;
        }
        return yW0.r(n0(), this.f12203a).f12029c;
    }

    @Override // Z0.N
    public final boolean P() {
        return d1() != -1;
    }

    @Override // Z0.N
    public final boolean P0() {
        return true;
    }

    @Override // Z0.N
    public final boolean Q0() {
        Y yW0 = w0();
        return !yW0.u() && yW0.r(n0(), this.f12203a).f12034h;
    }

    @Override // Z0.N
    public final boolean S0(int i10) {
        return u().c(i10);
    }

    @Override // Z0.N
    public final void T(int i10) {
        U(i10, i10 + 1);
    }

    @Override // Z0.N
    public final boolean U0() {
        Y yW0 = w0();
        return !yW0.u() && yW0.r(n0(), this.f12203a).f12035i;
    }

    @Override // Z0.N
    public final void V(A a10, long j10) {
        X(AbstractC1093y.A(a10), 0, j10);
    }

    @Override // Z0.N
    public final void W() {
        if (w0().u() || q()) {
            f1(7);
            return;
        }
        boolean zP = P();
        if (b1() && !Q0()) {
            if (zP) {
                m1(7);
                return;
            } else {
                f1(7);
                return;
            }
        }
        if (!zP || I0() > B()) {
            i1(0L, 7);
        } else {
            m1(7);
        }
    }

    @Override // Z0.N
    public final void Z(int i10) {
        j1(i10, 10);
    }

    @Override // Z0.N
    public final void a() {
        Y(false);
    }

    @Override // Z0.N
    public final void b0(A a10, boolean z10) {
        L(AbstractC1093y.A(a10), z10);
    }

    @Override // Z0.N
    public final boolean b1() {
        Y yW0 = w0();
        return !yW0.u() && yW0.r(n0(), this.f12203a).g();
    }

    public final int c1() {
        Y yW0 = w0();
        if (yW0.u()) {
            return -1;
        }
        return yW0.i(n0(), e1(), z0());
    }

    @Override // Z0.N
    public final void d(float f10) {
        i(m().d(f10));
    }

    public final int d1() {
        Y yW0 = w0();
        if (yW0.u()) {
            return -1;
        }
        return yW0.p(n0(), e1(), z0());
    }

    @Override // Z0.N
    public final void e() {
        Y(true);
    }

    @Override // Z0.N
    public final void f0() {
        k1(8);
    }

    public abstract void h1(int i10, long j10, int i11, boolean z10);

    @Override // Z0.N
    public final boolean i0() {
        return c1() != -1;
    }

    @Override // Z0.N
    public final void j(long j10) {
        i1(j10, 5);
    }

    @Override // Z0.N
    public final boolean k0() {
        return b() == 3 && w() && t0() == 0;
    }

    @Override // Z0.N
    public final void q0(int i10, int i11) {
        if (i10 != i11) {
            r0(i10, i10 + 1, i11);
        }
    }

    @Override // Z0.N
    public final long r() {
        Y yW0 = w0();
        if (yW0.u() || yW0.r(n0(), this.f12203a).f12032f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (this.f12203a.b() - this.f12203a.f12032f) - c0();
    }

    @Override // Z0.N
    public final void t(int i10, long j10) {
        h1(i10, j10, 10, false);
    }

    @Override // Z0.N
    public final void u0(List<A> list) {
        d0(Integer.MAX_VALUE, list);
    }

    @Override // Z0.N
    public final void x() {
        U(0, Integer.MAX_VALUE);
    }
}
