package com.google.firebase.installations;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28615c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f28617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f28618c;

        b() {
        }

        @Override // com.google.firebase.installations.g.a
        public g a() {
            String str = "";
            if (this.f28616a == null) {
                str = " token";
            }
            if (this.f28617b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f28618c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f28616a, this.f28617b.longValue(), this.f28618c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.g.a
        public g.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f28616a = str;
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a c(long j10) {
            this.f28618c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a d(long j10) {
            this.f28617b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.firebase.installations.g
    public String b() {
        return this.f28613a;
    }

    @Override // com.google.firebase.installations.g
    public long c() {
        return this.f28615c;
    }

    @Override // com.google.firebase.installations.g
    public long d() {
        return this.f28614b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f28613a.equals(gVar.b()) && this.f28614b == gVar.d() && this.f28615c == gVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f28613a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f28614b;
        long j11 = this.f28615c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f28613a + ", tokenExpirationTimestamp=" + this.f28614b + ", tokenCreationTimestamp=" + this.f28615c + "}";
    }

    private a(String str, long j10, long j11) {
        this.f28613a = str;
        this.f28614b = j10;
        this.f28615c = j11;
    }
}
