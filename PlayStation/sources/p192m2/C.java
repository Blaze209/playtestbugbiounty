package p192m2;

import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.r;
import G1.u;
import android.util.SparseArray;
import p037c1.B;
import p037c1.C1774a;
import p037c1.I;

/* JADX INFO: compiled from: PsExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0715p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f39796l = new u() { // from class: m2.B
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return C.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f39797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a> f39798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p037c1.C f39799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f39800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f39803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z f39805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f39806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39807k;

    /* JADX INFO: compiled from: PsExtractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2985m f39808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final I f39809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final B f39810c = new B(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f39811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f39812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f39813f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f39814g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f39815h;

        public a(InterfaceC2985m interfaceC2985m, I i10) {
            this.f39808a = interfaceC2985m;
            this.f39809b = i10;
        }

        private void b() {
            this.f39810c.r(8);
            this.f39811d = this.f39810c.g();
            this.f39812e = this.f39810c.g();
            this.f39810c.r(6);
            this.f39814g = this.f39810c.h(8);
        }

        private void c() {
            this.f39815h = 0L;
            if (this.f39811d) {
                this.f39810c.r(4);
                long jH = ((long) this.f39810c.h(3)) << 30;
                this.f39810c.r(1);
                long jH2 = jH | ((long) (this.f39810c.h(15) << 15));
                this.f39810c.r(1);
                long jH3 = jH2 | ((long) this.f39810c.h(15));
                this.f39810c.r(1);
                if (!this.f39813f && this.f39812e) {
                    this.f39810c.r(4);
                    long jH4 = ((long) this.f39810c.h(3)) << 30;
                    this.f39810c.r(1);
                    long jH5 = jH4 | ((long) (this.f39810c.h(15) << 15));
                    this.f39810c.r(1);
                    long jH6 = jH5 | ((long) this.f39810c.h(15));
                    this.f39810c.r(1);
                    this.f39809b.b(jH6);
                    this.f39813f = true;
                }
                this.f39815h = this.f39809b.b(jH3);
            }
        }

        public void a(p037c1.C c10) {
            c10.l(this.f39810c.f22412a, 0, 3);
            this.f39810c.p(0);
            b();
            c10.l(this.f39810c.f22412a, 0, this.f39814g);
            this.f39810c.p(0);
            c();
            this.f39808a.f(this.f39815h, 4);
            this.f39808a.b(c10);
            this.f39808a.e(false);
        }

        public void d() {
            this.f39813f = false;
            this.f39808a.c();
        }
    }

    public C() {
        this(new I(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] e() {
        return new InterfaceC0715p[]{new C()};
    }

    private void f(long j10) {
        if (this.f39807k) {
            return;
        }
        this.f39807k = true;
        if (this.f39800d.c() == -9223372036854775807L) {
            this.f39806j.o(new J.b(this.f39800d.c()));
            return;
        }
        z zVar = new z(this.f39800d.d(), this.f39800d.c(), j10);
        this.f39805i = zVar;
        this.f39806j.o(zVar.b());
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f39806j = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        boolean z10 = this.f39797a.f() == -9223372036854775807L;
        if (!z10) {
            long jD = this.f39797a.d();
            z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
        }
        if (z10) {
            this.f39797a.i(j11);
        }
        z zVar = this.f39805i;
        if (zVar != null) {
            zVar.h(j11);
        }
        for (int i10 = 0; i10 < this.f39798b.size(); i10++) {
            this.f39798b.valueAt(i10).d();
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, G1.I i10) {
        InterfaceC2985m nVar;
        C1774a.j(this.f39806j);
        long length = interfaceC0716q.getLength();
        if (length != -1 && !this.f39800d.e()) {
            return this.f39800d.g(interfaceC0716q, i10);
        }
        f(length);
        z zVar = this.f39805i;
        if (zVar != null && zVar.d()) {
            return this.f39805i.c(interfaceC0716q, i10);
        }
        interfaceC0716q.i();
        long jE = length != -1 ? length - interfaceC0716q.e() : -1L;
        if ((jE != -1 && jE < 4) || !interfaceC0716q.d(this.f39799c.e(), 0, 4, true)) {
            return -1;
        }
        this.f39799c.U(0);
        int iQ = this.f39799c.q();
        if (iQ == 441) {
            return -1;
        }
        if (iQ == 442) {
            interfaceC0716q.n(this.f39799c.e(), 0, 10);
            this.f39799c.U(9);
            interfaceC0716q.j((this.f39799c.H() & 7) + 14);
            return 0;
        }
        if (iQ == 443) {
            interfaceC0716q.n(this.f39799c.e(), 0, 2);
            this.f39799c.U(0);
            interfaceC0716q.j(this.f39799c.N() + 6);
            return 0;
        }
        if (((iQ & (-256)) >> 8) != 1) {
            interfaceC0716q.j(1);
            return 0;
        }
        int i11 = iQ & 255;
        a aVar = this.f39798b.get(i11);
        if (!this.f39801e) {
            if (aVar == null) {
                if (i11 == 189) {
                    nVar = new C2975c();
                    this.f39802f = true;
                    this.f39804h = interfaceC0716q.getPosition();
                } else if ((iQ & 224) == 192) {
                    nVar = new t();
                    this.f39802f = true;
                    this.f39804h = interfaceC0716q.getPosition();
                } else if ((iQ & 240) == 224) {
                    nVar = new n();
                    this.f39803g = true;
                    this.f39804h = interfaceC0716q.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.d(this.f39806j, new K.d(i11, 256));
                    aVar = new a(nVar, this.f39797a);
                    this.f39798b.put(i11, aVar);
                }
            }
            if (interfaceC0716q.getPosition() > ((this.f39802f && this.f39803g) ? this.f39804h + 8192 : 1048576L)) {
                this.f39801e = true;
                this.f39806j.g();
            }
        }
        interfaceC0716q.n(this.f39799c.e(), 0, 2);
        this.f39799c.U(0);
        int iN = this.f39799c.N() + 6;
        if (aVar == null) {
            interfaceC0716q.j(iN);
        } else {
            this.f39799c.Q(iN);
            interfaceC0716q.readFully(this.f39799c.e(), 0, iN);
            this.f39799c.U(6);
            aVar.a(this.f39799c);
            p037c1.C c10 = this.f39799c;
            c10.T(c10.b());
        }
        return 0;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        byte[] bArr = new byte[14];
        interfaceC0716q.n(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC0716q.f(bArr[13] & 7);
        interfaceC0716q.n(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public C(I i10) {
        this.f39797a = i10;
        this.f39799c = new p037c1.C(4096);
        this.f39798b = new SparseArray<>();
        this.f39800d = new A();
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
