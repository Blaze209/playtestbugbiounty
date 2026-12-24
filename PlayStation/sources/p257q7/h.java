package p257q7;

/* JADX INFO: compiled from: AutoValue_LogResponse.java */
/* JADX INFO: loaded from: classes2.dex */
final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f45110a;

    h(long j10) {
        this.f45110a = j10;
    }

    @Override // p257q7.n
    public long c() {
        return this.f45110a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f45110a == ((n) obj).c();
    }

    public int hashCode() {
        long j10 = this.f45110a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f45110a + "}";
    }
}
