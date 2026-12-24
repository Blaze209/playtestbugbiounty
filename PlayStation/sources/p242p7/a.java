package p242p7;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes2.dex */
final class a<T> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f42459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f42460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f42461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f42462d;

    a(Integer num, T t10, e eVar, f fVar) {
        this.f42459a = num;
        if (t10 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f42460b = t10;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f42461c = eVar;
        this.f42462d = fVar;
    }

    @Override // p242p7.d
    public Integer a() {
        return this.f42459a;
    }

    @Override // p242p7.d
    public T b() {
        return this.f42460b;
    }

    @Override // p242p7.d
    public e c() {
        return this.f42461c;
    }

    @Override // p242p7.d
    public f d() {
        return this.f42462d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Integer num = this.f42459a;
        if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
            if (this.f42460b.equals(dVar.b()) && this.f42461c.equals(dVar.c())) {
                f fVar = this.f42462d;
                if (fVar == null) {
                    if (dVar.d() == null) {
                        return true;
                    }
                } else if (fVar.equals(dVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f42459a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f42460b.hashCode()) * 1000003) ^ this.f42461c.hashCode()) * 1000003;
        f fVar = this.f42462d;
        return iHashCode ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f42459a + ", payload=" + this.f42460b + ", priority=" + this.f42461c + ", productData=" + this.f42462d + "}";
    }
}
