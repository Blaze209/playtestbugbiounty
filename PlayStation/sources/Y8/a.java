package Y8;

/* JADX INFO: compiled from: AutoValue_StartupTime.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11312c;

    a(long j10, long j11, long j12) {
        this.f11310a = j10;
        this.f11311b = j11;
        this.f11312c = j12;
    }

    @Override // Y8.m
    public long b() {
        return this.f11311b;
    }

    @Override // Y8.m
    public long c() {
        return this.f11310a;
    }

    @Override // Y8.m
    public long d() {
        return this.f11312c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f11310a == mVar.c() && this.f11311b == mVar.b() && this.f11312c == mVar.d();
    }

    public int hashCode() {
        long j10 = this.f11310a;
        long j11 = this.f11311b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f11312c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f11310a + ", elapsedRealtime=" + this.f11311b + ", uptimeMillis=" + this.f11312c + "}";
    }
}
