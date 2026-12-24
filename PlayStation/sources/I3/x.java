package I3;

import p358x3.C3296k;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes.dex */
class x {
    static F3.i a(J3.c cVar, C3296k c3296k) {
        cVar.p();
        F3.i.a aVar = null;
        E3.h hVarK = null;
        E3.d dVarH = null;
        boolean zI = false;
        while (cVar.D()) {
            String strB0 = cVar.b0();
            strB0.hashCode();
            switch (strB0) {
                case "o":
                    dVarH = C0734d.h(cVar, c3296k);
                    break;
                case "pt":
                    hVarK = C0734d.k(cVar, c3296k);
                    break;
                case "inv":
                    zI = cVar.I();
                    break;
                case "mode":
                    String strE0 = cVar.e0();
                    strE0.hashCode();
                    switch (strE0) {
                        case "a":
                            aVar = F3.i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            c3296k.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = F3.i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = F3.i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = F3.i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            K3.d.c("Unknown mask mode " + strB0 + ". Defaulting to Add.");
                            aVar = F3.i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.L0();
                    break;
            }
        }
        cVar.A();
        return new F3.i(aVar, hVarK, dVarH, zI);
    }
}
