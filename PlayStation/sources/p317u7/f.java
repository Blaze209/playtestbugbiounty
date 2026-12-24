package p317u7;

import p139i9.d;

/* JADX INFO: compiled from: TimeWindow.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f47516c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47518b;

    /* JADX INFO: compiled from: TimeWindow.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47519a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f47520b = 0;

        a() {
        }

        public f a() {
            return new f(this.f47519a, this.f47520b);
        }

        public a b(long j10) {
            this.f47520b = j10;
            return this;
        }

        public a c(long j10) {
            this.f47519a = j10;
            return this;
        }
    }

    f(long j10, long j11) {
        this.f47517a = j10;
        this.f47518b = j11;
    }

    public static a c() {
        return new a();
    }

    @d(tag = 2)
    public long a() {
        return this.f47518b;
    }

    @d(tag = 1)
    public long b() {
        return this.f47517a;
    }
}
