package E1;

import java.util.Arrays;

/* JADX INFO: compiled from: FixedFrameRateEstimator.java */
/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1867d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1869f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f1864a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1865b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f1868e = -9223372036854775807L;

    /* JADX INFO: compiled from: FixedFrameRateEstimator.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f1870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f1872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f1873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f1874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f1875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f1876g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1877h;

        private static int c(long j10) {
            return (int) (j10 % 15);
        }

        public long a() {
            long j10 = this.f1874e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f1875f / j10;
        }

        public long b() {
            return this.f1875f;
        }

        public boolean d() {
            long j10 = this.f1873d;
            if (j10 == 0) {
                return false;
            }
            return this.f1876g[c(j10 - 1)];
        }

        public boolean e() {
            return this.f1873d > 15 && this.f1877h == 0;
        }

        public void f(long j10) {
            long j11 = this.f1873d;
            if (j11 == 0) {
                this.f1870a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f1870a;
                this.f1871b = j12;
                this.f1875f = j12;
                this.f1874e = 1L;
            } else {
                long j13 = j10 - this.f1872c;
                int iC = c(j11);
                if (Math.abs(j13 - this.f1871b) <= 1000000) {
                    this.f1874e++;
                    this.f1875f += j13;
                    boolean[] zArr = this.f1876g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.f1877h--;
                    }
                } else {
                    boolean[] zArr2 = this.f1876g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.f1877h++;
                    }
                }
            }
            this.f1873d++;
            this.f1872c = j10;
        }

        public void g() {
            this.f1873d = 0L;
            this.f1874e = 0L;
            this.f1875f = 0L;
            this.f1877h = 0;
            Arrays.fill(this.f1876g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f1864a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f1864a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f1869f;
    }

    public long d() {
        if (e()) {
            return this.f1864a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f1864a.e();
    }

    public void f(long j10) {
        this.f1864a.f(j10);
        if (this.f1864a.e() && !this.f1867d) {
            this.f1866c = false;
        } else if (this.f1868e != -9223372036854775807L) {
            if (!this.f1866c || this.f1865b.d()) {
                this.f1865b.g();
                this.f1865b.f(this.f1868e);
            }
            this.f1866c = true;
            this.f1865b.f(j10);
        }
        if (this.f1866c && this.f1865b.e()) {
            a aVar = this.f1864a;
            this.f1864a = this.f1865b;
            this.f1865b = aVar;
            this.f1866c = false;
            this.f1867d = false;
        }
        this.f1868e = j10;
        this.f1869f = this.f1864a.e() ? 0 : this.f1869f + 1;
    }

    public void g() {
        this.f1864a.g();
        this.f1865b.g();
        this.f1866c = false;
        this.f1868e = -9223372036854775807L;
        this.f1869f = 0;
    }
}
