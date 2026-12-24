package Z1;

import G1.J;
import G1.K;
import java.math.RoundingMode;
import p037c1.C1791s;
import p037c1.S;

/* JADX INFO: compiled from: IndexSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f12412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1791s f12413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1791s f12414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f12416e;

    public b(long j10, long j11, long j12) {
        this.f12416e = j10;
        this.f12412a = j12;
        C1791s c1791s = new C1791s();
        this.f12413b = c1791s;
        C1791s c1791s2 = new C1791s();
        this.f12414c = c1791s2;
        c1791s.a(0L);
        c1791s2.a(j11);
        int i10 = -2147483647;
        if (j10 == -9223372036854775807L) {
            this.f12415d = -2147483647;
            return;
        }
        long jU1 = S.u1(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jU1 > 0 && jU1 <= 2147483647L) {
            i10 = (int) jU1;
        }
        this.f12415d = i10;
    }

    @Override // Z1.g
    public long a(long j10) {
        return this.f12413b.b(S.h(this.f12414c, j10, true, true));
    }

    public boolean b(long j10) {
        C1791s c1791s = this.f12413b;
        return j10 - c1791s.b(c1791s.c() - 1) < 100000;
    }

    public void c(long j10, long j11) {
        if (b(j10)) {
            return;
        }
        this.f12413b.a(j10);
        this.f12414c.a(j11);
    }

    void d(long j10) {
        this.f12416e = j10;
    }

    @Override // Z1.g
    public long e() {
        return this.f12412a;
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        int iH = S.h(this.f12413b, j10, true, true);
        K k10 = new K(this.f12413b.b(iH), this.f12414c.b(iH));
        if (k10.f2728a == j10 || iH == this.f12413b.c() - 1) {
            return new J.a(k10);
        }
        int i10 = iH + 1;
        return new J.a(k10, new K(this.f12413b.b(i10), this.f12414c.b(i10)));
    }

    @Override // Z1.g
    public int k() {
        return this.f12415d;
    }

    @Override // G1.J
    public long l() {
        return this.f12416e;
    }
}
