package p356x1;

import Z0.A;
import Z0.Y;
import java.io.IOException;
import java.util.ArrayList;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: x1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClippingMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3266f extends o0 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f49033F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final long f49034G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f49035H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f49036I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f49037J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final ArrayList<C3265e> f49038K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Y.d f49039L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private a f49040M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private b f49041N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f49042O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f49043P;

    /* JADX INFO: renamed from: x1.f$a */
    /* JADX INFO: compiled from: ClippingMediaSource.java */
    private static final class a extends AbstractC3282w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f49044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f49045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f49046h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f49047i;

        public a(Y y10, long j10, long j11) throws b {
            super(y10);
            boolean z10 = false;
            if (y10.m() != 1) {
                throw new b(0);
            }
            Y.d dVarR = y10.r(0, new Y.d());
            long jMax = Math.max(0L, j10);
            if (!dVarR.f12037k && jMax != 0 && !dVarR.f12034h) {
                throw new b(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? dVarR.f12039m : Math.max(0L, j11);
            long j12 = dVarR.f12039m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    throw new b(2);
                }
            }
            this.f49044f = jMax;
            this.f49045g = jMax2;
            this.f49046h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (dVarR.f12035i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z10 = true;
            }
            this.f49047i = z10;
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.b k(int i10, Y.b bVar, boolean z10) {
            this.f49169e.k(0, bVar, z10);
            long jQ = bVar.q() - this.f49044f;
            long j10 = this.f49046h;
            return bVar.v(bVar.f12000a, bVar.f12001b, 0, j10 == -9223372036854775807L ? -9223372036854775807L : j10 - jQ, jQ);
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.d s(int i10, Y.d dVar, long j10) {
            this.f49169e.s(0, dVar, 0L);
            long j11 = dVar.f12042p;
            long j12 = this.f49044f;
            dVar.f12042p = j11 + j12;
            dVar.f12039m = this.f49046h;
            dVar.f12035i = this.f49047i;
            long j13 = dVar.f12038l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                dVar.f12038l = jMax;
                long j14 = this.f49045g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f12038l = jMax - this.f49044f;
            }
            long jM1 = S.M1(this.f49044f);
            long j15 = dVar.f12031e;
            if (j15 != -9223372036854775807L) {
                dVar.f12031e = j15 + jM1;
            }
            long j16 = dVar.f12032f;
            if (j16 != -9223372036854775807L) {
                dVar.f12032f = j16 + jM1;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: x1.f$b */
    /* JADX INFO: compiled from: ClippingMediaSource.java */
    public static final class b extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f49048q;

        public b(int i10) {
            super("Illegal clipping: " + a(i10));
            this.f49048q = i10;
        }

        private static String a(int i10) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 != 1) {
                return i10 != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    public C3266f(D d10, long j10, long j11) {
        this(d10, j10, j11, true, false, false);
    }

    private void X(Y y10) {
        long j10;
        long j11;
        y10.r(0, this.f49039L);
        long jF = this.f49039L.f();
        if (this.f49040M == null || this.f49038K.isEmpty() || this.f49036I) {
            long j12 = this.f49033F;
            long j13 = this.f49034G;
            if (this.f49037J) {
                long jD = this.f49039L.d();
                j12 += jD;
                j13 += jD;
            }
            this.f49042O = jF + j12;
            this.f49043P = this.f49034G != Long.MIN_VALUE ? jF + j13 : Long.MIN_VALUE;
            int size = this.f49038K.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f49038K.get(i10).w(this.f49042O, this.f49043P);
            }
            j10 = j12;
            j11 = j13;
        } else {
            long j14 = this.f49042O - jF;
            j11 = this.f49034G != Long.MIN_VALUE ? this.f49043P - jF : Long.MIN_VALUE;
            j10 = j14;
        }
        try {
            a aVar = new a(y10, j10, j11);
            this.f49040M = aVar;
            E(aVar);
        } catch (b e10) {
            this.f49041N = e10;
            for (int i11 = 0; i11 < this.f49038K.size(); i11++) {
                this.f49038K.get(i11).q(this.f49041N);
            }
        }
    }

    @Override // p356x1.AbstractC3268h, p356x1.AbstractC3261a
    protected void F() {
        super.F();
        this.f49041N = null;
        this.f49040M = null;
    }

    @Override // p356x1.o0
    protected void T(Y y10) {
        if (this.f49041N != null) {
            return;
        }
        X(y10);
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        C3265e c3265e = new C3265e(this.f49125D.b(bVar, bVar2, j10), this.f49035H, this.f49042O, this.f49043P);
        this.f49038K.add(c3265e);
        return c3265e;
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        return l().f11677f.equals(a10.f11677f) && this.f49125D.c(a10);
    }

    @Override // p356x1.D
    public void e(C c10) {
        C1774a.h(this.f49038K.remove(c10));
        this.f49125D.e(((C3265e) c10).f49008q);
        if (!this.f49038K.isEmpty() || this.f49036I) {
            return;
        }
        X(((a) C1774a.f(this.f49040M)).f49169e);
    }

    @Override // p356x1.AbstractC3268h, p356x1.D
    public void m() throws b {
        b bVar = this.f49041N;
        if (bVar != null) {
            throw bVar;
        }
        super.m();
    }

    public C3266f(D d10, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        super((D) C1774a.f(d10));
        C1774a.a(j10 >= 0);
        this.f49033F = j10;
        this.f49034G = j11;
        this.f49035H = z10;
        this.f49036I = z11;
        this.f49037J = z12;
        this.f49038K = new ArrayList<>();
        this.f49039L = new Y.d();
    }
}
