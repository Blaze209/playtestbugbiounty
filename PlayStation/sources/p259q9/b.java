package p259q9;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f45208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f45209c;

    /* JADX INFO: renamed from: q9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    static final class C0501b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f45211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f45212c;

        C0501b() {
        }

        @Override // q9.f.a
        public f a() {
            String str = "";
            if (this.f45211b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f45210a, this.f45211b.longValue(), this.f45212c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // q9.f.a
        public f.a b(f.b bVar) {
            this.f45212c = bVar;
            return this;
        }

        @Override // q9.f.a
        public f.a c(String str) {
            this.f45210a = str;
            return this;
        }

        @Override // q9.f.a
        public f.a d(long j10) {
            this.f45211b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p259q9.f
    public f.b b() {
        return this.f45209c;
    }

    @Override // p259q9.f
    public String c() {
        return this.f45207a;
    }

    @Override // p259q9.f
    public long d() {
        return this.f45208b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f45207a;
        if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
            if (this.f45208b == fVar.d()) {
                f.b bVar = this.f45209c;
                if (bVar == null) {
                    if (fVar.b() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f45207a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f45208b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        f.b bVar = this.f45209c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f45207a + ", tokenExpirationTimestamp=" + this.f45208b + ", responseCode=" + this.f45209c + "}";
    }

    private b(String str, long j10, f.b bVar) {
        this.f45207a = str;
        this.f45208b = j10;
        this.f45209c = bVar;
    }
}
