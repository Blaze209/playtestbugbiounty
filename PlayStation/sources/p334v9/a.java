package p334v9;

/* JADX INFO: compiled from: AutoValue_LibraryVersion.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47844b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f47843a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f47844b = str2;
    }

    @Override // p334v9.f
    public String b() {
        return this.f47843a;
    }

    @Override // p334v9.f
    public String c() {
        return this.f47844b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f47843a.equals(fVar.b()) && this.f47844b.equals(fVar.c());
    }

    public int hashCode() {
        return ((this.f47843a.hashCode() ^ 1000003) * 1000003) ^ this.f47844b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f47843a + ", version=" + this.f47844b + "}";
    }
}
