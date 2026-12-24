package Sc;

import Md.AbstractC0880f0;
import Md.E0;
import Md.Q0;
import Md.X;
import Md.u0;
import Md.y0;
import Vc.C1180t;
import Vc.EnumC1167f;
import Vc.F;
import Vc.i0;
import Yc.C1248p;
import Yc.G;
import Yc.U;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: suspendFunctionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f8410a;

    static {
        C1248p c1248p = new C1248p(Od.l.f6824a.i(), p.f8309s);
        EnumC1167f enumC1167f = EnumC1167f.INTERFACE;
        p323ud.f fVarG = p.f8312v.g();
        i0 i0Var = i0.f10124a;
        Ld.n nVar = Ld.f.f5673e;
        G g10 = new G(c1248p, enumC1167f, false, false, fVarG, i0Var, nVar);
        g10.M0(F.ABSTRACT);
        g10.O0(C1180t.f10136e);
        g10.N0(C3181o.e(U.R0(g10, Wc.h.f10353d.b(), false, Q0.IN_VARIANCE, p323ud.f.j("T"), 0, nVar)));
        g10.K0();
        f8410a = g10;
    }

    public static final AbstractC0880f0 a(Md.U suspendFunType) {
        kotlin.jvm.internal.l.g(suspendFunType, "suspendFunType");
        i.r(suspendFunType);
        j jVarN = Rd.d.n(suspendFunType);
        Wc.h annotations = suspendFunType.getAnnotations();
        Md.U uK = i.k(suspendFunType);
        List<Md.U> listE = i.e(suspendFunType);
        List<E0> listM = i.m(suspendFunType);
        ArrayList arrayList = new ArrayList(C3181o.w(listM, 10));
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((E0) it.next()).getType());
        }
        u0 u0VarJ = u0.f6192u.j();
        y0 y0VarL = f8410a.l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        List listA0 = C3181o.A0(arrayList, X.k(u0VarJ, y0VarL, C3181o.e(Rd.d.d(i.l(suspendFunType))), false, null, 16, null));
        AbstractC0880f0 abstractC0880f0I = Rd.d.n(suspendFunType).I();
        kotlin.jvm.internal.l.f(abstractC0880f0I, "getNullableAnyType(...)");
        return i.b(jVarN, annotations, uK, listE, listA0, null, abstractC0880f0I, (128 & 128) != 0 ? false : false).R0(suspendFunType.O0());
    }
}
