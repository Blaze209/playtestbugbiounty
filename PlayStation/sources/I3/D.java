package I3;

import android.graphics.PointF;
import p358x3.C3296k;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3640a = J3.c.a.a("nm", "p", "s", "r", "hd");

    static F3.l a(J3.c cVar, C3296k c3296k) {
        String strE0 = null;
        E3.o<PointF, PointF> oVarB = null;
        E3.f fVarI = null;
        E3.b bVarE = null;
        boolean zI = false;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3640a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                oVarB = C0731a.b(cVar, c3296k);
            } else if (iV0 == 2) {
                fVarI = C0734d.i(cVar, c3296k);
            } else if (iV0 == 3) {
                bVarE = C0734d.e(cVar, c3296k);
            } else if (iV0 != 4) {
                cVar.L0();
            } else {
                zI = cVar.I();
            }
        }
        return new F3.l(strE0, oVarB, fVarI, bVarE, zI);
    }
}
