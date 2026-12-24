package p249q;

import A.Z0;
import A.e1;
import A.q1;
import A.r1;
import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: q.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class C3070d extends Q.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f44282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Z0 f44283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q1<?> f44284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f44285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e1 f44286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<r1.b> f44287g;

    C3070d(String str, Class<?> cls, Z0 z10, q1<?> q1Var, Size size, e1 e1Var, List<r1.b> list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f44281a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f44282b = cls;
        if (z10 == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f44283c = z10;
        if (q1Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f44284d = q1Var;
        this.f44285e = size;
        this.f44286f = e1Var;
        this.f44287g = list;
    }

    @Override // q.Q.k
    List<r1.b> c() {
        return this.f44287g;
    }

    @Override // q.Q.k
    Z0 d() {
        return this.f44283c;
    }

    @Override // q.Q.k
    e1 e() {
        return this.f44286f;
    }

    public boolean equals(Object obj) {
        Size size;
        e1 e1Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Q.k)) {
            return false;
        }
        Q.k kVar = (Q.k) obj;
        if (this.f44281a.equals(kVar.h()) && this.f44282b.equals(kVar.i()) && this.f44283c.equals(kVar.d()) && this.f44284d.equals(kVar.g()) && ((size = this.f44285e) != null ? size.equals(kVar.f()) : kVar.f() == null) && ((e1Var = this.f44286f) != null ? e1Var.equals(kVar.e()) : kVar.e() == null)) {
            List<r1.b> list = this.f44287g;
            if (list == null) {
                if (kVar.c() == null) {
                    return true;
                }
            } else if (list.equals(kVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // q.Q.k
    Size f() {
        return this.f44285e;
    }

    @Override // q.Q.k
    q1<?> g() {
        return this.f44284d;
    }

    @Override // q.Q.k
    String h() {
        return this.f44281a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f44281a.hashCode() ^ 1000003) * 1000003) ^ this.f44282b.hashCode()) * 1000003) ^ this.f44283c.hashCode()) * 1000003) ^ this.f44284d.hashCode()) * 1000003;
        Size size = this.f44285e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        e1 e1Var = this.f44286f;
        int iHashCode3 = (iHashCode2 ^ (e1Var == null ? 0 : e1Var.hashCode())) * 1000003;
        List<r1.b> list = this.f44287g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // q.Q.k
    Class<?> i() {
        return this.f44282b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f44281a + ", useCaseType=" + this.f44282b + ", sessionConfig=" + this.f44283c + ", useCaseConfig=" + this.f44284d + ", surfaceResolution=" + this.f44285e + ", streamSpec=" + this.f44286f + ", captureTypes=" + this.f44287g + "}";
    }
}
