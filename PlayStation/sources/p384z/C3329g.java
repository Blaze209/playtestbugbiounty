package p384z;

import androidx.camera.core.n;

/* JADX INFO: renamed from: z.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: classes.dex */
final class C3329g extends U.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f50316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f50317b;

    C3329g(V v10, n nVar) {
        if (v10 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f50316a = v10;
        if (nVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f50317b = nVar;
    }

    @Override // z.U.b
    n a() {
        return this.f50317b;
    }

    @Override // z.U.b
    V b() {
        return this.f50316a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U.b)) {
            return false;
        }
        U.b bVar = (U.b) obj;
        return this.f50316a.equals(bVar.b()) && this.f50317b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.f50316a.hashCode() ^ 1000003) * 1000003) ^ this.f50317b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f50316a + ", imageProxy=" + this.f50317b + "}";
    }
}
