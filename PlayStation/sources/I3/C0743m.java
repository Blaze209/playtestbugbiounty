package I3;

import java.util.ArrayList;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes.dex */
class C0743m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3678a = J3.c.a.a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3679b = J3.c.a.a("shapes");

    static D3.d a(J3.c cVar, C3296k c3296k) {
        ArrayList arrayList = new ArrayList();
        cVar.p();
        double dS = 0.0d;
        String strE0 = null;
        String strE1 = null;
        char cCharAt = 0;
        double dS2 = 0.0d;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3678a);
            if (iV0 == 0) {
                cCharAt = cVar.e0().charAt(0);
            } else if (iV0 == 1) {
                dS2 = cVar.S();
            } else if (iV0 == 2) {
                dS = cVar.S();
            } else if (iV0 == 3) {
                strE0 = cVar.e0();
            } else if (iV0 == 4) {
                strE1 = cVar.e0();
            } else if (iV0 != 5) {
                cVar.B0();
                cVar.L0();
            } else {
                cVar.p();
                while (cVar.D()) {
                    if (cVar.v0(f3679b) != 0) {
                        cVar.B0();
                        cVar.L0();
                    } else {
                        cVar.c();
                        while (cVar.D()) {
                            arrayList.add((F3.q) C0738h.a(cVar, c3296k));
                        }
                        cVar.t();
                    }
                }
                cVar.A();
            }
        }
        cVar.A();
        return new D3.d(arrayList, cCharAt, dS2, dS, strE0, strE1);
    }
}
