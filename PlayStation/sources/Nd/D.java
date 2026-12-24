package Nd;

import Md.E0;
import Md.M0;
import Md.Q0;
import Md.U;
import Md.y0;
import Md.z0;
import Vc.InterfaceC1174m;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D {
    private static final U a(U u10) {
        return Sd.c.b(u10).d();
    }

    private static final String b(y0 y0Var) {
        StringBuilder sb2 = new StringBuilder();
        c("type: " + y0Var, sb2);
        c("hashCode: " + y0Var.hashCode(), sb2);
        c("javaClass: " + y0Var.getClass().getCanonicalName(), sb2);
        for (InterfaceC1174m interfaceC1174mT = y0Var.t(); interfaceC1174mT != null; interfaceC1174mT = interfaceC1174mT.b()) {
            c("fqName: " + p368xd.n.f49717h.O(interfaceC1174mT), sb2);
            c("javaClass: " + interfaceC1174mT.getClass().getCanonicalName(), sb2);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    private static final StringBuilder c(String str, StringBuilder sb2) {
        kotlin.jvm.internal.l.g(str, "<this>");
        sb2.append(str);
        kotlin.jvm.internal.l.f(sb2, "append(...)");
        sb2.append('\n');
        kotlin.jvm.internal.l.f(sb2, "append(...)");
        return sb2;
    }

    public static final U d(U subtype, U supertype, z typeCheckingProcedureCallbacks) {
        kotlin.jvm.internal.l.g(subtype, "subtype");
        kotlin.jvm.internal.l.g(supertype, "supertype");
        kotlin.jvm.internal.l.g(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new w(subtype, null));
        y0 y0VarN0 = supertype.N0();
        while (!arrayDeque.isEmpty()) {
            w wVar = (w) arrayDeque.poll();
            U uB = wVar.b();
            y0 y0VarN1 = uB.N0();
            if (typeCheckingProcedureCallbacks.a(y0VarN1, y0VarN0)) {
                boolean zO0 = uB.O0();
                for (w wVarA = wVar.a(); wVarA != null; wVarA = wVarA.a()) {
                    U uB2 = wVarA.b();
                    List<E0> listL0 = uB2.L0();
                    if (listL0 != null && listL0.isEmpty()) {
                        uB = z0.f6221c.a(uB2).c().n(uB, Q0.INVARIANT);
                        kotlin.jvm.internal.l.d(uB);
                        break;
                    }
                    Iterator<T> it = listL0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            uB = z0.f6221c.a(uB2).c().n(uB, Q0.INVARIANT);
                            kotlin.jvm.internal.l.d(uB);
                            break;
                        }
                        Q0 q0A = ((E0) it.next()).a();
                        Q0 q10 = Q0.INVARIANT;
                        if (q0A != q10) {
                            U uN = p398zd.e.h(z0.f6221c.a(uB2), false, 1, null).c().n(uB, q10);
                            kotlin.jvm.internal.l.f(uN, "safeSubstitute(...)");
                            uB = a(uN);
                            break;
                        }
                    }
                    zO0 = zO0 || uB2.O0();
                }
                y0 y0VarN2 = uB.N0();
                if (typeCheckingProcedureCallbacks.a(y0VarN2, y0VarN0)) {
                    return M0.p(uB, zO0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + b(y0VarN2) + ", \n\nsupertype: " + b(y0VarN0) + " \n" + typeCheckingProcedureCallbacks.a(y0VarN2, y0VarN0));
            }
            for (U u10 : y0VarN1.r()) {
                kotlin.jvm.internal.l.d(u10);
                arrayDeque.add(new w(u10, wVar));
            }
        }
        return null;
    }
}
