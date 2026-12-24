package p384z;

import androidx.camera.core.n;
import p354x.X;

/* JADX INFO: renamed from: z.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_DngImage2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C3325c extends C3346y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f50293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X.g f50295c;

    C3325c(n nVar, int i10, X.g gVar) {
        if (nVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f50293a = nVar;
        this.f50294b = i10;
        if (gVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f50295c = gVar;
    }

    @Override // p384z.C3346y.a
    n a() {
        return this.f50293a;
    }

    @Override // p384z.C3346y.a
    X.g b() {
        return this.f50295c;
    }

    @Override // p384z.C3346y.a
    int c() {
        return this.f50294b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3346y.a)) {
            return false;
        }
        C3346y.a aVar = (C3346y.a) obj;
        return this.f50293a.equals(aVar.a()) && this.f50294b == aVar.c() && this.f50295c.equals(aVar.b());
    }

    public int hashCode() {
        return ((((this.f50293a.hashCode() ^ 1000003) * 1000003) ^ this.f50294b) * 1000003) ^ this.f50295c.hashCode();
    }

    public String toString() {
        return "In{imageProxy=" + this.f50293a + ", rotationDegrees=" + this.f50294b + ", outputFileOptions=" + this.f50295c + "}";
    }
}
