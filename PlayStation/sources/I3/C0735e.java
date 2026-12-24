package I3;

import p358x3.C3296k;

/* JADX INFO: renamed from: I3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlurEffectParser.java */
/* JADX INFO: loaded from: classes.dex */
class C0735e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3658a = J3.c.a.a("ef");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3659b = J3.c.a.a("ty", "v");

    private static F3.a a(J3.c cVar, C3296k c3296k) {
        cVar.p();
        F3.a aVar = null;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (!cVar.D()) {
                    cVar.A();
                    return aVar;
                }
                int iV0 = cVar.v0(f3659b);
                if (iV0 != 0) {
                    if (iV0 != 1) {
                        cVar.B0();
                        cVar.L0();
                    } else if (z10) {
                        aVar = new F3.a(C0734d.e(cVar, c3296k));
                    } else {
                        cVar.L0();
                    }
                } else if (cVar.T() == 0) {
                    z10 = true;
                }
            }
        }
    }

    static F3.a b(J3.c cVar, C3296k c3296k) {
        F3.a aVar = null;
        while (cVar.D()) {
            if (cVar.v0(f3658a) != 0) {
                cVar.B0();
                cVar.L0();
            } else {
                cVar.c();
                while (cVar.D()) {
                    F3.a aVarA = a(cVar, c3296k);
                    if (aVarA != null) {
                        aVar = aVarA;
                    }
                }
                cVar.t();
            }
        }
        return aVar;
    }
}
