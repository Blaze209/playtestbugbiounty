package G1;

import p037c1.C1774a;

/* JADX INFO: renamed from: G1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CeaUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0705f {
    public static void a(long j10, p037c1.C c10, O[] oArr) {
        while (true) {
            if (c10.a() <= 1) {
                return;
            }
            int iC = c(c10);
            int iC2 = c(c10);
            int iF = c10.f() + iC2;
            if (iC2 == -1 || iC2 > c10.a()) {
                p037c1.r.i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iF = c10.g();
            } else if (iC == 4 && iC2 >= 8) {
                int iH = c10.H();
                int iN = c10.N();
                int iQ = iN == 49 ? c10.q() : 0;
                int iH2 = c10.H();
                if (iN == 47) {
                    c10.V(1);
                }
                boolean z10 = iH == 181 && (iN == 49 || iN == 47) && iH2 == 3;
                if (iN == 49) {
                    z10 &= iQ == 1195456820;
                }
                if (z10) {
                    b(j10, c10, oArr);
                }
            }
            c10.U(iF);
        }
    }

    public static void b(long j10, p037c1.C c10, O[] oArr) {
        int iH = c10.H();
        if ((iH & 64) != 0) {
            c10.V(1);
            int i10 = (iH & 31) * 3;
            int iF = c10.f();
            for (O o10 : oArr) {
                c10.U(iF);
                o10.b(c10, i10);
                C1774a.h(j10 != -9223372036854775807L);
                o10.a(j10, 1, i10, 0, null);
            }
        }
    }

    private static int c(p037c1.C c10) {
        int i10 = 0;
        while (c10.a() != 0) {
            int iH = c10.H();
            i10 += iH;
            if (iH != 255) {
                return i10;
            }
        }
        return -1;
    }
}
