package p354x;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: classes.dex */
final class C3225b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.b f48567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f48568b;

    C3225b(r.b bVar, r.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f48567a = bVar;
        this.f48568b = aVar;
    }

    @Override // p354x.r
    public r.a c() {
        return this.f48568b;
    }

    @Override // p354x.r
    public r.b d() {
        return this.f48567a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f48567a.equals(rVar.d())) {
            r.a aVar = this.f48568b;
            if (aVar == null) {
                if (rVar.c() == null) {
                    return true;
                }
            } else if (aVar.equals(rVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f48567a.hashCode() ^ 1000003) * 1000003;
        r.a aVar = this.f48568b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f48567a + ", error=" + this.f48568b + "}";
    }
}
