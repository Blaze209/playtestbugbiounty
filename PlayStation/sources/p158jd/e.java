package p158jd;

import Md.AbstractC0880f0;
import Md.C0870a0;
import Md.D0;
import Md.E0;
import Md.G0;
import Md.L0;
import Md.M0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.u0;
import Md.v0;
import Md.y0;
import Sc.m;
import Uc.d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.n0;
import Wc.h;
import Wc.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p081ed.V;
import p128hd.g;
import p128hd.k;
import p128hd.p;
import p188ld.A;
import p188ld.C;
import p188ld.f;
import p188ld.i;
import p188ld.j;
import p188ld.v;
import p188ld.x;
import p188ld.y;
import p277rc.C3181o;
import p277rc.IndexedValue;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: JavaTypeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f37726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f37727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f37728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D0 f37729d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(k c10, p typeParameterResolver) {
        l.g(c10, "c");
        l.g(typeParameterResolver, "typeParameterResolver");
        this.f37726a = c10;
        this.f37727b = typeParameterResolver;
        g gVar = new g();
        this.f37728c = gVar;
        this.f37729d = new D0(gVar, null, 2, 0 == true ? 1 : 0);
    }

    private final boolean b(j jVar, InterfaceC1166e interfaceC1166e) {
        Q0 q0P;
        if (!A.a((x) C3181o.t0(jVar.G()))) {
            return false;
        }
        List<n0> parameters = d.f9591a.b(interfaceC1166e).l().getParameters();
        l.f(parameters, "getParameters(...)");
        n0 n0Var = (n0) C3181o.t0(parameters);
        return (n0Var == null || (q0P = n0Var.p()) == null || q0P == Q0.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    private final List<E0> c(j jVar, a aVar, y0 y0Var) {
        boolean z10;
        if (!jVar.x()) {
            if (jVar.G().isEmpty()) {
                List<n0> parameters = y0Var.getParameters();
                l.f(parameters, "getParameters(...)");
                z10 = parameters.isEmpty() ? false : true;
            }
        }
        List<n0> parameters2 = y0Var.getParameters();
        l.f(parameters2, "getParameters(...)");
        if (z10) {
            return d(jVar, parameters2, y0Var, aVar);
        }
        if (parameters2.size() != jVar.G().size()) {
            ArrayList arrayList = new ArrayList(C3181o.w(parameters2, 10));
            Iterator<T> it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(new G0(Od.l.d(Od.k.f6806p0, ((n0) it.next()).getName().d())));
            }
            return C3181o.P0(arrayList);
        }
        Iterable<IndexedValue> iterableV0 = C3181o.V0(jVar.G());
        ArrayList arrayList2 = new ArrayList(C3181o.w(iterableV0, 10));
        for (IndexedValue indexedValue : iterableV0) {
            int index = indexedValue.getIndex();
            x xVar = (x) indexedValue.b();
            parameters2.size();
            n0 n0Var = parameters2.get(index);
            a aVarB = b.b(L0.COMMON, false, false, null, 7, null);
            l.d(n0Var);
            arrayList2.add(q(xVar, aVarB, n0Var));
        }
        return C3181o.P0(arrayList2);
    }

    private final List<E0> d(j jVar, List<? extends n0> list, y0 y0Var, a aVar) {
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        for (n0 n0Var : list) {
            arrayList.add(Rd.d.q(n0Var, null, aVar.c()) ? M0.t(n0Var, aVar) : this.f37728c.a(n0Var, aVar.j(jVar.x()), this.f37729d, new C0870a0(this.f37726a.e(), new d(this, n0Var, aVar, y0Var, jVar))));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U e(e eVar, n0 n0Var, a aVar, y0 y0Var, j jVar) {
        D0 d10 = eVar.f37729d;
        InterfaceC1169h interfaceC1169hT = y0Var.t();
        return d10.e(n0Var, aVar.k(interfaceC1169hT != null ? interfaceC1169hT.t() : null).j(jVar.x()));
    }

    private final AbstractC0880f0 f(j jVar, a aVar, AbstractC0880f0 abstractC0880f0) {
        u0 u0VarB;
        if (abstractC0880f0 == null || (u0VarB = abstractC0880f0.M0()) == null) {
            u0VarB = v0.b(new g(this.f37726a, jVar, false, 4, null));
        }
        u0 u0Var = u0VarB;
        y0 y0VarG = g(jVar, aVar);
        if (y0VarG == null) {
            return null;
        }
        boolean zJ = j(aVar);
        return (l.c(abstractC0880f0 != null ? abstractC0880f0.N0() : null, y0VarG) && !jVar.x() && zJ) ? abstractC0880f0.R0(true) : X.k(u0Var, y0VarG, c(jVar, aVar, y0VarG), zJ, null, 16, null);
    }

    private final y0 g(j jVar, a aVar) {
        y0 y0VarL;
        i iVarC = jVar.c();
        if (iVarC == null) {
            return h(jVar);
        }
        if (!(iVarC instanceof p188ld.g)) {
            if (iVarC instanceof y) {
                n0 n0VarA = this.f37727b.a((y) iVarC);
                if (n0VarA != null) {
                    return n0VarA.l();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + iVarC);
        }
        p188ld.g gVar = (p188ld.g) iVarC;
        c cVarD = gVar.d();
        if (cVarD != null) {
            InterfaceC1166e interfaceC1166eK = k(jVar, aVar, cVarD);
            if (interfaceC1166eK == null) {
                interfaceC1166eK = this.f37726a.a().n().a(gVar);
            }
            return (interfaceC1166eK == null || (y0VarL = interfaceC1166eK.l()) == null) ? h(jVar) : y0VarL;
        }
        throw new AssertionError("Class type should have a FQ name: " + iVarC);
    }

    private final y0 h(j jVar) {
        y0 y0VarL = this.f37726a.a().b().f().r().d(b.f47541d.c(new c(jVar.y())), C3181o.e(0)).l();
        l.f(y0VarL, "getTypeConstructor(...)");
        return y0VarL;
    }

    private final boolean i(Q0 q10, n0 n0Var) {
        return (n0Var.p() == Q0.INVARIANT || q10 == n0Var.p()) ? false : true;
    }

    private final boolean j(a aVar) {
        return (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.h() || aVar.b() == L0.SUPERTYPE) ? false : true;
    }

    private final InterfaceC1166e k(j jVar, a aVar, c cVar) {
        if (aVar.h() && l.c(cVar, f.f37730a)) {
            return this.f37726a.a().p().d();
        }
        d dVar = d.f9591a;
        InterfaceC1166e interfaceC1166eF = d.f(dVar, cVar, this.f37726a.d().q(), null, 4, null);
        if (interfaceC1166eF == null) {
            return null;
        }
        return (dVar.d(interfaceC1166eF) && (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.b() == L0.SUPERTYPE || b(jVar, interfaceC1166eF))) ? dVar.b(interfaceC1166eF) : interfaceC1166eF;
    }

    public static /* synthetic */ U m(e eVar, f fVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return eVar.l(fVar, aVar, z10);
    }

    private final U n(j jVar, a aVar) {
        boolean z10 = (aVar.h() || aVar.b() == L0.SUPERTYPE) ? false : true;
        boolean zX = jVar.x();
        if (!zX && !z10) {
            AbstractC0880f0 abstractC0880f0F = f(jVar, aVar, null);
            return abstractC0880f0F != null ? abstractC0880f0F : o(jVar);
        }
        AbstractC0880f0 abstractC0880f0F2 = f(jVar, aVar.l(c.FLEXIBLE_LOWER_BOUND), null);
        if (abstractC0880f0F2 == null) {
            return o(jVar);
        }
        AbstractC0880f0 abstractC0880f0F3 = f(jVar, aVar.l(c.FLEXIBLE_UPPER_BOUND), abstractC0880f0F2);
        if (abstractC0880f0F3 == null) {
            return o(jVar);
        }
        return zX ? new k(abstractC0880f0F2, abstractC0880f0F3) : X.e(abstractC0880f0F2, abstractC0880f0F3);
    }

    private static final Od.i o(j jVar) {
        return Od.l.d(Od.k.f6818y, jVar.o());
    }

    private final E0 q(x xVar, a aVar, n0 n0Var) {
        if (!(xVar instanceof C)) {
            return new G0(Q0.INVARIANT, p(xVar, aVar));
        }
        C c10 = (C) xVar;
        x xVarC = c10.C();
        Q0 q10 = c10.K() ? Q0.OUT_VARIANCE : Q0.IN_VARIANCE;
        if (xVarC == null || i(q10, n0Var)) {
            E0 e0T = M0.t(n0Var, aVar);
            l.f(e0T, "makeStarProjection(...)");
            return e0T;
        }
        Wc.c cVarA = V.a(this.f37726a, c10);
        U uP = p(xVarC, b.b(L0.COMMON, false, false, null, 7, null));
        if (cVarA != null) {
            uP = Rd.d.C(uP, h.f10353d.a(C3181o.y0(uP.getAnnotations(), cVarA)));
        }
        return Rd.d.k(uP, q10, n0Var);
    }

    public final U l(f arrayType, a attr, boolean z10) {
        l.g(arrayType, "arrayType");
        l.g(attr, "attr");
        x xVarM = arrayType.m();
        v vVar = xVarM instanceof v ? (v) xVarM : null;
        m type = vVar != null ? vVar.getType() : null;
        g gVar = new g(this.f37726a, arrayType, true);
        if (type != null) {
            AbstractC0880f0 abstractC0880f0O = this.f37726a.d().q().O(type);
            l.d(abstractC0880f0O);
            U uC = Rd.d.C(abstractC0880f0O, new o(abstractC0880f0O.getAnnotations(), gVar));
            l.e(uC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            AbstractC0880f0 abstractC0880f0 = (AbstractC0880f0) uC;
            return attr.h() ? abstractC0880f0 : X.e(abstractC0880f0, abstractC0880f0.R0(true));
        }
        U uP = p(xVarM, b.b(L0.COMMON, attr.h(), false, null, 6, null));
        if (attr.h()) {
            AbstractC0880f0 abstractC0880f0M = this.f37726a.d().q().m(z10 ? Q0.OUT_VARIANCE : Q0.INVARIANT, uP, gVar);
            l.f(abstractC0880f0M, "getArrayType(...)");
            return abstractC0880f0M;
        }
        AbstractC0880f0 abstractC0880f0M2 = this.f37726a.d().q().m(Q0.INVARIANT, uP, gVar);
        l.f(abstractC0880f0M2, "getArrayType(...)");
        return X.e(abstractC0880f0M2, this.f37726a.d().q().m(Q0.OUT_VARIANCE, uP, gVar).R0(true));
    }

    public final U p(x xVar, a attr) {
        U uP;
        l.g(attr, "attr");
        if (xVar instanceof v) {
            m type = ((v) xVar).getType();
            AbstractC0880f0 abstractC0880f0R = type != null ? this.f37726a.d().q().R(type) : this.f37726a.d().q().Z();
            l.d(abstractC0880f0R);
            return abstractC0880f0R;
        }
        if (xVar instanceof j) {
            return n((j) xVar, attr);
        }
        if (xVar instanceof f) {
            return m(this, (f) xVar, attr, false, 4, null);
        }
        if (xVar instanceof C) {
            x xVarC = ((C) xVar).C();
            if (xVarC != null && (uP = p(xVarC, attr)) != null) {
                return uP;
            }
            AbstractC0880f0 abstractC0880f0Y = this.f37726a.d().q().y();
            l.f(abstractC0880f0Y, "getDefaultBound(...)");
            return abstractC0880f0Y;
        }
        if (xVar == null) {
            AbstractC0880f0 abstractC0880f0Y2 = this.f37726a.d().q().y();
            l.f(abstractC0880f0Y2, "getDefaultBound(...)");
            return abstractC0880f0Y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + xVar);
    }
}
