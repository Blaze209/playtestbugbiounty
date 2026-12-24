package p317u7;

import p139i9.d;

/* JADX INFO: compiled from: LogEventDropped.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f47492c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f47494b;

    /* JADX INFO: compiled from: LogEventDropped.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47495a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f47496b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f47495a, this.f47496b);
        }

        public a b(long j10) {
            this.f47495a = j10;
            return this;
        }

        public a c(b bVar) {
            this.f47496b = bVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: LogEventDropped.java */
    public enum b implements p139i9.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f47505q;

        b(int i10) {
            this.f47505q = i10;
        }

        @Override // p139i9.c
        public int a() {
            return this.f47505q;
        }
    }

    c(long j10, b bVar) {
        this.f47493a = j10;
        this.f47494b = bVar;
    }

    public static a c() {
        return new a();
    }

    @d(tag = 1)
    public long a() {
        return this.f47493a;
    }

    @d(tag = 3)
    public b b() {
        return this.f47494b;
    }
}
