package p384z;

import L.C0839u;
import java.util.List;

/* JADX INFO: renamed from: z.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C3328f extends U.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0839u<U.b> f50304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0839u<U.b> f50305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Integer> f50307d;

    C3328f(C0839u<U.b> c0839u, C0839u<U.b> c0839u2, int i10, List<Integer> list) {
        if (c0839u == null) {
            throw new NullPointerException("Null edge");
        }
        this.f50304a = c0839u;
        if (c0839u2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f50305b = c0839u2;
        this.f50306c = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f50307d = list;
    }

    @Override // z.U.a
    C0839u<U.b> a() {
        return this.f50304a;
    }

    @Override // z.U.a
    int b() {
        return this.f50306c;
    }

    @Override // z.U.a
    List<Integer> c() {
        return this.f50307d;
    }

    @Override // z.U.a
    C0839u<U.b> d() {
        return this.f50305b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U.a)) {
            return false;
        }
        U.a aVar = (U.a) obj;
        return this.f50304a.equals(aVar.a()) && this.f50305b.equals(aVar.d()) && this.f50306c == aVar.b() && this.f50307d.equals(aVar.c());
    }

    public int hashCode() {
        return ((((((this.f50304a.hashCode() ^ 1000003) * 1000003) ^ this.f50305b.hashCode()) * 1000003) ^ this.f50306c) * 1000003) ^ this.f50307d.hashCode();
    }

    public String toString() {
        return "In{edge=" + this.f50304a + ", postviewEdge=" + this.f50305b + ", inputFormat=" + this.f50306c + ", outputFormats=" + this.f50307d + "}";
    }
}
