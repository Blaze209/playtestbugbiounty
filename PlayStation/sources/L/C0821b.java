package L;

import A.InterfaceC0652z;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: L.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: classes.dex */
final class C0821b<T> extends B<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f5298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D.g f5299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f5301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f5302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f5304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0652z f5305h;

    C0821b(T t10, D.g gVar, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC0652z interfaceC0652z) {
        if (t10 == null) {
            throw new NullPointerException("Null data");
        }
        this.f5298a = t10;
        this.f5299b = gVar;
        this.f5300c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f5301d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f5302e = rect;
        this.f5303f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f5304g = matrix;
        if (interfaceC0652z == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f5305h = interfaceC0652z;
    }

    @Override // L.B
    public InterfaceC0652z a() {
        return this.f5305h;
    }

    @Override // L.B
    public Rect b() {
        return this.f5302e;
    }

    @Override // L.B
    public T c() {
        return this.f5298a;
    }

    @Override // L.B
    public D.g d() {
        return this.f5299b;
    }

    @Override // L.B
    public int e() {
        return this.f5300c;
    }

    public boolean equals(Object obj) {
        D.g gVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return this.f5298a.equals(b10.c()) && ((gVar = this.f5299b) != null ? gVar.equals(b10.d()) : b10.d() == null) && this.f5300c == b10.e() && this.f5301d.equals(b10.h()) && this.f5302e.equals(b10.b()) && this.f5303f == b10.f() && this.f5304g.equals(b10.g()) && this.f5305h.equals(b10.a());
    }

    @Override // L.B
    public int f() {
        return this.f5303f;
    }

    @Override // L.B
    public Matrix g() {
        return this.f5304g;
    }

    @Override // L.B
    public Size h() {
        return this.f5301d;
    }

    public int hashCode() {
        int iHashCode = (this.f5298a.hashCode() ^ 1000003) * 1000003;
        D.g gVar = this.f5299b;
        return ((((((((((((iHashCode ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003) ^ this.f5300c) * 1000003) ^ this.f5301d.hashCode()) * 1000003) ^ this.f5302e.hashCode()) * 1000003) ^ this.f5303f) * 1000003) ^ this.f5304g.hashCode()) * 1000003) ^ this.f5305h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f5298a + ", exif=" + this.f5299b + ", format=" + this.f5300c + ", size=" + this.f5301d + ", cropRect=" + this.f5302e + ", rotationDegrees=" + this.f5303f + ", sensorToBufferTransform=" + this.f5304g + ", cameraCaptureResult=" + this.f5305h + "}";
    }
}
