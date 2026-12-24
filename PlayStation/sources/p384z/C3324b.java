package p384z;

import L.C0839u;
import android.util.Size;
import java.util.List;
import p354x.InterfaceC3230d0;

/* JADX INFO: renamed from: z.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class C3324b extends C3345x.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Size f50284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f50285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<Integer> f50286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f50287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC3230d0 f50288j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Size f50289k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f50290l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0839u<V> f50291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C0839u<b0.a> f50292n;

    C3324b(Size size, int i10, List<Integer> list, boolean z10, InterfaceC3230d0 interfaceC3230d0, Size size2, int i11, C0839u<V> c0839u, C0839u<b0.a> c0839u2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f50284f = size;
        this.f50285g = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f50286h = list;
        this.f50287i = z10;
        this.f50288j = interfaceC3230d0;
        this.f50289k = size2;
        this.f50290l = i11;
        if (c0839u == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f50291m = c0839u;
        if (c0839u2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f50292n = c0839u2;
    }

    @Override // p384z.C3345x.c
    C0839u<b0.a> b() {
        return this.f50292n;
    }

    @Override // p384z.C3345x.c
    InterfaceC3230d0 c() {
        return this.f50288j;
    }

    @Override // p384z.C3345x.c
    int d() {
        return this.f50285g;
    }

    @Override // p384z.C3345x.c
    List<Integer> e() {
        return this.f50286h;
    }

    public boolean equals(Object obj) {
        InterfaceC3230d0 interfaceC3230d0;
        Size size;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3345x.c)) {
            return false;
        }
        C3345x.c cVar = (C3345x.c) obj;
        return this.f50284f.equals(cVar.l()) && this.f50285g == cVar.d() && this.f50286h.equals(cVar.e()) && this.f50287i == cVar.n() && ((interfaceC3230d0 = this.f50288j) != null ? interfaceC3230d0.equals(cVar.c()) : cVar.c() == null) && ((size = this.f50289k) != null ? size.equals(cVar.g()) : cVar.g() == null) && this.f50290l == cVar.f() && this.f50291m.equals(cVar.i()) && this.f50292n.equals(cVar.b());
    }

    @Override // p384z.C3345x.c
    int f() {
        return this.f50290l;
    }

    @Override // p384z.C3345x.c
    Size g() {
        return this.f50289k;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f50284f.hashCode() ^ 1000003) * 1000003) ^ this.f50285g) * 1000003) ^ this.f50286h.hashCode()) * 1000003) ^ (this.f50287i ? 1231 : 1237)) * 1000003;
        InterfaceC3230d0 interfaceC3230d0 = this.f50288j;
        int iHashCode2 = (iHashCode ^ (interfaceC3230d0 == null ? 0 : interfaceC3230d0.hashCode())) * 1000003;
        Size size = this.f50289k;
        return ((((((iHashCode2 ^ (size != null ? size.hashCode() : 0)) * 1000003) ^ this.f50290l) * 1000003) ^ this.f50291m.hashCode()) * 1000003) ^ this.f50292n.hashCode();
    }

    @Override // p384z.C3345x.c
    C0839u<V> i() {
        return this.f50291m;
    }

    @Override // p384z.C3345x.c
    Size l() {
        return this.f50284f;
    }

    @Override // p384z.C3345x.c
    boolean n() {
        return this.f50287i;
    }

    public String toString() {
        return "In{size=" + this.f50284f + ", inputFormat=" + this.f50285g + ", outputFormats=" + this.f50286h + ", virtualCamera=" + this.f50287i + ", imageReaderProxyProvider=" + this.f50288j + ", postviewSize=" + this.f50289k + ", postviewImageFormat=" + this.f50290l + ", requestEdge=" + this.f50291m + ", errorEdge=" + this.f50292n + "}";
    }
}
