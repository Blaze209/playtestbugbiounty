package p354x;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: classes.dex */
final class C3227c extends r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f48572b;

    C3227c(int i10, Throwable th) {
        this.f48571a = i10;
        this.f48572b = th;
    }

    @Override // x.r.a
    public Throwable c() {
        return this.f48572b;
    }

    @Override // x.r.a
    public int d() {
        return this.f48571a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r.a)) {
            return false;
        }
        r.a aVar = (r.a) obj;
        if (this.f48571a == aVar.d()) {
            Throwable th = this.f48572b;
            if (th == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (th.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f48571a ^ 1000003) * 1000003;
        Throwable th = this.f48572b;
        return i10 ^ (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f48571a + ", cause=" + this.f48572b + "}";
    }
}
