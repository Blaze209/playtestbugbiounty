package L1;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.O;
import G1.r;
import G1.u;
import G1.v;
import G1.w;
import G1.x;
import G1.y;
import Z0.H;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: FlacExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0715p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f5439o = new u() { // from class: L1.c
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return d.l();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f5440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f5441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.a f5443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f5444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f5445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private H f5447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f5448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f5451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f5453n;

    public d() {
        this(0);
    }

    private long e(C c10, boolean z10) {
        boolean zD;
        C1774a.f(this.f5448i);
        int iF = c10.f();
        while (iF <= c10.g() - 16) {
            c10.U(iF);
            if (v.d(c10, this.f5448i, this.f5450k, this.f5443d)) {
                c10.U(iF);
                return this.f5443d.f2893a;
            }
            iF++;
        }
        if (!z10) {
            c10.U(iF);
            return -1L;
        }
        while (iF <= c10.g() - this.f5449j) {
            c10.U(iF);
            try {
                zD = v.d(c10, this.f5448i, this.f5450k, this.f5443d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (c10.f() <= c10.g() ? zD : false) {
                c10.U(iF);
                return this.f5443d.f2893a;
            }
            iF++;
        }
        c10.U(c10.g());
        return -1L;
    }

    private void f(InterfaceC0716q interfaceC0716q) {
        this.f5450k = w.b(interfaceC0716q);
        ((r) S.l(this.f5444e)).o(j(interfaceC0716q.getPosition(), interfaceC0716q.getLength()));
        this.f5446g = 5;
    }

    private J j(long j10, long j11) {
        C1774a.f(this.f5448i);
        y yVar = this.f5448i;
        if (yVar.f2907k != null) {
            return new x(yVar, j10);
        }
        if (j11 == -1 || yVar.f2906j <= 0) {
            return new J.b(yVar.f());
        }
        b bVar = new b(yVar, this.f5450k, j10, j11);
        this.f5451l = bVar;
        return bVar.b();
    }

    private void k(InterfaceC0716q interfaceC0716q) {
        byte[] bArr = this.f5440a;
        interfaceC0716q.n(bArr, 0, bArr.length);
        interfaceC0716q.i();
        this.f5446g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] l() {
        return new InterfaceC0715p[]{new d()};
    }

    private void m() {
        ((O) S.l(this.f5445f)).a((this.f5453n * 1000000) / ((long) ((y) S.l(this.f5448i)).f2901e), 1, this.f5452m, 0, null);
    }

    private int n(InterfaceC0716q interfaceC0716q, I i10) {
        boolean z10;
        C1774a.f(this.f5445f);
        C1774a.f(this.f5448i);
        b bVar = this.f5451l;
        if (bVar != null && bVar.d()) {
            return this.f5451l.c(interfaceC0716q, i10);
        }
        if (this.f5453n == -1) {
            this.f5453n = v.i(interfaceC0716q, this.f5448i);
            return 0;
        }
        int iG = this.f5441b.g();
        if (iG < 32768) {
            int i11 = interfaceC0716q.read(this.f5441b.e(), iG, 32768 - iG);
            z10 = i11 == -1;
            if (!z10) {
                this.f5441b.T(iG + i11);
            } else if (this.f5441b.a() == 0) {
                m();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iF = this.f5441b.f();
        int i12 = this.f5452m;
        int i13 = this.f5449j;
        if (i12 < i13) {
            C c10 = this.f5441b;
            c10.V(Math.min(i13 - i12, c10.a()));
        }
        long jE = e(this.f5441b, z10);
        int iF2 = this.f5441b.f() - iF;
        this.f5441b.U(iF);
        this.f5445f.b(this.f5441b, iF2);
        this.f5452m += iF2;
        if (jE != -1) {
            m();
            this.f5452m = 0;
            this.f5453n = jE;
        }
        if (this.f5441b.a() < 16) {
            int iA = this.f5441b.a();
            System.arraycopy(this.f5441b.e(), this.f5441b.f(), this.f5441b.e(), 0, iA);
            this.f5441b.U(0);
            this.f5441b.T(iA);
        }
        return 0;
    }

    private void o(InterfaceC0716q interfaceC0716q) {
        this.f5447h = w.d(interfaceC0716q, !this.f5442c);
        this.f5446g = 1;
    }

    private void p(InterfaceC0716q interfaceC0716q) {
        w.a aVar = new w.a(this.f5448i);
        boolean zE = false;
        while (!zE) {
            zE = w.e(interfaceC0716q, aVar);
            this.f5448i = (y) S.l(aVar.f2894a);
        }
        C1774a.f(this.f5448i);
        this.f5449j = Math.max(this.f5448i.f2899c, 6);
        ((O) S.l(this.f5445f)).f(this.f5448i.g(this.f5440a, this.f5447h));
        this.f5446g = 4;
    }

    private void q(InterfaceC0716q interfaceC0716q) throws Z0.J {
        w.i(interfaceC0716q);
        this.f5446g = 3;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f5444e = rVar;
        this.f5445f = rVar.e(0, 1);
        rVar.g();
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        if (j10 == 0) {
            this.f5446g = 0;
        } else {
            b bVar = this.f5451l;
            if (bVar != null) {
                bVar.h(j11);
            }
        }
        this.f5453n = j11 != 0 ? -1L : 0L;
        this.f5452m = 0;
        this.f5441b.Q(0);
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws Z0.J {
        int i11 = this.f5446g;
        if (i11 == 0) {
            o(interfaceC0716q);
            return 0;
        }
        if (i11 == 1) {
            k(interfaceC0716q);
            return 0;
        }
        if (i11 == 2) {
            q(interfaceC0716q);
            return 0;
        }
        if (i11 == 3) {
            p(interfaceC0716q);
            return 0;
        }
        if (i11 == 4) {
            f(interfaceC0716q);
            return 0;
        }
        if (i11 == 5) {
            return n(interfaceC0716q, i10);
        }
        throw new IllegalStateException();
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        w.c(interfaceC0716q, false);
        return w.a(interfaceC0716q);
    }

    public d(int i10) {
        this.f5440a = new byte[42];
        this.f5441b = new C(new byte[32768], 0);
        this.f5442c = (i10 & 1) != 0;
        this.f5443d = new v.a();
        this.f5446g = 0;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
