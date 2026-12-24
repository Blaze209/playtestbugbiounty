package p192m2;

import G1.C0700a;
import G1.C0712m;
import G1.O;
import Z0.C1276u;
import java.util.Arrays;
import java.util.Collections;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: renamed from: m2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdtsReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2981i implements InterfaceC2985m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f39929w = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f39930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f39931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f39932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f39933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f39934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f39935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f39936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O f39937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f39938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f39941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f39942m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39943n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39944o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f39945p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39946q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f39947r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f39948s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f39949t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private O f39950u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f39951v;

    public C2981i(boolean z10) {
        this(z10, null, 0);
    }

    private void a() {
        C1774a.f(this.f39936g);
        S.l(this.f39950u);
        S.l(this.f39937h);
    }

    private void g(C c10) {
        if (c10.a() == 0) {
            return;
        }
        this.f39931b.f22412a[0] = c10.e()[c10.f()];
        this.f39931b.p(2);
        int iH = this.f39931b.h(4);
        int i10 = this.f39944o;
        if (i10 != -1 && iH != i10) {
            q();
            return;
        }
        if (!this.f39942m) {
            this.f39942m = true;
            this.f39943n = this.f39945p;
            this.f39944o = iH;
        }
        t();
    }

    private boolean h(C c10, int i10) {
        c10.U(i10 + 1);
        if (!w(c10, this.f39931b.f22412a, 1)) {
            return false;
        }
        this.f39931b.p(4);
        int iH = this.f39931b.h(1);
        int i11 = this.f39943n;
        if (i11 != -1 && iH != i11) {
            return false;
        }
        if (this.f39944o != -1) {
            if (!w(c10, this.f39931b.f22412a, 1)) {
                return true;
            }
            this.f39931b.p(2);
            if (this.f39931b.h(4) != this.f39944o) {
                return false;
            }
            c10.U(i10 + 2);
        }
        if (!w(c10, this.f39931b.f22412a, 4)) {
            return true;
        }
        this.f39931b.p(14);
        int iH2 = this.f39931b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrE = c10.e();
        int iG = c10.g();
        int i12 = i10 + iH2;
        if (i12 >= iG) {
            return true;
        }
        byte b10 = bArrE[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iG) {
                return true;
            }
            return l((byte) -1, bArrE[i13]) && ((bArrE[i13] & 8) >> 3) == iH;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iG) {
            return true;
        }
        if (bArrE[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iG || bArrE[i15] == 51;
    }

    private boolean i(C c10, byte[] bArr, int i10) {
        int iMin = Math.min(c10.a(), i10 - this.f39939j);
        c10.l(bArr, this.f39939j, iMin);
        int i11 = this.f39939j + iMin;
        this.f39939j = i11;
        return i11 == i10;
    }

    private void j(C c10) {
        byte[] bArrE = c10.e();
        int iF = c10.f();
        int iG = c10.g();
        while (iF < iG) {
            int i10 = iF + 1;
            byte b10 = bArrE[iF];
            int i11 = b10 & 255;
            if (this.f39940k == 512 && l((byte) -1, (byte) i11) && (this.f39942m || h(c10, iF - 1))) {
                this.f39945p = (b10 & 8) >> 3;
                this.f39941l = (b10 & 1) == 0;
                if (this.f39942m) {
                    t();
                } else {
                    r();
                }
                c10.U(i10);
                return;
            }
            int i12 = this.f39940k;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f39940k = 768;
            } else if (i13 == 511) {
                this.f39940k = 512;
            } else if (i13 == 836) {
                this.f39940k = 1024;
            } else if (i13 == 1075) {
                u();
                c10.U(i10);
                return;
            } else if (i12 != 256) {
                this.f39940k = 256;
            }
            iF = i10;
        }
        c10.U(iF);
    }

    private boolean l(byte b10, byte b11) {
        return m(((b10 & 255) << 8) | (b11 & 255));
    }

    public static boolean m(int i10) {
        return (i10 & 65526) == 65520;
    }

    private void n() {
        this.f39931b.p(0);
        if (this.f39946q) {
            this.f39931b.r(10);
        } else {
            int i10 = 2;
            int iH = this.f39931b.h(2) + 1;
            if (iH != 2) {
                r.i("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i10 = iH;
            }
            this.f39931b.r(5);
            byte[] bArrB = C0700a.b(i10, this.f39944o, this.f39931b.h(3));
            C0700a.b bVarF = C0700a.f(bArrB);
            C1276u c1276uK = new C1276u.b().a0(this.f39935f).o0("audio/mp4a-latm").O(bVarF.f2775c).N(bVarF.f2774b).p0(bVarF.f2773a).b0(Collections.singletonList(bArrB)).e0(this.f39933d).m0(this.f39934e).K();
            this.f39947r = 1024000000 / ((long) c1276uK.f12314C);
            this.f39936g.f(c1276uK);
            this.f39946q = true;
        }
        this.f39931b.r(4);
        int iH2 = this.f39931b.h(13);
        int i11 = iH2 - 7;
        if (this.f39941l) {
            i11 = iH2 - 9;
        }
        v(this.f39936g, this.f39947r, 0, i11);
    }

    private void o() {
        this.f39937h.b(this.f39932c, 10);
        this.f39932c.U(6);
        v(this.f39937h, 0L, 10, this.f39932c.G() + 10);
    }

    private void p(C c10) {
        int iMin = Math.min(c10.a(), this.f39948s - this.f39939j);
        this.f39950u.b(c10, iMin);
        int i10 = this.f39939j + iMin;
        this.f39939j = i10;
        if (i10 == this.f39948s) {
            C1774a.h(this.f39949t != -9223372036854775807L);
            this.f39950u.a(this.f39949t, 1, this.f39948s, 0, null);
            this.f39949t += this.f39951v;
            s();
        }
    }

    private void q() {
        this.f39942m = false;
        s();
    }

    private void r() {
        this.f39938i = 1;
        this.f39939j = 0;
    }

    private void s() {
        this.f39938i = 0;
        this.f39939j = 0;
        this.f39940k = 256;
    }

    private void t() {
        this.f39938i = 3;
        this.f39939j = 0;
    }

    private void u() {
        this.f39938i = 2;
        this.f39939j = f39929w.length;
        this.f39948s = 0;
        this.f39932c.U(0);
    }

    private void v(O o10, long j10, int i10, int i11) {
        this.f39938i = 4;
        this.f39939j = i10;
        this.f39950u = o10;
        this.f39951v = j10;
        this.f39948s = i11;
    }

    private boolean w(C c10, byte[] bArr, int i10) {
        if (c10.a() < i10) {
            return false;
        }
        c10.l(bArr, 0, i10);
        return true;
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        a();
        while (c10.a() > 0) {
            int i10 = this.f39938i;
            if (i10 == 0) {
                j(c10);
            } else if (i10 == 1) {
                g(c10);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i(c10, this.f39931b.f22412a, this.f39941l ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    p(c10);
                }
            } else if (i(c10, this.f39932c.e(), 10)) {
                o();
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f39949t = -9223372036854775807L;
        q();
    }

    @Override // p192m2.InterfaceC2985m
    public void d(G1.r rVar, K.d dVar) {
        dVar.a();
        this.f39935f = dVar.b();
        O oE = rVar.e(dVar.c(), 1);
        this.f39936g = oE;
        this.f39950u = oE;
        if (!this.f39930a) {
            this.f39937h = new C0712m();
            return;
        }
        dVar.a();
        O oE2 = rVar.e(dVar.c(), 5);
        this.f39937h = oE2;
        oE2.f(new C1276u.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f39949t = j10;
    }

    public long k() {
        return this.f39947r;
    }

    public C2981i(boolean z10, String str, int i10) {
        this.f39931b = new B(new byte[7]);
        this.f39932c = new C(Arrays.copyOf(f39929w, 10));
        s();
        this.f39943n = -1;
        this.f39944o = -1;
        this.f39947r = -9223372036854775807L;
        this.f39949t = -9223372036854775807L;
        this.f39930a = z10;
        this.f39933d = str;
        this.f39934e = i10;
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
