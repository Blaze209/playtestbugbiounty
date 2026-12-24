package I3;

import p358x3.C3296k;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes.dex */
class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3641a = J3.c.a.a("nm", "c", "o", "tr", "hd");

    static F3.m a(J3.c cVar, C3296k c3296k) {
        String strE0 = null;
        E3.b bVarF = null;
        E3.b bVarF2 = null;
        E3.n nVarG = null;
        boolean zI = false;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3641a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                bVarF = C0734d.f(cVar, c3296k, false);
            } else if (iV0 == 2) {
                bVarF2 = C0734d.f(cVar, c3296k, false);
            } else if (iV0 == 3) {
                nVarG = C0733c.g(cVar, c3296k);
            } else if (iV0 != 4) {
                cVar.L0();
            } else {
                zI = cVar.I();
            }
        }
        return new F3.m(strE0, bVarF, bVarF2, nVarG, zI);
    }
}
