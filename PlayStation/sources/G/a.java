package G;

import A.AbstractC0636q0;

/* JADX INFO: compiled from: AutoValue_CameraUseCaseAdapter_CameraId.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0636q0 f2622b;

    a(String str, AbstractC0636q0 abstractC0636q0) {
        if (str == null) {
            throw new NullPointerException("Null cameraIdString");
        }
        this.f2621a = str;
        if (abstractC0636q0 == null) {
            throw new NullPointerException("Null cameraConfigId");
        }
        this.f2622b = abstractC0636q0;
    }

    @Override // G.f.b
    public AbstractC0636q0 b() {
        return this.f2622b;
    }

    @Override // G.f.b
    public String c() {
        return this.f2621a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.b)) {
            return false;
        }
        f.b bVar = (f.b) obj;
        return this.f2621a.equals(bVar.c()) && this.f2622b.equals(bVar.b());
    }

    public int hashCode() {
        return ((this.f2621a.hashCode() ^ 1000003) * 1000003) ^ this.f2622b.hashCode();
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f2621a + ", cameraConfigId=" + this.f2622b + "}";
    }
}
