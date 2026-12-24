package W;

import A.InterfaceC0628m0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_VideoValidatedEncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<InterfaceC0628m0.a> f10168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<InterfaceC0628m0.c> f10169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0628m0.a f10170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0628m0.c f10171f;

    a(int i10, int i11, List<InterfaceC0628m0.a> list, List<InterfaceC0628m0.c> list2, InterfaceC0628m0.a aVar, InterfaceC0628m0.c cVar) {
        this.f10166a = i10;
        this.f10167b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f10168c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f10169d = list2;
        this.f10170e = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f10171f = cVar;
    }

    @Override // A.InterfaceC0628m0
    public int a() {
        return this.f10166a;
    }

    @Override // A.InterfaceC0628m0
    public int b() {
        return this.f10167b;
    }

    @Override // A.InterfaceC0628m0
    public List<InterfaceC0628m0.a> c() {
        return this.f10168c;
    }

    @Override // A.InterfaceC0628m0
    public List<InterfaceC0628m0.c> d() {
        return this.f10169d;
    }

    public boolean equals(Object obj) {
        InterfaceC0628m0.a aVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f10166a == iVar.a() && this.f10167b == iVar.b() && this.f10168c.equals(iVar.c()) && this.f10169d.equals(iVar.d()) && ((aVar = this.f10170e) != null ? aVar.equals(iVar.j()) : iVar.j() == null) && this.f10171f.equals(iVar.k());
    }

    public int hashCode() {
        int iHashCode = (((((((this.f10166a ^ 1000003) * 1000003) ^ this.f10167b) * 1000003) ^ this.f10168c.hashCode()) * 1000003) ^ this.f10169d.hashCode()) * 1000003;
        InterfaceC0628m0.a aVar = this.f10170e;
        return ((iHashCode ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003) ^ this.f10171f.hashCode();
    }

    @Override // W.i
    public InterfaceC0628m0.a j() {
        return this.f10170e;
    }

    @Override // W.i
    public InterfaceC0628m0.c k() {
        return this.f10171f;
    }

    public String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.f10166a + ", recommendedFileFormat=" + this.f10167b + ", audioProfiles=" + this.f10168c + ", videoProfiles=" + this.f10169d + ", defaultAudioProfile=" + this.f10170e + ", defaultVideoProfile=" + this.f10171f + "}";
    }
}
