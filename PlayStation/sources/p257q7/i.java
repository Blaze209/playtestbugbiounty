package p257q7;

/* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f45111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f45112b;

    /* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f45113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f45114b;

        b() {
        }

        @Override // q7.o.a
        public o a() {
            return new i(this.f45113a, this.f45114b);
        }

        @Override // q7.o.a
        public o.a b(o.b bVar) {
            this.f45114b = bVar;
            return this;
        }

        @Override // q7.o.a
        public o.a c(o.c cVar) {
            this.f45113a = cVar;
            return this;
        }
    }

    @Override // p257q7.o
    public o.b b() {
        return this.f45112b;
    }

    @Override // p257q7.o
    public o.c c() {
        return this.f45111a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.c cVar = this.f45111a;
        if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
            o.b bVar = this.f45112b;
            if (bVar == null) {
                if (oVar.b() == null) {
                    return true;
                }
            } else if (bVar.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f45111a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f45112b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f45111a + ", mobileSubtype=" + this.f45112b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f45111a = cVar;
        this.f45112b = bVar;
    }
}
