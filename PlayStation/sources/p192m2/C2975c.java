package p192m2;

import G1.C0701b;
import G1.O;
import G1.r;
import Z0.C1276u;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: m2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2975c implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f39885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f39886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f39888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f39890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f39894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C1276u f39895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f39897m;

    public C2975c() {
        this(null, 0);
    }

    private boolean a(C c10, byte[] bArr, int i10) {
        int iMin = Math.min(c10.a(), i10 - this.f39892h);
        c10.l(bArr, this.f39892h, iMin);
        int i11 = this.f39892h + iMin;
        this.f39892h = i11;
        return i11 == i10;
    }

    private void g() {
        this.f39885a.p(0);
        C0701b.C0040b c0040bF = C0701b.f(this.f39885a);
        C1276u c1276u = this.f39895k;
        if (c1276u == null || c0040bF.f2785d != c1276u.f12313B || c0040bF.f2784c != c1276u.f12314C || !S.f(c0040bF.f2782a, c1276u.f12337n)) {
            C1276u.b bVarJ0 = new C1276u.b().a0(this.f39889e).o0(c0040bF.f2782a).N(c0040bF.f2785d).p0(c0040bF.f2784c).e0(this.f39887c).m0(this.f39888d).j0(c0040bF.f2788g);
            if ("audio/ac3".equals(c0040bF.f2782a)) {
                bVarJ0.M(c0040bF.f2788g);
            }
            C1276u c1276uK = bVarJ0.K();
            this.f39895k = c1276uK;
            this.f39890f.f(c1276uK);
        }
        this.f39896l = c0040bF.f2786e;
        this.f39894j = (((long) c0040bF.f2787f) * 1000000) / ((long) this.f39895k.f12314C);
    }

    private boolean h(C c10) {
        while (true) {
            if (c10.a() <= 0) {
                return false;
            }
            if (this.f39893i) {
                int iH = c10.H();
                if (iH == 119) {
                    this.f39893i = false;
                    return true;
                }
                this.f39893i = iH == 11;
            } else {
                this.f39893i = c10.H() == 11;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        C1774a.j(this.f39890f);
        while (c10.a() > 0) {
            int i10 = this.f39891g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c10.a(), this.f39896l - this.f39892h);
                        this.f39890f.b(c10, iMin);
                        int i11 = this.f39892h + iMin;
                        this.f39892h = i11;
                        if (i11 == this.f39896l) {
                            C1774a.h(this.f39897m != -9223372036854775807L);
                            this.f39890f.a(this.f39897m, 1, this.f39896l, 0, null);
                            this.f39897m += this.f39894j;
                            this.f39891g = 0;
                        }
                    }
                } else if (a(c10, this.f39886b.e(), 128)) {
                    g();
                    this.f39886b.U(0);
                    this.f39890f.b(this.f39886b, 128);
                    this.f39891g = 2;
                }
            } else if (h(c10)) {
                this.f39891g = 1;
                this.f39886b.e()[0] = 11;
                this.f39886b.e()[1] = 119;
                this.f39892h = 2;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f39891g = 0;
        this.f39892h = 0;
        this.f39893i = false;
        this.f39897m = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f39889e = dVar.b();
        this.f39890f = rVar.e(dVar.c(), 1);
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f39897m = j10;
    }

    public C2975c(String str, int i10) {
        B b10 = new B(new byte[128]);
        this.f39885a = b10;
        this.f39886b = new C(b10.f22412a);
        this.f39891g = 0;
        this.f39897m = -9223372036854775807L;
        this.f39887c = str;
        this.f39888d = i10;
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
