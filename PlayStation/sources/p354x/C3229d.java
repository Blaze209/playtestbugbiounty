package p354x;

import A.i1;
import android.graphics.Matrix;

/* JADX INFO: renamed from: x.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class C3229d extends AbstractC3232e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f48573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f48574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f48576d;

    C3229d(i1 i1Var, long j10, int i10, Matrix matrix) {
        if (i1Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f48573a = i1Var;
        this.f48574b = j10;
        this.f48575c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f48576d = matrix;
    }

    @Override // p354x.AbstractC3232e0, p354x.Z
    public int a() {
        return this.f48575c;
    }

    @Override // p354x.AbstractC3232e0, p354x.Z
    public long b() {
        return this.f48574b;
    }

    @Override // p354x.AbstractC3232e0, p354x.Z
    public i1 c() {
        return this.f48573a;
    }

    @Override // p354x.AbstractC3232e0, p354x.Z
    public Matrix e() {
        return this.f48576d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3232e0)) {
            return false;
        }
        AbstractC3232e0 abstractC3232e0 = (AbstractC3232e0) obj;
        return this.f48573a.equals(abstractC3232e0.c()) && this.f48574b == abstractC3232e0.b() && this.f48575c == abstractC3232e0.a() && this.f48576d.equals(abstractC3232e0.e());
    }

    public int hashCode() {
        int iHashCode = (this.f48573a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f48574b;
        return ((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f48575c) * 1000003) ^ this.f48576d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f48573a + ", timestamp=" + this.f48574b + ", rotationDegrees=" + this.f48575c + ", sensorToBufferTransformMatrix=" + this.f48576d + "}";
    }
}
