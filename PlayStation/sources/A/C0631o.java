package A;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: A.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: classes.dex */
final class C0631o extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Size> f293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size> f295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, Size> f297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Size> f298g;

    C0631o(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f292a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f293b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f294c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f295d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f296e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f297f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f298g = map4;
    }

    @Override // A.h1
    public Size b() {
        return this.f292a;
    }

    @Override // A.h1
    public Map<Integer, Size> d() {
        return this.f297f;
    }

    @Override // A.h1
    public Size e() {
        return this.f294c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f292a.equals(h1Var.b()) && this.f293b.equals(h1Var.j()) && this.f294c.equals(h1Var.e()) && this.f295d.equals(h1Var.h()) && this.f296e.equals(h1Var.f()) && this.f297f.equals(h1Var.d()) && this.f298g.equals(h1Var.l());
    }

    @Override // A.h1
    public Size f() {
        return this.f296e;
    }

    @Override // A.h1
    public Map<Integer, Size> h() {
        return this.f295d;
    }

    public int hashCode() {
        return ((((((((((((this.f292a.hashCode() ^ 1000003) * 1000003) ^ this.f293b.hashCode()) * 1000003) ^ this.f294c.hashCode()) * 1000003) ^ this.f295d.hashCode()) * 1000003) ^ this.f296e.hashCode()) * 1000003) ^ this.f297f.hashCode()) * 1000003) ^ this.f298g.hashCode();
    }

    @Override // A.h1
    public Map<Integer, Size> j() {
        return this.f293b;
    }

    @Override // A.h1
    public Map<Integer, Size> l() {
        return this.f298g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f292a + ", s720pSizeMap=" + this.f293b + ", previewSize=" + this.f294c + ", s1440pSizeMap=" + this.f295d + ", recordSize=" + this.f296e + ", maximumSizeMap=" + this.f297f + ", ultraMaximumSizeMap=" + this.f298g + "}";
    }
}
