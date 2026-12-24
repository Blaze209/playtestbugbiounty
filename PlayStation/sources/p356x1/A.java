package p356x1;

import Z0.C1257a;
import Z0.Y;
import android.util.Pair;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: MaskingMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class A extends o0 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f48776F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Y.d f48777G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Y.b f48778H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private a f48779I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private C3285z f48780J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f48781K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f48782L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f48783M;

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    private static final class a extends AbstractC3282w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f48784h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f48785f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Object f48786g;

        private a(Y y10, Object obj, Object obj2) {
            super(y10);
            this.f48785f = obj;
            this.f48786g = obj2;
        }

        public static a A(Y y10, Object obj, Object obj2) {
            return new a(y10, obj, obj2);
        }

        public static a z(Z0.A a10) {
            return new a(new b(a10), Y.d.f12017q, f48784h);
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public int f(Object obj) {
            Object obj2;
            Y y10 = this.f49169e;
            if (f48784h.equals(obj) && (obj2 = this.f48786g) != null) {
                obj = obj2;
            }
            return y10.f(obj);
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.b k(int i10, Y.b bVar, boolean z10) {
            this.f49169e.k(i10, bVar, z10);
            if (S.f(bVar.f12001b, this.f48786g) && z10) {
                bVar.f12001b = f48784h;
            }
            return bVar;
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Object q(int i10) {
            Object objQ = this.f49169e.q(i10);
            return S.f(objQ, this.f48786g) ? f48784h : objQ;
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.d s(int i10, Y.d dVar, long j10) {
            this.f49169e.s(i10, dVar, j10);
            if (S.f(dVar.f12027a, this.f48785f)) {
                dVar.f12027a = Y.d.f12017q;
            }
            return dVar;
        }

        public a y(Y y10) {
            return new a(y10, this.f48785f, this.f48786g);
        }
    }

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    public static final class b extends Y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Z0.A f48787e;

        public b(Z0.A a10) {
            this.f48787e = a10;
        }

        @Override // Z0.Y
        public int f(Object obj) {
            return obj == a.f48784h ? 0 : -1;
        }

        @Override // Z0.Y
        public Y.b k(int i10, Y.b bVar, boolean z10) {
            bVar.w(z10 ? 0 : null, z10 ? a.f48784h : null, 0, -9223372036854775807L, 0L, C1257a.f12043g, true);
            return bVar;
        }

        @Override // Z0.Y
        public int m() {
            return 1;
        }

        @Override // Z0.Y
        public Object q(int i10) {
            return a.f48784h;
        }

        @Override // Z0.Y
        public Y.d s(int i10, Y.d dVar, long j10) {
            dVar.h(Y.d.f12017q, this.f48787e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f12037k = true;
            return dVar;
        }

        @Override // Z0.Y
        public int t() {
            return 1;
        }
    }

    public A(D d10, boolean z10) {
        super(d10);
        this.f48776F = z10 && d10.n();
        this.f48777G = new Y.d();
        this.f48778H = new Y.b();
        Y yO = d10.o();
        if (yO == null) {
            this.f48779I = a.z(d10.l());
        } else {
            this.f48779I = a.A(yO, null, null);
            this.f48783M = true;
        }
    }

    private Object Y(Object obj) {
        return (this.f48779I.f48786g == null || !this.f48779I.f48786g.equals(obj)) ? obj : a.f48784h;
    }

    private Object Z(Object obj) {
        return (this.f48779I.f48786g == null || !obj.equals(a.f48784h)) ? obj : this.f48779I.f48786g;
    }

    private boolean b0(long j10) {
        C3285z c3285z = this.f48780J;
        int iF = this.f48779I.f(c3285z.f49185q.f48796a);
        if (iF == -1) {
            return false;
        }
        long j11 = this.f48779I.j(iF, this.f48778H).f12003d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c3285z.w(j10);
        return true;
    }

    @Override // p356x1.AbstractC3268h, p356x1.AbstractC3261a
    public void F() {
        this.f48782L = false;
        this.f48781K = false;
        super.F();
    }

    @Override // p356x1.o0
    protected D.b O(D.b bVar) {
        return bVar.a(Y(bVar.f48796a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // p356x1.o0
    protected void T(Y y10) {
        long j10;
        D.b bVarA;
        if (this.f48782L) {
            this.f48779I = this.f48779I.y(y10);
            C3285z c3285z = this.f48780J;
            if (c3285z != null) {
                b0(c3285z.o());
            }
        } else {
            if (!y10.u()) {
                y10.r(0, this.f48777G);
                long jD = this.f48777G.d();
                Object obj = this.f48777G.f12027a;
                C3285z c3285z2 = this.f48780J;
                if (c3285z2 != null) {
                    long jP = c3285z2.p();
                    this.f48779I.l(this.f48780J.f49185q.f48796a, this.f48778H);
                    long jQ = this.f48778H.q() + jP;
                    if (jQ != this.f48779I.r(0, this.f48777G).d()) {
                        j10 = jQ;
                    } else {
                        j10 = jD;
                    }
                } else {
                    j10 = jD;
                }
                Pair<Object, Long> pairN = y10.n(this.f48777G, this.f48778H, 0, j10);
                Object obj2 = pairN.first;
                long jLongValue = ((Long) pairN.second).longValue();
                this.f48779I = this.f48783M ? this.f48779I.y(y10) : a.A(y10, obj, obj2);
                C3285z c3285z3 = this.f48780J;
                if (c3285z3 != null && b0(jLongValue)) {
                    D.b bVar = c3285z3.f49185q;
                    bVarA = bVar.a(Z(bVar.f48796a));
                }
                this.f48783M = true;
                this.f48782L = true;
                E(this.f48779I);
                if (bVarA != null) {
                    ((C3285z) C1774a.f(this.f48780J)).a(bVarA);
                }
            }
            this.f48779I = this.f48783M ? this.f48779I.y(y10) : a.A(y10, Y.d.f12017q, a.f48784h);
        }
        bVarA = null;
        this.f48783M = true;
        this.f48782L = true;
        E(this.f48779I);
        if (bVarA != null) {
            ((C3285z) C1774a.f(this.f48780J)).a(bVarA);
        }
    }

    @Override // p356x1.o0
    public void W() {
        if (this.f48776F) {
            return;
        }
        this.f48781K = true;
        V();
    }

    @Override // p356x1.D
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public C3285z b(D.b bVar, C1.b bVar2, long j10) {
        C3285z c3285z = new C3285z(bVar, bVar2, j10);
        c3285z.y(this.f49125D);
        if (this.f48782L) {
            c3285z.a(bVar.a(Z(bVar.f48796a)));
        } else {
            this.f48780J = c3285z;
            if (!this.f48781K) {
                this.f48781K = true;
                V();
            }
        }
        return c3285z;
    }

    public Y a0() {
        return this.f48779I;
    }

    @Override // p356x1.D
    public boolean c(Z0.A a10) {
        return this.f49125D.c(a10);
    }

    @Override // p356x1.D
    public void e(C c10) {
        ((C3285z) c10).x();
        if (c10 == this.f48780J) {
            this.f48780J = null;
        }
    }

    @Override // p356x1.o0, p356x1.D
    public void u(Z0.A a10) {
        if (this.f48783M) {
            this.f48779I = this.f48779I.y(new j0(this.f48779I.f49169e, a10));
        } else {
            this.f48779I = a.z(a10);
        }
        this.f49125D.u(a10);
    }

    @Override // p356x1.AbstractC3268h, p356x1.D
    public void m() {
    }
}
