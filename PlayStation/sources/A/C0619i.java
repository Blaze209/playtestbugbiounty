package A;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: A.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
final class C0619i extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Surface f244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f246c;

    C0619i(Surface surface, Size size, int i10) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f244a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f245b = size;
        this.f246c = i10;
    }

    @Override // A.M0
    public int b() {
        return this.f246c;
    }

    @Override // A.M0
    public Size c() {
        return this.f245b;
    }

    @Override // A.M0
    public Surface d() {
        return this.f244a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        M0 m10 = (M0) obj;
        return this.f244a.equals(m10.d()) && this.f245b.equals(m10.c()) && this.f246c == m10.b();
    }

    public int hashCode() {
        return ((((this.f244a.hashCode() ^ 1000003) * 1000003) ^ this.f245b.hashCode()) * 1000003) ^ this.f246c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f244a + ", size=" + this.f245b + ", imageFormat=" + this.f246c + "}";
    }
}
