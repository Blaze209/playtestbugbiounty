package p257q7;

/* JADX INFO: compiled from: AutoValue_ClientInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f45078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p257q7.a f45079b;

    /* JADX INFO: compiled from: AutoValue_ClientInfo.java */
    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f45080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p257q7.a f45081b;

        b() {
        }

        @Override // q7.k.a
        public k a() {
            return new e(this.f45080a, this.f45081b);
        }

        @Override // q7.k.a
        public k.a b(p257q7.a aVar) {
            this.f45081b = aVar;
            return this;
        }

        @Override // q7.k.a
        public k.a c(k.b bVar) {
            this.f45080a = bVar;
            return this;
        }
    }

    @Override // p257q7.k
    public p257q7.a b() {
        return this.f45079b;
    }

    @Override // p257q7.k
    public k.b c() {
        return this.f45078a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        k.b bVar = this.f45078a;
        if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
            p257q7.a aVar = this.f45079b;
            if (aVar == null) {
                if (kVar.b() == null) {
                    return true;
                }
            } else if (aVar.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f45078a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        p257q7.a aVar = this.f45079b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f45078a + ", androidClientInfo=" + this.f45079b + "}";
    }

    private e(k.b bVar, p257q7.a aVar) {
        this.f45078a = bVar;
        this.f45079b = aVar;
    }
}
