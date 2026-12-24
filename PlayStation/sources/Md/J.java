package Md;

import java.util.HashSet;

/* JADX INFO: compiled from: expandedTypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static final Qd.i a(K0 k10, Qd.i inlineClassType) {
        kotlin.jvm.internal.l.g(k10, "<this>");
        kotlin.jvm.internal.l.g(inlineClassType, "inlineClassType");
        return b(k10, inlineClassType, new HashSet());
    }

    private static final Qd.i b(K0 k10, Qd.i iVar, HashSet<Qd.m> hashSet) {
        Qd.i iVarB;
        Qd.i iVarO0;
        Qd.m mVarS = k10.s(iVar);
        if (!hashSet.add(mVarS)) {
            return null;
        }
        Qd.n nVarK = k10.K(mVarS);
        if (nVarK != null) {
            Qd.i iVarK = k10.k(nVarK);
            iVarB = b(k10, iVarK, hashSet);
            if (iVarB == null) {
                return null;
            }
            boolean z10 = k10.G(k10.s(iVarK)) || ((iVarK instanceof Qd.j) && k10.r0((Qd.j) iVarK));
            if ((iVarB instanceof Qd.j) && k10.r0((Qd.j) iVarB) && k10.A0(iVar) && z10) {
                iVarO0 = k10.o0(iVarK);
            } else if (!k10.A0(iVarB) && k10.C0(iVar)) {
                iVarO0 = k10.o0(iVarB);
            }
            return iVarO0;
        }
        if (!k10.G(mVarS)) {
            return iVar;
        }
        Qd.i iVarM = k10.M(iVar);
        if (iVarM == null || (iVarB = b(k10, iVarM, hashSet)) == null) {
            return null;
        }
        if (k10.A0(iVar)) {
            if (k10.A0(iVarB)) {
                return iVar;
            }
            return ((iVarB instanceof Qd.j) && k10.r0((Qd.j) iVarB)) ? iVar : k10.o0(iVarB);
        }
        return iVarB;
    }
}
