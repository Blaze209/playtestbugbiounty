package p030ba;

/* JADX INFO: renamed from: ba.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FixedLiteralLengthHuffman.java */
/* JADX INFO: loaded from: classes2.dex */
class C1753m extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1753m f22257e = new C1753m();

    private C1753m() {
        super(f());
    }

    private static int[] f() {
        int[] iArr = new int[288];
        int i10 = 0;
        while (i10 < 144) {
            iArr[i10] = 8;
            i10++;
        }
        while (i10 < 256) {
            iArr[i10] = 9;
            i10++;
        }
        while (i10 < 280) {
            iArr[i10] = 7;
            i10++;
        }
        while (i10 < 288) {
            iArr[i10] = 8;
            i10++;
        }
        return iArr;
    }

    public static C1753m g() {
        return f22257e;
    }
}
