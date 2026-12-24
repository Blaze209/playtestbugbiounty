package p354x;

import A.M;
import A.Y0;
import A.k1;
import p340w0.f;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public interface u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f48655a = new u0() { // from class: x.t0
        @Override // p354x.u0
        public final u0.c e(u0.b bVar) {
            return u0.f(bVar);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u0 f48656b = new M.b(b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u0 f48657c = new M(b());

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u0 f48658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f48659b;

        public a(u0 u0Var) {
            this.f48658a = u0Var;
            this.f48659b = u0Var.c();
        }

        public u0 a() {
            u0 u0Var = this.f48658a;
            return u0Var instanceof Y0 ? ((Y0) u0Var).d(this.f48659b) : new k1(this.f48659b, this.f48658a);
        }
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public interface b {
        int a();

        Throwable b();

        long c();
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f48660d = new c(false, 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f48661e = new c(true);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f48662f = new c(true, 100);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static c f48663g = new c(false, 0, true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f48664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f48665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f48666c;

        private c(boolean z10) {
            this(z10, a());
        }

        public static long a() {
            return 500L;
        }

        public long b() {
            return this.f48664a;
        }

        public boolean c() {
            return this.f48666c;
        }

        public boolean d() {
            return this.f48665b;
        }

        private c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        private c(boolean z10, long j10, boolean z11) {
            this.f48665b = z10;
            this.f48664a = j10;
            if (z11) {
                f.b(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f48666c = z11;
        }
    }

    static long b() {
        return 6000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ c f(b bVar) {
        return c.f48660d;
    }

    default long c() {
        return 0L;
    }

    c e(b bVar);
}
