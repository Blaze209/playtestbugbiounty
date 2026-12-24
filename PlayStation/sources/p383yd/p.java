package p383yd;

import Fc.o;
import Md.U;
import Md.x0;
import Md.y0;
import Nd.C0961a;
import Nd.InterfaceC0962b;
import Nd.e;
import Nd.f;
import Nd.g;
import Qd.b;
import Qd.c;
import Qd.d;
import Qd.i;
import Qd.j;
import Qd.k;
import Qd.m;
import Qd.n;
import Qd.s;
import Qd.t;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements InterfaceC0962b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<y0, y0> f50109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f50110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f50111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f50112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o<U, U, Boolean> f50113e;

    /* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
    public static final class a extends x0 {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p f50114k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, boolean z11, p pVar, f fVar, g gVar) {
            super(z10, z11, true, pVar, fVar, gVar);
            this.f50114k = pVar;
        }

        @Override // Md.x0
        public boolean f(i subType, i superType) {
            l.g(subType, "subType");
            l.g(superType, "superType");
            if (!(subType instanceof U)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (superType instanceof U) {
                return ((Boolean) this.f50114k.f50113e.invoke(subType, superType)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(Map<y0, ? extends y0> map, e.a equalityAxioms, g kotlinTypeRefiner, f kotlinTypePreparator, o<? super U, ? super U, Boolean> oVar) {
        l.g(equalityAxioms, "equalityAxioms");
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        l.g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f50109a = map;
        this.f50110b = equalityAxioms;
        this.f50111c = kotlinTypeRefiner;
        this.f50112d = kotlinTypePreparator;
        this.f50113e = oVar;
    }

    private final boolean K0(y0 y0Var, y0 y0Var2) {
        if (this.f50110b.a(y0Var, y0Var2)) {
            return true;
        }
        Map<y0, y0> map = this.f50109a;
        if (map == null) {
            return false;
        }
        y0 y0Var3 = map.get(y0Var);
        y0 y0Var4 = this.f50109a.get(y0Var2);
        if (y0Var3 == null || !l.c(y0Var3, y0Var2)) {
            return y0Var4 != null && l.c(y0Var4, y0Var);
        }
        return true;
    }

    @Override // Qd.o
    public c A(d dVar) {
        return InterfaceC0962b.a.n0(this, dVar);
    }

    @Override // Qd.o
    public boolean A0(i iVar) {
        return InterfaceC0962b.a.R(this, iVar);
    }

    @Override // Qd.o
    public Qd.f B(Qd.g gVar) {
        return InterfaceC0962b.a.f(this, gVar);
    }

    @Override // Qd.o
    public n B0(m mVar, int i10) {
        return InterfaceC0962b.a.p(this, mVar, i10);
    }

    @Override // Qd.o
    public boolean C(i iVar) {
        l.g(iVar, "<this>");
        return x0(s(iVar)) && !A0(iVar);
    }

    @Override // Qd.o
    public boolean C0(i iVar) {
        l.g(iVar, "<this>");
        return (iVar instanceof j) && f0((j) iVar);
    }

    @Override // Qd.o
    public boolean D(m c10, m c11) {
        l.g(c10, "c1");
        l.g(c11, "c2");
        if (!(c10 instanceof y0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c11 instanceof y0) {
            return InterfaceC0962b.a.a(this, c10, c11) || K0((y0) c10, (y0) c11);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // Qd.o
    public j D0(Qd.e eVar) {
        return InterfaceC0962b.a.h0(this, eVar);
    }

    @Override // Qd.o
    public x0.c E(j jVar) {
        return InterfaceC0962b.a.l0(this, jVar);
    }

    @Override // Qd.o
    public int E0(k kVar) {
        l.g(kVar, "<this>");
        if (kVar instanceof j) {
            return p0((i) kVar);
        }
        if (kVar instanceof Qd.a) {
            return ((Qd.a) kVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + D.b(kVar.getClass())).toString());
    }

    @Override // Qd.o
    public boolean F(i iVar) {
        l.g(iVar, "<this>");
        j jVarD = d(iVar);
        return (jVarD != null ? F0(jVarD) : null) != null;
    }

    @Override // Qd.o
    public Qd.e F0(j jVar) {
        return InterfaceC0962b.a.e(this, jVar);
    }

    @Override // Md.K0
    public boolean G(m mVar) {
        return InterfaceC0962b.a.K(this, mVar);
    }

    @Override // Qd.o
    public i G0(i iVar) {
        l.g(iVar, "<this>");
        return w(iVar, false);
    }

    @Override // Qd.o
    public boolean H(d dVar) {
        return InterfaceC0962b.a.S(this, dVar);
    }

    @Override // Qd.o
    public j H0(j jVar, b bVar) {
        return InterfaceC0962b.a.j(this, jVar, bVar);
    }

    @Override // Qd.o
    public boolean I(i iVar) {
        l.g(iVar, "<this>");
        j jVarD = d(iVar);
        return (jVarD != null ? f(jVarD) : null) != null;
    }

    @Override // Qd.o
    public boolean I0(i iVar) {
        return InterfaceC0962b.a.J(this, iVar);
    }

    @Override // Qd.o
    public List<i> J(n nVar) {
        return InterfaceC0962b.a.y(this, nVar);
    }

    @Override // Qd.o
    public n K(m mVar) {
        return InterfaceC0962b.a.w(this, mVar);
    }

    @Override // Qd.o
    public List<Qd.l> L(i iVar) {
        return InterfaceC0962b.a.n(this, iVar);
    }

    public x0 L0(boolean z10, boolean z11) {
        if (this.f50113e != null) {
            return new a(z10, z11, this, this.f50112d, this.f50111c);
        }
        return C0961a.a(z10, z11, this, this.f50112d, this.f50111c);
    }

    @Override // Md.K0
    public i M(i iVar) {
        return InterfaceC0962b.a.x(this, iVar);
    }

    @Override // Qd.o
    public Collection<i> N(m mVar) {
        return InterfaceC0962b.a.m0(this, mVar);
    }

    @Override // Qd.o
    public boolean O(j jVar) {
        l.g(jVar, "<this>");
        return z0(e(jVar));
    }

    @Override // Qd.o
    public boolean P(m mVar) {
        return InterfaceC0962b.a.F(this, mVar);
    }

    @Override // Qd.o
    public Qd.l Q(i iVar) {
        return InterfaceC0962b.a.i(this, iVar);
    }

    @Override // Qd.o
    public i R(Collection<? extends i> collection) {
        return InterfaceC0962b.a.E(this, collection);
    }

    @Override // Qd.o
    public t S(n nVar) {
        return InterfaceC0962b.a.A(this, nVar);
    }

    @Override // Qd.o
    public boolean T(m mVar) {
        return InterfaceC0962b.a.I(this, mVar);
    }

    @Override // Qd.o
    public Collection<i> U(j jVar) {
        return InterfaceC0962b.a.j0(this, jVar);
    }

    @Override // Qd.o
    public boolean V(d dVar) {
        return InterfaceC0962b.a.U(this, dVar);
    }

    @Override // Qd.o
    public List<j> W(j jVar, m constructor) {
        l.g(jVar, "<this>");
        l.g(constructor, "constructor");
        return null;
    }

    @Override // Nd.InterfaceC0962b
    public i X(j jVar, j jVar2) {
        return InterfaceC0962b.a.l(this, jVar, jVar2);
    }

    @Override // Qd.o
    public boolean Y(i iVar) {
        l.g(iVar, "<this>");
        return f0(m(iVar)) != f0(e0(iVar));
    }

    @Override // Qd.o
    public boolean Z(Qd.l lVar) {
        return InterfaceC0962b.a.Y(this, lVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public j a(Qd.g gVar) {
        return InterfaceC0962b.a.d0(this, gVar);
    }

    @Override // Qd.q
    public boolean a0() {
        return InterfaceC0962b.a.N(this);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public j b(Qd.g gVar) {
        return InterfaceC0962b.a.p0(this, gVar);
    }

    @Override // Qd.o
    public Qd.l b0(k kVar, int i10) {
        l.g(kVar, "<this>");
        if (kVar instanceof j) {
            return o((i) kVar, i10);
        }
        if (kVar instanceof Qd.a) {
            Qd.l lVar = ((Qd.a) kVar).get(i10);
            l.f(lVar, "get(...)");
            return lVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + D.b(kVar.getClass())).toString());
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public boolean c(j jVar) {
        return InterfaceC0962b.a.W(this, jVar);
    }

    @Override // Qd.o
    public boolean c0(i iVar) {
        return InterfaceC0962b.a.b0(this, iVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public j d(i iVar) {
        return InterfaceC0962b.a.h(this, iVar);
    }

    @Override // Qd.o
    public boolean d0(m mVar) {
        return InterfaceC0962b.a.G(this, mVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public m e(j jVar) {
        return InterfaceC0962b.a.o0(this, jVar);
    }

    @Override // Qd.o
    public j e0(i iVar) {
        j jVarB;
        l.g(iVar, "<this>");
        Qd.g gVarI0 = i0(iVar);
        if (gVarI0 != null && (jVarB = b(gVarI0)) != null) {
            return jVarB;
        }
        j jVarD = d(iVar);
        l.d(jVarD);
        return jVarD;
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public d f(j jVar) {
        return InterfaceC0962b.a.d(this, jVar);
    }

    @Override // Qd.o
    public boolean f0(j jVar) {
        return InterfaceC0962b.a.O(this, jVar);
    }

    @Override // Nd.InterfaceC0962b, Qd.o
    public j g(j jVar, boolean z10) {
        return InterfaceC0962b.a.r0(this, jVar, z10);
    }

    @Override // Qd.o
    public n g0(s sVar) {
        return InterfaceC0962b.a.v(this, sVar);
    }

    @Override // Qd.o
    public boolean h(j jVar) {
        return InterfaceC0962b.a.a0(this, jVar);
    }

    @Override // Md.K0
    public p323ud.d h0(m mVar) {
        return InterfaceC0962b.a.o(this, mVar);
    }

    @Override // Md.K0
    public Sc.m i(m mVar) {
        return InterfaceC0962b.a.s(this, mVar);
    }

    @Override // Qd.o
    public Qd.g i0(i iVar) {
        return InterfaceC0962b.a.g(this, iVar);
    }

    @Override // Qd.o
    public b j(d dVar) {
        return InterfaceC0962b.a.k(this, dVar);
    }

    @Override // Qd.o
    public j j0(j jVar) {
        j jVarD0;
        l.g(jVar, "<this>");
        Qd.e eVarF0 = F0(jVar);
        return (eVarF0 == null || (jVarD0 = D0(eVarF0)) == null) ? jVar : jVarD0;
    }

    @Override // Md.K0
    public i k(n nVar) {
        return InterfaceC0962b.a.t(this, nVar);
    }

    @Override // Md.K0
    public boolean k0(i iVar, p323ud.c cVar) {
        return InterfaceC0962b.a.B(this, iVar, cVar);
    }

    @Override // Qd.o
    public boolean l(i iVar) {
        return InterfaceC0962b.a.V(this, iVar);
    }

    @Override // Qd.o
    public Qd.l l0(j jVar, int i10) {
        l.g(jVar, "<this>");
        if (i10 < 0 || i10 >= p0(jVar)) {
            return null;
        }
        return o(jVar, i10);
    }

    @Override // Qd.o
    public j m(i iVar) {
        j jVarA;
        l.g(iVar, "<this>");
        Qd.g gVarI0 = i0(iVar);
        if (gVarI0 != null && (jVarA = a(gVarI0)) != null) {
            return jVarA;
        }
        j jVarD = d(iVar);
        l.d(jVarD);
        return jVarD;
    }

    @Override // Qd.o
    public boolean m0(j jVar) {
        l.g(jVar, "<this>");
        return d0(e(jVar));
    }

    @Override // Qd.o
    public boolean n(i iVar) {
        l.g(iVar, "<this>");
        Qd.g gVarI0 = i0(iVar);
        return (gVarI0 != null ? B(gVarI0) : null) != null;
    }

    @Override // Qd.o
    public boolean n0(i iVar) {
        l.g(iVar, "<this>");
        return !l.c(e(m(iVar)), e(e0(iVar)));
    }

    @Override // Qd.o
    public Qd.l o(i iVar, int i10) {
        return InterfaceC0962b.a.m(this, iVar, i10);
    }

    @Override // Md.K0
    public i o0(i iVar) {
        j jVarG;
        l.g(iVar, "<this>");
        j jVarD = d(iVar);
        return (jVarD == null || (jVarG = g(jVarD, true)) == null) ? iVar : jVarG;
    }

    @Override // Qd.o
    public boolean p(i iVar) {
        return InterfaceC0962b.a.P(this, iVar);
    }

    @Override // Qd.o
    public int p0(i iVar) {
        return InterfaceC0962b.a.b(this, iVar);
    }

    @Override // Qd.o
    public boolean q(n nVar, m mVar) {
        return InterfaceC0962b.a.C(this, nVar, mVar);
    }

    @Override // Qd.o
    public int q0(m mVar) {
        return InterfaceC0962b.a.i0(this, mVar);
    }

    @Override // Qd.o
    public boolean r(j jVar) {
        return InterfaceC0962b.a.Z(this, jVar);
    }

    @Override // Qd.o
    public boolean r0(j jVar) {
        return InterfaceC0962b.a.T(this, jVar);
    }

    @Override // Qd.o
    public m s(i iVar) {
        l.g(iVar, "<this>");
        j jVarD = d(iVar);
        if (jVarD == null) {
            jVarD = m(iVar);
        }
        return e(jVarD);
    }

    @Override // Qd.o
    public k s0(j jVar) {
        return InterfaceC0962b.a.c(this, jVar);
    }

    @Override // Qd.o
    public Qd.l t(c cVar) {
        return InterfaceC0962b.a.k0(this, cVar);
    }

    @Override // Qd.o
    public boolean t0(m mVar) {
        return InterfaceC0962b.a.M(this, mVar);
    }

    @Override // Md.K0
    public Sc.m u(m mVar) {
        return InterfaceC0962b.a.r(this, mVar);
    }

    @Override // Qd.o
    public boolean u0(m mVar) {
        return InterfaceC0962b.a.H(this, mVar);
    }

    @Override // Qd.o
    public i v(i iVar, boolean z10) {
        return InterfaceC0962b.a.q0(this, iVar, z10);
    }

    @Override // Qd.o
    public List<n> v0(m mVar) {
        return InterfaceC0962b.a.q(this, mVar);
    }

    @Override // Qd.o
    public i w(i iVar, boolean z10) {
        return InterfaceC0962b.a.f0(this, iVar, z10);
    }

    @Override // Qd.r
    public boolean w0(j jVar, j jVar2) {
        return InterfaceC0962b.a.D(this, jVar, jVar2);
    }

    @Override // Qd.o
    public i x(Qd.l lVar) {
        return InterfaceC0962b.a.u(this, lVar);
    }

    @Override // Qd.o
    public boolean x0(m mVar) {
        return InterfaceC0962b.a.Q(this, mVar);
    }

    @Override // Md.K0
    public boolean y(m mVar) {
        return InterfaceC0962b.a.c0(this, mVar);
    }

    @Override // Qd.o
    public i y0(d dVar) {
        return InterfaceC0962b.a.e0(this, dVar);
    }

    @Override // Qd.o
    public t z(Qd.l lVar) {
        return InterfaceC0962b.a.z(this, lVar);
    }

    @Override // Qd.o
    public boolean z0(m mVar) {
        return InterfaceC0962b.a.L(this, mVar);
    }
}
