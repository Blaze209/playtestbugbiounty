package p030ba;

/* JADX INFO: compiled from: Huffman.java */
/* JADX INFO: loaded from: classes2.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f22275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f22276d;

    public r(int[] iArr) {
        this.f22273a = Math.max(C1760u.k(iArr), 1);
        int iJ = C1760u.j(iArr);
        this.f22274b = iJ;
        Object[] objArr = new Object[2];
        this.f22275c = c(a(iArr, iJ), iJ, objArr);
        this.f22276d = d(iArr, (int[]) objArr[0], ((Integer) objArr[1]).intValue());
    }

    private static int[] a(int[] iArr, int i10) {
        int[] iArr2 = new int[i10 + 1];
        for (int i11 : iArr) {
            iArr2[i11] = iArr2[i11] + 1;
        }
        return iArr2;
    }

    private static int[] b(int i10, int i11) {
        int[] iArr = new int[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            iArr[i12] = i11;
        }
        return iArr;
    }

    private static int[] c(int[] iArr, int i10, Object[] objArr) {
        int i11 = i10 + 1;
        int[] iArrB = b(i11, -1);
        iArr[0] = 0;
        int[] iArr2 = new int[i11];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iArr.length; i14++) {
            i13 = (i13 + iArr[i14 - 1]) << 1;
            iArr2[i14] = i13;
            i12 = (iArr[i14] + i13) - 1;
            iArrB[i14] = i12;
        }
        objArr[0] = iArr2;
        objArr[1] = Integer.valueOf(i12);
        return iArrB;
    }

    private static int[] d(int[] iArr, int[] iArr2, int i10) {
        int[] iArr3 = new int[i10 + 1];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0) {
                int i13 = iArr2[i12];
                iArr2[i12] = i13 + 1;
                iArr3[i13] = i11;
            }
        }
        return iArr3;
    }

    public int e(C1743c c1743c, int[] iArr) throws C1754n {
        int iG;
        for (int i10 = this.f22273a; i10 <= this.f22274b; i10++) {
            int i11 = this.f22275c[i10];
            if (i11 >= 0 && i11 >= (iG = c1743c.g(iArr[0], i10))) {
                int i12 = this.f22276d[iG];
                iArr[0] = iArr[0] + i10;
                return i12;
            }
        }
        throw new C1754n(String.format("[%s] Bad code at the bit index '%d'.", getClass().getSimpleName(), Integer.valueOf(iArr[0])));
    }
}
