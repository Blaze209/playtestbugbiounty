package p005a2;

import p037c1.S;

/* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f13104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f13105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f13107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f13108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f13109f;

        private b(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.f13104a = jArr;
            this.f13105b = iArr;
            this.f13106c = i10;
            this.f13107d = jArr2;
            this.f13108e = iArr2;
            this.f13109f = j10;
        }
    }

    public static b a(int i10, long[] jArr, int[] iArr, long j10) {
        int i11 = 8192 / i10;
        int iN = 0;
        for (int i12 : iArr) {
            iN += S.n(i12, i11);
        }
        long[] jArr2 = new long[iN];
        int[] iArr2 = new int[iN];
        long[] jArr3 = new long[iN];
        int[] iArr3 = new int[iN];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            long j11 = jArr[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr2[i14] = j11;
                int i17 = i10 * iMin;
                iArr2[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr3[i14] = ((long) i13) * j10;
                iArr3[i14] = 1;
                j11 += (long) iArr2[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j10 * ((long) i13));
    }
}
