package p218nd;

import Dd.e;
import Md.U;
import Sc.p;
import Uc.c;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.h0;
import Vc.u0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p081ed.C2145i;
import p081ed.T;
import p277rc.C3181o;
import p323ud.b;
import p323ud.d;
import p383yd.i;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C {
    private static final void a(StringBuilder sb2, U u10) {
        sb2.append(g(u10));
    }

    public static final String b(InterfaceC1186z interfaceC1186z, boolean z10, boolean z11) {
        String strD;
        l.g(interfaceC1186z, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC1186z instanceof InterfaceC1173l) {
                strD = "<init>";
            } else {
                strD = interfaceC1186z.getName().d();
                l.f(strD, "asString(...)");
            }
            sb2.append(strD);
        }
        sb2.append("(");
        d0 d0VarJ0 = interfaceC1186z.j0();
        if (d0VarJ0 != null) {
            U type = d0VarJ0.getType();
            l.f(type, "getType(...)");
            a(sb2, type);
        }
        Iterator<u0> it = interfaceC1186z.h().iterator();
        while (it.hasNext()) {
            U type2 = it.next().getType();
            l.f(type2, "getType(...)");
            a(sb2, type2);
        }
        sb2.append(")");
        if (z10) {
            if (C3039j.c(interfaceC1186z)) {
                sb2.append("V");
            } else {
                U returnType = interfaceC1186z.getReturnType();
                l.d(returnType);
                a(sb2, returnType);
            }
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String c(InterfaceC1186z interfaceC1186z, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return b(interfaceC1186z, z10, z11);
    }

    public static final String d(InterfaceC1162a interfaceC1162a) {
        l.g(interfaceC1162a, "<this>");
        F f10 = F.f40920a;
        if (i.E(interfaceC1162a)) {
            return null;
        }
        InterfaceC1174m interfaceC1174mB = interfaceC1162a.b();
        InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
        if (interfaceC1166e == null || interfaceC1166e.getName().k()) {
            return null;
        }
        InterfaceC1162a interfaceC1162aA = interfaceC1162a.a();
        h0 h0Var = interfaceC1162aA instanceof h0 ? (h0) interfaceC1162aA : null;
        if (h0Var == null) {
            return null;
        }
        return B.a(f10, interfaceC1166e, c(h0Var, false, false, 3, null));
    }

    public static final boolean e(InterfaceC1162a f10) {
        InterfaceC1186z interfaceC1186zL;
        l.g(f10, "f");
        if (!(f10 instanceof InterfaceC1186z)) {
            return false;
        }
        InterfaceC1186z interfaceC1186z = (InterfaceC1186z) f10;
        if (!l.c(interfaceC1186z.getName().d(), "remove") || interfaceC1186z.h().size() != 1 || T.n((InterfaceC1163b) f10)) {
            return false;
        }
        List<u0> listH = interfaceC1186z.a().h();
        l.f(listH, "getValueParameters(...)");
        U type = ((u0) C3181o.D0(listH)).getType();
        l.f(type, "getType(...)");
        s sVarG = g(type);
        s.d dVar = sVarG instanceof s.d ? (s.d) sVarG : null;
        if ((dVar != null ? dVar.i() : null) != e.INT || (interfaceC1186zL = C2145i.l(interfaceC1186z)) == null) {
            return false;
        }
        List<u0> listH2 = interfaceC1186zL.a().h();
        l.f(listH2, "getValueParameters(...)");
        U type2 = ((u0) C3181o.D0(listH2)).getType();
        l.f(type2, "getType(...)");
        s sVarG2 = g(type2);
        InterfaceC1174m interfaceC1174mB = interfaceC1186zL.b();
        l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        return l.c(Cd.e.p(interfaceC1174mB), p.a.f8369f0.j()) && (sVarG2 instanceof s.c) && l.c(((s.c) sVarG2).i(), "java/lang/Object");
    }

    public static final String f(InterfaceC1166e interfaceC1166e) {
        l.g(interfaceC1166e, "<this>");
        c cVar = c.f9571a;
        d dVarJ = Cd.e.o(interfaceC1166e).j();
        l.f(dVarJ, "toUnsafe(...)");
        b bVarN = cVar.n(dVarJ);
        if (bVarN == null) {
            return C3039j.b(interfaceC1166e, null, 2, null);
        }
        String strH = Dd.d.h(bVarN);
        l.f(strH, "internalNameByClassId(...)");
        return strH;
    }

    public static final s g(U u10) {
        l.g(u10, "<this>");
        return (s) C3039j.e(u10, u.f41027a, I.f40926o, H.f40921a, null, null, 32, null);
    }
}
