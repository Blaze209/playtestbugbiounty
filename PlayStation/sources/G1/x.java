package G1;

import p037c1.C1774a;

/* JADX INFO: compiled from: FlacSeekTableSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class x implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f2895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2896b;

    public x(y yVar, long j10) {
        this.f2895a = yVar;
        this.f2896b = j10;
    }

    private K b(long j10, long j11) {
        return new K((j10 * 1000000) / ((long) this.f2895a.f2901e), this.f2896b + j11);
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        C1774a.j(this.f2895a.f2907k);
        y yVar = this.f2895a;
        y.a aVar = yVar.f2907k;
        long[] jArr = aVar.f2909a;
        long[] jArr2 = aVar.f2910b;
        int iK = p037c1.S.k(jArr, yVar.i(j10), true, false);
        K kB = b(iK == -1 ? 0L : jArr[iK], iK != -1 ? jArr2[iK] : 0L);
        if (kB.f2728a == j10 || iK == jArr.length - 1) {
            return new J.a(kB);
        }
        int i10 = iK + 1;
        return new J.a(kB, b(jArr[i10], jArr2[i10]));
    }

    @Override // G1.J
    public long l() {
        return this.f2895a.f();
    }
}
