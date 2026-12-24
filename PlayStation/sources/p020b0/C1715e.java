package p020b0;

/* JADX INFO: renamed from: b0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_VideoEncoderDataSpace.java */
/* JADX INFO: loaded from: classes.dex */
final class C1715e extends q0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f21675g;

    C1715e(int i10, int i11, int i12) {
        this.f21673e = i10;
        this.f21674f = i11;
        this.f21675g = i12;
    }

    @Override // p020b0.q0
    public int b() {
        return this.f21675g;
    }

    @Override // p020b0.q0
    public int c() {
        return this.f21673e;
    }

    @Override // p020b0.q0
    public int d() {
        return this.f21674f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f21673e == q0Var.c() && this.f21674f == q0Var.d() && this.f21675g == q0Var.b();
    }

    public int hashCode() {
        return ((((this.f21673e ^ 1000003) * 1000003) ^ this.f21674f) * 1000003) ^ this.f21675g;
    }

    public String toString() {
        return "VideoEncoderDataSpace{standard=" + this.f21673e + ", transfer=" + this.f21674f + ", range=" + this.f21675g + "}";
    }
}
