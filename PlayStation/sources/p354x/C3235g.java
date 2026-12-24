package p354x;

import android.view.Surface;

/* JADX INFO: renamed from: x.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: classes.dex */
final class C3235g extends J0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f48585b;

    C3235g(int i10, Surface surface) {
        this.f48584a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f48585b = surface;
    }

    @Override // x.J0.g
    public int a() {
        return this.f48584a;
    }

    @Override // x.J0.g
    public Surface b() {
        return this.f48585b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J0.g)) {
            return false;
        }
        J0.g gVar = (J0.g) obj;
        return this.f48584a == gVar.a() && this.f48585b.equals(gVar.b());
    }

    public int hashCode() {
        return ((this.f48584a ^ 1000003) * 1000003) ^ this.f48585b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f48584a + ", surface=" + this.f48585b + "}";
    }
}
