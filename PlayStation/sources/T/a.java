package T;

import androidx.p018lifecycle.InterfaceC1444n;

/* JADX INFO: compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1444n f8442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G.f.b f8443b;

    a(InterfaceC1444n interfaceC1444n, G.f.b bVar) {
        if (interfaceC1444n == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f8442a = interfaceC1444n;
        if (bVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f8443b = bVar;
    }

    @Override // T.f.a
    public G.f.b b() {
        return this.f8443b;
    }

    @Override // T.f.a
    public InterfaceC1444n c() {
        return this.f8442a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.a)) {
            return false;
        }
        f.a aVar = (f.a) obj;
        return this.f8442a.equals(aVar.c()) && this.f8443b.equals(aVar.b());
    }

    public int hashCode() {
        return ((this.f8442a.hashCode() ^ 1000003) * 1000003) ^ this.f8443b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f8442a + ", cameraId=" + this.f8443b + "}";
    }
}
