package Rd;

import Md.AbstractC0877e;
import Md.AbstractC0880f0;
import Md.C0894m0;
import Md.C0898o0;
import Md.C0911z;
import Md.E0;
import Md.G0;
import Md.I0;
import Md.K;
import Md.M0;
import Md.O0;
import Md.P0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.v0;
import Md.y0;
import Nd.e;
import Od.i;
import Sc.j;
import Vc.EnumC1167f;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.m0;
import Vc.n0;
import Wc.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.IndexedValue;

/* JADX INFO: compiled from: TypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final U A(U u10) {
        l.g(u10, "<this>");
        U uN = M0.n(u10);
        l.f(uN, "makeNotNullable(...)");
        return uN;
    }

    public static final U B(U u10) {
        l.g(u10, "<this>");
        U uO = M0.o(u10);
        l.f(uO, "makeNullable(...)");
        return uO;
    }

    public static final U C(U u10, h newAnnotations) {
        l.g(u10, "<this>");
        l.g(newAnnotations, "newAnnotations");
        return (u10.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? u10 : u10.Q0().T0(v0.a(u10.M0(), newAnnotations));
    }

    public static final U D(U u10) {
        AbstractC0880f0 abstractC0880f0;
        P0 p0F;
        l.g(u10, "<this>");
        P0 p0Q0 = u10.Q0();
        if (p0Q0 instanceof K) {
            K k10 = (K) p0Q0;
            AbstractC0880f0 abstractC0880f0V0 = k10.V0();
            if (!abstractC0880f0V0.N0().getParameters().isEmpty() && abstractC0880f0V0.N0().t() != null) {
                List<n0> parameters = abstractC0880f0V0.N0().getParameters();
                l.f(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C0894m0((n0) it.next()));
                }
                abstractC0880f0V0 = I0.f(abstractC0880f0V0, arrayList, null, 2, null);
            }
            AbstractC0880f0 abstractC0880f0W0 = k10.W0();
            if (!abstractC0880f0W0.N0().getParameters().isEmpty() && abstractC0880f0W0.N0().t() != null) {
                List<n0> parameters2 = abstractC0880f0W0.N0().getParameters();
                l.f(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(C3181o.w(parameters2, 10));
                Iterator<T> it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C0894m0((n0) it2.next()));
                }
                abstractC0880f0W0 = I0.f(abstractC0880f0W0, arrayList2, null, 2, null);
            }
            p0F = X.e(abstractC0880f0V0, abstractC0880f0W0);
        } else {
            if (!(p0Q0 instanceof AbstractC0880f0)) {
                throw new p262qc.l();
            }
            abstractC0880f0 = (AbstractC0880f0) p0Q0;
            if (!abstractC0880f0.N0().getParameters().isEmpty() && abstractC0880f0.N0().t() != null) {
                p0F = abstractC0880f0;
                p0F = abstractC0880f0;
                List<n0> parameters3 = abstractC0880f0.N0().getParameters();
                l.f(parameters3, "getParameters(...)");
                ArrayList arrayList3 = new ArrayList(C3181o.w(parameters3, 10));
                Iterator<T> it3 = parameters3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new C0894m0((n0) it3.next()));
                }
                p0F = I0.f(abstractC0880f0, arrayList3, null, 2, null);
            }
        }
        p0F = abstractC0880f0;
        p0F = abstractC0880f0;
        p0F = abstractC0880f0;
        return O0.b(p0F, p0Q0);
    }

    public static final boolean E(U u10) {
        l.g(u10, "<this>");
        return e(u10, c.f7855q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(P0 it) {
        l.g(it, "it");
        InterfaceC1169h interfaceC1169hT = it.N0().t();
        if (interfaceC1169hT != null) {
            return (interfaceC1169hT instanceof m0) || (interfaceC1169hT instanceof n0);
        }
        return false;
    }

    public static final E0 d(U u10) {
        l.g(u10, "<this>");
        return new G0(u10);
    }

    public static final boolean e(U u10, Function1<? super P0, Boolean> predicate) {
        l.g(u10, "<this>");
        l.g(predicate, "predicate");
        return M0.c(u10, predicate);
    }

    private static final boolean f(U u10, y0 y0Var, Set<? extends n0> set) {
        boolean zF;
        if (l.c(u10.N0(), y0Var)) {
            return true;
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        InterfaceC1170i interfaceC1170i = interfaceC1169hT instanceof InterfaceC1170i ? (InterfaceC1170i) interfaceC1169hT : null;
        List<n0> listV = interfaceC1170i != null ? interfaceC1170i.v() : null;
        Iterable<IndexedValue> iterableV0 = C3181o.V0(u10.L0());
        if (!(iterableV0 instanceof Collection) || !((Collection) iterableV0).isEmpty()) {
            for (IndexedValue indexedValue : iterableV0) {
                int index = indexedValue.getIndex();
                E0 e10 = (E0) indexedValue.b();
                n0 n0Var = listV != null ? (n0) C3181o.j0(listV, index) : null;
                if ((n0Var == null || set == null || !set.contains(n0Var)) && !e10.b()) {
                    U type = e10.getType();
                    l.f(type, "getType(...)");
                    zF = f(type, y0Var, set);
                } else {
                    zF = false;
                }
                if (zF) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean g(U u10) {
        l.g(u10, "<this>");
        return e(u10, b.f7854q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(P0 it) {
        l.g(it, "it");
        InterfaceC1169h interfaceC1169hT = it.N0().t();
        if (interfaceC1169hT != null) {
            return x(interfaceC1169hT);
        }
        return false;
    }

    public static final boolean i(U u10) {
        l.g(u10, "<this>");
        return M0.c(u10, a.f7853q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j(P0 p10) {
        return Boolean.valueOf(M0.m(p10));
    }

    public static final E0 k(U type, Q0 projectionKind, n0 n0Var) {
        l.g(type, "type");
        l.g(projectionKind, "projectionKind");
        if ((n0Var != null ? n0Var.p() : null) == projectionKind) {
            projectionKind = Q0.INVARIANT;
        }
        return new G0(projectionKind, type);
    }

    public static final Set<n0> l(U u10, Set<? extends n0> set) {
        l.g(u10, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m(u10, u10, linkedHashSet, set);
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void m(U u10, U u11, Set<n0> set, Set<? extends n0> set2) {
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT instanceof n0) {
            if (!l.c(u10.N0(), u11.N0())) {
                set.add(interfaceC1169hT);
                return;
            }
            for (U u12 : ((n0) interfaceC1169hT).getUpperBounds()) {
                l.d(u12);
                m(u12, u11, set, set2);
            }
            return;
        }
        InterfaceC1169h interfaceC1169hT2 = u10.N0().t();
        InterfaceC1170i interfaceC1170i = interfaceC1169hT2 instanceof InterfaceC1170i ? (InterfaceC1170i) interfaceC1169hT2 : null;
        List<n0> listV = interfaceC1170i != null ? interfaceC1170i.v() : null;
        int i10 = 0;
        for (E0 e10 : u10.L0()) {
            int i11 = i10 + 1;
            n0 n0Var = listV != null ? (n0) C3181o.j0(listV, i10) : null;
            if ((n0Var == null || set2 == null || !set2.contains(n0Var)) && !e10.b() && !C3181o.Y(set, e10.getType().N0().t()) && !l.c(e10.getType().N0(), u11.N0())) {
                U type = e10.getType();
                l.f(type, "getType(...)");
                m(type, u11, set, set2);
            }
            i10 = i11;
        }
    }

    public static final j n(U u10) {
        l.g(u10, "<this>");
        j jVarQ = u10.N0().q();
        l.f(jVarQ, "getBuiltIns(...)");
        return jVarQ;
    }

    public static final U o(n0 n0Var) {
        Object obj;
        l.g(n0Var, "<this>");
        List<U> upperBounds = n0Var.getUpperBounds();
        l.f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<U> upperBounds2 = n0Var.getUpperBounds();
        l.f(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1169h interfaceC1169hT = ((U) next).N0().t();
            InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
            if (interfaceC1166e != null && interfaceC1166e.i() != EnumC1167f.INTERFACE && interfaceC1166e.i() != EnumC1167f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        U u10 = (U) obj;
        if (u10 != null) {
            return u10;
        }
        List<U> upperBounds3 = n0Var.getUpperBounds();
        l.f(upperBounds3, "getUpperBounds(...)");
        Object objG0 = C3181o.g0(upperBounds3);
        l.f(objG0, "first(...)");
        return (U) objG0;
    }

    public static final boolean p(n0 typeParameter) {
        l.g(typeParameter, "typeParameter");
        return r(typeParameter, null, null, 6, null);
    }

    public static final boolean q(n0 typeParameter, y0 y0Var, Set<? extends n0> set) {
        l.g(typeParameter, "typeParameter");
        List<U> upperBounds = typeParameter.getUpperBounds();
        l.f(upperBounds, "getUpperBounds(...)");
        if (upperBounds != null && upperBounds.isEmpty()) {
            return false;
        }
        for (U u10 : upperBounds) {
            l.d(u10);
            if (f(u10, typeParameter.t().N0(), set) && (y0Var == null || l.c(u10.N0(), y0Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean r(n0 n0Var, y0 y0Var, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            y0Var = null;
        }
        if ((i10 & 4) != 0) {
            set = null;
        }
        return q(n0Var, y0Var, set);
    }

    public static final boolean s(U u10) {
        l.g(u10, "<this>");
        return j.f0(u10);
    }

    public static final boolean t(U u10) {
        l.g(u10, "<this>");
        return j.n0(u10);
    }

    public static final boolean u(U u10) {
        l.g(u10, "<this>");
        return (u10 instanceof AbstractC0877e) || ((u10 instanceof C0911z) && (((C0911z) u10).Z0() instanceof AbstractC0877e));
    }

    public static final boolean v(U u10) {
        l.g(u10, "<this>");
        return (u10 instanceof C0898o0) || ((u10 instanceof C0911z) && (((C0911z) u10).Z0() instanceof C0898o0));
    }

    public static final boolean w(U u10, U superType) {
        l.g(u10, "<this>");
        l.g(superType, "superType");
        return e.f6346a.b(u10, superType);
    }

    public static final boolean x(InterfaceC1169h interfaceC1169h) {
        l.g(interfaceC1169h, "<this>");
        return (interfaceC1169h instanceof n0) && (((n0) interfaceC1169h).b() instanceof m0);
    }

    public static final boolean y(U u10) {
        l.g(u10, "<this>");
        return M0.m(u10);
    }

    public static final boolean z(U type) {
        l.g(type, "type");
        return (type instanceof i) && ((i) type).X0().e();
    }
}
