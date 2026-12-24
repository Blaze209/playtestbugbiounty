package p192m2;

import G1.C0702c;
import G1.O;
import G1.r;
import Z0.C1276u;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: renamed from: m2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2978f implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f39902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f39903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f39905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f39907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f39911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f39912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C1276u f39913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f39914m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f39915n;

    public C2978f() {
        this(null, 0);
    }

    private boolean a(C c10, byte[] bArr, int i10) {
        int iMin = Math.min(c10.a(), i10 - this.f39909h);
        c10.l(bArr, this.f39909h, iMin);
        int i11 = this.f39909h + iMin;
        this.f39909h = i11;
        return i11 == i10;
    }

    private void g() {
        this.f39902a.p(0);
        C0702c.b bVarD = C0702c.d(this.f39902a);
        C1276u c1276u = this.f39913l;
        if (c1276u == null || bVarD.f2792c != c1276u.f12313B || bVarD.f2791b != c1276u.f12314C || !"audio/ac4".equals(c1276u.f12337n)) {
            C1276u c1276uK = new C1276u.b().a0(this.f39906e).o0("audio/ac4").N(bVarD.f2792c).p0(bVarD.f2791b).e0(this.f39904c).m0(this.f39905d).K();
            this.f39913l = c1276uK;
            this.f39907f.f(c1276uK);
        }
        this.f39914m = bVarD.f2793d;
        this.f39912k = (((long) bVarD.f2794e) * 1000000) / ((long) this.f39913l.f12314C);
    }

    private boolean h(C c10) {
        while (true) {
            if (c10.a() <= 0) {
                return false;
            }
            if (this.f39910i) {
                int iH = c10.H();
                this.f39910i = iH == 172;
                if (iH == 64 || iH == 65) {
                    this.f39911j = iH == 65;
                    return true;
                }
            } else {
                this.f39910i = c10.H() == 172;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        C1774a.j(this.f39907f);
        while (c10.a() > 0) {
            int i10 = this.f39908g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c10.a(), this.f39914m - this.f39909h);
                        this.f39907f.b(c10, iMin);
                        int i11 = this.f39909h + iMin;
                        this.f39909h = i11;
                        if (i11 == this.f39914m) {
                            C1774a.h(this.f39915n != -9223372036854775807L);
                            this.f39907f.a(this.f39915n, 1, this.f39914m, 0, null);
                            this.f39915n += this.f39912k;
                            this.f39908g = 0;
                        }
                    }
                } else if (a(c10, this.f39903b.e(), 16)) {
                    g();
                    this.f39903b.U(0);
                    this.f39907f.b(this.f39903b, 16);
                    this.f39908g = 2;
                }
            } else if (h(c10)) {
                this.f39908g = 1;
                this.f39903b.e()[0] = -84;
                this.f39903b.e()[1] = (byte) (this.f39911j ? 65 : 64);
                this.f39909h = 2;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f39908g = 0;
        this.f39909h = 0;
        this.f39910i = false;
        this.f39911j = false;
        this.f39915n = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f39906e = dVar.b();
        this.f39907f = rVar.e(dVar.c(), 1);
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f39915n = j10;
    }

    public C2978f(String str, int i10) {
        B b10 = new B(new byte[16]);
        this.f39902a = b10;
        this.f39903b = new C(b10.f22412a);
        this.f39908g = 0;
        this.f39909h = 0;
        this.f39910i = false;
        this.f39911j = false;
        this.f39915n = -9223372036854775807L;
        this.f39904c = str;
        this.f39905d = i10;
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
