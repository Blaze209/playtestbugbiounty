package X;

/* JADX INFO: compiled from: AutoValue_AudioStream_PacketInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class v extends p.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10574b;

    v(int i10, long j10) {
        this.f10573a = i10;
        this.f10574b = j10;
    }

    @Override // X.p.c
    public int a() {
        return this.f10573a;
    }

    @Override // X.p.c
    public long b() {
        return this.f10574b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p.c)) {
            return false;
        }
        p.c cVar = (p.c) obj;
        return this.f10573a == cVar.a() && this.f10574b == cVar.b();
    }

    public int hashCode() {
        int i10 = (this.f10573a ^ 1000003) * 1000003;
        long j10 = this.f10574b;
        return i10 ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "PacketInfo{sizeInBytes=" + this.f10573a + ", timestampNs=" + this.f10574b + "}";
    }
}
