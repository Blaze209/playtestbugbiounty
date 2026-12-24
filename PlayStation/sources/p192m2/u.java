package p192m2;

import G1.O;
import G1.r;
import T8.AbstractC1093y;
import Z0.C1276u;
import Z0.J;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: MpeghReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements InterfaceC2985m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f40146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f40147f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40150i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40153l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f40155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40156o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40160s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f40162u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40145d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f40142a = new C(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f40143b = new B();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f40144c = new C();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private v.b f40157p = new v.b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40158q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40159r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f40161t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f40151j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40154m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f40148g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f40149h = -9.223372036854776E18d;

    private void a(C c10, C c11, boolean z10) {
        int iF = c10.f();
        int iMin = Math.min(c10.a(), c11.a());
        c10.l(c11.e(), c11.f(), iMin);
        c11.V(iMin);
        if (z10) {
            c10.U(iF);
        }
    }

    private void g() {
        int i10;
        if (this.f40162u) {
            this.f40151j = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f40159r - this.f40160s)) * 1000000.0d) / ((double) this.f40158q);
        long jRound = Math.round(this.f40148g);
        if (this.f40150i) {
            this.f40150i = false;
            this.f40148g = this.f40149h;
        } else {
            this.f40148g += d10;
        }
        this.f40147f.a(jRound, i10, this.f40156o, 0, null);
        this.f40162u = false;
        this.f40160s = 0;
        this.f40156o = 0;
    }

    private void h(B b10) throws J {
        v.c cVarH = v.h(b10);
        this.f40158q = cVarH.f40167b;
        this.f40159r = cVarH.f40168c;
        long j10 = this.f40161t;
        long j11 = this.f40157p.f40164b;
        if (j10 != j11) {
            this.f40161t = j11;
            String str = "mhm1";
            if (cVarH.f40166a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarH.f40166a));
            }
            byte[] bArr = cVarH.f40169d;
            this.f40147f.f(new C1276u.b().a0(this.f40146e).o0("audio/mhm1").p0(this.f40158q).O(str).b0((bArr == null || bArr.length <= 0) ? null : AbstractC1093y.B(S.f22452f, bArr)).K());
        }
        this.f40162u = true;
    }

    private boolean i() throws J {
        int iG = this.f40142a.g();
        this.f40143b.o(this.f40142a.e(), iG);
        boolean zG = v.g(this.f40143b, this.f40157p);
        if (zG) {
            this.f40155n = 0;
            this.f40156o += this.f40157p.f40165c + iG;
        }
        return zG;
    }

    private boolean j(int i10) {
        return i10 == 1 || i10 == 17;
    }

    private boolean k(C c10) {
        int i10 = this.f40152k;
        if ((i10 & 2) == 0) {
            c10.U(c10.g());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (c10.a() > 0) {
            int i11 = this.f40153l << 8;
            this.f40153l = i11;
            int iH = i11 | c10.H();
            this.f40153l = iH;
            if (v.e(iH)) {
                c10.U(c10.f() - 3);
                this.f40153l = 0;
                return true;
            }
        }
        return false;
    }

    private void l(C c10) {
        int iMin = Math.min(c10.a(), this.f40157p.f40165c - this.f40155n);
        this.f40147f.b(c10, iMin);
        this.f40155n += iMin;
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) throws J {
        C1774a.j(this.f40147f);
        while (c10.a() > 0) {
            int i10 = this.f40145d;
            if (i10 != 0) {
                if (i10 == 1) {
                    a(c10, this.f40142a, false);
                    if (this.f40142a.a() != 0) {
                        this.f40154m = false;
                    } else if (i()) {
                        this.f40142a.U(0);
                        O o10 = this.f40147f;
                        C c11 = this.f40142a;
                        o10.b(c11, c11.g());
                        this.f40142a.Q(2);
                        this.f40144c.Q(this.f40157p.f40165c);
                        this.f40154m = true;
                        this.f40145d = 2;
                    } else if (this.f40142a.g() < 15) {
                        C c12 = this.f40142a;
                        c12.T(c12.g() + 1);
                        this.f40154m = false;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f40157p.f40163a)) {
                        a(c10, this.f40144c, true);
                    }
                    l(c10);
                    int i11 = this.f40155n;
                    v.b bVar = this.f40157p;
                    if (i11 == bVar.f40165c) {
                        int i12 = bVar.f40163a;
                        if (i12 == 1) {
                            h(new B(this.f40144c.e()));
                        } else if (i12 == 17) {
                            this.f40160s = v.f(new B(this.f40144c.e()));
                        } else if (i12 == 2) {
                            g();
                        }
                        this.f40145d = 1;
                    }
                }
            } else if (k(c10)) {
                this.f40145d = 1;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f40145d = 0;
        this.f40153l = 0;
        this.f40142a.Q(2);
        this.f40155n = 0;
        this.f40156o = 0;
        this.f40158q = -2147483647;
        this.f40159r = -1;
        this.f40160s = 0;
        this.f40161t = -1L;
        this.f40162u = false;
        this.f40150i = false;
        this.f40154m = true;
        this.f40151j = true;
        this.f40148g = -9.223372036854776E18d;
        this.f40149h = -9.223372036854776E18d;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f40146e = dVar.b();
        this.f40147f = rVar.e(dVar.c(), 1);
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f40152k = i10;
        if (!this.f40151j && (this.f40156o != 0 || !this.f40154m)) {
            this.f40150i = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f40150i) {
                this.f40149h = j10;
            } else {
                this.f40148g = j10;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
