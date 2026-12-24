package M;

import L.N;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f5704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f5705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f5706c;

    b(N n10, N n11, List<d> list) {
        if (n10 == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f5704a = n10;
        if (n11 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f5705b = n11;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f5706c = list;
    }

    @Override // M.r.b
    public List<d> a() {
        return this.f5706c;
    }

    @Override // M.r.b
    public N b() {
        return this.f5704a;
    }

    @Override // M.r.b
    public N c() {
        return this.f5705b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r.b)) {
            return false;
        }
        r.b bVar = (r.b) obj;
        return this.f5704a.equals(bVar.b()) && this.f5705b.equals(bVar.c()) && this.f5706c.equals(bVar.a());
    }

    public int hashCode() {
        return ((((this.f5704a.hashCode() ^ 1000003) * 1000003) ^ this.f5705b.hashCode()) * 1000003) ^ this.f5706c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f5704a + ", secondarySurfaceEdge=" + this.f5705b + ", outConfigs=" + this.f5706c + "}";
    }
}
