package L;

import java.util.List;

/* JADX INFO: renamed from: L.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C0822c extends W.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f5306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<N.f> f5307b;

    C0822c(N n10, List<N.f> list) {
        if (n10 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f5306a = n10;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f5307b = list;
    }

    @Override // L.W.b
    public List<N.f> a() {
        return this.f5307b;
    }

    @Override // L.W.b
    public N b() {
        return this.f5306a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof W.b)) {
            return false;
        }
        W.b bVar = (W.b) obj;
        return this.f5306a.equals(bVar.b()) && this.f5307b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.f5306a.hashCode() ^ 1000003) * 1000003) ^ this.f5307b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f5306a + ", outConfigs=" + this.f5307b + "}";
    }
}
