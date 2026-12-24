package p191m1;

import G1.C0706g;
import p206n1.i;

/* JADX INFO: compiled from: DashWrappingSegmentIndex.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0706g f39786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f39787b;

    public h(C0706g c0706g, long j10) {
        this.f39786a = c0706g;
        this.f39787b = j10;
    }

    @Override // p191m1.f
    public long a(long j10) {
        return this.f39786a.f2834e[(int) j10] - this.f39787b;
    }

    @Override // p191m1.f
    public long b(long j10, long j11) {
        return this.f39786a.f2833d[(int) j10];
    }

    @Override // p191m1.f
    public long c(long j10, long j11) {
        return 0L;
    }

    @Override // p191m1.f
    public long d(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // p191m1.f
    public i e(long j10) {
        C0706g c0706g = this.f39786a;
        int i10 = (int) j10;
        return new i(null, c0706g.f2832c[i10], c0706g.f2831b[i10]);
    }

    @Override // p191m1.f
    public long f(long j10, long j11) {
        return this.f39786a.b(j10 + this.f39787b);
    }

    @Override // p191m1.f
    public boolean g() {
        return true;
    }

    @Override // p191m1.f
    public long h() {
        return 0L;
    }

    @Override // p191m1.f
    public long i(long j10) {
        return this.f39786a.f2830a;
    }

    @Override // p191m1.f
    public long j(long j10, long j11) {
        return this.f39786a.f2830a;
    }
}
