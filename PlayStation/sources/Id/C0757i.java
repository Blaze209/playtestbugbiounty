package Id;

import Vc.i0;

/* JADX INFO: renamed from: Id.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0757i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p278rd.c f4025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p248pd.c f4026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p278rd.a f4027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i0 f4028d;

    public C0757i(p278rd.c nameResolver, p248pd.c classProto, p278rd.a metadataVersion, i0 sourceElement) {
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(classProto, "classProto");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(sourceElement, "sourceElement");
        this.f4025a = nameResolver;
        this.f4026b = classProto;
        this.f4027c = metadataVersion;
        this.f4028d = sourceElement;
    }

    public final p278rd.c a() {
        return this.f4025a;
    }

    public final p248pd.c b() {
        return this.f4026b;
    }

    public final p278rd.a c() {
        return this.f4027c;
    }

    public final i0 d() {
        return this.f4028d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0757i)) {
            return false;
        }
        C0757i c0757i = (C0757i) obj;
        return kotlin.jvm.internal.l.c(this.f4025a, c0757i.f4025a) && kotlin.jvm.internal.l.c(this.f4026b, c0757i.f4026b) && kotlin.jvm.internal.l.c(this.f4027c, c0757i.f4027c) && kotlin.jvm.internal.l.c(this.f4028d, c0757i.f4028d);
    }

    public int hashCode() {
        return (((((this.f4025a.hashCode() * 31) + this.f4026b.hashCode()) * 31) + this.f4027c.hashCode()) * 31) + this.f4028d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f4025a + ", classProto=" + this.f4026b + ", metadataVersion=" + this.f4027c + ", sourceElement=" + this.f4028d + ')';
    }
}
