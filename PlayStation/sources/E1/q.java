package E1;

import Z0.l0;
import p037c1.C1774a;
import p037c1.C1792t;
import p037c1.H;

/* JADX INFO: compiled from: VideoFrameRenderControl.java */
/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f1972b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l0 f1977g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f1979i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.a f1973c = new n.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H<l0> f1974d = new H<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H<Long> f1975e = new H<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1792t f1976f = new C1792t();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l0 f1978h = l0.f12243e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f1980j = -9223372036854775807L;

    /* JADX INFO: compiled from: VideoFrameRenderControl.java */
    interface a {
        void a(l0 l0Var);

        void b(long j10, long j11, long j12, boolean z10);

        void c();
    }

    public q(a aVar, n nVar) {
        this.f1971a = aVar;
        this.f1972b = nVar;
    }

    private void a() {
        C1774a.j(Long.valueOf(this.f1976f.d()));
        this.f1971a.c();
    }

    private static <T> T c(H<T> h10) {
        C1774a.a(h10.l() > 0);
        while (h10.l() > 1) {
            h10.i();
        }
        return (T) C1774a.f(h10.i());
    }

    private boolean f(long j10) {
        Long lJ = this.f1975e.j(j10);
        if (lJ == null || lJ.longValue() == this.f1979i) {
            return false;
        }
        this.f1979i = lJ.longValue();
        return true;
    }

    private boolean g(long j10) {
        l0 l0VarJ = this.f1974d.j(j10);
        if (l0VarJ == null || l0VarJ.equals(l0.f12243e) || l0VarJ.equals(this.f1978h)) {
            return false;
        }
        this.f1978h = l0VarJ;
        return true;
    }

    private void j(boolean z10) {
        long jLongValue = ((Long) C1774a.j(Long.valueOf(this.f1976f.d()))).longValue();
        if (g(jLongValue)) {
            this.f1971a.a(this.f1978h);
        }
        this.f1971a.b(z10 ? -1L : this.f1973c.g(), jLongValue, this.f1979i, this.f1972b.i());
    }

    public void b() {
        this.f1976f.a();
        this.f1980j = -9223372036854775807L;
        if (this.f1975e.l() > 0) {
            Long l10 = (Long) c(this.f1975e);
            l10.longValue();
            this.f1975e.a(0L, l10);
        }
        if (this.f1977g != null) {
            this.f1974d.c();
        } else if (this.f1974d.l() > 0) {
            this.f1977g = (l0) c(this.f1974d);
        }
    }

    public boolean d(long j10) {
        long j11 = this.f1980j;
        return j11 != -9223372036854775807L && j11 >= j10;
    }

    public boolean e() {
        return this.f1972b.d(true);
    }

    public void h(long j10, long j11) {
        this.f1975e.a(j10, Long.valueOf(j11));
    }

    public void i(long j10, long j11) {
        while (!this.f1976f.c()) {
            long jB = this.f1976f.b();
            if (f(jB)) {
                this.f1972b.j();
            }
            int iC = this.f1972b.c(jB, j10, j11, this.f1979i, false, this.f1973c);
            if (iC == 0 || iC == 1) {
                this.f1980j = jB;
                j(iC == 0);
            } else if (iC != 2 && iC != 3 && iC != 4) {
                if (iC != 5) {
                    throw new IllegalStateException(String.valueOf(iC));
                }
                return;
            } else {
                this.f1980j = jB;
                a();
            }
        }
    }

    public void k(float f10) {
        C1774a.a(f10 > 0.0f);
        this.f1972b.r(f10);
    }
}
