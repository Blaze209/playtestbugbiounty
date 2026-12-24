package p244p9;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f43234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f43235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f43236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f43237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f43238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f43239h;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f43240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f43241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f43242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f43243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f43244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f43245f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f43246g;

        @Override // p9.d.a
        public d a() {
            String str = "";
            if (this.f43241b == null) {
                str = " registrationStatus";
            }
            if (this.f43244e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f43245f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f43240a, this.f43241b, this.f43242c, this.f43243d, this.f43244e.longValue(), this.f43245f.longValue(), this.f43246g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p9.d.a
        public d.a b(String str) {
            this.f43242c = str;
            return this;
        }

        @Override // p9.d.a
        public d.a c(long j10) {
            this.f43244e = Long.valueOf(j10);
            return this;
        }

        @Override // p9.d.a
        public d.a d(String str) {
            this.f43240a = str;
            return this;
        }

        @Override // p9.d.a
        public d.a e(String str) {
            this.f43246g = str;
            return this;
        }

        @Override // p9.d.a
        public d.a f(String str) {
            this.f43243d = str;
            return this;
        }

        @Override // p9.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f43241b = aVar;
            return this;
        }

        @Override // p9.d.a
        public d.a h(long j10) {
            this.f43245f = Long.valueOf(j10);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f43240a = dVar.d();
            this.f43241b = dVar.g();
            this.f43242c = dVar.b();
            this.f43243d = dVar.f();
            this.f43244e = Long.valueOf(dVar.c());
            this.f43245f = Long.valueOf(dVar.h());
            this.f43246g = dVar.e();
        }
    }

    @Override // p244p9.d
    public String b() {
        return this.f43235d;
    }

    @Override // p244p9.d
    public long c() {
        return this.f43237f;
    }

    @Override // p244p9.d
    public String d() {
        return this.f43233b;
    }

    @Override // p244p9.d
    public String e() {
        return this.f43239h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f43233b;
        if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
            if (this.f43234c.equals(dVar.g()) && ((str = this.f43235d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f43236e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f43237f == dVar.c() && this.f43238g == dVar.h()) {
                String str4 = this.f43239h;
                if (str4 == null) {
                    if (dVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p244p9.d
    public String f() {
        return this.f43236e;
    }

    @Override // p244p9.d
    public c.a g() {
        return this.f43234c;
    }

    @Override // p244p9.d
    public long h() {
        return this.f43238g;
    }

    public int hashCode() {
        String str = this.f43233b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f43234c.hashCode()) * 1000003;
        String str2 = this.f43235d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f43236e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f43237f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f43238g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f43239h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p244p9.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f43233b + ", registrationStatus=" + this.f43234c + ", authToken=" + this.f43235d + ", refreshToken=" + this.f43236e + ", expiresInSecs=" + this.f43237f + ", tokenCreationEpochInSecs=" + this.f43238g + ", fisError=" + this.f43239h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f43233b = str;
        this.f43234c = aVar;
        this.f43235d = str2;
        this.f43236e = str3;
        this.f43237f = j10;
        this.f43238g = j11;
        this.f43239h = str4;
    }
}
