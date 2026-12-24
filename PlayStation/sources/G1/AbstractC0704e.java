package G1;

import p037c1.C1774a;

/* JADX INFO: renamed from: G1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BinarySearchSeeker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0704e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f2807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f2808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f2809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2810d;

    /* JADX INFO: renamed from: G1.e$a */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f2811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f2812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f2813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f2814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f2815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f2816f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f2817g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f2811a = dVar;
            this.f2812b = j10;
            this.f2813c = j11;
            this.f2814d = j12;
            this.f2815e = j13;
            this.f2816f = j14;
            this.f2817g = j15;
        }

        @Override // G1.J
        public boolean f() {
            return true;
        }

        public long i(long j10) {
            return this.f2811a.a(j10);
        }

        @Override // G1.J
        public J.a j(long j10) {
            return new J.a(new K(j10, c.h(this.f2811a.a(j10), this.f2813c, this.f2814d, this.f2815e, this.f2816f, this.f2817g)));
        }

        @Override // G1.J
        public long l() {
            return this.f2812b;
        }
    }

    /* JADX INFO: renamed from: G1.e$c */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f2818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f2819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f2820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f2821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f2822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f2823f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f2824g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f2825h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f2818a = j10;
            this.f2819b = j11;
            this.f2821d = j12;
            this.f2822e = j13;
            this.f2823f = j14;
            this.f2824g = j15;
            this.f2820c = j16;
            this.f2825h = h(j11, j12, j13, j14, j15, j16);
        }

        protected static long h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return p037c1.S.t(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f2824g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f2823f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f2825h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f2818a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f2819b;
        }

        private void n() {
            this.f2825h = h(this.f2819b, this.f2821d, this.f2822e, this.f2823f, this.f2824g, this.f2820c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f2822e = j10;
            this.f2824g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f2821d = j10;
            this.f2823f = j11;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: G1.e$d */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface d {
        long a(long j10);
    }

    /* JADX INFO: renamed from: G1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class C0041e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0041e f2826d = new C0041e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f2828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f2829c;

        private C0041e(int i10, long j10, long j11) {
            this.f2827a = i10;
            this.f2828b = j10;
            this.f2829c = j11;
        }

        public static C0041e d(long j10, long j11) {
            return new C0041e(-1, j10, j11);
        }

        public static C0041e e(long j10) {
            return new C0041e(0, -9223372036854775807L, j10);
        }

        public static C0041e f(long j10, long j11) {
            return new C0041e(-2, j10, j11);
        }
    }

    protected AbstractC0704e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f2808b = fVar;
        this.f2810d = i10;
        this.f2807a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f2807a.i(j10), this.f2807a.f2813c, this.f2807a.f2814d, this.f2807a.f2815e, this.f2807a.f2816f, this.f2807a.f2817g);
    }

    public final J b() {
        return this.f2807a;
    }

    public int c(InterfaceC0716q interfaceC0716q, I i10) {
        while (true) {
            c cVar = (c) C1774a.j(this.f2809c);
            long j10 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j10 <= this.f2810d) {
                e(false, j10);
                return g(interfaceC0716q, j10, i10);
            }
            if (!i(interfaceC0716q, jK)) {
                return g(interfaceC0716q, jK, i10);
            }
            interfaceC0716q.i();
            C0041e c0041eA = this.f2808b.a(interfaceC0716q, cVar.m());
            int i11 = c0041eA.f2827a;
            if (i11 == -3) {
                e(false, jK);
                return g(interfaceC0716q, jK, i10);
            }
            if (i11 == -2) {
                cVar.p(c0041eA.f2828b, c0041eA.f2829c);
            } else {
                if (i11 != -1) {
                    if (i11 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(interfaceC0716q, c0041eA.f2829c);
                    e(true, c0041eA.f2829c);
                    return g(interfaceC0716q, c0041eA.f2829c, i10);
                }
                cVar.o(c0041eA.f2828b, c0041eA.f2829c);
            }
        }
    }

    public final boolean d() {
        return this.f2809c != null;
    }

    protected final void e(boolean z10, long j10) {
        this.f2809c = null;
        this.f2808b.b();
        f(z10, j10);
    }

    protected final int g(InterfaceC0716q interfaceC0716q, long j10, I i10) {
        if (j10 == interfaceC0716q.getPosition()) {
            return 0;
        }
        i10.f2722a = j10;
        return 1;
    }

    public final void h(long j10) {
        c cVar = this.f2809c;
        if (cVar == null || cVar.l() != j10) {
            this.f2809c = a(j10);
        }
    }

    protected final boolean i(InterfaceC0716q interfaceC0716q, long j10) {
        long position = j10 - interfaceC0716q.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC0716q.j((int) position);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: G1.e$f */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface f {
        C0041e a(InterfaceC0716q interfaceC0716q, long j10);

        default void b() {
        }
    }

    /* JADX INFO: renamed from: G1.e$b */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class b implements d {
        @Override // G1.AbstractC0704e.d
        public long a(long j10) {
            return j10;
        }
    }

    protected void f(boolean z10, long j10) {
    }
}
