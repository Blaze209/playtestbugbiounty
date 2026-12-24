package A;

/* JADX INFO: renamed from: A.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_VideoProfileProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class C0615g extends InterfaceC0628m0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f207j;

    C0615g(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f198a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f199b = str;
        this.f200c = i11;
        this.f201d = i12;
        this.f202e = i13;
        this.f203f = i14;
        this.f204g = i15;
        this.f205h = i16;
        this.f206i = i17;
        this.f207j = i18;
    }

    @Override // A.InterfaceC0628m0.c
    public int b() {
        return this.f205h;
    }

    @Override // A.InterfaceC0628m0.c
    public int c() {
        return this.f200c;
    }

    @Override // A.InterfaceC0628m0.c
    public int d() {
        return this.f206i;
    }

    @Override // A.InterfaceC0628m0.c
    public int e() {
        return this.f198a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC0628m0.c)) {
            return false;
        }
        InterfaceC0628m0.c cVar = (InterfaceC0628m0.c) obj;
        return this.f198a == cVar.e() && this.f199b.equals(cVar.i()) && this.f200c == cVar.c() && this.f201d == cVar.f() && this.f202e == cVar.k() && this.f203f == cVar.h() && this.f204g == cVar.j() && this.f205h == cVar.b() && this.f206i == cVar.d() && this.f207j == cVar.g();
    }

    @Override // A.InterfaceC0628m0.c
    public int f() {
        return this.f201d;
    }

    @Override // A.InterfaceC0628m0.c
    public int g() {
        return this.f207j;
    }

    @Override // A.InterfaceC0628m0.c
    public int h() {
        return this.f203f;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f198a ^ 1000003) * 1000003) ^ this.f199b.hashCode()) * 1000003) ^ this.f200c) * 1000003) ^ this.f201d) * 1000003) ^ this.f202e) * 1000003) ^ this.f203f) * 1000003) ^ this.f204g) * 1000003) ^ this.f205h) * 1000003) ^ this.f206i) * 1000003) ^ this.f207j;
    }

    @Override // A.InterfaceC0628m0.c
    public String i() {
        return this.f199b;
    }

    @Override // A.InterfaceC0628m0.c
    public int j() {
        return this.f204g;
    }

    @Override // A.InterfaceC0628m0.c
    public int k() {
        return this.f202e;
    }

    public String toString() {
        return "VideoProfileProxy{codec=" + this.f198a + ", mediaType=" + this.f199b + ", bitrate=" + this.f200c + ", frameRate=" + this.f201d + ", width=" + this.f202e + ", height=" + this.f203f + ", profile=" + this.f204g + ", bitDepth=" + this.f205h + ", chromaSubsampling=" + this.f206i + ", hdrFormat=" + this.f207j + "}";
    }
}
