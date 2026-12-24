package I3;

import p358x3.C3296k;

/* JADX INFO: compiled from: RoundedCornersParser.java */
/* JADX INFO: loaded from: classes.dex */
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3642a = J3.c.a.a("nm", "r", "hd");

    static F3.n a(J3.c cVar, C3296k c3296k) {
        boolean zI = false;
        String strE0 = null;
        E3.b bVarF = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3642a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                bVarF = C0734d.f(cVar, c3296k, true);
            } else if (iV0 != 2) {
                cVar.L0();
            } else {
                zI = cVar.I();
            }
        }
        if (zI) {
            return null;
        }
        return new F3.n(strE0, bVarF);
    }
}
