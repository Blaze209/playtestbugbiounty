package Z1;

import G1.J;
import G1.K;
import U1.l;
import android.util.Pair;
import p037c1.S;

/* JADX INFO: compiled from: MlltSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f12417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f12418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12419c;

    private c(long[] jArr, long[] jArr2, long j10) {
        this.f12417a = jArr;
        this.f12418b = jArr2;
        this.f12419c = j10 == -9223372036854775807L ? S.c1(jArr2[jArr2.length - 1]) : j10;
    }

    public static c b(long j10, l lVar, long j11) {
        int length = lVar.f9394x.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (lVar.f9392v + lVar.f9394x[i12]);
            j12 += (long) (lVar.f9393w + lVar.f9395y[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(jArr, jArr2, j11);
    }

    private static Pair<Long, Long> c(long j10, long[] jArr, long[] jArr2) {
        int iK = S.k(jArr, j10, true, true);
        long j11 = jArr[iK];
        long j12 = jArr2[iK];
        int i10 = iK + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // Z1.g
    public long a(long j10) {
        return S.c1(((Long) c(j10, this.f12417a, this.f12418b).second).longValue());
    }

    @Override // Z1.g
    public long e() {
        return -1L;
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        Pair<Long, Long> pairC = c(S.M1(S.t(j10, 0L, this.f12419c)), this.f12418b, this.f12417a);
        return new J.a(new K(S.c1(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue()));
    }

    @Override // Z1.g
    public int k() {
        return -2147483647;
    }

    @Override // G1.J
    public long l() {
        return this.f12419c;
    }
}
