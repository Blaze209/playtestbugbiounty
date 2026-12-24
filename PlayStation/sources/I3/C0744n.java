package I3;

/* JADX INFO: renamed from: I3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes.dex */
class C0744n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3680a = J3.c.a.a("fFamily", "fName", "fStyle", "ascent");

    static D3.c a(J3.c cVar) {
        cVar.p();
        String strE0 = null;
        String strE1 = null;
        float fS = 0.0f;
        String strE2 = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3680a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                strE2 = cVar.e0();
            } else if (iV0 == 2) {
                strE1 = cVar.e0();
            } else if (iV0 != 3) {
                cVar.B0();
                cVar.L0();
            } else {
                fS = (float) cVar.S();
            }
        }
        cVar.A();
        return new D3.c(strE0, strE2, strE1, fS);
    }
}
