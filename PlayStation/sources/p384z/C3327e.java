package p384z;

import L.B;
import p354x.X;

/* JADX INFO: renamed from: z.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C3327e extends F.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<byte[]> f50300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X.g f50301b;

    C3327e(B<byte[]> b10, X.g gVar) {
        if (b10 == null) {
            throw new NullPointerException("Null packet");
        }
        this.f50300a = b10;
        if (gVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f50301b = gVar;
    }

    @Override // z.F.a
    X.g a() {
        return this.f50301b;
    }

    @Override // z.F.a
    B<byte[]> b() {
        return this.f50300a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.a)) {
            return false;
        }
        F.a aVar = (F.a) obj;
        return this.f50300a.equals(aVar.b()) && this.f50301b.equals(aVar.a());
    }

    public int hashCode() {
        return ((this.f50300a.hashCode() ^ 1000003) * 1000003) ^ this.f50301b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f50300a + ", outputFileOptions=" + this.f50301b + "}";
    }
}
