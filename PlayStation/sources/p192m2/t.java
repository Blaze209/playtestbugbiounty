package p192m2;

import G1.F;
import G1.O;
import G1.r;
import Z0.C1276u;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: MpegAudioReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f40129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F.a f40130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f40132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f40133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f40135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f40138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f40139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f40141m;

    public t() {
        this(null, 0);
    }

    private void a(C c10) {
        byte[] bArrE = c10.e();
        int iG = c10.g();
        for (int iF = c10.f(); iF < iG; iF++) {
            byte b10 = bArrE[iF];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f40138j && (b10 & 224) == 224;
            this.f40138j = z10;
            if (z11) {
                c10.U(iF + 1);
                this.f40138j = false;
                this.f40129a.e()[1] = bArrE[iF];
                this.f40136h = 2;
                this.f40135g = 1;
                return;
            }
        }
        c10.U(iG);
    }

    private void g(C c10) {
        int iMin = Math.min(c10.a(), this.f40140l - this.f40136h);
        this.f40133e.b(c10, iMin);
        int i10 = this.f40136h + iMin;
        this.f40136h = i10;
        if (i10 < this.f40140l) {
            return;
        }
        C1774a.h(this.f40141m != -9223372036854775807L);
        this.f40133e.a(this.f40141m, 1, this.f40140l, 0, null);
        this.f40141m += this.f40139k;
        this.f40136h = 0;
        this.f40135g = 0;
    }

    private void h(C c10) {
        int iMin = Math.min(c10.a(), 4 - this.f40136h);
        c10.l(this.f40129a.e(), this.f40136h, iMin);
        int i10 = this.f40136h + iMin;
        this.f40136h = i10;
        if (i10 < 4) {
            return;
        }
        this.f40129a.U(0);
        if (!this.f40130b.a(this.f40129a.q())) {
            this.f40136h = 0;
            this.f40135g = 1;
            return;
        }
        F.a aVar = this.f40130b;
        this.f40140l = aVar.f2717c;
        if (!this.f40137i) {
            this.f40139k = (((long) aVar.f2721g) * 1000000) / ((long) aVar.f2718d);
            this.f40133e.f(new C1276u.b().a0(this.f40134f).o0(this.f40130b.f2716b).f0(4096).N(this.f40130b.f2719e).p0(this.f40130b.f2718d).e0(this.f40131c).m0(this.f40132d).K());
            this.f40137i = true;
        }
        this.f40129a.U(0);
        this.f40133e.b(this.f40129a, 4);
        this.f40135g = 2;
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        C1774a.j(this.f40133e);
        while (c10.a() > 0) {
            int i10 = this.f40135g;
            if (i10 == 0) {
                a(c10);
            } else if (i10 == 1) {
                h(c10);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                g(c10);
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f40135g = 0;
        this.f40136h = 0;
        this.f40138j = false;
        this.f40141m = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f40134f = dVar.b();
        this.f40133e = rVar.e(dVar.c(), 1);
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f40141m = j10;
    }

    public t(String str, int i10) {
        this.f40135g = 0;
        C c10 = new C(4);
        this.f40129a = c10;
        c10.e()[0] = -1;
        this.f40130b = new F.a();
        this.f40141m = -9223372036854775807L;
        this.f40131c = str;
        this.f40132d = i10;
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
