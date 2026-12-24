package p354x;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: x.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class C3237h extends J0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f48587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f48590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Matrix f48591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f48592f;

    C3237h(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f48587a = rect;
        this.f48588b = i10;
        this.f48589c = i11;
        this.f48590d = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f48591e = matrix;
        this.f48592f = z11;
    }

    @Override // x.J0.h
    public Rect a() {
        return this.f48587a;
    }

    @Override // x.J0.h
    public int b() {
        return this.f48588b;
    }

    @Override // x.J0.h
    public Matrix c() {
        return this.f48591e;
    }

    @Override // x.J0.h
    public int d() {
        return this.f48589c;
    }

    @Override // x.J0.h
    public boolean e() {
        return this.f48590d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J0.h)) {
            return false;
        }
        J0.h hVar = (J0.h) obj;
        return this.f48587a.equals(hVar.a()) && this.f48588b == hVar.b() && this.f48589c == hVar.d() && this.f48590d == hVar.e() && this.f48591e.equals(hVar.c()) && this.f48592f == hVar.f();
    }

    @Override // x.J0.h
    public boolean f() {
        return this.f48592f;
    }

    public int hashCode() {
        return ((((((((((this.f48587a.hashCode() ^ 1000003) * 1000003) ^ this.f48588b) * 1000003) ^ this.f48589c) * 1000003) ^ (this.f48590d ? 1231 : 1237)) * 1000003) ^ this.f48591e.hashCode()) * 1000003) ^ (this.f48592f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f48587a + ", getRotationDegrees=" + this.f48588b + ", getTargetRotation=" + this.f48589c + ", hasCameraTransform=" + this.f48590d + ", getSensorToBufferTransform=" + this.f48591e + ", isMirroring=" + this.f48592f + "}";
    }
}
