package Md;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0888j0 {
    public static final C0869a a(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        P0 p0Q0 = u10.Q0();
        if (p0Q0 instanceof C0869a) {
            return (C0869a) p0Q0;
        }
        return null;
    }

    public static final AbstractC0880f0 b(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        C0869a c0869aA = a(u10);
        if (c0869aA != null) {
            return c0869aA.Z0();
        }
        return null;
    }

    public static final boolean c(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        return u10.Q0() instanceof C0911z;
    }

    private static final T d(T t10) {
        U u10;
        Collection<U> collectionR = t10.r();
        ArrayList arrayList = new ArrayList(C3181o.w(collectionR, 10));
        Iterator<T> it = collectionR.iterator();
        boolean z10 = false;
        while (true) {
            u10 = null;
            if (!it.hasNext()) {
                break;
            }
            U uF = (U) it.next();
            if (M0.l(uF)) {
                uF = f(uF.Q0(), false, 1, null);
                z10 = true;
            }
            arrayList.add(uF);
        }
        if (!z10) {
            return null;
        }
        U uI = t10.i();
        if (uI != null) {
            if (M0.l(uI)) {
                uI = f(uI.Q0(), false, 1, null);
            }
            u10 = uI;
        }
        return new T(arrayList).o(u10);
    }

    public static final P0 e(P0 p10, boolean z10) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        C0911z c0911zC = C0911z.a.c(C0911z.f6218w, p10, z10, false, 4, null);
        if (c0911zC != null) {
            return c0911zC;
        }
        AbstractC0880f0 abstractC0880f0G = g(p10);
        return abstractC0880f0G != null ? abstractC0880f0G : p10.R0(false);
    }

    public static /* synthetic */ P0 f(P0 p10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return e(p10, z10);
    }

    private static final AbstractC0880f0 g(U u10) {
        T tD;
        y0 y0VarN0 = u10.N0();
        T t10 = y0VarN0 instanceof T ? (T) y0VarN0 : null;
        if (t10 == null || (tD = d(t10)) == null) {
            return null;
        }
        return tD.g();
    }

    public static final AbstractC0880f0 h(AbstractC0880f0 abstractC0880f0, boolean z10) {
        kotlin.jvm.internal.l.g(abstractC0880f0, "<this>");
        C0911z c0911zC = C0911z.a.c(C0911z.f6218w, abstractC0880f0, z10, false, 4, null);
        if (c0911zC != null) {
            return c0911zC;
        }
        AbstractC0880f0 abstractC0880f0G = g(abstractC0880f0);
        return abstractC0880f0G == null ? abstractC0880f0.R0(false) : abstractC0880f0G;
    }

    public static /* synthetic */ AbstractC0880f0 i(AbstractC0880f0 abstractC0880f0, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(abstractC0880f0, z10);
    }

    public static final AbstractC0880f0 j(AbstractC0880f0 abstractC0880f0, AbstractC0880f0 abbreviatedType) {
        kotlin.jvm.internal.l.g(abstractC0880f0, "<this>");
        kotlin.jvm.internal.l.g(abbreviatedType, "abbreviatedType");
        return Y.a(abstractC0880f0) ? abstractC0880f0 : new C0869a(abstractC0880f0, abbreviatedType);
    }

    public static final Nd.i k(Nd.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return new Nd.i(iVar.W0(), iVar.N0(), iVar.Y0(), iVar.M0(), iVar.O0(), true);
    }
}
