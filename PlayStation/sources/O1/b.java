package O1;

import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.r;
import Z0.C1276u;
import Z0.H;
import com.reactnativecommunity.clipboard.ClipboardModule;
import p005a2.m;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: JpegMotionPhotoExtractor.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements InterfaceC0715p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f6425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6428e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private V1.a f6430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0716q f6431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f6432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m f6433j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f6424a = new C(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f6429f = -1;

    private void a(InterfaceC0716q interfaceC0716q) {
        this.f6424a.Q(2);
        interfaceC0716q.n(this.f6424a.e(), 0, 2);
        interfaceC0716q.f(this.f6424a.N() - 2);
    }

    private void e() {
        ((r) C1774a.f(this.f6425b)).g();
        this.f6425b.o(new J.b(-9223372036854775807L));
        this.f6426c = 6;
    }

    private static V1.a f(String str, long j10) {
        c cVarA;
        if (j10 == -1 || (cVarA = f.a(str)) == null) {
            return null;
        }
        return cVarA.a(j10);
    }

    private void j(V1.a aVar) {
        ((r) C1774a.f(this.f6425b)).e(1024, 4).f(new C1276u.b().Q(ClipboardModule.MIMETYPE_JPEG).h0(new H(aVar)).K());
    }

    private int k(InterfaceC0716q interfaceC0716q) {
        this.f6424a.Q(2);
        interfaceC0716q.n(this.f6424a.e(), 0, 2);
        return this.f6424a.N();
    }

    private void l(InterfaceC0716q interfaceC0716q) {
        this.f6424a.Q(2);
        interfaceC0716q.readFully(this.f6424a.e(), 0, 2);
        int iN = this.f6424a.N();
        this.f6427d = iN;
        if (iN == 65498) {
            if (this.f6429f != -1) {
                this.f6426c = 4;
                return;
            } else {
                e();
                return;
            }
        }
        if ((iN < 65488 || iN > 65497) && iN != 65281) {
            this.f6426c = 1;
        }
    }

    private void m(InterfaceC0716q interfaceC0716q) {
        String strB;
        if (this.f6427d == 65505) {
            C c10 = new C(this.f6428e);
            interfaceC0716q.readFully(c10.e(), 0, this.f6428e);
            if (this.f6430g == null && "http://ns.adobe.com/xap/1.0/".equals(c10.B()) && (strB = c10.B()) != null) {
                V1.a aVarF = f(strB, interfaceC0716q.getLength());
                this.f6430g = aVarF;
                if (aVarF != null) {
                    this.f6429f = aVarF.f9675w;
                }
            }
        } else {
            interfaceC0716q.j(this.f6428e);
        }
        this.f6426c = 0;
    }

    private void n(InterfaceC0716q interfaceC0716q) {
        this.f6424a.Q(2);
        interfaceC0716q.readFully(this.f6424a.e(), 0, 2);
        this.f6428e = this.f6424a.N() - 2;
        this.f6426c = 2;
    }

    private void o(InterfaceC0716q interfaceC0716q) {
        if (!interfaceC0716q.d(this.f6424a.e(), 0, 1, true)) {
            e();
            return;
        }
        interfaceC0716q.i();
        if (this.f6433j == null) {
            this.f6433j = new m(d2.r.a.f30803a, 8);
        }
        d dVar = new d(interfaceC0716q, this.f6429f);
        this.f6432i = dVar;
        if (!this.f6433j.h(dVar)) {
            e();
        } else {
            this.f6433j.b(new e(this.f6429f, (r) C1774a.f(this.f6425b)));
            p();
        }
    }

    private void p() {
        j((V1.a) C1774a.f(this.f6430g));
        this.f6426c = 5;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f6425b = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        if (j10 == 0) {
            this.f6426c = 0;
            this.f6433j = null;
        } else if (this.f6426c == 5) {
            ((m) C1774a.f(this.f6433j)).c(j10, j11);
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        int i11 = this.f6426c;
        if (i11 == 0) {
            l(interfaceC0716q);
            return 0;
        }
        if (i11 == 1) {
            n(interfaceC0716q);
            return 0;
        }
        if (i11 == 2) {
            m(interfaceC0716q);
            return 0;
        }
        if (i11 == 4) {
            long position = interfaceC0716q.getPosition();
            long j10 = this.f6429f;
            if (position != j10) {
                i10.f2722a = j10;
                return 1;
            }
            o(interfaceC0716q);
            return 0;
        }
        if (i11 != 5) {
            if (i11 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f6432i == null || interfaceC0716q != this.f6431h) {
            this.f6431h = interfaceC0716q;
            this.f6432i = new d(interfaceC0716q, this.f6429f);
        }
        int iG = ((m) C1774a.f(this.f6433j)).g(this.f6432i, i10);
        if (iG == 1) {
            i10.f2722a += this.f6429f;
        }
        return iG;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        if (k(interfaceC0716q) != 65496) {
            return false;
        }
        int iK = k(interfaceC0716q);
        this.f6427d = iK;
        if (iK == 65504) {
            a(interfaceC0716q);
            this.f6427d = k(interfaceC0716q);
        }
        if (this.f6427d != 65505) {
            return false;
        }
        interfaceC0716q.f(2);
        this.f6424a.Q(6);
        interfaceC0716q.n(this.f6424a.e(), 0, 6);
        return this.f6424a.J() == 1165519206 && this.f6424a.N() == 0;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
        m mVar = this.f6433j;
        if (mVar != null) {
            mVar.release();
        }
    }
}
