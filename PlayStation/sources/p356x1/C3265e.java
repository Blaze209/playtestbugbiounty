package p356x1;

import B1.z;
import Z0.C1276u;
import Z0.I;
import androidx.media3.exoplayer.X;
import p037c1.C1774a;
import p037c1.S;
import p131i1.f;
import p146j1.r;
import p146j1.w;

/* JADX INFO: renamed from: x1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClippingMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3265e implements C, C.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C f49008q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C.a f49009u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a[] f49010v = new a[0];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f49011w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f49012x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f49013y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C3266f.b f49014z;

    /* JADX INFO: renamed from: x1.e$a */
    /* JADX INFO: compiled from: ClippingMediaPeriod.java */
    private final class a implements b0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final b0 f49015q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f49016u;

        public a(b0 b0Var) {
            this.f49015q = b0Var;
        }

        @Override // p356x1.b0
        public void a() {
            this.f49015q.a();
        }

        public void b() {
            this.f49016u = false;
        }

        @Override // p356x1.b0
        public int e(r rVar, f fVar, int i10) {
            if (C3265e.this.o()) {
                return -3;
            }
            if (this.f49016u) {
                fVar.q(4);
                return -4;
            }
            long jF = C3265e.this.f();
            int iE = this.f49015q.e(rVar, fVar, i10);
            if (iE == -5) {
                C1276u c1276u = (C1276u) C1774a.f(rVar.f37512b);
                int i11 = c1276u.f12316E;
                if (i11 != 0 || c1276u.f12317F != 0) {
                    C3265e c3265e = C3265e.this;
                    if (c3265e.f49012x != 0) {
                        i11 = 0;
                    }
                    rVar.f37512b = c1276u.a().V(i11).W(c3265e.f49013y == Long.MIN_VALUE ? c1276u.f12317F : 0).K();
                }
                return -5;
            }
            long j10 = C3265e.this.f49013y;
            if (j10 == Long.MIN_VALUE || ((iE != -4 || fVar.f36817y < j10) && !(iE == -3 && jF == Long.MIN_VALUE && !fVar.f36816x))) {
                return iE;
            }
            fVar.j();
            fVar.q(4);
            this.f49016u = true;
            return -4;
        }

        @Override // p356x1.b0
        public boolean g() {
            return !C3265e.this.o() && this.f49015q.g();
        }

        @Override // p356x1.b0
        public int o(long j10) {
            if (C3265e.this.o()) {
                return -3;
            }
            return this.f49015q.o(j10);
        }
    }

    public C3265e(C c10, boolean z10, long j10, long j11) {
        this.f49008q = c10;
        this.f49011w = z10 ? j10 : -9223372036854775807L;
        this.f49012x = j10;
        this.f49013y = j11;
    }

    private w a(long j10, w wVar) {
        long jT = S.t(wVar.f37521a, 0L, j10 - this.f49012x);
        long j11 = wVar.f37522b;
        long j12 = this.f49013y;
        long jT2 = S.t(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jT == wVar.f37521a && jT2 == wVar.f37522b) ? wVar : new w(jT, jT2);
    }

    private static boolean v(long j10, z[] zVarArr) {
        if (j10 != 0) {
            for (z zVar : zVarArr) {
                if (zVar != null) {
                    C1276u c1276uM = zVar.m();
                    if (!I.a(c1276uM.f12337n, c1276uM.f12333j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        long j11 = this.f49012x;
        if (j10 == j11) {
            return j11;
        }
        return this.f49008q.b(j10, a(j10, wVar));
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        return this.f49008q.c(x10);
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        long jD = this.f49008q.d();
        if (jD != Long.MIN_VALUE) {
            long j10 = this.f49013y;
            if (j10 == Long.MIN_VALUE || jD < j10) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        long jF = this.f49008q.f();
        if (jF != Long.MIN_VALUE) {
            long j10 = this.f49013y;
            if (j10 == Long.MIN_VALUE || jF < j10) {
                return jF;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        this.f49008q.h(j10);
    }

    @Override // x1.C.a
    public void i(C c10) {
        if (this.f49014z != null) {
            return;
        }
        ((C.a) C1774a.f(this.f49009u)).i(this);
    }

    @Override // p356x1.C
    public void k() throws C3266f.b {
        C3266f.b bVar = this.f49014z;
        if (bVar != null) {
            throw bVar;
        }
        this.f49008q.k();
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f49008q.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f49009u = aVar;
        this.f49008q.m(this, j10);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // p356x1.C
    public long n(long j10) {
        this.f49011w = -9223372036854775807L;
        boolean z10 = false;
        for (a aVar : this.f49010v) {
            if (aVar != null) {
                aVar.b();
            }
        }
        long jN = this.f49008q.n(j10);
        if (jN == j10) {
            z10 = true;
        } else if (jN >= this.f49012x) {
            long j11 = this.f49013y;
            if (j11 == Long.MIN_VALUE || jN <= j11) {
                z10 = true;
            }
        }
        C1774a.h(z10);
        return jN;
    }

    boolean o() {
        return this.f49011w != -9223372036854775807L;
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) C1774a.f(this.f49009u)).g(this);
    }

    public void q(C3266f.b bVar) {
        this.f49014z = bVar;
    }

    @Override // p356x1.C
    public long r() {
        if (o()) {
            long j10 = this.f49011w;
            this.f49011w = -9223372036854775807L;
            long jR = r();
            return jR != -9223372036854775807L ? jR : j10;
        }
        long jR2 = this.f49008q.r();
        if (jR2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        C1774a.h(jR2 >= this.f49012x);
        long j11 = this.f49013y;
        C1774a.h(j11 == Long.MIN_VALUE || jR2 <= j11);
        return jR2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.f49010v = new a[b0VarArr.length];
        b0[] b0VarArr2 = new b0[b0VarArr.length];
        int i10 = 0;
        while (true) {
            b0 b0Var = null;
            if (i10 >= b0VarArr.length) {
                break;
            }
            a[] aVarArr = this.f49010v;
            a aVar = (a) b0VarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                b0Var = aVar.f49015q;
            }
            b0VarArr2[i10] = b0Var;
            i10++;
        }
        long jS = this.f49008q.s(zVarArr, zArr, b0VarArr2, zArr2, j10);
        if (o()) {
            long j12 = this.f49012x;
            if (j10 == j12 && v(j12, zVarArr)) {
                j11 = jS;
            } else {
                j11 = -9223372036854775807L;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.f49011w = j11;
        if (jS != j10) {
            if (jS >= this.f49012x) {
                long j13 = this.f49013y;
                z10 = j13 == Long.MIN_VALUE || jS <= j13;
            }
        }
        C1774a.h(z10);
        for (int i11 = 0; i11 < b0VarArr.length; i11++) {
            b0 b0Var2 = b0VarArr2[i11];
            if (b0Var2 == null) {
                this.f49010v[i11] = null;
            } else {
                a[] aVarArr2 = this.f49010v;
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f49015q != b0Var2) {
                    aVarArr2[i11] = new a(b0Var2);
                }
            }
            b0VarArr[i11] = this.f49010v[i11];
        }
        return jS;
    }

    @Override // p356x1.C
    public m0 t() {
        return this.f49008q.t();
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        this.f49008q.u(j10, z10);
    }

    public void w(long j10, long j11) {
        this.f49012x = j10;
        this.f49013y = j11;
    }
}
