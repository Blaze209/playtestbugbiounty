package p354x;

import A.J;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: x.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class C3231e extends y0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f48577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f48578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f48579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f48580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f48581e;

    C3231e(Size size, Rect rect, J j10, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f48577a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f48578b = rect;
        this.f48579c = j10;
        this.f48580d = i10;
        this.f48581e = z10;
    }

    @Override // x.y0.a
    public J a() {
        return this.f48579c;
    }

    @Override // x.y0.a
    public Rect b() {
        return this.f48578b;
    }

    @Override // x.y0.a
    public Size c() {
        return this.f48577a;
    }

    @Override // x.y0.a
    public boolean d() {
        return this.f48581e;
    }

    @Override // x.y0.a
    public int e() {
        return this.f48580d;
    }

    public boolean equals(Object obj) {
        J j10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0.a)) {
            return false;
        }
        y0.a aVar = (y0.a) obj;
        return this.f48577a.equals(aVar.c()) && this.f48578b.equals(aVar.b()) && ((j10 = this.f48579c) != null ? j10.equals(aVar.a()) : aVar.a() == null) && this.f48580d == aVar.e() && this.f48581e == aVar.d();
    }

    public int hashCode() {
        int iHashCode = (((this.f48577a.hashCode() ^ 1000003) * 1000003) ^ this.f48578b.hashCode()) * 1000003;
        J j10 = this.f48579c;
        return ((((iHashCode ^ (j10 == null ? 0 : j10.hashCode())) * 1000003) ^ this.f48580d) * 1000003) ^ (this.f48581e ? 1231 : 1237);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f48577a + ", inputCropRect=" + this.f48578b + ", cameraInternal=" + this.f48579c + ", rotationDegrees=" + this.f48580d + ", mirroring=" + this.f48581e + "}";
    }
}
