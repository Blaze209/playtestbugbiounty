package G1;

import Z0.C1276u;
import p037c1.C1774a;

/* JADX INFO: compiled from: SingleSampleExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class L implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f2735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f2736g;

    public L(int i10, int i11, String str) {
        this.f2730a = i10;
        this.f2731b = i11;
        this.f2732c = str;
    }

    private void a(String str) {
        O oE = this.f2735f.e(1024, 4);
        this.f2736g = oE;
        oE.f(new C1276u.b().o0(str).K());
        this.f2735f.g();
        this.f2735f.o(new M(-9223372036854775807L));
        this.f2734e = 1;
    }

    private void e(InterfaceC0716q interfaceC0716q) {
        int iD = ((O) C1774a.f(this.f2736g)).d(interfaceC0716q, 1024, true);
        if (iD != -1) {
            this.f2733d += iD;
            return;
        }
        this.f2734e = 2;
        this.f2736g.a(0L, 1, this.f2733d, 0, null);
        this.f2733d = 0;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f2735f = rVar;
        a(this.f2732c);
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        if (j10 == 0 || this.f2734e == 1) {
            this.f2734e = 1;
            this.f2733d = 0;
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        int i11 = this.f2734e;
        if (i11 == 1) {
            e(interfaceC0716q);
            return 0;
        }
        if (i11 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        C1774a.h((this.f2730a == -1 || this.f2731b == -1) ? false : true);
        p037c1.C c10 = new p037c1.C(this.f2731b);
        interfaceC0716q.n(c10.e(), 0, this.f2731b);
        return c10.N() == this.f2730a;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
