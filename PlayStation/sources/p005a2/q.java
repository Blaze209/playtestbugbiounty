package p005a2;

import V1.d;
import Z0.H;
import p037c1.C;

/* JADX INFO: compiled from: SmtaAtomUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    private static int a(int i10, C c10, int i11) {
        if (i10 == 12) {
            return 240;
        }
        if (i10 == 13) {
            return 120;
        }
        if (i10 == 21 && c10.a() >= 8 && c10.f() + 8 <= i11) {
            int iQ = c10.q();
            int iQ2 = c10.q();
            if (iQ >= 12 && iQ2 == 1936877170) {
                return c10.I();
            }
        }
        return -2147483647;
    }

    public static H b(C c10, int i10) {
        c10.V(12);
        while (c10.f() < i10) {
            int iF = c10.f();
            int iQ = c10.q();
            if (c10.q() == 1935766900) {
                if (iQ < 16) {
                    return null;
                }
                c10.V(4);
                int i11 = -1;
                int i12 = 0;
                for (int i13 = 0; i13 < 2; i13++) {
                    int iH = c10.H();
                    int iH2 = c10.H();
                    if (iH == 0) {
                        i11 = iH2;
                    } else if (iH == 1) {
                        i12 = iH2;
                    }
                }
                int iA = a(i11, c10, i10);
                if (iA == -2147483647) {
                    return null;
                }
                return new H(new d(iA, i12));
            }
            c10.U(iF + iQ);
        }
        return null;
    }
}
