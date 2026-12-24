package p317u7;

import p139i9.d;

/* JADX INFO: compiled from: StorageMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f47511c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47513b;

    /* JADX INFO: compiled from: StorageMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47514a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f47515b = 0;

        a() {
        }

        public e a() {
            return new e(this.f47514a, this.f47515b);
        }

        public a b(long j10) {
            this.f47514a = j10;
            return this;
        }

        public a c(long j10) {
            this.f47515b = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f47512a = j10;
        this.f47513b = j11;
    }

    public static a c() {
        return new a();
    }

    @d(tag = 1)
    public long a() {
        return this.f47512a;
    }

    @d(tag = 2)
    public long b() {
        return this.f47513b;
    }
}
