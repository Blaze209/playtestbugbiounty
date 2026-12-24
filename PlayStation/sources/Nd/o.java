package Nd;

import Md.AbstractC0880f0;
import Md.E0;
import Md.J0;
import Md.P0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.z0;
import Vc.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    private static final List<E0> a(P0 p10, Qd.b bVar) {
        if (p10.L0().size() != p10.N0().getParameters().size()) {
            return null;
        }
        List<E0> listL0 = p10.L0();
        if (listL0 == null || !listL0.isEmpty()) {
            Iterator<T> it = listL0.iterator();
            while (it.hasNext()) {
                if (((E0) it.next()).a() != Q0.INVARIANT) {
                    List<n0> parameters = p10.N0().getParameters();
                    kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                    List<p262qc.n> listW0 = C3181o.W0(listL0, parameters);
                    ArrayList arrayList = new ArrayList(C3181o.w(listW0, 10));
                    for (p262qc.n nVar : listW0) {
                        E0 e0D = (E0) nVar.a();
                        n0 n0Var = (n0) nVar.b();
                        if (e0D.a() != Q0.INVARIANT) {
                            P0 p0Q0 = (e0D.b() || e0D.a() != Q0.IN_VARIANCE) ? null : e0D.getType().Q0();
                            kotlin.jvm.internal.l.d(n0Var);
                            e0D = Rd.d.d(new i(bVar, p0Q0, e0D, n0Var));
                        }
                        arrayList.add(e0D);
                    }
                    J0 j0C = z0.f6221c.b(p10.N0(), arrayList).c();
                    int size = listL0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        E0 e10 = listL0.get(i10);
                        E0 e11 = (E0) arrayList.get(i10);
                        if (e10.a() != Q0.INVARIANT) {
                            List<U> upperBounds = p10.N0().getParameters().get(i10).getUpperBounds();
                            kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(f.a.f6347a.a(j0C.n((U) it2.next(), Q0.INVARIANT).Q0()));
                            }
                            if (!e10.b() && e10.a() == Q0.OUT_VARIANCE) {
                                arrayList2.add(f.a.f6347a.a(e10.getType().Q0()));
                            }
                            U type = e11.getType();
                            kotlin.jvm.internal.l.e(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((i) type).N0().k(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static final AbstractC0880f0 b(AbstractC0880f0 type, Qd.b status) {
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(status, "status");
        List<E0> listA = a(type, status);
        if (listA != null) {
            return c(type, listA);
        }
        return null;
    }

    private static final AbstractC0880f0 c(P0 p10, List<? extends E0> list) {
        return X.k(p10.M0(), p10.N0(), list, p10.O0(), null, 16, null);
    }
}
