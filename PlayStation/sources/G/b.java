package G;

/* JADX INFO: compiled from: AutoValue_ImmutableZoomState.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f2624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f2625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f2626d;

    b(float f10, float f11, float f12, float f13) {
        this.f2623a = f10;
        this.f2624b = f11;
        this.f2625c = f12;
        this.f2626d = f13;
    }

    @Override // G.g, p354x.M0
    public float a() {
        return this.f2624b;
    }

    @Override // G.g, p354x.M0
    public float b() {
        return this.f2625c;
    }

    @Override // G.g, p354x.M0
    public float c() {
        return this.f2623a;
    }

    @Override // G.g, p354x.M0
    public float d() {
        return this.f2626d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.floatToIntBits(this.f2623a) == Float.floatToIntBits(gVar.c()) && Float.floatToIntBits(this.f2624b) == Float.floatToIntBits(gVar.a()) && Float.floatToIntBits(this.f2625c) == Float.floatToIntBits(gVar.b()) && Float.floatToIntBits(this.f2626d) == Float.floatToIntBits(gVar.d());
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f2623a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f2624b)) * 1000003) ^ Float.floatToIntBits(this.f2625c)) * 1000003) ^ Float.floatToIntBits(this.f2626d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f2623a + ", maxZoomRatio=" + this.f2624b + ", minZoomRatio=" + this.f2625c + ", linearZoom=" + this.f2626d + "}";
    }
}
