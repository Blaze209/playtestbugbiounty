package p384z;

import L.B;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: z.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C3323a extends C3332j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<Bitmap> f50282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50283b;

    C3323a(B<Bitmap> b10, int i10) {
        if (b10 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f50282a = b10;
        this.f50283b = i10;
    }

    @Override // p384z.C3332j.b
    int a() {
        return this.f50283b;
    }

    @Override // p384z.C3332j.b
    B<Bitmap> b() {
        return this.f50282a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3332j.b)) {
            return false;
        }
        C3332j.b bVar = (C3332j.b) obj;
        return this.f50282a.equals(bVar.b()) && this.f50283b == bVar.a();
    }

    public int hashCode() {
        return ((this.f50282a.hashCode() ^ 1000003) * 1000003) ^ this.f50283b;
    }

    public String toString() {
        return "In{packet=" + this.f50282a + ", jpegQuality=" + this.f50283b + "}";
    }
}
