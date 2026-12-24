package Sc;

import Ad.y;
import Md.AbstractC0880f0;
import Md.E0;
import Md.U;
import Md.X;
import Md.v0;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: functionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final int a(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        Wc.c cVarE = u10.getAnnotations().e(p.a.f8323D);
        if (cVarE == null) {
            return 0;
        }
        Ad.g gVar = (Ad.g) I.i(cVarE.a(), p.f8307q);
        kotlin.jvm.internal.l.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Ad.n) gVar).b().intValue();
    }

    public static final AbstractC0880f0 b(j builtIns, Wc.h annotations, U u10, List<? extends U> contextReceiverTypes, List<? extends U> parameterTypes, List<p323ud.f> list, U returnType, boolean z10) {
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(contextReceiverTypes, "contextReceiverTypes");
        kotlin.jvm.internal.l.g(parameterTypes, "parameterTypes");
        kotlin.jvm.internal.l.g(returnType, "returnType");
        List<E0> listG = g(u10, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        InterfaceC1166e interfaceC1166eF = f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (u10 == null ? 0 : 1), z10);
        if (u10 != null) {
            annotations = u(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = t(annotations, builtIns, contextReceiverTypes.size());
        }
        return X.h(v0.b(annotations), interfaceC1166eF, listG);
    }

    public static final p323ud.f d(U u10) {
        String strB;
        kotlin.jvm.internal.l.g(u10, "<this>");
        Wc.c cVarE = u10.getAnnotations().e(p.a.f8325E);
        if (cVarE == null) {
            return null;
        }
        Object objE0 = C3181o.E0(cVarE.a().values());
        y yVar = objE0 instanceof y ? (y) objE0 : null;
        if (yVar != null && (strB = yVar.b()) != null) {
            if (!p323ud.f.l(strB)) {
                strB = null;
            }
            if (strB != null) {
                return p323ud.f.j(strB);
            }
        }
        return null;
    }

    public static final List<U> e(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        p(u10);
        int iA = a(u10);
        if (iA == 0) {
            return C3181o.l();
        }
        List<E0> listSubList = u10.L0().subList(0, iA);
        ArrayList arrayList = new ArrayList(C3181o.w(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((E0) it.next()).getType());
        }
        return arrayList;
    }

    public static final InterfaceC1166e f(j builtIns, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        InterfaceC1166e interfaceC1166eX = z10 ? builtIns.X(i10) : builtIns.C(i10);
        kotlin.jvm.internal.l.d(interfaceC1166eX);
        return interfaceC1166eX;
    }

    public static final List<E0> g(U u10, List<? extends U> contextReceiverTypes, List<? extends U> parameterTypes, List<p323ud.f> list, U returnType, j builtIns) {
        p323ud.f fVar;
        kotlin.jvm.internal.l.g(contextReceiverTypes, "contextReceiverTypes");
        kotlin.jvm.internal.l.g(parameterTypes, "parameterTypes");
        kotlin.jvm.internal.l.g(returnType, "returnType");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        int i10 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (u10 != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(C3181o.w(contextReceiverTypes, 10));
        Iterator<T> it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(Rd.d.d((U) it.next()));
        }
        arrayList.addAll(arrayList2);
        Wd.a.a(arrayList, u10 != null ? Rd.d.d(u10) : null);
        for (Object obj : parameterTypes) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            U uC = (U) obj;
            if (list == null || (fVar = list.get(i10)) == null || fVar.k()) {
                fVar = null;
            }
            if (fVar != null) {
                p323ud.c cVar = p.a.f8325E;
                p323ud.f fVar2 = p.f8303m;
                String strD = fVar.d();
                kotlin.jvm.internal.l.f(strD, "asString(...)");
                uC = Rd.d.C(uC, Wc.h.f10353d.a(C3181o.y0(uC.getAnnotations(), new Wc.l(builtIns, cVar, I.e(p262qc.t.a(fVar2, new y(strD))), false, 8, null))));
            }
            arrayList.add(Rd.d.d(uC));
            i10 = i11;
        }
        arrayList.add(Rd.d.d(returnType));
        return arrayList;
    }

    public static final Tc.f h(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT != null) {
            return i(interfaceC1169hT);
        }
        return null;
    }

    public static final Tc.f i(InterfaceC1174m interfaceC1174m) {
        kotlin.jvm.internal.l.g(interfaceC1174m, "<this>");
        if ((interfaceC1174m instanceof InterfaceC1166e) && j.B0(interfaceC1174m)) {
            return j(Cd.e.p(interfaceC1174m));
        }
        return null;
    }

    private static final Tc.f j(p323ud.d dVar) {
        if (!dVar.f() || dVar.e()) {
            return null;
        }
        Tc.g gVarA = Tc.g.f8850c.a();
        p323ud.c cVarE = dVar.l().e();
        kotlin.jvm.internal.l.f(cVarE, "parent(...)");
        String strD = dVar.i().d();
        kotlin.jvm.internal.l.f(strD, "asString(...)");
        return gVarA.b(cVarE, strD);
    }

    public static final U k(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        p(u10);
        if (!s(u10)) {
            return null;
        }
        return u10.L0().get(a(u10)).getType();
    }

    public static final U l(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        p(u10);
        U type = ((E0) C3181o.r0(u10.L0())).getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return type;
    }

    public static final List<E0> m(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        p(u10);
        List<E0> listL0 = u10.L0();
        return listL0.subList(a(u10) + (n(u10) ? 1 : 0), listL0.size() - 1);
    }

    public static final boolean n(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        return p(u10) && s(u10);
    }

    public static final boolean o(InterfaceC1174m interfaceC1174m) {
        kotlin.jvm.internal.l.g(interfaceC1174m, "<this>");
        Tc.f fVarI = i(interfaceC1174m);
        return kotlin.jvm.internal.l.c(fVarI, Tc.f.a.f8846e) || kotlin.jvm.internal.l.c(fVarI, Tc.f.d.f8849e);
    }

    public static final boolean p(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        return interfaceC1169hT != null && o(interfaceC1169hT);
    }

    public static final boolean q(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        return kotlin.jvm.internal.l.c(h(u10), Tc.f.a.f8846e);
    }

    public static final boolean r(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        return kotlin.jvm.internal.l.c(h(u10), Tc.f.d.f8849e);
    }

    private static final boolean s(U u10) {
        return u10.getAnnotations().e(p.a.f8321C) != null;
    }

    public static final Wc.h t(Wc.h hVar, j builtIns, int i10) {
        kotlin.jvm.internal.l.g(hVar, "<this>");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        p323ud.c cVar = p.a.f8323D;
        return hVar.j(cVar) ? hVar : Wc.h.f10353d.a(C3181o.y0(hVar, new Wc.l(builtIns, cVar, I.e(p262qc.t.a(p.f8307q, new Ad.n(i10))), false, 8, null)));
    }

    public static final Wc.h u(Wc.h hVar, j builtIns) {
        kotlin.jvm.internal.l.g(hVar, "<this>");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        p323ud.c cVar = p.a.f8321C;
        return hVar.j(cVar) ? hVar : Wc.h.f10353d.a(C3181o.y0(hVar, new Wc.l(builtIns, cVar, I.h(), false, 8, null)));
    }
}
