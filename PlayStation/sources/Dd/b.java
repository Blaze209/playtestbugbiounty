package Dd;

import Md.U;
import Sc.p;
import Vc.C1180t;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.n0;
import Vc.u0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p383yd.i;
import p383yd.k;

/* JADX INFO: compiled from: inlineClassManglingRules.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private static final boolean a(InterfaceC1166e interfaceC1166e) {
        return l.c(Cd.e.o(interfaceC1166e), p.f8313w);
    }

    private static final boolean b(U u10, boolean z10) {
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        n0 n0Var = interfaceC1169hT instanceof n0 ? (n0) interfaceC1169hT : null;
        if (n0Var == null) {
            return false;
        }
        return (z10 || !k.d(n0Var)) && e(Rd.d.o(n0Var));
    }

    public static final boolean c(U u10) {
        l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT != null) {
            return (k.b(interfaceC1169hT) && d(interfaceC1169hT)) || k.i(u10);
        }
        return false;
    }

    public static final boolean d(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return k.g(interfaceC1174m) && !a((InterfaceC1166e) interfaceC1174m);
    }

    private static final boolean e(U u10) {
        return c(u10) || b(u10, true);
    }

    public static final boolean f(InterfaceC1163b descriptor) {
        l.g(descriptor, "descriptor");
        InterfaceC1165d interfaceC1165d = descriptor instanceof InterfaceC1165d ? (InterfaceC1165d) descriptor : null;
        if (interfaceC1165d == null || C1180t.g(interfaceC1165d.getVisibility())) {
            return false;
        }
        InterfaceC1166e interfaceC1166eB = interfaceC1165d.B();
        l.f(interfaceC1166eB, "getConstructedClass(...)");
        if (k.g(interfaceC1166eB) || i.G(interfaceC1165d.B())) {
            return false;
        }
        List<u0> listH = interfaceC1165d.h();
        l.f(listH, "getValueParameters(...)");
        if (listH != null && listH.isEmpty()) {
            return false;
        }
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            U type = ((u0) it.next()).getType();
            l.f(type, "getType(...)");
            if (e(type)) {
                return true;
            }
        }
        return false;
    }
}
