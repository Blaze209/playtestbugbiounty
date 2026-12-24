package androidx.media3.exoplayer;

import java.io.IOException;
import p037c1.C1774a;
import p356x1.C3265e;
import p356x1.C3278s;

/* JADX INFO: compiled from: MediaPeriodHolder.java */
/* JADX INFO: loaded from: classes.dex */
final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p356x1.C f17524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p356x1.b0[] f17526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z f17529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f17531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v0[] f17532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final B1.F f17533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q0 f17534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Y f17535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private p356x1.m0 f17536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private B1.G f17537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f17538o;

    /* JADX INFO: compiled from: MediaPeriodHolder.java */
    interface a {
        Y a(Z z10, long j10);
    }

    public Y(v0[] v0VarArr, long j10, B1.F f10, C1.b bVar, q0 q0Var, Z z10, B1.G g10) {
        this.f17532i = v0VarArr;
        this.f17538o = j10;
        this.f17533j = f10;
        this.f17534k = q0Var;
        x1.D.b bVar2 = z10.f17539a;
        this.f17525b = bVar2.f48796a;
        this.f17529f = z10;
        this.f17536m = p356x1.m0.f49113d;
        this.f17537n = g10;
        this.f17526c = new p356x1.b0[v0VarArr.length];
        this.f17531h = new boolean[v0VarArr.length];
        this.f17524a = f(bVar2, q0Var, bVar, z10.f17540b, z10.f17542d);
    }

    private void c(p356x1.b0[] b0VarArr) {
        int i10 = 0;
        while (true) {
            v0[] v0VarArr = this.f17532i;
            if (i10 >= v0VarArr.length) {
                return;
            }
            if (v0VarArr[i10].a() == -2 && this.f17537n.c(i10)) {
                b0VarArr[i10] = new C3278s();
            }
            i10++;
        }
    }

    private static p356x1.C f(x1.D.b bVar, q0 q0Var, C1.b bVar2, long j10, long j11) {
        p356x1.C cH = q0Var.h(bVar, bVar2, j10);
        return j11 != -9223372036854775807L ? new C3265e(cH, true, 0L, j11) : cH;
    }

    private void g() {
        if (!t()) {
            return;
        }
        int i10 = 0;
        while (true) {
            B1.G g10 = this.f17537n;
            if (i10 >= g10.f730a) {
                return;
            }
            boolean zC = g10.c(i10);
            B1.z zVar = this.f17537n.f732c[i10];
            if (zC && zVar != null) {
                zVar.disable();
            }
            i10++;
        }
    }

    private void h(p356x1.b0[] b0VarArr) {
        int i10 = 0;
        while (true) {
            v0[] v0VarArr = this.f17532i;
            if (i10 >= v0VarArr.length) {
                return;
            }
            if (v0VarArr[i10].a() == -2) {
                b0VarArr[i10] = null;
            }
            i10++;
        }
    }

    private void i() {
        if (!t()) {
            return;
        }
        int i10 = 0;
        while (true) {
            B1.G g10 = this.f17537n;
            if (i10 >= g10.f730a) {
                return;
            }
            boolean zC = g10.c(i10);
            B1.z zVar = this.f17537n.f732c[i10];
            if (zC && zVar != null) {
                zVar.enable();
            }
            i10++;
        }
    }

    private boolean t() {
        return this.f17535l == null;
    }

    private static void w(q0 q0Var, p356x1.C c10) {
        try {
            if (c10 instanceof C3265e) {
                q0Var.A(((C3265e) c10).f49008q);
            } else {
                q0Var.A(c10);
            }
        } catch (RuntimeException e10) {
            p037c1.r.e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public long A(long j10) {
        return j10 - m();
    }

    public long B(long j10) {
        return j10 + m();
    }

    public void C() {
        p356x1.C c10 = this.f17524a;
        if (c10 instanceof C3265e) {
            long j10 = this.f17529f.f17542d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C3265e) c10).w(0L, j10);
        }
    }

    public long a(B1.G g10, long j10, boolean z10) {
        return b(g10, j10, z10, new boolean[this.f17532i.length]);
    }

    public long b(B1.G g10, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= g10.f730a) {
                break;
            }
            boolean[] zArr2 = this.f17531h;
            if (z10 || !g10.b(this.f17537n, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        h(this.f17526c);
        g();
        this.f17537n = g10;
        i();
        long jS = this.f17524a.s(g10.f732c, this.f17531h, this.f17526c, zArr, j10);
        c(this.f17526c);
        this.f17528e = false;
        int i11 = 0;
        while (true) {
            p356x1.b0[] b0VarArr = this.f17526c;
            if (i11 >= b0VarArr.length) {
                return jS;
            }
            if (b0VarArr[i11] != null) {
                C1774a.h(g10.c(i11));
                if (this.f17532i[i11].a() != -2) {
                    this.f17528e = true;
                }
            } else {
                C1774a.h(g10.f732c[i11] == null);
            }
            i11++;
        }
    }

    public boolean d(Z z10) {
        if (b0.d(this.f17529f.f17543e, z10.f17543e)) {
            Z z11 = this.f17529f;
            if (z11.f17540b == z10.f17540b && z11.f17539a.equals(z10.f17539a)) {
                return true;
            }
        }
        return false;
    }

    public void e(long j10, float f10, long j11) {
        C1774a.h(t());
        this.f17524a.c(new X.b().f(A(j10)).g(f10).e(j11).d());
    }

    public long j() {
        if (!this.f17527d) {
            return this.f17529f.f17540b;
        }
        long jF = this.f17528e ? this.f17524a.f() : Long.MIN_VALUE;
        return jF == Long.MIN_VALUE ? this.f17529f.f17543e : jF;
    }

    public Y k() {
        return this.f17535l;
    }

    public long l() {
        if (this.f17527d) {
            return this.f17524a.d();
        }
        return 0L;
    }

    public long m() {
        return this.f17538o;
    }

    public long n() {
        return this.f17529f.f17540b + this.f17538o;
    }

    public p356x1.m0 o() {
        return this.f17536m;
    }

    public B1.G p() {
        return this.f17537n;
    }

    public void q(float f10, Z0.Y y10) {
        this.f17527d = true;
        this.f17536m = this.f17524a.t();
        B1.G gX = x(f10, y10);
        Z z10 = this.f17529f;
        long jMax = z10.f17540b;
        long j10 = z10.f17543e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jA = a(gX, jMax, false);
        long j11 = this.f17538o;
        Z z11 = this.f17529f;
        this.f17538o = j11 + (z11.f17540b - jA);
        this.f17529f = z11.b(jA);
    }

    public boolean r() {
        try {
            if (this.f17527d) {
                for (p356x1.b0 b0Var : this.f17526c) {
                    if (b0Var != null) {
                        b0Var.a();
                    }
                }
            } else {
                this.f17524a.k();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        return this.f17527d && (!this.f17528e || this.f17524a.f() == Long.MIN_VALUE);
    }

    public void u(long j10) {
        C1774a.h(t());
        if (this.f17527d) {
            this.f17524a.h(A(j10));
        }
    }

    public void v() {
        g();
        w(this.f17534k, this.f17524a);
    }

    public B1.G x(float f10, Z0.Y y10) {
        B1.G gK = this.f17533j.k(this.f17532i, o(), this.f17529f.f17539a, y10);
        for (int i10 = 0; i10 < gK.f730a; i10++) {
            boolean z10 = true;
            if (gK.c(i10)) {
                if (gK.f732c[i10] == null && this.f17532i[i10].a() != -2) {
                    z10 = false;
                }
                C1774a.h(z10);
            } else {
                C1774a.h(gK.f732c[i10] == null);
            }
        }
        for (B1.z zVar : gK.f732c) {
            if (zVar != null) {
                zVar.p(f10);
            }
        }
        return gK;
    }

    public void y(Y y10) {
        if (y10 == this.f17535l) {
            return;
        }
        g();
        this.f17535l = y10;
        i();
    }

    public void z(long j10) {
        this.f17538o = j10;
    }
}
