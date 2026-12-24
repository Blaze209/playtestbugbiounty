package Sd;

import Md.AbstractC0880f0;
import Md.E0;
import Md.G0;
import Md.I0;
import Md.J0;
import Md.M0;
import Md.N;
import Md.O0;
import Md.P0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.y0;
import Md.z0;
import Sc.j;
import Vc.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p262qc.n;
import p277rc.C3181o;
import p398zd.e;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8438a;

        static {
            int[] iArr = new int[Q0.values().length];
            try {
                iArr[Q0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Q0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8438a = iArr;
        }
    }

    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final class b extends z0 {
        b() {
        }

        @Override // Md.z0
        public E0 k(y0 key) {
            l.g(key, "key");
            p398zd.b bVar = key instanceof p398zd.b ? (p398zd.b) key : null;
            if (bVar == null) {
                return null;
            }
            return bVar.b().b() ? new G0(Q0.OUT_VARIANCE, bVar.b().getType()) : bVar.b();
        }
    }

    public static final Sd.a<U> b(U type) {
        Object objG;
        l.g(type, "type");
        if (N.b(type)) {
            Sd.a<U> aVarB = b(N.c(type));
            Sd.a<U> aVarB2 = b(N.d(type));
            return new Sd.a<>(O0.b(X.e(N.c(aVarB.c()), N.d(aVarB2.c())), type), O0.b(X.e(N.c(aVarB.d()), N.d(aVarB2.d())), type));
        }
        y0 y0VarN0 = type.N0();
        if (e.f(type)) {
            l.e(y0VarN0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            E0 e0B = ((p398zd.b) y0VarN0).b();
            U type2 = e0B.getType();
            l.f(type2, "getType(...)");
            U uC = c(type2, type);
            int i10 = a.f8438a[e0B.a().ordinal()];
            if (i10 == 2) {
                return new Sd.a<>(uC, Rd.d.n(type).I());
            }
            if (i10 == 3) {
                AbstractC0880f0 abstractC0880f0H = Rd.d.n(type).H();
                l.f(abstractC0880f0H, "getNothingType(...)");
                return new Sd.a<>(c(abstractC0880f0H, type), uC);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + e0B);
        }
        if (type.L0().isEmpty() || type.L0().size() != y0VarN0.getParameters().size()) {
            return new Sd.a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<E0> listL0 = type.L0();
        List<n0> parameters = y0VarN0.getParameters();
        l.f(parameters, "getParameters(...)");
        for (n nVar : C3181o.W0(listL0, parameters)) {
            E0 e10 = (E0) nVar.a();
            n0 n0Var = (n0) nVar.b();
            l.d(n0Var);
            d dVarI = i(e10, n0Var);
            if (e10.b()) {
                arrayList.add(dVarI);
                arrayList2.add(dVarI);
            } else {
                Sd.a<d> aVarF = f(dVarI);
                d dVarA = aVarF.a();
                d dVarB = aVarF.b();
                arrayList.add(dVarA);
                arrayList2.add(dVarB);
            }
        }
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((d) it.next()).d()) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            objG = Rd.d.n(type).H();
            l.f(objG, "getNothingType(...)");
        } else {
            objG = g(type, arrayList);
        }
        return new Sd.a<>(objG, g(type, arrayList2));
    }

    private static final U c(U u10, U u11) {
        U uQ = M0.q(u10, u11.O0());
        l.f(uQ, "makeNullableIfNeeded(...)");
        return uQ;
    }

    public static final E0 d(E0 e10, boolean z10) {
        if (e10 == null) {
            return null;
        }
        if (e10.b()) {
            return e10;
        }
        U type = e10.getType();
        l.f(type, "getType(...)");
        if (!M0.c(type, Sd.b.f8437q)) {
            return e10;
        }
        Q0 q0A = e10.a();
        l.f(q0A, "getProjectionKind(...)");
        if (q0A == Q0.OUT_VARIANCE) {
            return new G0(q0A, b(type).d());
        }
        return z10 ? new G0(q0A, b(type).c()) : h(e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e(P0 p10) {
        l.d(p10);
        return Boolean.valueOf(e.f(p10));
    }

    private static final Sd.a<d> f(d dVar) {
        Sd.a<U> aVarB = b(dVar.a());
        U uA = aVarB.a();
        U uB = aVarB.b();
        Sd.a<U> aVarB2 = b(dVar.b());
        return new Sd.a<>(new d(dVar.c(), uB, aVarB2.a()), new d(dVar.c(), uA, aVarB2.b()));
    }

    private static final U g(U u10, List<d> list) {
        u10.L0().size();
        list.size();
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j((d) it.next()));
        }
        return I0.e(u10, arrayList, null, null, 6, null);
    }

    private static final E0 h(E0 e10) {
        J0 j0G = J0.g(new b());
        l.f(j0G, "create(...)");
        return j0G.t(e10);
    }

    private static final d i(E0 e10, n0 n0Var) {
        int i10 = a.f8438a[J0.c(n0Var.p(), e10).ordinal()];
        if (i10 == 1) {
            U type = e10.getType();
            l.f(type, "getType(...)");
            U type2 = e10.getType();
            l.f(type2, "getType(...)");
            return new d(n0Var, type, type2);
        }
        if (i10 == 2) {
            U type3 = e10.getType();
            l.f(type3, "getType(...)");
            AbstractC0880f0 abstractC0880f0I = Cd.e.m(n0Var).I();
            l.f(abstractC0880f0I, "getNullableAnyType(...)");
            return new d(n0Var, type3, abstractC0880f0I);
        }
        if (i10 != 3) {
            throw new p262qc.l();
        }
        AbstractC0880f0 abstractC0880f0H = Cd.e.m(n0Var).H();
        l.f(abstractC0880f0H, "getNothingType(...)");
        U type4 = e10.getType();
        l.f(type4, "getType(...)");
        return new d(n0Var, abstractC0880f0H, type4);
    }

    private static final E0 j(d dVar) {
        dVar.d();
        if (!l.c(dVar.a(), dVar.b())) {
            Q0 q0P = dVar.c().p();
            Q0 q10 = Q0.IN_VARIANCE;
            if (q0P != q10) {
                if (!j.n0(dVar.a()) || dVar.c().p() == q10) {
                    return j.p0(dVar.b()) ? new G0(k(dVar, q10), dVar.a()) : new G0(k(dVar, Q0.OUT_VARIANCE), dVar.b());
                }
                return new G0(k(dVar, Q0.OUT_VARIANCE), dVar.b());
            }
        }
        return new G0(dVar.a());
    }

    private static final Q0 k(d dVar, Q0 q10) {
        return q10 == dVar.c().p() ? Q0.INVARIANT : q10;
    }
}
