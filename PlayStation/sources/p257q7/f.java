package p257q7;

import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: classes2.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f45082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f45083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f45084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f45085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f45086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f45087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f45088g;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f45089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f45090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f45091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f45092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f45093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f45094f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f45095g;

        b() {
        }

        @Override // q7.l.a
        public l a() {
            String str = "";
            if (this.f45089a == null) {
                str = " eventTimeMs";
            }
            if (this.f45091c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f45094f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f45089a.longValue(), this.f45090b, this.f45091c.longValue(), this.f45092d, this.f45093e, this.f45094f.longValue(), this.f45095g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // q7.l.a
        public l.a b(Integer num) {
            this.f45090b = num;
            return this;
        }

        @Override // q7.l.a
        public l.a c(long j10) {
            this.f45089a = Long.valueOf(j10);
            return this;
        }

        @Override // q7.l.a
        public l.a d(long j10) {
            this.f45091c = Long.valueOf(j10);
            return this;
        }

        @Override // q7.l.a
        public l.a e(o oVar) {
            this.f45095g = oVar;
            return this;
        }

        @Override // q7.l.a
        l.a f(byte[] bArr) {
            this.f45092d = bArr;
            return this;
        }

        @Override // q7.l.a
        l.a g(String str) {
            this.f45093e = str;
            return this;
        }

        @Override // q7.l.a
        public l.a h(long j10) {
            this.f45094f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p257q7.l
    public Integer b() {
        return this.f45083b;
    }

    @Override // p257q7.l
    public long c() {
        return this.f45082a;
    }

    @Override // p257q7.l
    public long d() {
        return this.f45084c;
    }

    @Override // p257q7.l
    public o e() {
        return this.f45088g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f45082a == lVar.c() && ((num = this.f45083b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f45084c == lVar.d()) {
            if (Arrays.equals(this.f45085d, lVar instanceof f ? ((f) lVar).f45085d : lVar.f()) && ((str = this.f45086e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f45087f == lVar.h()) {
                o oVar = this.f45088g;
                if (oVar == null) {
                    if (lVar.e() == null) {
                        return true;
                    }
                } else if (oVar.equals(lVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p257q7.l
    public byte[] f() {
        return this.f45085d;
    }

    @Override // p257q7.l
    public String g() {
        return this.f45086e;
    }

    @Override // p257q7.l
    public long h() {
        return this.f45087f;
    }

    public int hashCode() {
        long j10 = this.f45082a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f45083b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f45084c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f45085d)) * 1000003;
        String str = this.f45086e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f45087f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f45088g;
        return i11 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f45082a + ", eventCode=" + this.f45083b + ", eventUptimeMs=" + this.f45084c + ", sourceExtension=" + Arrays.toString(this.f45085d) + ", sourceExtensionJsonProto3=" + this.f45086e + ", timezoneOffsetSeconds=" + this.f45087f + ", networkConnectionInfo=" + this.f45088g + "}";
    }

    private f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, o oVar) {
        this.f45082a = j10;
        this.f45083b = num;
        this.f45084c = j11;
        this.f45085d = bArr;
        this.f45086e = str;
        this.f45087f = j12;
        this.f45088g = oVar;
    }
}
