package Z1;

import G1.C0707h;
import G1.F;

/* JADX INFO: compiled from: ConstantBitrateSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends C0707h implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f12410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f12411i;

    public a(long j10, long j11, F.a aVar, boolean z10) {
        this(j10, j11, aVar.f2720f, aVar.f2717c, z10);
    }

    @Override // Z1.g
    public long a(long j10) {
        return c(j10);
    }

    @Override // Z1.g
    public long e() {
        return this.f12411i;
    }

    @Override // Z1.g
    public int k() {
        return this.f12410h;
    }

    public a(long j10, long j11, int i10, int i11, boolean z10) {
        super(j10, j11, i10, i11, z10);
        this.f12410h = i10;
        this.f12411i = j10 == -1 ? -1L : j10;
    }
}
