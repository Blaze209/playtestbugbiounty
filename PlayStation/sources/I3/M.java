package I3;

import p358x3.C3296k;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes.dex */
class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3651a = J3.c.a.a("s", "e", "o", "nm", "m", "hd");

    static F3.t a(J3.c cVar, C3296k c3296k) {
        String strE0 = null;
        F3.t.a aVarD = null;
        E3.b bVarF = null;
        E3.b bVarF2 = null;
        E3.b bVarF3 = null;
        boolean zI = false;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3651a);
            if (iV0 == 0) {
                bVarF = C0734d.f(cVar, c3296k, false);
            } else if (iV0 == 1) {
                bVarF2 = C0734d.f(cVar, c3296k, false);
            } else if (iV0 == 2) {
                bVarF3 = C0734d.f(cVar, c3296k, false);
            } else if (iV0 == 3) {
                strE0 = cVar.e0();
            } else if (iV0 == 4) {
                aVarD = F3.t.a.d(cVar.T());
            } else if (iV0 != 5) {
                cVar.L0();
            } else {
                zI = cVar.I();
            }
        }
        return new F3.t(strE0, aVarD, bVarF, bVarF2, bVarF3, zI);
    }
}
