package M1;

import G1.E;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.r;
import G1.u;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: FlvExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0715p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f5772q = new u() { // from class: M1.b
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return c.j();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f5778f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f5781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f5785m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5786n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f5787o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f5788p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f5773a = new C(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f5774b = new C(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f5775c = new C(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f5776d = new C();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f5777e = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5779g = 1;

    private void e() {
        if (this.f5786n) {
            return;
        }
        this.f5778f.o(new J.b(-9223372036854775807L));
        this.f5786n = true;
    }

    private long f() {
        if (this.f5780h) {
            return this.f5781i + this.f5785m;
        }
        if (this.f5777e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f5785m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] j() {
        return new InterfaceC0715p[]{new c()};
    }

    private C k(InterfaceC0716q interfaceC0716q) {
        if (this.f5784l > this.f5776d.b()) {
            C c10 = this.f5776d;
            c10.S(new byte[Math.max(c10.b() * 2, this.f5784l)], 0);
        } else {
            this.f5776d.U(0);
        }
        this.f5776d.T(this.f5784l);
        interfaceC0716q.readFully(this.f5776d.e(), 0, this.f5784l);
        return this.f5776d;
    }

    private boolean l(InterfaceC0716q interfaceC0716q) {
        if (!interfaceC0716q.c(this.f5774b.e(), 0, 9, true)) {
            return false;
        }
        this.f5774b.U(0);
        this.f5774b.V(4);
        int iH = this.f5774b.H();
        boolean z10 = (iH & 4) != 0;
        boolean z11 = (iH & 1) != 0;
        if (z10 && this.f5787o == null) {
            this.f5787o = new a(this.f5778f.e(8, 1));
        }
        if (z11 && this.f5788p == null) {
            this.f5788p = new f(this.f5778f.e(9, 2));
        }
        this.f5778f.g();
        this.f5782j = this.f5774b.q() - 5;
        this.f5779g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    private boolean m(InterfaceC0716q interfaceC0716q) {
        boolean zA;
        boolean z10;
        long j10;
        long jF = f();
        int i10 = this.f5783k;
        if (i10 == 8 && this.f5787o != null) {
            e();
            zA = this.f5787o.a(k(interfaceC0716q), jF);
        } else {
            if (i10 != 9 || this.f5788p == null) {
                if (i10 != 18 || this.f5786n) {
                    interfaceC0716q.j(this.f5784l);
                    zA = false;
                    z10 = false;
                } else {
                    zA = this.f5777e.a(k(interfaceC0716q), jF);
                    long jD = this.f5777e.d();
                    if (jD != -9223372036854775807L) {
                        this.f5778f.o(new E(this.f5777e.e(), this.f5777e.f(), jD));
                        this.f5786n = true;
                    }
                }
                if (!this.f5780h && zA) {
                    this.f5780h = true;
                    if (this.f5777e.d() == -9223372036854775807L) {
                        j10 = -this.f5785m;
                    } else {
                        j10 = 0;
                    }
                    this.f5781i = j10;
                }
                this.f5782j = 4;
                this.f5779g = 2;
                return z10;
            }
            e();
            zA = this.f5788p.a(k(interfaceC0716q), jF);
        }
        z10 = true;
        if (!this.f5780h) {
            this.f5780h = true;
            if (this.f5777e.d() == -9223372036854775807L) {
                j10 = -this.f5785m;
            } else {
                j10 = 0;
            }
            this.f5781i = j10;
        }
        this.f5782j = 4;
        this.f5779g = 2;
        return z10;
    }

    private boolean n(InterfaceC0716q interfaceC0716q) {
        if (!interfaceC0716q.c(this.f5775c.e(), 0, 11, true)) {
            return false;
        }
        this.f5775c.U(0);
        this.f5783k = this.f5775c.H();
        this.f5784l = this.f5775c.K();
        this.f5785m = this.f5775c.K();
        this.f5785m = (((long) (this.f5775c.H() << 24)) | this.f5785m) * 1000;
        this.f5775c.V(3);
        this.f5779g = 4;
        return true;
    }

    private void o(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.j(this.f5782j);
        this.f5782j = 0;
        this.f5779g = 3;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f5778f = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        if (j10 == 0) {
            this.f5779g = 1;
            this.f5780h = false;
        } else {
            this.f5779g = 3;
        }
        this.f5782j = 0;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        C1774a.j(this.f5778f);
        while (true) {
            int i11 = this.f5779g;
            if (i11 != 1) {
                if (i11 == 2) {
                    o(interfaceC0716q);
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m(interfaceC0716q)) {
                        return 0;
                    }
                } else if (!n(interfaceC0716q)) {
                    return -1;
                }
            } else if (!l(interfaceC0716q)) {
                return -1;
            }
        }
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.n(this.f5773a.e(), 0, 3);
        this.f5773a.U(0);
        if (this.f5773a.K() != 4607062) {
            return false;
        }
        interfaceC0716q.n(this.f5773a.e(), 0, 2);
        this.f5773a.U(0);
        if ((this.f5773a.N() & 250) != 0) {
            return false;
        }
        interfaceC0716q.n(this.f5773a.e(), 0, 4);
        this.f5773a.U(0);
        int iQ = this.f5773a.q();
        interfaceC0716q.i();
        interfaceC0716q.f(iQ);
        interfaceC0716q.n(this.f5773a.e(), 0, 4);
        this.f5773a.U(0);
        return this.f5773a.q() == 0;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
