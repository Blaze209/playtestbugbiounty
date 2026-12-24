package p249q;

/* JADX INFO: renamed from: q.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* JADX INFO: loaded from: classes.dex */
final class C3073e extends T1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f44324d;

    C3073e(int i10, int i11, boolean z10, boolean z11) {
        this.f44321a = i10;
        this.f44322b = i11;
        this.f44323c = z10;
        this.f44324d = z11;
    }

    @Override // q.T1.b
    int a() {
        return this.f44321a;
    }

    @Override // q.T1.b
    int b() {
        return this.f44322b;
    }

    @Override // q.T1.b
    boolean c() {
        return this.f44323c;
    }

    @Override // q.T1.b
    boolean d() {
        return this.f44324d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof T1.b)) {
            return false;
        }
        T1.b bVar = (T1.b) obj;
        return this.f44321a == bVar.a() && this.f44322b == bVar.b() && this.f44323c == bVar.c() && this.f44324d == bVar.d();
    }

    public int hashCode() {
        return ((((((this.f44321a ^ 1000003) * 1000003) ^ this.f44322b) * 1000003) ^ (this.f44323c ? 1231 : 1237)) * 1000003) ^ (this.f44324d ? 1231 : 1237);
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f44321a + ", requiredMaxBitDepth=" + this.f44322b + ", previewStabilizationOn=" + this.f44323c + ", ultraHdrOn=" + this.f44324d + "}";
    }
}
