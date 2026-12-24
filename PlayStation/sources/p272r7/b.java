package p272r7;

import java.util.Map;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f45638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f45639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f45640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f45641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f45642f;

    /* JADX INFO: renamed from: r7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class C0506b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f45644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f45645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f45646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f45647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, String> f45648f;

        C0506b() {
        }

        @Override // r7.i.a
        public i d() {
            String str = "";
            if (this.f45643a == null) {
                str = " transportName";
            }
            if (this.f45645c == null) {
                str = str + " encodedPayload";
            }
            if (this.f45646d == null) {
                str = str + " eventMillis";
            }
            if (this.f45647e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f45648f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f45643a, this.f45644b, this.f45645c, this.f45646d.longValue(), this.f45647e.longValue(), this.f45648f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // r7.i.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f45648f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // r7.i.a
        protected i.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f45648f = map;
            return this;
        }

        @Override // r7.i.a
        public i.a g(Integer num) {
            this.f45644b = num;
            return this;
        }

        @Override // r7.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f45645c = hVar;
            return this;
        }

        @Override // r7.i.a
        public i.a i(long j10) {
            this.f45646d = Long.valueOf(j10);
            return this;
        }

        @Override // r7.i.a
        public i.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f45643a = str;
            return this;
        }

        @Override // r7.i.a
        public i.a k(long j10) {
            this.f45647e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p272r7.i
    protected Map<String, String> c() {
        return this.f45642f;
    }

    @Override // p272r7.i
    public Integer d() {
        return this.f45638b;
    }

    @Override // p272r7.i
    public h e() {
        return this.f45639c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f45637a.equals(iVar.j()) && ((num = this.f45638b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f45639c.equals(iVar.e()) && this.f45640d == iVar.f() && this.f45641e == iVar.k() && this.f45642f.equals(iVar.c());
    }

    @Override // p272r7.i
    public long f() {
        return this.f45640d;
    }

    public int hashCode() {
        int iHashCode = (this.f45637a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f45638b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f45639c.hashCode()) * 1000003;
        long j10 = this.f45640d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f45641e;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f45642f.hashCode();
    }

    @Override // p272r7.i
    public String j() {
        return this.f45637a;
    }

    @Override // p272r7.i
    public long k() {
        return this.f45641e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f45637a + ", code=" + this.f45638b + ", encodedPayload=" + this.f45639c + ", eventMillis=" + this.f45640d + ", uptimeMillis=" + this.f45641e + ", autoMetadata=" + this.f45642f + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map<String, String> map) {
        this.f45637a = str;
        this.f45638b = num;
        this.f45639c = hVar;
        this.f45640d = j10;
        this.f45641e = j11;
        this.f45642f = map;
    }
}
