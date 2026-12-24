package I3;

import java.util.Collections;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0732b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3653a = J3.c.a.a("s", "a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3654b = J3.c.a.a("s", "e", "o", "r");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final J3.c.a f3655c = J3.c.a.a("fc", "sc", "sw", "t", "o");

    public static E3.k a(J3.c cVar, C3296k c3296k) {
        cVar.p();
        E3.m mVarC = null;
        E3.l lVarB = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3653a);
            if (iV0 == 0) {
                lVarB = b(cVar, c3296k);
            } else if (iV0 != 1) {
                cVar.B0();
                cVar.L0();
            } else {
                mVarC = c(cVar, c3296k);
            }
        }
        cVar.A();
        return new E3.k(mVarC, lVarB);
    }

    private static E3.l b(J3.c cVar, C3296k c3296k) {
        cVar.p();
        E3.d dVar = null;
        E3.d dVarH = null;
        E3.d dVarH2 = null;
        F3.u uVar = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3654b);
            if (iV0 == 0) {
                dVar = C0734d.h(cVar, c3296k);
            } else if (iV0 == 1) {
                dVarH = C0734d.h(cVar, c3296k);
            } else if (iV0 == 2) {
                dVarH2 = C0734d.h(cVar, c3296k);
            } else if (iV0 != 3) {
                cVar.B0();
                cVar.L0();
            } else {
                int iT = cVar.T();
                if (iT == 1 || iT == 2) {
                    uVar = iT == 1 ? F3.u.PERCENT : F3.u.INDEX;
                } else {
                    c3296k.a("Unsupported text range units: " + iT);
                    uVar = F3.u.INDEX;
                }
            }
        }
        cVar.A();
        if (dVar == null && dVarH != null) {
            dVar = new E3.d(Collections.singletonList(new L3.a(0)));
        }
        return new E3.l(dVar, dVarH, dVarH2, uVar);
    }

    private static E3.m c(J3.c cVar, C3296k c3296k) {
        cVar.p();
        E3.a aVarC = null;
        E3.a aVarC2 = null;
        E3.b bVarE = null;
        E3.b bVarE2 = null;
        E3.d dVarH = null;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3655c);
            if (iV0 == 0) {
                aVarC = C0734d.c(cVar, c3296k);
            } else if (iV0 == 1) {
                aVarC2 = C0734d.c(cVar, c3296k);
            } else if (iV0 == 2) {
                bVarE = C0734d.e(cVar, c3296k);
            } else if (iV0 == 3) {
                bVarE2 = C0734d.e(cVar, c3296k);
            } else if (iV0 != 4) {
                cVar.B0();
                cVar.L0();
            } else {
                dVarH = C0734d.h(cVar, c3296k);
            }
        }
        cVar.A();
        return new E3.m(aVarC, aVarC2, bVarE, bVarE2, dVarH);
    }
}
