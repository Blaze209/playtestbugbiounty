package G1;

/* JADX INFO: renamed from: G1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstantBitrateSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public class C0707h implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f2841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f2842g;

    public C0707h(long j10, long j11, int i10, int i11, boolean z10) {
        this.f2836a = j10;
        this.f2837b = j11;
        this.f2838c = i11 == -1 ? 1 : i11;
        this.f2840e = i10;
        this.f2842g = z10;
        if (j10 == -1) {
            this.f2839d = -1L;
            this.f2841f = -9223372036854775807L;
        } else {
            this.f2839d = j10 - j11;
            this.f2841f = d(j10, j11, i10);
        }
    }

    private long b(long j10) {
        long j11 = (j10 * ((long) this.f2840e)) / 8000000;
        int i10 = this.f2838c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f2839d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f2837b + Math.max(jMin, 0L);
    }

    private static long d(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    public long c(long j10) {
        return d(j10, this.f2837b, this.f2840e);
    }

    @Override // G1.J
    public boolean f() {
        return this.f2839d != -1 || this.f2842g;
    }

    @Override // G1.J
    public J.a j(long j10) {
        if (this.f2839d == -1 && !this.f2842g) {
            return new J.a(new K(0L, this.f2837b));
        }
        long jB = b(j10);
        long jC = c(jB);
        K k10 = new K(jC, jB);
        if (this.f2839d != -1 && jC < j10) {
            int i10 = this.f2838c;
            if (((long) i10) + jB < this.f2836a) {
                long j11 = jB + ((long) i10);
                return new J.a(k10, new K(c(j11), j11));
            }
        }
        return new J.a(k10);
    }

    @Override // G1.J
    public long l() {
        return this.f2841f;
    }
}
