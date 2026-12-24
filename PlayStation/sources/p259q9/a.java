package p259q9;

/* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f45199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f45200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f45201e;

    /* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f45203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f45204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f45205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f45206e;

        b() {
        }

        @Override // q9.d.a
        public d a() {
            return new a(this.f45202a, this.f45203b, this.f45204c, this.f45205d, this.f45206e);
        }

        @Override // q9.d.a
        public d.a b(f fVar) {
            this.f45205d = fVar;
            return this;
        }

        @Override // q9.d.a
        public d.a c(String str) {
            this.f45203b = str;
            return this;
        }

        @Override // q9.d.a
        public d.a d(String str) {
            this.f45204c = str;
            return this;
        }

        @Override // q9.d.a
        public d.a e(d.b bVar) {
            this.f45206e = bVar;
            return this;
        }

        @Override // q9.d.a
        public d.a f(String str) {
            this.f45202a = str;
            return this;
        }
    }

    @Override // p259q9.d
    public f b() {
        return this.f45200d;
    }

    @Override // p259q9.d
    public String c() {
        return this.f45198b;
    }

    @Override // p259q9.d
    public String d() {
        return this.f45199c;
    }

    @Override // p259q9.d
    public d.b e() {
        return this.f45201e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f45197a;
        if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
            String str2 = this.f45198b;
            if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                String str3 = this.f45199c;
                if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                    f fVar = this.f45200d;
                    if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                        d.b bVar = this.f45201e;
                        if (bVar == null) {
                            if (dVar.e() == null) {
                                return true;
                            }
                        } else if (bVar.equals(dVar.e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p259q9.d
    public String f() {
        return this.f45197a;
    }

    public int hashCode() {
        String str = this.f45197a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f45198b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f45199c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f45200d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f45201e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f45197a + ", fid=" + this.f45198b + ", refreshToken=" + this.f45199c + ", authToken=" + this.f45200d + ", responseCode=" + this.f45201e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f45197a = str;
        this.f45198b = str2;
        this.f45199c = str3;
        this.f45200d = fVar;
        this.f45201e = bVar;
    }
}
