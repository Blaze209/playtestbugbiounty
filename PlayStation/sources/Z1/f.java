package Z1;

import G1.B;
import G1.C0712m;
import G1.D;
import G1.F;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.O;
import G1.r;
import G1.u;
import U1.l;
import U1.n;
import Z0.C1276u;
import Z0.H;
import Z0.J;
import java.io.EOFException;
import java.math.RoundingMode;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: Mp3Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0715p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f12420u = new u() { // from class: Z1.d
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return f.r();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final U1.h.a f12421v = new U1.h.a() { // from class: Z1.e
        @Override // U1.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return f.s(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f12423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f12424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F.a f12425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f12426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D f12427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O f12428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f12429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f12430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f12431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private H f12433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f12434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f12436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f12438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f12439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f12440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f12441t;

    public f() {
        this(0);
    }

    private void f() {
        C1774a.j(this.f12430i);
        S.l(this.f12429h);
    }

    private g j(InterfaceC0716q interfaceC0716q) {
        long jO;
        long jE;
        g gVarU = u(interfaceC0716q);
        c cVarT = t(this.f12433l, interfaceC0716q.getPosition());
        if (this.f12439r) {
            return new g.a();
        }
        if ((this.f12422a & 4) != 0) {
            if (cVarT != null) {
                jO = cVarT.l();
                jE = cVarT.e();
            } else if (gVarU != null) {
                jO = gVarU.l();
                jE = gVarU.e();
            } else {
                jO = o(this.f12433l);
                jE = -1;
            }
            gVarU = new b(jO, interfaceC0716q.getPosition(), jE);
        } else if (cVarT != null) {
            gVarU = cVarT;
        } else if (gVarU == null) {
            gVarU = null;
        }
        if (gVarU == null || !(gVarU.f() || (this.f12422a & 1) == 0)) {
            return n(interfaceC0716q, (this.f12422a & 2) != 0);
        }
        return gVarU;
    }

    private long k(long j10) {
        return this.f12434m + ((j10 * 1000000) / ((long) this.f12425d.f2718d));
    }

    private g m(long j10, i iVar, long j11) {
        long j12;
        long j13;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j14 = iVar.f12449c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) iVar.f12447a.f2717c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) iVar.f12447a.f2717c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j13, j10 + ((long) iVar.f12447a.f2717c), W8.f.d(S.u1(j16, 8000000L, jA, roundingMode)), W8.f.d(V8.e.b(j16, iVar.f12448b, roundingMode)), false);
    }

    private g n(InterfaceC0716q interfaceC0716q, boolean z10) {
        interfaceC0716q.n(this.f12424c.e(), 0, 4);
        this.f12424c.U(0);
        this.f12425d.a(this.f12424c.q());
        return new a(interfaceC0716q.getLength(), interfaceC0716q.getPosition(), this.f12425d, z10);
    }

    private static long o(H h10) {
        if (h10 == null) {
            return -9223372036854775807L;
        }
        int i10 = h10.i();
        for (int i11 = 0; i11 < i10; i11++) {
            H.b bVarG = h10.g(i11);
            if (bVarG instanceof n) {
                n nVar = (n) bVarG;
                if (nVar.f9386q.equals("TLEN")) {
                    return S.c1(Long.parseLong(nVar.f9400w.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int p(C c10, int i10) {
        if (c10.g() >= i10 + 4) {
            c10.U(i10);
            int iQ = c10.q();
            if (iQ == 1483304551 || iQ == 1231971951) {
                return iQ;
            }
        }
        if (c10.g() < 40) {
            return 0;
        }
        c10.U(36);
        return c10.q() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean q(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] r() {
        return new InterfaceC0715p[]{new f()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean s(int i10, int i11, int i12, int i13, int i14) {
        return (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) || (i11 == 77 && i12 == 76 && i13 == 76 && (i14 == 84 || i10 == 2));
    }

    private static c t(H h10, long j10) {
        if (h10 == null) {
            return null;
        }
        int i10 = h10.i();
        for (int i11 = 0; i11 < i10; i11++) {
            H.b bVarG = h10.g(i11);
            if (bVarG instanceof l) {
                return c.b(j10, (l) bVarG, o(h10));
            }
        }
        return null;
    }

    private g u(InterfaceC0716q interfaceC0716q) {
        int i10;
        int i11;
        C c10 = new C(this.f12425d.f2717c);
        interfaceC0716q.n(c10.e(), 0, this.f12425d.f2717c);
        F.a aVar = this.f12425d;
        int i12 = 21;
        if ((aVar.f2715a & 1) != 0) {
            if (aVar.f2719e != 1) {
                i12 = 36;
            }
        } else if (aVar.f2719e == 1) {
            i12 = 13;
        }
        int iP = p(c10, i12);
        if (iP != 1231971951) {
            if (iP == 1447187017) {
                h hVarB = h.b(interfaceC0716q.getLength(), interfaceC0716q.getPosition(), this.f12425d, c10);
                interfaceC0716q.j(this.f12425d.f2717c);
                return hVarB;
            }
            if (iP != 1483304551) {
                interfaceC0716q.i();
                return null;
            }
        }
        i iVarB = i.b(this.f12425d, c10);
        if (!this.f12426e.a() && (i10 = iVarB.f12450d) != -1 && (i11 = iVarB.f12451e) != -1) {
            B b10 = this.f12426e;
            b10.f2689a = i10;
            b10.f2690b = i11;
        }
        long position = interfaceC0716q.getPosition();
        if (interfaceC0716q.getLength() != -1 && iVarB.f12449c != -1 && interfaceC0716q.getLength() != iVarB.f12449c + position) {
            p037c1.r.g("Mp3Extractor", "Data size mismatch between stream (" + interfaceC0716q.getLength() + ") and Xing frame (" + (iVarB.f12449c + position) + "), using Xing value.");
        }
        interfaceC0716q.j(this.f12425d.f2717c);
        return iP == 1483304551 ? j.b(iVarB, position) : m(position, iVarB, interfaceC0716q.getLength());
    }

    private boolean v(InterfaceC0716q interfaceC0716q) {
        g gVar = this.f12438q;
        if (gVar != null) {
            long jE = gVar.e();
            if (jE != -1 && interfaceC0716q.e() > jE - 4) {
                return true;
            }
        }
        try {
            return !interfaceC0716q.d(this.f12424c.e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int w(InterfaceC0716q interfaceC0716q) throws J {
        if (this.f12432k == 0) {
            try {
                y(interfaceC0716q, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f12438q == null) {
            g gVarJ = j(interfaceC0716q);
            this.f12438q = gVarJ;
            this.f12429h.o(gVarJ);
            C1276u.b bVarH0 = new C1276u.b().o0(this.f12425d.f2716b).f0(4096).N(this.f12425d.f2719e).p0(this.f12425d.f2718d).V(this.f12426e.f2689a).W(this.f12426e.f2690b).h0((this.f12422a & 8) != 0 ? null : this.f12433l);
            if (this.f12438q.k() != -2147483647) {
                bVarH0.M(this.f12438q.k());
            }
            this.f12431j.f(bVarH0.K());
            this.f12436o = interfaceC0716q.getPosition();
        } else if (this.f12436o != 0) {
            long position = interfaceC0716q.getPosition();
            long j10 = this.f12436o;
            if (position < j10) {
                interfaceC0716q.j((int) (j10 - position));
            }
        }
        return x(interfaceC0716q);
    }

    private int x(InterfaceC0716q interfaceC0716q) {
        if (this.f12437p == 0) {
            interfaceC0716q.i();
            if (v(interfaceC0716q)) {
                return -1;
            }
            this.f12424c.U(0);
            int iQ = this.f12424c.q();
            if (!q(iQ, this.f12432k) || F.j(iQ) == -1) {
                interfaceC0716q.j(1);
                this.f12432k = 0;
                return 0;
            }
            this.f12425d.a(iQ);
            if (this.f12434m == -9223372036854775807L) {
                this.f12434m = this.f12438q.a(interfaceC0716q.getPosition());
                if (this.f12423b != -9223372036854775807L) {
                    this.f12434m += this.f12423b - this.f12438q.a(0L);
                }
            }
            F.a aVar = this.f12425d;
            this.f12437p = aVar.f2717c;
            g gVar = this.f12438q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.c(k(this.f12435n + ((long) aVar.f2721g)), interfaceC0716q.getPosition() + ((long) this.f12425d.f2717c));
                if (this.f12440s && bVar.b(this.f12441t)) {
                    this.f12440s = false;
                    this.f12431j = this.f12430i;
                }
            }
        }
        int iD = this.f12431j.d(interfaceC0716q, this.f12437p, true);
        if (iD == -1) {
            return -1;
        }
        int i10 = this.f12437p - iD;
        this.f12437p = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f12431j.a(k(this.f12435n), 1, this.f12425d.f2717c, 0, null);
        this.f12435n += (long) this.f12425d.f2721g;
        this.f12437p = 0;
        return 0;
    }

    private boolean y(InterfaceC0716q interfaceC0716q, boolean z10) throws J, EOFException {
        int iE;
        int i10;
        int iJ;
        int i11 = z10 ? 32768 : 131072;
        interfaceC0716q.i();
        if (interfaceC0716q.getPosition() == 0) {
            H hA = this.f12427f.a(interfaceC0716q, (this.f12422a & 8) == 0 ? null : f12421v);
            this.f12433l = hA;
            if (hA != null) {
                this.f12426e.c(hA);
            }
            iE = (int) interfaceC0716q.e();
            if (!z10) {
                interfaceC0716q.j(iE);
            }
            i10 = 0;
        } else {
            iE = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (v(interfaceC0716q)) {
                if (i12 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f12424c.U(0);
            int iQ = this.f12424c.q();
            if ((i10 == 0 || q(iQ, i10)) && (iJ = F.j(iQ)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.f12425d.a(iQ);
                    i10 = iQ;
                }
                interfaceC0716q.f(iJ - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw J.a("Searched too many bytes.", null);
                }
                if (z10) {
                    interfaceC0716q.i();
                    interfaceC0716q.f(iE + i14);
                } else {
                    interfaceC0716q.j(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC0716q.j(iE + i13);
        } else {
            interfaceC0716q.i();
        }
        this.f12432k = i10;
        return true;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f12429h = rVar;
        O oE = rVar.e(0, 1);
        this.f12430i = oE;
        this.f12431j = oE;
        this.f12429h.g();
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f12432k = 0;
        this.f12434m = -9223372036854775807L;
        this.f12435n = 0L;
        this.f12437p = 0;
        this.f12441t = j11;
        g gVar = this.f12438q;
        if (!(gVar instanceof b) || ((b) gVar).b(j11)) {
            return;
        }
        this.f12440s = true;
        this.f12431j = this.f12428g;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws J {
        f();
        int iW = w(interfaceC0716q);
        if (iW == -1 && (this.f12438q instanceof b)) {
            long jK = k(this.f12435n);
            if (this.f12438q.l() != jK) {
                ((b) this.f12438q).d(jK);
                this.f12429h.o(this.f12438q);
            }
        }
        return iW;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return y(interfaceC0716q, true);
    }

    public void l() {
        this.f12439r = true;
    }

    public f(int i10) {
        this(i10, -9223372036854775807L);
    }

    public f(int i10, long j10) {
        this.f12422a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f12423b = j10;
        this.f12424c = new C(10);
        this.f12425d = new F.a();
        this.f12426e = new B();
        this.f12434m = -9223372036854775807L;
        this.f12427f = new D();
        C0712m c0712m = new C0712m();
        this.f12428g = c0712m;
        this.f12431j = c0712m;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
