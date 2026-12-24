package androidx.media3.exoplayer;

import android.os.SystemClock;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1454e implements p146j1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f17756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f17757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f17759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f17760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f17761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f17762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f17763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f17765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f17766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f17767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f17768p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f17769q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f17770r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f17771s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.e$b */
    /* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f17772a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f17773b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17774c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f17775d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f17776e = p037c1.S.c1(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f17777f = p037c1.S.c1(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f17778g = 0.999f;

        public C1454e a() {
            return new C1454e(this.f17772a, this.f17773b, this.f17774c, this.f17775d, this.f17776e, this.f17777f, this.f17778g);
        }
    }

    private void f(long j10) {
        long j11 = this.f17770r + (this.f17771s * 3);
        if (this.f17765m > j11) {
            float fC1 = p037c1.S.c1(this.f17755c);
            this.f17765m = W8.h.b(j11, this.f17762j, this.f17765m - (((long) ((this.f17768p - 1.0f) * fC1)) + ((long) ((this.f17766n - 1.0f) * fC1))));
            return;
        }
        long jT = p037c1.S.t(j10 - ((long) (Math.max(0.0f, this.f17768p - 1.0f) / this.f17756d)), this.f17765m, j11);
        this.f17765m = jT;
        long j12 = this.f17764l;
        if (j12 == -9223372036854775807L || jT <= j12) {
            return;
        }
        this.f17765m = j12;
    }

    private void g() {
        long j10;
        long j11 = this.f17760h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f17761i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f17763k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f17764l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f17762j == j10) {
            return;
        }
        this.f17762j = j10;
        this.f17765m = j10;
        this.f17770r = -9223372036854775807L;
        this.f17771s = -9223372036854775807L;
        this.f17769q = -9223372036854775807L;
    }

    private static long h(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    private void i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f17770r;
        if (j13 == -9223372036854775807L) {
            this.f17770r = j12;
            this.f17771s = 0L;
        } else {
            long jMax = Math.max(j12, h(j13, j12, this.f17759g));
            this.f17770r = jMax;
            this.f17771s = h(this.f17771s, Math.abs(j12 - jMax), this.f17759g);
        }
    }

    @Override // p146j1.s
    public float a(long j10, long j11) {
        if (this.f17760h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j10, j11);
        if (this.f17769q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f17769q < this.f17755c) {
            return this.f17768p;
        }
        this.f17769q = SystemClock.elapsedRealtime();
        f(j10);
        long j12 = j10 - this.f17765m;
        if (Math.abs(j12) < this.f17757e) {
            this.f17768p = 1.0f;
        } else {
            this.f17768p = p037c1.S.r((this.f17756d * j12) + 1.0f, this.f17767o, this.f17766n);
        }
        return this.f17768p;
    }

    @Override // p146j1.s
    public long b() {
        return this.f17765m;
    }

    @Override // p146j1.s
    public void c() {
        long j10 = this.f17765m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f17758f;
        this.f17765m = j11;
        long j12 = this.f17764l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f17765m = j12;
        }
        this.f17769q = -9223372036854775807L;
    }

    @Override // p146j1.s
    public void d(Z0.A.g gVar) {
        this.f17760h = p037c1.S.c1(gVar.f11753a);
        this.f17763k = p037c1.S.c1(gVar.f11754b);
        this.f17764l = p037c1.S.c1(gVar.f11755c);
        float f10 = gVar.f11756d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f17753a;
        }
        this.f17767o = f10;
        float f11 = gVar.f11757e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f17754b;
        }
        this.f17766n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f17760h = -9223372036854775807L;
        }
        g();
    }

    @Override // p146j1.s
    public void e(long j10) {
        this.f17761i = j10;
        g();
    }

    private C1454e(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f17753a = f10;
        this.f17754b = f11;
        this.f17755c = j10;
        this.f17756d = f12;
        this.f17757e = j11;
        this.f17758f = j12;
        this.f17759g = f13;
        this.f17760h = -9223372036854775807L;
        this.f17761i = -9223372036854775807L;
        this.f17763k = -9223372036854775807L;
        this.f17764l = -9223372036854775807L;
        this.f17767o = f10;
        this.f17766n = f11;
        this.f17768p = 1.0f;
        this.f17769q = -9223372036854775807L;
        this.f17762j = -9223372036854775807L;
        this.f17765m = -9223372036854775807L;
        this.f17770r = -9223372036854775807L;
        this.f17771s = -9223372036854775807L;
    }
}
