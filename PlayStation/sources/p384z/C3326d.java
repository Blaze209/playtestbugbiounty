package p384z;

import L.B;
import androidx.camera.core.n;

/* JADX INFO: renamed from: z.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C3326d extends B.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<n> f50297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50298b;

    C3326d(B<n> b10, int i10) {
        if (b10 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f50297a = b10;
        this.f50298b = i10;
    }

    @Override // z.B.a
    int a() {
        return this.f50298b;
    }

    @Override // z.B.a
    B<n> b() {
        return this.f50297a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B.a)) {
            return false;
        }
        B.a aVar = (B.a) obj;
        return this.f50297a.equals(aVar.b()) && this.f50298b == aVar.a();
    }

    public int hashCode() {
        return ((this.f50297a.hashCode() ^ 1000003) * 1000003) ^ this.f50298b;
    }

    public String toString() {
        return "In{packet=" + this.f50297a + ", jpegQuality=" + this.f50298b + "}";
    }
}
