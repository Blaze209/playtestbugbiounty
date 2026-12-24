package p354x;

/* JADX INFO: renamed from: x.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: classes.dex */
final class C3233f extends y0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0 f48583b;

    C3233f(int i10, y0 y0Var) {
        this.f48582a = i10;
        if (y0Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f48583b = y0Var;
    }

    @Override // x.y0.b
    public int a() {
        return this.f48582a;
    }

    @Override // x.y0.b
    public y0 b() {
        return this.f48583b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0.b)) {
            return false;
        }
        y0.b bVar = (y0.b) obj;
        return this.f48582a == bVar.a() && this.f48583b.equals(bVar.b());
    }

    public int hashCode() {
        return ((this.f48582a ^ 1000003) * 1000003) ^ this.f48583b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f48582a + ", surfaceOutput=" + this.f48583b + "}";
    }
}
