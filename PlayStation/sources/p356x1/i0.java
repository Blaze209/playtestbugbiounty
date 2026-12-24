package p356x1;

import B1.z;
import androidx.media3.exoplayer.X;
import p037c1.C1774a;
import p131i1.f;
import p146j1.r;
import p146j1.w;

/* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class i0 implements C, C.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C f49103q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f49104u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C.a f49105v;

    /* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
    private static final class a implements b0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final b0 f49106q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final long f49107u;

        public a(b0 b0Var, long j10) {
            this.f49106q = b0Var;
            this.f49107u = j10;
        }

        @Override // p356x1.b0
        public void a() {
            this.f49106q.a();
        }

        public b0 b() {
            return this.f49106q;
        }

        @Override // p356x1.b0
        public int e(r rVar, f fVar, int i10) {
            int iE = this.f49106q.e(rVar, fVar, i10);
            if (iE == -4) {
                fVar.f36817y += this.f49107u;
            }
            return iE;
        }

        @Override // p356x1.b0
        public boolean g() {
            return this.f49106q.g();
        }

        @Override // p356x1.b0
        public int o(long j10) {
            return this.f49106q.o(j10 - this.f49107u);
        }
    }

    public i0(C c10, long j10) {
        this.f49103q = c10;
        this.f49104u = j10;
    }

    public C a() {
        return this.f49103q;
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        return this.f49103q.b(j10 - this.f49104u, wVar) + this.f49104u;
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        return this.f49103q.c(x10.a().f(x10.f17518a - this.f49104u).d());
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        long jD = this.f49103q.d();
        if (jD == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f49104u + jD;
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        long jF = this.f49103q.f();
        if (jF == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f49104u + jF;
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
        this.f49103q.h(j10 - this.f49104u);
    }

    @Override // x1.C.a
    public void i(C c10) {
        ((C.a) C1774a.f(this.f49105v)).i(this);
    }

    @Override // p356x1.C
    public void k() {
        this.f49103q.k();
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f49103q.l();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f49105v = aVar;
        this.f49103q.m(this, j10 - this.f49104u);
    }

    @Override // p356x1.C
    public long n(long j10) {
        return this.f49103q.n(j10 - this.f49104u) + this.f49104u;
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) C1774a.f(this.f49105v)).g(this);
    }

    @Override // p356x1.C
    public long r() {
        long jR = this.f49103q.r();
        if (jR == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f49104u + jR;
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        b0[] b0VarArr2 = new b0[b0VarArr.length];
        int i10 = 0;
        while (true) {
            b0 b0VarB = null;
            if (i10 >= b0VarArr.length) {
                break;
            }
            a aVar = (a) b0VarArr[i10];
            if (aVar != null) {
                b0VarB = aVar.b();
            }
            b0VarArr2[i10] = b0VarB;
            i10++;
        }
        long jS = this.f49103q.s(zVarArr, zArr, b0VarArr2, zArr2, j10 - this.f49104u);
        for (int i11 = 0; i11 < b0VarArr.length; i11++) {
            b0 b0Var = b0VarArr2[i11];
            if (b0Var == null) {
                b0VarArr[i11] = null;
            } else {
                b0 b0Var2 = b0VarArr[i11];
                if (b0Var2 == null || ((a) b0Var2).b() != b0Var) {
                    b0VarArr[i11] = new a(b0Var, this.f49104u);
                }
            }
        }
        return jS + this.f49104u;
    }

    @Override // p356x1.C
    public m0 t() {
        return this.f49103q.t();
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        this.f49103q.u(j10 - this.f49104u, z10);
    }
}
