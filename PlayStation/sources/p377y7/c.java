package p377y7;

import java.util.Set;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f49902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f49903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<f.c> f49904c;

    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f49905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f49906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<f.c> f49907c;

        b() {
        }

        @Override // y7.f.b.a
        public f.b a() {
            String str = "";
            if (this.f49905a == null) {
                str = " delta";
            }
            if (this.f49906b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f49907c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f49905a.longValue(), this.f49906b.longValue(), this.f49907c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // y7.f.b.a
        public f.b.a b(long j10) {
            this.f49905a = Long.valueOf(j10);
            return this;
        }

        @Override // y7.f.b.a
        public f.b.a c(Set<f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f49907c = set;
            return this;
        }

        @Override // y7.f.b.a
        public f.b.a d(long j10) {
            this.f49906b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // y7.f.b
    long b() {
        return this.f49902a;
    }

    @Override // y7.f.b
    Set<f.c> c() {
        return this.f49904c;
    }

    @Override // y7.f.b
    long d() {
        return this.f49903b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.b)) {
            return false;
        }
        f.b bVar = (f.b) obj;
        return this.f49902a == bVar.b() && this.f49903b == bVar.d() && this.f49904c.equals(bVar.c());
    }

    public int hashCode() {
        long j10 = this.f49902a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f49903b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f49904c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f49902a + ", maxAllowedDelay=" + this.f49903b + ", flags=" + this.f49904c + "}";
    }

    private c(long j10, long j11, Set<f.c> set) {
        this.f49902a = j10;
        this.f49903b = j11;
        this.f49904c = set;
    }
}
