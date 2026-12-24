package A;

/* JADX INFO: renamed from: A.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_AudioProfileProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class C0611e extends InterfaceC0628m0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f188f;

    C0611e(int i10, String str, int i11, int i12, int i13, int i14) {
        this.f183a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f184b = str;
        this.f185c = i11;
        this.f186d = i12;
        this.f187e = i13;
        this.f188f = i14;
    }

    @Override // A.InterfaceC0628m0.a
    public int b() {
        return this.f185c;
    }

    @Override // A.InterfaceC0628m0.a
    public int c() {
        return this.f187e;
    }

    @Override // A.InterfaceC0628m0.a
    public int d() {
        return this.f183a;
    }

    @Override // A.InterfaceC0628m0.a
    public String e() {
        return this.f184b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC0628m0.a)) {
            return false;
        }
        InterfaceC0628m0.a aVar = (InterfaceC0628m0.a) obj;
        return this.f183a == aVar.d() && this.f184b.equals(aVar.e()) && this.f185c == aVar.b() && this.f186d == aVar.g() && this.f187e == aVar.c() && this.f188f == aVar.f();
    }

    @Override // A.InterfaceC0628m0.a
    public int f() {
        return this.f188f;
    }

    @Override // A.InterfaceC0628m0.a
    public int g() {
        return this.f186d;
    }

    public int hashCode() {
        return ((((((((((this.f183a ^ 1000003) * 1000003) ^ this.f184b.hashCode()) * 1000003) ^ this.f185c) * 1000003) ^ this.f186d) * 1000003) ^ this.f187e) * 1000003) ^ this.f188f;
    }

    public String toString() {
        return "AudioProfileProxy{codec=" + this.f183a + ", mediaType=" + this.f184b + ", bitrate=" + this.f185c + ", sampleRate=" + this.f186d + ", channels=" + this.f187e + ", profile=" + this.f188f + "}";
    }
}
