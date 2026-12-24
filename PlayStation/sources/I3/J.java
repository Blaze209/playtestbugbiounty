package I3;

import java.util.ArrayList;
import p358x3.C3296k;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes.dex */
class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3647a = J3.c.a.a("nm", "hd", "it");

    static F3.q a(J3.c cVar, C3296k c3296k) {
        ArrayList arrayList = new ArrayList();
        String strE0 = null;
        boolean zI = false;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3647a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                zI = cVar.I();
            } else if (iV0 != 2) {
                cVar.L0();
            } else {
                cVar.c();
                while (cVar.D()) {
                    F3.c cVarA = C0738h.a(cVar, c3296k);
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                cVar.t();
            }
        }
        return new F3.q(strE0, arrayList, zI);
    }
}
