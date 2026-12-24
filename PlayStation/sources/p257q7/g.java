package p257q7;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes2.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f45096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f45097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f45098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f45100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<l> f45101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f45102g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f45103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f45104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f45105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f45106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f45107e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<l> f45108f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f45109g;

        b() {
        }

        @Override // q7.m.a
        public m a() {
            String str = "";
            if (this.f45103a == null) {
                str = " requestTimeMs";
            }
            if (this.f45104b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f45103a.longValue(), this.f45104b.longValue(), this.f45105c, this.f45106d, this.f45107e, this.f45108f, this.f45109g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // q7.m.a
        public m.a b(k kVar) {
            this.f45105c = kVar;
            return this;
        }

        @Override // q7.m.a
        public m.a c(List<l> list) {
            this.f45108f = list;
            return this;
        }

        @Override // q7.m.a
        m.a d(Integer num) {
            this.f45106d = num;
            return this;
        }

        @Override // q7.m.a
        m.a e(String str) {
            this.f45107e = str;
            return this;
        }

        @Override // q7.m.a
        public m.a f(p pVar) {
            this.f45109g = pVar;
            return this;
        }

        @Override // q7.m.a
        public m.a g(long j10) {
            this.f45103a = Long.valueOf(j10);
            return this;
        }

        @Override // q7.m.a
        public m.a h(long j10) {
            this.f45104b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p257q7.m
    public k b() {
        return this.f45098c;
    }

    @Override // p257q7.m
    public List<l> c() {
        return this.f45101f;
    }

    @Override // p257q7.m
    public Integer d() {
        return this.f45099d;
    }

    @Override // p257q7.m
    public String e() {
        return this.f45100e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f45096a == mVar.g() && this.f45097b == mVar.h() && ((kVar = this.f45098c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f45099d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f45100e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f45101f) != null ? list.equals(mVar.c()) : mVar.c() == null)) {
            p pVar = this.f45102g;
            if (pVar == null) {
                if (mVar.f() == null) {
                    return true;
                }
            } else if (pVar.equals(mVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p257q7.m
    public p f() {
        return this.f45102g;
    }

    @Override // p257q7.m
    public long g() {
        return this.f45096a;
    }

    @Override // p257q7.m
    public long h() {
        return this.f45097b;
    }

    public int hashCode() {
        long j10 = this.f45096a;
        long j11 = this.f45097b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        k kVar = this.f45098c;
        int iHashCode = (i10 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f45099d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f45100e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f45101f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f45102g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f45096a + ", requestUptimeMs=" + this.f45097b + ", clientInfo=" + this.f45098c + ", logSource=" + this.f45099d + ", logSourceName=" + this.f45100e + ", logEvents=" + this.f45101f + ", qosTier=" + this.f45102g + "}";
    }

    private g(long j10, long j11, k kVar, Integer num, String str, List<l> list, p pVar) {
        this.f45096a = j10;
        this.f45097b = j11;
        this.f45098c = kVar;
        this.f45099d = num;
        this.f45100e = str;
        this.f45101f = list;
        this.f45102g = pVar;
    }
}
