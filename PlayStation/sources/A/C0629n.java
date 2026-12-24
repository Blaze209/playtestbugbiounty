package A;

/* JADX INFO: renamed from: A.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class C0629n extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1.b f287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g1.a f288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f289c;

    C0629n(g1.b bVar, g1.a aVar, long j10) {
        if (bVar == null) {
            throw new NullPointerException("Null configType");
        }
        this.f287a = bVar;
        if (aVar == null) {
            throw new NullPointerException("Null configSize");
        }
        this.f288b = aVar;
        this.f289c = j10;
    }

    @Override // A.g1
    public g1.a c() {
        return this.f288b;
    }

    @Override // A.g1
    public g1.b d() {
        return this.f287a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f287a.equals(g1Var.d()) && this.f288b.equals(g1Var.c()) && this.f289c == g1Var.f();
    }

    @Override // A.g1
    public long f() {
        return this.f289c;
    }

    public int hashCode() {
        int iHashCode = (((this.f287a.hashCode() ^ 1000003) * 1000003) ^ this.f288b.hashCode()) * 1000003;
        long j10 = this.f289c;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f287a + ", configSize=" + this.f288b + ", streamUseCase=" + this.f289c + "}";
    }
}
