package p192m2;

import G1.C0707h;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.r;
import G1.u;
import Z0.J;
import java.io.EOFException;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: renamed from: m2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdtsExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2980h implements InterfaceC0715p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u f39916m = new u() { // from class: m2.g
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return C2980h.k();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2981i f39918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f39919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f39920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f39921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f39922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f39923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f39925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f39926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f39928l;

    public C2980h() {
        this(0);
    }

    private void e(InterfaceC0716q interfaceC0716q) throws J {
        if (this.f39926j) {
            return;
        }
        this.f39925i = -1;
        interfaceC0716q.i();
        long j10 = 0;
        if (interfaceC0716q.getPosition() == 0) {
            m(interfaceC0716q);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (interfaceC0716q.d(this.f39920d.e(), 0, 2, true)) {
                    this.f39920d.U(0);
                    if (!C2981i.m(this.f39920d.N())) {
                        break;
                    }
                    if (interfaceC0716q.d(this.f39920d.e(), 0, 4, true)) {
                        this.f39921e.p(14);
                        int iH = this.f39921e.h(13);
                        if (iH <= 6) {
                            this.f39926j = true;
                            throw J.a("Malformed ADTS stream", null);
                        }
                        j10 += (long) iH;
                        i11++;
                        if (i11 != 1000 && interfaceC0716q.l(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        interfaceC0716q.i();
        if (i10 > 0) {
            this.f39925i = (int) (j10 / ((long) i10));
        } else {
            this.f39925i = -1;
        }
        this.f39926j = true;
    }

    private static int f(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private G1.J j(long j10, boolean z10) {
        return new C0707h(j10, this.f39924h, f(this.f39925i, this.f39918b.k()), this.f39925i, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] k() {
        return new InterfaceC0715p[]{new C2980h()};
    }

    private void l(long j10, boolean z10) {
        if (this.f39928l) {
            return;
        }
        boolean z11 = (this.f39917a & 1) != 0 && this.f39925i > 0;
        if (z11 && this.f39918b.k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f39918b.k() == -9223372036854775807L) {
            this.f39922f.o(new G1.J.b(-9223372036854775807L));
        } else {
            this.f39922f.o(j(j10, (this.f39917a & 2) != 0));
        }
        this.f39928l = true;
    }

    private int m(InterfaceC0716q interfaceC0716q) {
        int i10 = 0;
        while (true) {
            interfaceC0716q.n(this.f39920d.e(), 0, 10);
            this.f39920d.U(0);
            if (this.f39920d.K() != 4801587) {
                break;
            }
            this.f39920d.V(3);
            int iG = this.f39920d.G();
            i10 += iG + 10;
            interfaceC0716q.f(iG);
        }
        interfaceC0716q.i();
        interfaceC0716q.f(i10);
        if (this.f39924h == -1) {
            this.f39924h = i10;
        }
        return i10;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f39922f = rVar;
        this.f39918b.d(rVar, new K.d(0, 1));
        rVar.g();
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f39927k = false;
        this.f39918b.c();
        this.f39923g = j11;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws J {
        C1774a.j(this.f39922f);
        long length = interfaceC0716q.getLength();
        int i11 = this.f39917a;
        if ((i11 & 2) != 0 || ((i11 & 1) != 0 && length != -1)) {
            e(interfaceC0716q);
        }
        int i12 = interfaceC0716q.read(this.f39919c.e(), 0, 2048);
        boolean z10 = i12 == -1;
        l(length, z10);
        if (z10) {
            return -1;
        }
        this.f39919c.U(0);
        this.f39919c.T(i12);
        if (!this.f39927k) {
            this.f39918b.f(this.f39923g, 4);
            this.f39927k = true;
        }
        this.f39918b.b(this.f39919c);
        return 0;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        int iM = m(interfaceC0716q);
        int i10 = iM;
        int i11 = 0;
        int i12 = 0;
        do {
            interfaceC0716q.n(this.f39920d.e(), 0, 2);
            this.f39920d.U(0);
            if (C2981i.m(this.f39920d.N())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC0716q.n(this.f39920d.e(), 0, 4);
                this.f39921e.p(14);
                int iH = this.f39921e.h(13);
                if (iH <= 6) {
                    i10++;
                    interfaceC0716q.i();
                    interfaceC0716q.f(i10);
                } else {
                    interfaceC0716q.f(iH - 6);
                    i12 += iH;
                }
            } else {
                i10++;
                interfaceC0716q.i();
                interfaceC0716q.f(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iM < 8192);
        return false;
    }

    public C2980h(int i10) {
        this.f39917a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f39918b = new C2981i(true);
        this.f39919c = new C(2048);
        this.f39925i = -1;
        this.f39924h = -1L;
        C c10 = new C(10);
        this.f39920d = c10;
        this.f39921e = new B(c10.e());
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
