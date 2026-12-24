package D;

/* JADX INFO: compiled from: LongRational.java */
/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f1508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1509b;

    m(long j10, long j11) {
        this.f1508a = j10;
        this.f1509b = j11;
    }

    long a() {
        return this.f1509b;
    }

    long b() {
        return this.f1508a;
    }

    public String toString() {
        return this.f1508a + "/" + this.f1509b;
    }

    m(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}
