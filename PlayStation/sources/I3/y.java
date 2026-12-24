package I3;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3703a = J3.c.a.a("nm", "mm", "hd");

    static F3.j a(J3.c cVar) {
        String strE0 = null;
        boolean zI = false;
        F3.j.a aVarD = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3703a);
            if (iV0 == 0) {
                strE0 = cVar.e0();
            } else if (iV0 == 1) {
                aVarD = F3.j.a.d(cVar.T());
            } else if (iV0 != 2) {
                cVar.B0();
                cVar.L0();
            } else {
                zI = cVar.I();
            }
        }
        return new F3.j(strE0, aVarD, zI);
    }
}
