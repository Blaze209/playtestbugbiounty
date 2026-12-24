package I3;

import android.graphics.Path;
import java.util.Collections;
import p358x3.C3296k;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3646a = J3.c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static F3.p a(J3.c cVar, C3296k c3296k) {
        E3.d dVar = null;
        String strE0 = null;
        E3.a aVarC = null;
        boolean zI = false;
        boolean zI2 = false;
        int iT = 1;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3646a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                aVarC = C0734d.c(cVar, c3296k);
            } else if (iV0 == 2) {
                dVar = C0734d.h(cVar, c3296k);
            } else if (iV0 == 3) {
                zI = cVar.I();
            } else if (iV0 == 4) {
                iT = cVar.T();
            } else if (iV0 != 5) {
                cVar.B0();
                cVar.L0();
            } else {
                zI2 = cVar.I();
            }
        }
        if (dVar == null) {
            dVar = new E3.d(Collections.singletonList(new L3.a(100)));
        }
        return new F3.p(strE0, zI, iT == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar, zI2);
    }
}
