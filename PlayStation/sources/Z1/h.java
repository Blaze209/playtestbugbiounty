package Z1;

import G1.F;
import G1.J;
import G1.K;
import p037c1.C;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: VbriSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f12442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f12443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f12445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12446e;

    private h(long[] jArr, long[] jArr2, long j10, long j11, int i10) {
        this.f12442a = jArr;
        this.f12443b = jArr2;
        this.f12444c = j10;
        this.f12445d = j11;
        this.f12446e = i10;
    }

    public static h b(long j10, long j11, F.a aVar, C c10) {
        int iH;
        c10.V(10);
        int iQ = c10.q();
        if (iQ <= 0) {
            return null;
        }
        int i10 = aVar.f2718d;
        long jR1 = S.r1(iQ, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iN = c10.N();
        int iN2 = c10.N();
        int iN3 = c10.N();
        c10.V(2);
        long j12 = j11 + ((long) aVar.f2717c);
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        int i11 = 0;
        long j13 = j11;
        while (i11 < iN) {
            int i12 = iN2;
            long j14 = j12;
            jArr[i11] = (((long) i11) * jR1) / ((long) iN);
            jArr2[i11] = Math.max(j13, j14);
            if (iN3 == 1) {
                iH = c10.H();
            } else if (iN3 == 2) {
                iH = c10.N();
            } else if (iN3 == 3) {
                iH = c10.K();
            } else {
                if (iN3 != 4) {
                    return null;
                }
                iH = c10.L();
            }
            j13 += ((long) iH) * ((long) i12);
            i11++;
            iN = iN;
            iN2 = i12;
            j12 = j14;
        }
        if (j10 != -1 && j10 != j13) {
            r.i("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + j13);
        }
        return new h(jArr, jArr2, jR1, j13, aVar.f2720f);
    }

    @Override // Z1.g
    public long a(long j10) {
        return this.f12442a[S.k(this.f12443b, j10, true, true)];
    }

    @Override // Z1.g
    public long e() {
        return this.f12445d;
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        int iK = S.k(this.f12442a, j10, true, true);
        K k10 = new K(this.f12442a[iK], this.f12443b[iK]);
        if (k10.f2728a >= j10 || iK == this.f12442a.length - 1) {
            return new J.a(k10);
        }
        int i10 = iK + 1;
        return new J.a(k10, new K(this.f12442a[i10], this.f12443b[i10]));
    }

    @Override // Z1.g
    public int k() {
        return this.f12446e;
    }

    @Override // G1.J
    public long l() {
        return this.f12444c;
    }
}
