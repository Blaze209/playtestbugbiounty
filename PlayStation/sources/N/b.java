package N;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: AutoValue_OutConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f6232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f6235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f6236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f6239h;

    b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f6232a = uuid;
        this.f6233b = i10;
        this.f6234c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f6235d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f6236e = size;
        this.f6237f = i12;
        this.f6238g = z10;
        this.f6239h = z11;
    }

    @Override // N.f
    public Rect a() {
        return this.f6235d;
    }

    @Override // N.f
    public int b() {
        return this.f6234c;
    }

    @Override // N.f
    public int c() {
        return this.f6237f;
    }

    @Override // N.f
    public Size d() {
        return this.f6236e;
    }

    @Override // N.f
    public int e() {
        return this.f6233b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f6232a.equals(fVar.f()) && this.f6233b == fVar.e() && this.f6234c == fVar.b() && this.f6235d.equals(fVar.a()) && this.f6236e.equals(fVar.d()) && this.f6237f == fVar.c() && this.f6238g == fVar.g() && this.f6239h == fVar.k();
    }

    @Override // N.f
    UUID f() {
        return this.f6232a;
    }

    @Override // N.f
    public boolean g() {
        return this.f6238g;
    }

    public int hashCode() {
        return ((((((((((((((this.f6232a.hashCode() ^ 1000003) * 1000003) ^ this.f6233b) * 1000003) ^ this.f6234c) * 1000003) ^ this.f6235d.hashCode()) * 1000003) ^ this.f6236e.hashCode()) * 1000003) ^ this.f6237f) * 1000003) ^ (this.f6238g ? 1231 : 1237)) * 1000003) ^ (this.f6239h ? 1231 : 1237);
    }

    @Override // N.f
    public boolean k() {
        return this.f6239h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f6232a + ", getTargets=" + this.f6233b + ", getFormat=" + this.f6234c + ", getCropRect=" + this.f6235d + ", getSize=" + this.f6236e + ", getRotationDegrees=" + this.f6237f + ", isMirroring=" + this.f6238g + ", shouldRespectInputCropRect=" + this.f6239h + "}";
    }
}
