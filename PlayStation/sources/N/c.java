package N;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EGLSurface f6240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6242c;

    c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f6240a = eGLSurface;
        this.f6241b = i10;
        this.f6242c = i11;
    }

    @Override // N.g
    public EGLSurface a() {
        return this.f6240a;
    }

    @Override // N.g
    public int b() {
        return this.f6242c;
    }

    @Override // N.g
    public int c() {
        return this.f6241b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f6240a.equals(gVar.a()) && this.f6241b == gVar.c() && this.f6242c == gVar.b();
    }

    public int hashCode() {
        return ((((this.f6240a.hashCode() ^ 1000003) * 1000003) ^ this.f6241b) * 1000003) ^ this.f6242c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f6240a + ", width=" + this.f6241b + ", height=" + this.f6242c + "}";
    }
}
