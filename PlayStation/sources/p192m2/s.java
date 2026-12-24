package p192m2;

import G1.C0700a;
import G1.O;
import G1.r;
import Z0.C1276u;
import Z0.J;
import java.util.Collections;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: LatmReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f40109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f40110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f40111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1276u f40113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f40118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f40120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f40122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f40123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f40124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40125s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f40126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f40128v;

    public s(String str, int i10) {
        this.f40107a = str;
        this.f40108b = i10;
        C c10 = new C(1024);
        this.f40109c = c10;
        this.f40110d = new B(c10.e());
        this.f40118l = -9223372036854775807L;
    }

    private static long a(B b10) {
        return b10.h((b10.h(2) + 1) * 8);
    }

    private void g(B b10) throws J {
        if (!b10.g()) {
            this.f40119m = true;
            l(b10);
        } else if (!this.f40119m) {
            return;
        }
        if (this.f40120n != 0) {
            throw J.a(null, null);
        }
        if (this.f40121o != 0) {
            throw J.a(null, null);
        }
        k(b10, j(b10));
        if (this.f40123q) {
            b10.r((int) this.f40124r);
        }
    }

    private int h(B b10) throws J {
        int iB = b10.b();
        C0700a.b bVarE = C0700a.e(b10, true);
        this.f40128v = bVarE.f2775c;
        this.f40125s = bVarE.f2773a;
        this.f40127u = bVarE.f2774b;
        return iB - b10.b();
    }

    private void i(B b10) {
        int iH = b10.h(3);
        this.f40122p = iH;
        if (iH == 0) {
            b10.r(8);
            return;
        }
        if (iH == 1) {
            b10.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            b10.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            b10.r(1);
        }
    }

    private int j(B b10) throws J {
        int iH;
        if (this.f40122p != 0) {
            throw J.a(null, null);
        }
        int i10 = 0;
        do {
            iH = b10.h(8);
            i10 += iH;
        } while (iH == 255);
        return i10;
    }

    private void k(B b10, int i10) {
        int iE = b10.e();
        if ((iE & 7) == 0) {
            this.f40109c.U(iE >> 3);
        } else {
            b10.i(this.f40109c.e(), 0, i10 * 8);
            this.f40109c.U(0);
        }
        this.f40111e.b(this.f40109c, i10);
        C1774a.h(this.f40118l != -9223372036854775807L);
        this.f40111e.a(this.f40118l, 1, i10, 0, null);
        this.f40118l += this.f40126t;
    }

    private void l(B b10) throws J {
        boolean zG;
        int iH = b10.h(1);
        int iH2 = iH == 1 ? b10.h(1) : 0;
        this.f40120n = iH2;
        if (iH2 != 0) {
            throw J.a(null, null);
        }
        if (iH == 1) {
            a(b10);
        }
        if (!b10.g()) {
            throw J.a(null, null);
        }
        this.f40121o = b10.h(6);
        int iH3 = b10.h(4);
        int iH4 = b10.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw J.a(null, null);
        }
        if (iH == 0) {
            int iE = b10.e();
            int iH5 = h(b10);
            b10.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            b10.i(bArr, 0, iH5);
            C1276u c1276uK = new C1276u.b().a0(this.f40112f).o0("audio/mp4a-latm").O(this.f40128v).N(this.f40127u).p0(this.f40125s).b0(Collections.singletonList(bArr)).e0(this.f40107a).m0(this.f40108b).K();
            if (!c1276uK.equals(this.f40113g)) {
                this.f40113g = c1276uK;
                this.f40126t = 1024000000 / ((long) c1276uK.f12314C);
                this.f40111e.f(c1276uK);
            }
        } else {
            b10.r(((int) a(b10)) - h(b10));
        }
        i(b10);
        boolean zG2 = b10.g();
        this.f40123q = zG2;
        this.f40124r = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f40124r = a(b10);
            } else {
                do {
                    zG = b10.g();
                    this.f40124r = (this.f40124r << 8) + ((long) b10.h(8));
                } while (zG);
            }
        }
        if (b10.g()) {
            b10.r(8);
        }
    }

    private void m(int i10) {
        this.f40109c.Q(i10);
        this.f40110d.n(this.f40109c.e());
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) throws J {
        C1774a.j(this.f40111e);
        while (c10.a() > 0) {
            int i10 = this.f40114h;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iH = c10.H();
                    if ((iH & 224) == 224) {
                        this.f40117k = iH;
                        this.f40114h = 2;
                    } else if (iH != 86) {
                        this.f40114h = 0;
                    }
                } else if (i10 == 2) {
                    int iH2 = ((this.f40117k & (-225)) << 8) | c10.H();
                    this.f40116j = iH2;
                    if (iH2 > this.f40109c.e().length) {
                        m(this.f40116j);
                    }
                    this.f40115i = 0;
                    this.f40114h = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c10.a(), this.f40116j - this.f40115i);
                    c10.l(this.f40110d.f22412a, this.f40115i, iMin);
                    int i11 = this.f40115i + iMin;
                    this.f40115i = i11;
                    if (i11 == this.f40116j) {
                        this.f40110d.p(0);
                        g(this.f40110d);
                        this.f40114h = 0;
                    }
                }
            } else if (c10.H() == 86) {
                this.f40114h = 1;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f40114h = 0;
        this.f40118l = -9223372036854775807L;
        this.f40119m = false;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f40111e = rVar.e(dVar.c(), 1);
        this.f40112f = dVar.b();
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f40118l = j10;
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
