package I3;

import android.graphics.PointF;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class C0736f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3660a = J3.c.a.a("nm", "p", "s", "hd", "d");

    static F3.b a(J3.c cVar, C3296k c3296k, int i10) {
        boolean z10 = i10 == 3;
        boolean zI = false;
        String strE0 = null;
        E3.o<PointF, PointF> oVarB = null;
        E3.f fVarI = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3660a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                oVarB = C0731a.b(cVar, c3296k);
            } else if (iV0 == 2) {
                fVarI = C0734d.i(cVar, c3296k);
            } else if (iV0 == 3) {
                zI = cVar.I();
            } else if (iV0 != 4) {
                cVar.B0();
                cVar.L0();
            } else {
                z10 = cVar.T() == 3;
            }
        }
        return new F3.b(strE0, oVarB, fVarI, z10, zI);
    }
}
