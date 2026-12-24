package A;

/* JADX INFO: renamed from: A.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurfaceConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
final class C0621j extends N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0 f250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0 f251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0 f252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0 f253d;

    C0621j(M0 m10, M0 m11, M0 m12, M0 m13) {
        if (m10 == null) {
            throw new NullPointerException("Null previewOutputSurface");
        }
        this.f250a = m10;
        if (m11 == null) {
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        this.f251b = m11;
        this.f252c = m12;
        this.f253d = m13;
    }

    @Override // A.N0
    public M0 b() {
        return this.f252c;
    }

    @Override // A.N0
    public M0 c() {
        return this.f251b;
    }

    @Override // A.N0
    public M0 d() {
        return this.f253d;
    }

    @Override // A.N0
    public M0 e() {
        return this.f250a;
    }

    public boolean equals(Object obj) {
        M0 m10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        N0 n10 = (N0) obj;
        if (this.f250a.equals(n10.e()) && this.f251b.equals(n10.c()) && ((m10 = this.f252c) != null ? m10.equals(n10.b()) : n10.b() == null)) {
            M0 m11 = this.f253d;
            if (m11 == null) {
                if (n10.d() == null) {
                    return true;
                }
            } else if (m11.equals(n10.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f250a.hashCode() ^ 1000003) * 1000003) ^ this.f251b.hashCode()) * 1000003;
        M0 m10 = this.f252c;
        int iHashCode2 = (iHashCode ^ (m10 == null ? 0 : m10.hashCode())) * 1000003;
        M0 m11 = this.f253d;
        return iHashCode2 ^ (m11 != null ? m11.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f250a + ", imageCaptureOutputSurface=" + this.f251b + ", imageAnalysisOutputSurface=" + this.f252c + ", postviewOutputSurface=" + this.f253d + "}";
    }
}
