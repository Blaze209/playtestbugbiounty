package A;

/* JADX INFO: renamed from: A.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Config_Option.java */
/* JADX INFO: loaded from: classes.dex */
final class C0609d<T> extends Z.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f167c;

    C0609d(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f165a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f166b = cls;
        this.f167c = obj;
    }

    @Override // A.Z.a
    public String c() {
        return this.f165a;
    }

    @Override // A.Z.a
    public Object d() {
        return this.f167c;
    }

    @Override // A.Z.a
    public Class<T> e() {
        return this.f166b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Z.a)) {
            return false;
        }
        Z.a aVar = (Z.a) obj;
        if (this.f165a.equals(aVar.c()) && this.f166b.equals(aVar.e())) {
            Object obj2 = this.f167c;
            if (obj2 == null) {
                if (aVar.d() == null) {
                    return true;
                }
            } else if (obj2.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f165a.hashCode() ^ 1000003) * 1000003) ^ this.f166b.hashCode()) * 1000003;
        Object obj = this.f167c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f165a + ", valueClass=" + this.f166b + ", token=" + this.f167c + "}";
    }
}
