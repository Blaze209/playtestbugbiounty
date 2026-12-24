package Vc;

import Md.E0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r0 {
    public static final Y d(Md.U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        return e(u10, interfaceC1169hT instanceof InterfaceC1170i ? (InterfaceC1170i) interfaceC1169hT : null, 0);
    }

    private static final Y e(Md.U u10, InterfaceC1170i interfaceC1170i, int i10) {
        if (interfaceC1170i == null || Od.l.m(interfaceC1170i)) {
            return null;
        }
        int size = interfaceC1170i.v().size() + i10;
        if (interfaceC1170i.K()) {
            List<E0> listSubList = u10.L0().subList(i10, size);
            InterfaceC1174m interfaceC1174mB = interfaceC1170i.b();
            return new Y(interfaceC1170i, listSubList, e(u10, interfaceC1174mB instanceof InterfaceC1170i ? (InterfaceC1170i) interfaceC1174mB : null, size));
        }
        if (size != u10.L0().size()) {
            p383yd.i.E(interfaceC1170i);
        }
        return new Y(interfaceC1170i, u10.L0().subList(i10, u10.L0().size()), null);
    }

    private static final C1164c f(n0 n0Var, InterfaceC1174m interfaceC1174m, int i10) {
        return new C1164c(n0Var, interfaceC1174m, i10);
    }

    public static final List<n0> g(InterfaceC1170i interfaceC1170i) {
        List<n0> listL;
        InterfaceC1174m next;
        Md.y0 y0VarL;
        kotlin.jvm.internal.l.g(interfaceC1170i, "<this>");
        List<n0> listV = interfaceC1170i.v();
        kotlin.jvm.internal.l.f(listV, "getDeclaredTypeParameters(...)");
        if (!interfaceC1170i.K() && !(interfaceC1170i.b() instanceof InterfaceC1162a)) {
            return listV;
        }
        List listI = Yd.l.I(Yd.l.u(Yd.l.q(Yd.l.G(Cd.e.u(interfaceC1170i), o0.f10128q), p0.f10129q), q0.f10130q));
        Iterator<InterfaceC1174m> it = Cd.e.u(interfaceC1170i).iterator();
        do {
            listL = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC1166e));
        InterfaceC1166e interfaceC1166e = (InterfaceC1166e) next;
        if (interfaceC1166e != null && (y0VarL = interfaceC1166e.l()) != null) {
            listL = y0VarL.getParameters();
        }
        if (listL == null) {
            listL = C3181o.l();
        }
        if (listI.isEmpty() && listL.isEmpty()) {
            List<n0> listV2 = interfaceC1170i.v();
            kotlin.jvm.internal.l.f(listV2, "getDeclaredTypeParameters(...)");
            return listV2;
        }
        List<n0> listZ0 = C3181o.z0(listI, listL);
        ArrayList arrayList = new ArrayList(C3181o.w(listZ0, 10));
        for (n0 n0Var : listZ0) {
            kotlin.jvm.internal.l.d(n0Var);
            arrayList.add(f(n0Var, interfaceC1170i, listV.size()));
        }
        return C3181o.z0(listV, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC1174m it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it instanceof InterfaceC1162a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC1174m it) {
        kotlin.jvm.internal.l.g(it, "it");
        return !(it instanceof InterfaceC1173l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Yd.i j(InterfaceC1174m it) {
        kotlin.jvm.internal.l.g(it, "it");
        List<n0> typeParameters = ((InterfaceC1162a) it).getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
        return C3181o.W(typeParameters);
    }
}
