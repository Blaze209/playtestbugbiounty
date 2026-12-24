package Nd;

import Md.x0;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements InterfaceC0962b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f6374a = new u();

    private u() {
    }

    @Override // Qd.o
    public Qd.c A(Qd.d dVar) {
        return InterfaceC0962b.a.n0(this, dVar);
    }

    @Override // Qd.o
    public boolean A0(Qd.i iVar) {
        return InterfaceC0962b.a.R(this, iVar);
    }

    @Override // Qd.o
    public Qd.f B(Qd.g gVar) {
        return InterfaceC0962b.a.f(this, gVar);
    }

    @Override // Qd.o
    public Qd.n B0(Qd.m mVar, int i10) {
        return InterfaceC0962b.a.p(this, mVar, i10);
    }

    @Override // Qd.o
    public boolean C(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return x0(s(iVar)) && !A0(iVar);
    }

    @Override // Qd.o
    public boolean C0(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return (iVar instanceof Qd.j) && f0((Qd.j) iVar);
    }

    @Override // Qd.o
    public boolean D(Qd.m mVar, Qd.m mVar2) {
        return InterfaceC0962b.a.a(this, mVar, mVar2);
    }

    @Override // Qd.o
    public Qd.j D0(Qd.e eVar) {
        return InterfaceC0962b.a.h0(this, eVar);
    }

    @Override // Qd.o
    public x0.c E(Qd.j jVar) {
        return InterfaceC0962b.a.l0(this, jVar);
    }

    @Override // Qd.o
    public int E0(Qd.k kVar) {
        kotlin.jvm.internal.l.g(kVar, "<this>");
        if (kVar instanceof Qd.j) {
            return p0((Qd.i) kVar);
        }
        if (kVar instanceof Qd.a) {
            return ((Qd.a) kVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + kotlin.jvm.internal.D.b(kVar.getClass())).toString());
    }

    @Override // Qd.o
    public boolean F(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.j jVarD = d(iVar);
        return (jVarD != null ? F0(jVarD) : null) != null;
    }

    @Override // Qd.o
    public Qd.e F0(Qd.j jVar) {
        return InterfaceC0962b.a.e(this, jVar);
    }

    @Override // Md.K0
    public boolean G(Qd.m mVar) {
        return InterfaceC0962b.a.K(this, mVar);
    }

    @Override // Qd.o
    public Qd.i G0(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return w(iVar, false);
    }

    @Override // Qd.o
    public boolean H(Qd.d dVar) {
        return InterfaceC0962b.a.S(this, dVar);
    }

    @Override // Qd.o
    public Qd.j H0(Qd.j jVar, Qd.b bVar) {
        return InterfaceC0962b.a.j(this, jVar, bVar);
    }

    @Override // Qd.o
    public boolean I(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.j jVarD = d(iVar);
        return (jVarD != null ? f(jVarD) : null) != null;
    }

    @Override // Qd.o
    public boolean I0(Qd.i iVar) {
        return InterfaceC0962b.a.J(this, iVar);
    }

    @Override // Qd.o
    public List<Qd.i> J(Qd.n nVar) {
        return InterfaceC0962b.a.y(this, nVar);
    }

    public x0 J0(boolean z10, boolean z11) {
        return InterfaceC0962b.a.g0(this, z10, z11);
    }

    @Override // Qd.o
    public Qd.n K(Qd.m mVar) {
        return InterfaceC0962b.a.w(this, mVar);
    }

    @Override // Qd.o
    public List<Qd.l> L(Qd.i iVar) {
        return InterfaceC0962b.a.n(this, iVar);
    }

    @Override // Md.K0
    public Qd.i M(Qd.i iVar) {
        return InterfaceC0962b.a.x(this, iVar);
    }

    @Override // Qd.o
    public Collection<Qd.i> N(Qd.m mVar) {
        return InterfaceC0962b.a.m0(this, mVar);
    }

    @Override // Qd.o
    public boolean O(Qd.j jVar) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        return z0(e(jVar));
    }

    @Override // Qd.o
    public boolean P(Qd.m mVar) {
        return InterfaceC0962b.a.F(this, mVar);
    }

    @Override // Qd.o
    public Qd.l Q(Qd.i iVar) {
        return InterfaceC0962b.a.i(this, iVar);
    }

    @Override // Qd.o
    public Qd.i R(Collection<? extends Qd.i> collection) {
        return InterfaceC0962b.a.E(this, collection);
    }

    @Override // Qd.o
    public Qd.t S(Qd.n nVar) {
        return InterfaceC0962b.a.A(this, nVar);
    }

    @Override // Qd.o
    public boolean T(Qd.m mVar) {
        return InterfaceC0962b.a.I(this, mVar);
    }

    @Override // Qd.o
    public Collection<Qd.i> U(Qd.j jVar) {
        return InterfaceC0962b.a.j0(this, jVar);
    }

    @Override // Qd.o
    public boolean V(Qd.d dVar) {
        return InterfaceC0962b.a.U(this, dVar);
    }

    @Override // Qd.o
    public List<Qd.j> W(Qd.j jVar, Qd.m constructor) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        return null;
    }

    @Override // Nd.InterfaceC0962b
    public Qd.i X(Qd.j jVar, Qd.j jVar2) {
        return InterfaceC0962b.a.l(this, jVar, jVar2);
    }

    @Override // Qd.o
    public boolean Y(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return f0(m(iVar)) != f0(e0(iVar));
    }

    @Override // Qd.o
    public boolean Z(Qd.l lVar) {
        return InterfaceC0962b.a.Y(this, lVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public Qd.j a(Qd.g gVar) {
        return InterfaceC0962b.a.d0(this, gVar);
    }

    @Override // Qd.q
    public boolean a0() {
        return InterfaceC0962b.a.N(this);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public Qd.j b(Qd.g gVar) {
        return InterfaceC0962b.a.p0(this, gVar);
    }

    @Override // Qd.o
    public Qd.l b0(Qd.k kVar, int i10) {
        kotlin.jvm.internal.l.g(kVar, "<this>");
        if (kVar instanceof Qd.j) {
            return o((Qd.i) kVar, i10);
        }
        if (kVar instanceof Qd.a) {
            Qd.l lVar = ((Qd.a) kVar).get(i10);
            kotlin.jvm.internal.l.f(lVar, "get(...)");
            return lVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + kotlin.jvm.internal.D.b(kVar.getClass())).toString());
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public boolean c(Qd.j jVar) {
        return InterfaceC0962b.a.W(this, jVar);
    }

    @Override // Qd.o
    public boolean c0(Qd.i iVar) {
        return InterfaceC0962b.a.b0(this, iVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public Qd.j d(Qd.i iVar) {
        return InterfaceC0962b.a.h(this, iVar);
    }

    @Override // Qd.o
    public boolean d0(Qd.m mVar) {
        return InterfaceC0962b.a.G(this, mVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public Qd.m e(Qd.j jVar) {
        return InterfaceC0962b.a.o0(this, jVar);
    }

    @Override // Qd.o
    public Qd.j e0(Qd.i iVar) {
        Qd.j jVarB;
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.g gVarI0 = i0(iVar);
        if (gVarI0 != null && (jVarB = b(gVarI0)) != null) {
            return jVarB;
        }
        Qd.j jVarD = d(iVar);
        kotlin.jvm.internal.l.d(jVarD);
        return jVarD;
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public Qd.d f(Qd.j jVar) {
        return InterfaceC0962b.a.d(this, jVar);
    }

    @Override // Qd.o
    public boolean f0(Qd.j jVar) {
        return InterfaceC0962b.a.O(this, jVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public Qd.j g(Qd.j jVar, boolean z10) {
        return InterfaceC0962b.a.r0(this, jVar, z10);
    }

    @Override // Qd.o
    public Qd.n g0(Qd.s sVar) {
        return InterfaceC0962b.a.v(this, sVar);
    }

    @Override // Qd.o
    public boolean h(Qd.j jVar) {
        return InterfaceC0962b.a.a0(this, jVar);
    }

    @Override // Md.K0
    public p323ud.d h0(Qd.m mVar) {
        return InterfaceC0962b.a.o(this, mVar);
    }

    @Override // Md.K0
    public Sc.m i(Qd.m mVar) {
        return InterfaceC0962b.a.s(this, mVar);
    }

    @Override // Qd.o
    public Qd.g i0(Qd.i iVar) {
        return InterfaceC0962b.a.g(this, iVar);
    }

    @Override // Qd.o
    public Qd.b j(Qd.d dVar) {
        return InterfaceC0962b.a.k(this, dVar);
    }

    @Override // Qd.o
    public Qd.j j0(Qd.j jVar) {
        Qd.j jVarD0;
        kotlin.jvm.internal.l.g(jVar, "<this>");
        Qd.e eVarF0 = F0(jVar);
        return (eVarF0 == null || (jVarD0 = D0(eVarF0)) == null) ? jVar : jVarD0;
    }

    @Override // Md.K0
    public Qd.i k(Qd.n nVar) {
        return InterfaceC0962b.a.t(this, nVar);
    }

    @Override // Md.K0
    public boolean k0(Qd.i iVar, p323ud.c cVar) {
        return InterfaceC0962b.a.B(this, iVar, cVar);
    }

    @Override // Qd.o
    public boolean l(Qd.i iVar) {
        return InterfaceC0962b.a.V(this, iVar);
    }

    @Override // Qd.o
    public Qd.l l0(Qd.j jVar, int i10) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        if (i10 < 0 || i10 >= p0(jVar)) {
            return null;
        }
        return o(jVar, i10);
    }

    @Override // Qd.o
    public Qd.j m(Qd.i iVar) {
        Qd.j jVarA;
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.g gVarI0 = i0(iVar);
        if (gVarI0 != null && (jVarA = a(gVarI0)) != null) {
            return jVarA;
        }
        Qd.j jVarD = d(iVar);
        kotlin.jvm.internal.l.d(jVarD);
        return jVarD;
    }

    @Override // Qd.o
    public boolean m0(Qd.j jVar) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        return d0(e(jVar));
    }

    @Override // Qd.o
    public boolean n(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.g gVarI0 = i0(iVar);
        return (gVarI0 != null ? B(gVarI0) : null) != null;
    }

    @Override // Qd.o
    public boolean n0(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return !kotlin.jvm.internal.l.c(e(m(iVar)), e(e0(iVar)));
    }

    @Override // Qd.o
    public Qd.l o(Qd.i iVar, int i10) {
        return InterfaceC0962b.a.m(this, iVar, i10);
    }

    @Override // Md.K0
    public Qd.i o0(Qd.i iVar) {
        Qd.j jVarG;
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.j jVarD = d(iVar);
        return (jVarD == null || (jVarG = g(jVarD, true)) == null) ? iVar : jVarG;
    }

    @Override // Qd.o
    public boolean p(Qd.i iVar) {
        return InterfaceC0962b.a.P(this, iVar);
    }

    @Override // Qd.o
    public int p0(Qd.i iVar) {
        return InterfaceC0962b.a.b(this, iVar);
    }

    @Override // Qd.o
    public boolean q(Qd.n nVar, Qd.m mVar) {
        return InterfaceC0962b.a.C(this, nVar, mVar);
    }

    @Override // Qd.o
    public int q0(Qd.m mVar) {
        return InterfaceC0962b.a.i0(this, mVar);
    }

    @Override // Qd.o
    public boolean r(Qd.j jVar) {
        return InterfaceC0962b.a.Z(this, jVar);
    }

    @Override // Qd.o
    public boolean r0(Qd.j jVar) {
        return InterfaceC0962b.a.T(this, jVar);
    }

    @Override // Qd.o
    public Qd.m s(Qd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Qd.j jVarD = d(iVar);
        if (jVarD == null) {
            jVarD = m(iVar);
        }
        return e(jVarD);
    }

    @Override // Qd.o
    public Qd.k s0(Qd.j jVar) {
        return InterfaceC0962b.a.c(this, jVar);
    }

    @Override // Qd.o
    public Qd.l t(Qd.c cVar) {
        return InterfaceC0962b.a.k0(this, cVar);
    }

    @Override // Qd.o
    public boolean t0(Qd.m mVar) {
        return InterfaceC0962b.a.M(this, mVar);
    }

    @Override // Md.K0
    public Sc.m u(Qd.m mVar) {
        return InterfaceC0962b.a.r(this, mVar);
    }

    @Override // Qd.o
    public boolean u0(Qd.m mVar) {
        return InterfaceC0962b.a.H(this, mVar);
    }

    @Override // Qd.o
    public Qd.i v(Qd.i iVar, boolean z10) {
        return InterfaceC0962b.a.q0(this, iVar, z10);
    }

    @Override // Qd.o
    public List<Qd.n> v0(Qd.m mVar) {
        return InterfaceC0962b.a.q(this, mVar);
    }

    @Override // Qd.o
    public Qd.i w(Qd.i iVar, boolean z10) {
        return InterfaceC0962b.a.f0(this, iVar, z10);
    }

    @Override // Qd.r
    public boolean w0(Qd.j jVar, Qd.j jVar2) {
        return InterfaceC0962b.a.D(this, jVar, jVar2);
    }

    @Override // Qd.o
    public Qd.i x(Qd.l lVar) {
        return InterfaceC0962b.a.u(this, lVar);
    }

    @Override // Qd.o
    public boolean x0(Qd.m mVar) {
        return InterfaceC0962b.a.Q(this, mVar);
    }

    @Override // Md.K0
    public boolean y(Qd.m mVar) {
        return InterfaceC0962b.a.c0(this, mVar);
    }

    @Override // Qd.o
    public Qd.i y0(Qd.d dVar) {
        return InterfaceC0962b.a.e0(this, dVar);
    }

    @Override // Qd.o
    public Qd.t z(Qd.l lVar) {
        return InterfaceC0962b.a.z(this, lVar);
    }

    @Override // Qd.o
    public boolean z0(Qd.m mVar) {
        return InterfaceC0962b.a.L(this, mVar);
    }
}
