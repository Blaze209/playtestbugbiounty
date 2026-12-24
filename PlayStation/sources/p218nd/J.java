package p218nd;

import Dd.e;
import Md.K0;
import Qd.i;
import Qd.m;
import Uc.c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p203md.l0;
import p323ud.b;
import p323ud.d;

/* JADX INFO: compiled from: typeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static final <T> T a(t<T> tVar, T possiblyPrimitiveType, boolean z10) {
        l.g(tVar, "<this>");
        l.g(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z10 ? tVar.e(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    public static final <T> T b(K0 k10, i type, t<T> typeFactory, I mode) {
        List<c.a> listI;
        l.g(k10, "<this>");
        l.g(type, "type");
        l.g(typeFactory, "typeFactory");
        l.g(mode, "mode");
        m mVarS = k10.s(type);
        if (!k10.d0(mVarS)) {
            return null;
        }
        Sc.m mVarI = k10.i(mVarS);
        if (mVarI != null) {
            return (T) a(typeFactory, typeFactory.a(mVarI), k10.A0(type) || l0.c(k10, type));
        }
        Sc.m mVarU = k10.u(mVarS);
        if (mVarU != null) {
            return typeFactory.c('[' + e.d(mVarU).f());
        }
        if (k10.y(mVarS)) {
            d dVarH0 = k10.h0(mVarS);
            b bVarN = dVarH0 != null ? c.f9571a.n(dVarH0) : null;
            if (bVarN != null) {
                if (!mode.a() && ((listI = c.f9571a.i()) == null || !listI.isEmpty())) {
                    Iterator<T> it = listI.iterator();
                    while (it.hasNext()) {
                        if (l.c(((c.a) it.next()).d(), bVarN)) {
                            return null;
                        }
                    }
                }
                String strH = Dd.d.h(bVarN);
                l.f(strH, "internalNameByClassId(...)");
                return typeFactory.d(strH);
            }
        }
        return null;
    }
}
