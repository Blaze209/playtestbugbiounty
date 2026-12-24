package p287s7;

/* JADX INFO: compiled from: AutoValue_BackendResponse.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f46178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f46179b;

    b(g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f46178a = aVar;
        this.f46179b = j10;
    }

    @Override // p287s7.g
    public long b() {
        return this.f46179b;
    }

    @Override // p287s7.g
    public g.a c() {
        return this.f46178a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f46178a.equals(gVar.c()) && this.f46179b == gVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f46178a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f46179b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f46178a + ", nextRequestWaitMillis=" + this.f46179b + "}";
    }
}
