package I3;

import android.graphics.PointF;
import java.util.ArrayList;
import p358x3.C3296k;

/* JADX INFO: renamed from: I3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0731a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3652a = J3.c.a.a("k", "x", "y");

    public static E3.e a(J3.c cVar, C3296k c3296k) {
        ArrayList arrayList = new ArrayList();
        if (cVar.j0() == J3.c.b.BEGIN_ARRAY) {
            cVar.c();
            while (cVar.D()) {
                arrayList.add(z.a(cVar, c3296k));
            }
            cVar.t();
            u.b(arrayList);
        } else {
            arrayList.add(new L3.a(s.e(cVar, K3.j.e())));
        }
        return new E3.e(arrayList);
    }

    static E3.o<PointF, PointF> b(J3.c cVar, C3296k c3296k) {
        cVar.p();
        E3.e eVarA = null;
        E3.b bVarE = null;
        boolean z10 = false;
        E3.b bVarE2 = null;
        while (cVar.j0() != J3.c.b.END_OBJECT) {
            int iV0 = cVar.v0(f3652a);
            if (iV0 == 0) {
                eVarA = a(cVar, c3296k);
            } else if (iV0 != 1) {
                if (iV0 != 2) {
                    cVar.B0();
                    cVar.L0();
                } else if (cVar.j0() == J3.c.b.STRING) {
                    cVar.L0();
                    z10 = true;
                } else {
                    bVarE = C0734d.e(cVar, c3296k);
                }
            } else if (cVar.j0() == J3.c.b.STRING) {
                cVar.L0();
                z10 = true;
            } else {
                bVarE2 = C0734d.e(cVar, c3296k);
            }
        }
        cVar.A();
        if (z10) {
            c3296k.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new E3.i(bVarE2, bVarE);
    }
}
