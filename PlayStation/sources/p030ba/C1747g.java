package p030ba;

/* JADX INFO: renamed from: ba.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeflateDecompressor.java */
/* JADX INFO: loaded from: classes2.dex */
class C1747g {
    C1747g() {
    }

    private static void a(C1743c c1743c, int i10, C1743c c1743c2) {
        while (d(c1743c, new int[]{i10 * 8}, c1743c2)) {
        }
    }

    public static void b(C1743c c1743c, C1743c c1743c2) {
        a(c1743c, 0, c1743c2);
    }

    private static void c(int i10, int i11, C1743c c1743c) {
        int iH = c1743c.h();
        byte[] bArr = new byte[i10];
        int i12 = iH - i11;
        int i13 = 0;
        int i14 = i12;
        while (i13 < i10) {
            if (iH <= i14) {
                i14 = i12;
            }
            bArr[i13] = c1743c.d(i14);
            i13++;
            i14++;
        }
        c1743c.k(bArr);
    }

    private static boolean d(C1743c c1743c, int[] iArr, C1743c c1743c2) throws C1754n {
        boolean zM = c1743c.m(iArr);
        int iN = c1743c.n(iArr, 2);
        if (iN == 0) {
            h(c1743c, iArr, c1743c2);
        } else if (iN == 1) {
            g(c1743c, iArr, c1743c2);
        } else {
            if (iN != 2) {
                throw new C1754n(String.format("[%s] Bad compression type '11' at the bit index '%d'.", C1747g.class.getSimpleName(), Integer.valueOf(iArr[0])));
            }
            f(c1743c, iArr, c1743c2);
        }
        if (c1743c.h() <= iArr[0] / 8) {
            zM = true;
        }
        return !zM;
    }

    private static void e(C1743c c1743c, int[] iArr, C1743c c1743c2, r rVar, r rVar2) throws C1754n {
        while (true) {
            int iE = rVar.e(c1743c, iArr);
            if (iE == 256) {
                return;
            }
            if (iE < 0 || iE > 255) {
                c(C1748h.e(c1743c, iArr, iE), C1748h.c(c1743c, iArr, rVar2), c1743c2);
            } else {
                c1743c2.i(iE);
            }
        }
    }

    private static void f(C1743c c1743c, int[] iArr, C1743c c1743c2) throws C1754n {
        r[] rVarArr = new r[2];
        C1748h.d(c1743c, iArr, rVarArr);
        e(c1743c, iArr, c1743c2, rVarArr[0], rVarArr[1]);
    }

    private static void g(C1743c c1743c, int[] iArr, C1743c c1743c2) throws C1754n {
        e(c1743c, iArr, c1743c2, C1753m.g(), C1752l.g());
    }

    private static void h(C1743c c1743c, int[] iArr, C1743c c1743c2) {
        int i10 = ((iArr[0] + 7) & (-8)) / 8;
        int iD = (c1743c.d(i10) & 255) + ((c1743c.d(i10 + 1) & 255) * 256);
        int i11 = i10 + 4;
        c1743c2.j(c1743c, i11, iD);
        iArr[0] = (i11 + iD) * 8;
    }
}
