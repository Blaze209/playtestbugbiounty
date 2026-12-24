package M;

/* JADX INFO: compiled from: AutoValue_DualOutConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N.f f5702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N.f f5703b;

    a(N.f fVar, N.f fVar2) {
        if (fVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f5702a = fVar;
        if (fVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f5703b = fVar2;
    }

    @Override // M.d
    public N.f a() {
        return this.f5702a;
    }

    @Override // M.d
    public N.f b() {
        return this.f5703b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f5702a.equals(dVar.a()) && this.f5703b.equals(dVar.b());
    }

    public int hashCode() {
        return ((this.f5702a.hashCode() ^ 1000003) * 1000003) ^ this.f5703b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f5702a + ", secondaryOutConfig=" + this.f5703b + "}";
    }
}
