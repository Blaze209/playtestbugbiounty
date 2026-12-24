package U;

/* JADX INFO: renamed from: U.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_RecordingStats.java */
/* JADX INFO: loaded from: classes.dex */
final class C1118l extends AbstractC1113i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1098b f9260c;

    C1118l(long j10, long j11, AbstractC1098b abstractC1098b) {
        this.f9258a = j10;
        this.f9259b = j11;
        if (abstractC1098b == null) {
            throw new NullPointerException("Null audioStats");
        }
        this.f9260c = abstractC1098b;
    }

    @Override // U.AbstractC1113i0
    public AbstractC1098b a() {
        return this.f9260c;
    }

    @Override // U.AbstractC1113i0
    public long b() {
        return this.f9259b;
    }

    @Override // U.AbstractC1113i0
    public long c() {
        return this.f9258a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1113i0)) {
            return false;
        }
        AbstractC1113i0 abstractC1113i0 = (AbstractC1113i0) obj;
        return this.f9258a == abstractC1113i0.c() && this.f9259b == abstractC1113i0.b() && this.f9260c.equals(abstractC1113i0.a());
    }

    public int hashCode() {
        long j10 = this.f9258a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f9259b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f9260c.hashCode();
    }

    public String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.f9258a + ", numBytesRecorded=" + this.f9259b + ", audioStats=" + this.f9260c + "}";
    }
}
