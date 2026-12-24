package A;

import java.util.List;

/* JADX INFO: renamed from: A.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_ImmutableEncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class C0613f extends InterfaceC0628m0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<InterfaceC0628m0.a> f193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<InterfaceC0628m0.c> f194d;

    C0613f(int i10, int i11, List<InterfaceC0628m0.a> list, List<InterfaceC0628m0.c> list2) {
        this.f191a = i10;
        this.f192b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f193c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f194d = list2;
    }

    @Override // A.InterfaceC0628m0
    public int a() {
        return this.f191a;
    }

    @Override // A.InterfaceC0628m0
    public int b() {
        return this.f192b;
    }

    @Override // A.InterfaceC0628m0
    public List<InterfaceC0628m0.a> c() {
        return this.f193c;
    }

    @Override // A.InterfaceC0628m0
    public List<InterfaceC0628m0.c> d() {
        return this.f194d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC0628m0.b)) {
            return false;
        }
        InterfaceC0628m0.b bVar = (InterfaceC0628m0.b) obj;
        return this.f191a == bVar.a() && this.f192b == bVar.b() && this.f193c.equals(bVar.c()) && this.f194d.equals(bVar.d());
    }

    public int hashCode() {
        return ((((((this.f191a ^ 1000003) * 1000003) ^ this.f192b) * 1000003) ^ this.f193c.hashCode()) * 1000003) ^ this.f194d.hashCode();
    }

    public String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.f191a + ", recommendedFileFormat=" + this.f192b + ", audioProfiles=" + this.f193c + ", videoProfiles=" + this.f194d + "}";
    }
}
