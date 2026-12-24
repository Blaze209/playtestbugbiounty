package Z0;

import android.view.Surface;
import p037c1.C1774a;

/* JADX INFO: compiled from: SurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Surface f11983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11986d;

    public U(Surface surface, int i10, int i11) {
        this(surface, i10, i11, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u10 = (U) obj;
        return this.f11984b == u10.f11984b && this.f11985c == u10.f11985c && this.f11986d == u10.f11986d && this.f11983a.equals(u10.f11983a);
    }

    public int hashCode() {
        return (((((this.f11983a.hashCode() * 31) + this.f11984b) * 31) + this.f11985c) * 31) + this.f11986d;
    }

    public U(Surface surface, int i10, int i11, int i12) {
        C1774a.b(i12 == 0 || i12 == 90 || i12 == 180 || i12 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f11983a = surface;
        this.f11984b = i10;
        this.f11985c = i11;
        this.f11986d = i12;
    }
}
