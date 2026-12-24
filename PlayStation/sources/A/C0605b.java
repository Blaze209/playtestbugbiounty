package A;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: A.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class C0605b extends AbstractC0603a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1 f148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p354x.C f151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<r1.b> f152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Z f153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Range<Integer> f154g;

    C0605b(g1 g1Var, int i10, Size size, p354x.C c10, List<r1.b> list, Z z10, Range<Integer> range) {
        if (g1Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f148a = g1Var;
        this.f149b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f150c = size;
        if (c10 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f151d = c10;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f152e = list;
        this.f153f = z10;
        this.f154g = range;
    }

    @Override // A.AbstractC0603a
    public List<r1.b> b() {
        return this.f152e;
    }

    @Override // A.AbstractC0603a
    public p354x.C c() {
        return this.f151d;
    }

    @Override // A.AbstractC0603a
    public int d() {
        return this.f149b;
    }

    @Override // A.AbstractC0603a
    public Z e() {
        return this.f153f;
    }

    public boolean equals(Object obj) {
        Z z10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0603a)) {
            return false;
        }
        AbstractC0603a abstractC0603a = (AbstractC0603a) obj;
        if (this.f148a.equals(abstractC0603a.g()) && this.f149b == abstractC0603a.d() && this.f150c.equals(abstractC0603a.f()) && this.f151d.equals(abstractC0603a.c()) && this.f152e.equals(abstractC0603a.b()) && ((z10 = this.f153f) != null ? z10.equals(abstractC0603a.e()) : abstractC0603a.e() == null)) {
            Range<Integer> range = this.f154g;
            if (range == null) {
                if (abstractC0603a.h() == null) {
                    return true;
                }
            } else if (range.equals(abstractC0603a.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // A.AbstractC0603a
    public Size f() {
        return this.f150c;
    }

    @Override // A.AbstractC0603a
    public g1 g() {
        return this.f148a;
    }

    @Override // A.AbstractC0603a
    public Range<Integer> h() {
        return this.f154g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f148a.hashCode() ^ 1000003) * 1000003) ^ this.f149b) * 1000003) ^ this.f150c.hashCode()) * 1000003) ^ this.f151d.hashCode()) * 1000003) ^ this.f152e.hashCode()) * 1000003;
        Z z10 = this.f153f;
        int iHashCode2 = (iHashCode ^ (z10 == null ? 0 : z10.hashCode())) * 1000003;
        Range<Integer> range = this.f154g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f148a + ", imageFormat=" + this.f149b + ", size=" + this.f150c + ", dynamicRange=" + this.f151d + ", captureTypes=" + this.f152e + ", implementationOptions=" + this.f153f + ", targetFrameRate=" + this.f154g + "}";
    }
}
