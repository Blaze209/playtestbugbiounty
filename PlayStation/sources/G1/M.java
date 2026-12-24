package G1;

/* JADX INFO: compiled from: SingleSampleSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2738b;

    public M(long j10) {
        this(j10, 0L);
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        return new J.a(new K(j10, this.f2738b));
    }

    @Override // G1.J
    public long l() {
        return this.f2737a;
    }

    public M(long j10, long j11) {
        this.f2737a = j10;
        this.f2738b = j11;
    }
}
