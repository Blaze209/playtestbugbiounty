package Md;

import Vc.InterfaceC1169h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeAliasExpander.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0900p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6172c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0900p0 f6173d = new C0900p0(InterfaceC0903r0.a.f6188a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0903r0 f6174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6175b;

    /* JADX INFO: renamed from: Md.p0$a */
    /* JADX INFO: compiled from: TypeAliasExpander.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i10, Vc.m0 m0Var) {
            if (i10 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + m0Var.getName());
        }

        private a() {
        }
    }

    public C0900p0(InterfaceC0903r0 reportStrategy, boolean z10) {
        kotlin.jvm.internal.l.g(reportStrategy, "reportStrategy");
        this.f6174a = reportStrategy;
        this.f6175b = z10;
    }

    private final void a(Wc.h hVar, Wc.h hVar2) {
        HashSet hashSet = new HashSet();
        Iterator<Wc.c> it = hVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().d());
        }
        for (Wc.c cVar : hVar2) {
            if (hashSet.contains(cVar.d())) {
                this.f6174a.b(cVar);
            }
        }
    }

    private final void b(U u10, U u11) {
        J0 j0F = J0.f(u11);
        kotlin.jvm.internal.l.f(j0F, "create(...)");
        int i10 = 0;
        for (Object obj : u11.L0()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            E0 e10 = (E0) obj;
            if (!e10.b()) {
                U type = e10.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                if (!Rd.d.g(type)) {
                    E0 e11 = u10.L0().get(i10);
                    Vc.n0 n0Var = u10.N0().getParameters().get(i10);
                    if (this.f6175b) {
                        InterfaceC0903r0 interfaceC0903r0 = this.f6174a;
                        U type2 = e11.getType();
                        kotlin.jvm.internal.l.f(type2, "getType(...)");
                        U type3 = e10.getType();
                        kotlin.jvm.internal.l.f(type3, "getType(...)");
                        kotlin.jvm.internal.l.d(n0Var);
                        interfaceC0903r0.d(j0F, type2, type3, n0Var);
                    }
                }
            }
            i10 = i11;
        }
    }

    private final F c(F f10, u0 u0Var) {
        return f10.T0(h(f10, u0Var));
    }

    private final AbstractC0880f0 d(AbstractC0880f0 abstractC0880f0, u0 u0Var) {
        return Y.a(abstractC0880f0) ? abstractC0880f0 : I0.f(abstractC0880f0, null, h(abstractC0880f0, u0Var), 1, null);
    }

    private final AbstractC0880f0 e(AbstractC0880f0 abstractC0880f0, U u10) {
        AbstractC0880f0 abstractC0880f0R = M0.r(abstractC0880f0, u10.O0());
        kotlin.jvm.internal.l.f(abstractC0880f0R, "makeNullableIfNeeded(...)");
        return abstractC0880f0R;
    }

    private final AbstractC0880f0 f(AbstractC0880f0 abstractC0880f0, U u10) {
        return d(e(abstractC0880f0, u10), u10.M0());
    }

    private final AbstractC0880f0 g(C0902q0 c0902q0, u0 u0Var, boolean z10) {
        y0 y0VarL = c0902q0.b().l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        return X.m(u0Var, y0VarL, c0902q0.a(), z10, Fd.k.b.f2600b);
    }

    private final u0 h(U u10, u0 u0Var) {
        return Y.a(u10) ? u10.M0() : u0Var.p(u10.M0());
    }

    private final E0 j(E0 e10, C0902q0 c0902q0, int i10) {
        P0 p0Q0 = e10.getType().Q0();
        if (G.a(p0Q0)) {
            return e10;
        }
        AbstractC0880f0 abstractC0880f0A = I0.a(p0Q0);
        if (Y.a(abstractC0880f0A) || !Rd.d.E(abstractC0880f0A)) {
            return e10;
        }
        y0 y0VarN0 = abstractC0880f0A.N0();
        InterfaceC1169h interfaceC1169hT = y0VarN0.t();
        y0VarN0.getParameters().size();
        abstractC0880f0A.L0().size();
        if (interfaceC1169hT instanceof Vc.n0) {
            return e10;
        }
        if (!(interfaceC1169hT instanceof Vc.m0)) {
            AbstractC0880f0 abstractC0880f0M = m(abstractC0880f0A, c0902q0, i10);
            b(abstractC0880f0A, abstractC0880f0M);
            return new G0(e10.a(), abstractC0880f0M);
        }
        Vc.m0 m0Var = (Vc.m0) interfaceC1169hT;
        if (c0902q0.d(m0Var)) {
            this.f6174a.a(m0Var);
            return new G0(Q0.INVARIANT, Od.l.d(Od.k.f6758L, m0Var.getName().toString()));
        }
        List<E0> listL0 = abstractC0880f0A.L0();
        ArrayList arrayList = new ArrayList(C3181o.w(listL0, 10));
        int i11 = 0;
        for (Object obj : listL0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C3181o.v();
            }
            arrayList.add(l((E0) obj, c0902q0, y0VarN0.getParameters().get(i11), i10 + 1));
            i11 = i12;
        }
        AbstractC0880f0 abstractC0880f0K = k(C0902q0.f6183e.a(c0902q0, m0Var, arrayList), abstractC0880f0A.M0(), abstractC0880f0A.O0(), i10 + 1, false);
        AbstractC0880f0 abstractC0880f0M2 = m(abstractC0880f0A, c0902q0, i10);
        if (!G.a(abstractC0880f0K)) {
            abstractC0880f0K = C0888j0.j(abstractC0880f0K, abstractC0880f0M2);
        }
        return new G0(e10.a(), abstractC0880f0K);
    }

    private final AbstractC0880f0 k(C0902q0 c0902q0, u0 u0Var, boolean z10, int i10, boolean z11) {
        E0 e0L = l(new G0(Q0.INVARIANT, c0902q0.b().d0()), c0902q0, null, i10);
        U type = e0L.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        AbstractC0880f0 abstractC0880f0A = I0.a(type);
        if (Y.a(abstractC0880f0A)) {
            return abstractC0880f0A;
        }
        e0L.a();
        a(abstractC0880f0A.getAnnotations(), C0906u.a(u0Var));
        AbstractC0880f0 abstractC0880f0R = M0.r(d(abstractC0880f0A, u0Var), z10);
        kotlin.jvm.internal.l.f(abstractC0880f0R, "let(...)");
        return z11 ? C0888j0.j(abstractC0880f0R, g(c0902q0, u0Var, z10)) : abstractC0880f0R;
    }

    private final E0 l(E0 e10, C0902q0 c0902q0, Vc.n0 n0Var, int i10) {
        Q0 q0P;
        Q0 q10;
        Q0 q11;
        f6172c.b(i10, c0902q0.b());
        if (e10.b()) {
            kotlin.jvm.internal.l.d(n0Var);
            E0 e0S = M0.s(n0Var);
            kotlin.jvm.internal.l.f(e0S, "makeStarProjection(...)");
            return e0S;
        }
        U type = e10.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        E0 e0C = c0902q0.c(type.N0());
        if (e0C == null) {
            return j(e10, c0902q0, i10);
        }
        if (e0C.b()) {
            kotlin.jvm.internal.l.d(n0Var);
            E0 e0S2 = M0.s(n0Var);
            kotlin.jvm.internal.l.f(e0S2, "makeStarProjection(...)");
            return e0S2;
        }
        P0 p0Q0 = e0C.getType().Q0();
        Q0 q0A = e0C.a();
        kotlin.jvm.internal.l.f(q0A, "getProjectionKind(...)");
        Q0 q0A2 = e10.a();
        kotlin.jvm.internal.l.f(q0A2, "getProjectionKind(...)");
        if (q0A2 != q0A && q0A2 != (q11 = Q0.INVARIANT)) {
            if (q0A == q11) {
                q0A = q0A2;
            } else {
                this.f6174a.c(c0902q0.b(), n0Var, p0Q0);
            }
        }
        if (n0Var == null || (q0P = n0Var.p()) == null) {
            q0P = Q0.INVARIANT;
        }
        if (q0P != q0A && q0P != (q10 = Q0.INVARIANT)) {
            if (q0A == q10) {
                q0A = q10;
            } else {
                this.f6174a.c(c0902q0.b(), n0Var, p0Q0);
            }
        }
        a(type.getAnnotations(), p0Q0.getAnnotations());
        return new G0(q0A, p0Q0 instanceof F ? c((F) p0Q0, type.M0()) : f(I0.a(p0Q0), type));
    }

    private final AbstractC0880f0 m(AbstractC0880f0 abstractC0880f0, C0902q0 c0902q0, int i10) {
        y0 y0VarN0 = abstractC0880f0.N0();
        List<E0> listL0 = abstractC0880f0.L0();
        ArrayList arrayList = new ArrayList(C3181o.w(listL0, 10));
        int i11 = 0;
        for (Object obj : listL0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C3181o.v();
            }
            E0 e10 = (E0) obj;
            E0 e0L = l(e10, c0902q0, y0VarN0.getParameters().get(i11), i10 + 1);
            if (!e0L.b()) {
                e0L = new G0(e0L.a(), M0.q(e0L.getType(), e10.getType().O0()));
            }
            arrayList.add(e0L);
            i11 = i12;
        }
        return I0.f(abstractC0880f0, arrayList, null, 2, null);
    }

    public final AbstractC0880f0 i(C0902q0 typeAliasExpansion, u0 attributes) {
        kotlin.jvm.internal.l.g(typeAliasExpansion, "typeAliasExpansion");
        kotlin.jvm.internal.l.g(attributes, "attributes");
        return k(typeAliasExpansion, attributes, false, 0, true);
    }
}
