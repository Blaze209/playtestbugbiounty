package Z1;

import G1.F;
import G1.J;
import G1.K;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: XingSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f12453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f12457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f12458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long[] f12459g;

    private j(long j10, int i10, long j11, int i11) {
        this(j10, i10, j11, i11, -1L, null);
    }

    public static j b(i iVar, long j10) {
        long[] jArr;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j11 = iVar.f12449c;
        if (j11 == -1 || (jArr = iVar.f12452f) == null) {
            F.a aVar = iVar.f12447a;
            return new j(j10, aVar.f2717c, jA, aVar.f2720f);
        }
        F.a aVar2 = iVar.f12447a;
        return new j(j10, aVar2.f2717c, jA, aVar2.f2720f, j11, jArr);
    }

    private long c(int i10) {
        return (this.f12455c * ((long) i10)) / 100;
    }

    @Override // Z1.g
    public long a(long j10) {
        long j11 = j10 - this.f12453a;
        if (!f() || j11 <= this.f12454b) {
            return 0L;
        }
        long[] jArr = (long[]) C1774a.j(this.f12459g);
        double d10 = (j11 * 256.0d) / this.f12457e;
        int iK = S.k(jArr, (long) d10, true, true);
        long jC = c(iK);
        long j12 = jArr[iK];
        int i10 = iK + 1;
        long jC2 = c(i10);
        long j13 = iK == 99 ? 256L : jArr[i10];
        return jC + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jC2 - jC));
    }

    @Override // Z1.g
    public long e() {
        return this.f12458f;
    }

    @Override // G1.J
    public boolean f() {
        return this.f12459g != null;
    }

    @Override // G1.J
    public J.a j(long j10) {
        if (!f()) {
            return new J.a(new K(0L, this.f12453a + ((long) this.f12454b)));
        }
        long jT = S.t(j10, 0L, this.f12455c);
        double d10 = (jT * 100.0d) / this.f12455c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) C1774a.j(this.f12459g);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new J.a(new K(jT, this.f12453a + S.t(Math.round((d11 / 256.0d) * this.f12457e), this.f12454b, this.f12457e - 1)));
    }

    @Override // Z1.g
    public int k() {
        return this.f12456d;
    }

    @Override // G1.J
    public long l() {
        return this.f12455c;
    }

    private j(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f12453a = j10;
        this.f12454b = i10;
        this.f12455c = j11;
        this.f12456d = i11;
        this.f12457e = j12;
        this.f12459g = jArr;
        this.f12458f = j12 != -1 ? j10 + j12 : -1L;
    }
}
