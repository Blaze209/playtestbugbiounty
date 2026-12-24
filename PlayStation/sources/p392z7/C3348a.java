package p392z7;

/* JADX INFO: renamed from: z7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes2.dex */
final class C3348a extends AbstractC3352e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f50721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f50724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f50725f;

    /* JADX INFO: renamed from: z7.a$b */
    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends AbstractC3352e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f50726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f50727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f50728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f50729d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f50730e;

        b() {
        }

        @Override // p392z7.AbstractC3352e.a
        AbstractC3352e a() {
            String str = "";
            if (this.f50726a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f50727b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f50728c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f50729d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f50730e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C3348a(this.f50726a.longValue(), this.f50727b.intValue(), this.f50728c.intValue(), this.f50729d.longValue(), this.f50730e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p392z7.AbstractC3352e.a
        AbstractC3352e.a b(int i10) {
            this.f50728c = Integer.valueOf(i10);
            return this;
        }

        @Override // p392z7.AbstractC3352e.a
        AbstractC3352e.a c(long j10) {
            this.f50729d = Long.valueOf(j10);
            return this;
        }

        @Override // p392z7.AbstractC3352e.a
        AbstractC3352e.a d(int i10) {
            this.f50727b = Integer.valueOf(i10);
            return this;
        }

        @Override // p392z7.AbstractC3352e.a
        AbstractC3352e.a e(int i10) {
            this.f50730e = Integer.valueOf(i10);
            return this;
        }

        @Override // p392z7.AbstractC3352e.a
        AbstractC3352e.a f(long j10) {
            this.f50726a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p392z7.AbstractC3352e
    int b() {
        return this.f50723d;
    }

    @Override // p392z7.AbstractC3352e
    long c() {
        return this.f50724e;
    }

    @Override // p392z7.AbstractC3352e
    int d() {
        return this.f50722c;
    }

    @Override // p392z7.AbstractC3352e
    int e() {
        return this.f50725f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3352e)) {
            return false;
        }
        AbstractC3352e abstractC3352e = (AbstractC3352e) obj;
        return this.f50721b == abstractC3352e.f() && this.f50722c == abstractC3352e.d() && this.f50723d == abstractC3352e.b() && this.f50724e == abstractC3352e.c() && this.f50725f == abstractC3352e.e();
    }

    @Override // p392z7.AbstractC3352e
    long f() {
        return this.f50721b;
    }

    public int hashCode() {
        long j10 = this.f50721b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f50722c) * 1000003) ^ this.f50723d) * 1000003;
        long j11 = this.f50724e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f50725f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f50721b + ", loadBatchSize=" + this.f50722c + ", criticalSectionEnterTimeoutMs=" + this.f50723d + ", eventCleanUpAge=" + this.f50724e + ", maxBlobByteSizePerRow=" + this.f50725f + "}";
    }

    private C3348a(long j10, int i10, int i11, long j11, int i12) {
        this.f50721b = j10;
        this.f50722c = i10;
        this.f50723d = i11;
        this.f50724e = j11;
        this.f50725f = i12;
    }
}
