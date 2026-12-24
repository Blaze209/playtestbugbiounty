package I3;

import p358x3.C3296k;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes.dex */
class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static J3.c.a f3648a = J3.c.a.a("nm", "ind", "ks", "hd");

    static F3.r a(J3.c cVar, C3296k c3296k) {
        String strE0 = null;
        int iT = 0;
        boolean zI = false;
        E3.h hVarK = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3648a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                iT = cVar.T();
            } else if (iV0 == 2) {
                hVarK = C0734d.k(cVar, c3296k);
            } else if (iV0 != 3) {
                cVar.L0();
            } else {
                zI = cVar.I();
            }
        }
        return new F3.r(strE0, iT, hVarK, zI);
    }
}
