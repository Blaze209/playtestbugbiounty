package Y1;

import G1.InterfaceC0716q;

/* JADX INFO: compiled from: VarintReader.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f11058d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f11059a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11061c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f11058d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int c(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f11058d;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    public int b() {
        return this.f11061c;
    }

    public long d(InterfaceC0716q interfaceC0716q, boolean z10, boolean z11, int i10) {
        if (this.f11060b == 0) {
            if (!interfaceC0716q.c(this.f11059a, 0, 1, z10)) {
                return -1L;
            }
            int iC = c(this.f11059a[0] & 255);
            this.f11061c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f11060b = 1;
        }
        int i11 = this.f11061c;
        if (i11 > i10) {
            this.f11060b = 0;
            return -2L;
        }
        if (i11 != 1) {
            interfaceC0716q.readFully(this.f11059a, 1, i11 - 1);
        }
        this.f11060b = 0;
        return a(this.f11059a, this.f11061c, z11);
    }

    public void e() {
        this.f11060b = 0;
        this.f11061c = 0;
    }
}
