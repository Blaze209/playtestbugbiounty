package p356x1;

import B1.z;
import C1.k;
import C1.l;
import Z0.C1276u;
import Z0.I;
import Z0.a0;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p037c1.C1774a;
import p037c1.S;
import p085f1.F;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.n;
import p085f1.o;
import p131i1.f;
import p146j1.r;
import p146j1.w;

/* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class f0 implements C, l.b<c> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final long f49049A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final C1276u f49051C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final boolean f49052D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    boolean f49053E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    byte[] f49054F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int f49055G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o f49056q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC2176g.a f49057u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final H f49058v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final k f49059w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final K.a f49060x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final m0 f49061y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ArrayList<b> f49062z = new ArrayList<>();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final l f49050B = new l("SingleSampleMediaPeriod");

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    private final class b implements b0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f49063q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f49064u;

        private b() {
        }

        private void b() {
            if (this.f49064u) {
                return;
            }
            f0.this.f49060x.h(I.k(f0.this.f49051C.f12337n), f0.this.f49051C, 0, null, 0L);
            this.f49064u = true;
        }

        @Override // p356x1.b0
        public void a() throws IOException {
            f0 f0Var = f0.this;
            if (f0Var.f49052D) {
                return;
            }
            f0Var.f49050B.a();
        }

        public void c() {
            if (this.f49063q == 2) {
                this.f49063q = 1;
            }
        }

        @Override // p356x1.b0
        public int e(r rVar, f fVar, int i10) {
            b();
            f0 f0Var = f0.this;
            boolean z10 = f0Var.f49053E;
            if (z10 && f0Var.f49054F == null) {
                this.f49063q = 2;
            }
            int i11 = this.f49063q;
            if (i11 == 2) {
                fVar.h(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                rVar.f37512b = f0Var.f49051C;
                this.f49063q = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            C1774a.f(f0Var.f49054F);
            fVar.h(1);
            fVar.f36817y = 0L;
            if ((i10 & 4) == 0) {
                fVar.u(f0.this.f49055G);
                ByteBuffer byteBuffer = fVar.f36815w;
                f0 f0Var2 = f0.this;
                byteBuffer.put(f0Var2.f49054F, 0, f0Var2.f49055G);
            }
            if ((i10 & 1) == 0) {
                this.f49063q = 2;
            }
            return -4;
        }

        @Override // p356x1.b0
        public boolean g() {
            return f0.this.f49053E;
        }

        @Override // p356x1.b0
        public int o(long j10) {
            b();
            if (j10 <= 0 || this.f49063q == 2) {
                return 0;
            }
            this.f49063q = 2;
            return 1;
        }
    }

    public f0(o oVar, InterfaceC2176g.a aVar, H h10, C1276u c1276u, long j10, k kVar, K.a aVar2, boolean z10) {
        this.f49056q = oVar;
        this.f49057u = aVar;
        this.f49058v = h10;
        this.f49051C = c1276u;
        this.f49049A = j10;
        this.f49059w = kVar;
        this.f49060x = aVar2;
        this.f49052D = z10;
        this.f49061y = new m0(new a0(c1276u));
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        if (this.f49053E || this.f49050B.j() || this.f49050B.i()) {
            return false;
        }
        InterfaceC2176g interfaceC2176gA = this.f49057u.a();
        H h10 = this.f49058v;
        if (h10 != null) {
            interfaceC2176gA.k(h10);
        }
        c cVar = new c(this.f49056q, interfaceC2176gA);
        this.f49060x.z(new C3284y(cVar.f49066a, this.f49056q, this.f49050B.n(cVar, this, this.f49059w.d(1))), 1, -1, this.f49051C, 0, null, 0L, this.f49049A);
        return true;
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return (this.f49053E || this.f49050B.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void j(c cVar, long j10, long j11, boolean z10) {
        F f10 = cVar.f49068c;
        C3284y c3284y = new C3284y(cVar.f49066a, cVar.f49067b, f10.p(), f10.q(), j10, j11, f10.o());
        this.f49059w.c(cVar.f49066a);
        this.f49060x.q(c3284y, 1, -1, null, 0, null, 0L, this.f49049A);
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return this.f49053E ? Long.MIN_VALUE : 0L;
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void q(c cVar, long j10, long j11) {
        this.f49055G = (int) cVar.f49068c.o();
        this.f49054F = (byte[]) C1774a.f(cVar.f49069d);
        this.f49053E = true;
        F f10 = cVar.f49068c;
        C3284y c3284y = new C3284y(cVar.f49066a, cVar.f49067b, f10.p(), f10.q(), j10, j11, this.f49055G);
        this.f49059w.c(cVar.f49066a);
        this.f49060x.t(c3284y, 1, -1, this.f49051C, 0, null, 0L, this.f49049A);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public l.c p(c cVar, long j10, long j11, IOException iOException, int i10) {
        l.c cVarH;
        F f10 = cVar.f49068c;
        C3284y c3284y = new C3284y(cVar.f49066a, cVar.f49067b, f10.p(), f10.q(), j10, j11, f10.o());
        long jA = this.f49059w.a(new k.c(c3284y, new B(1, -1, this.f49051C, 0, null, 0L, S.M1(this.f49049A)), iOException, i10));
        boolean z10 = jA == -9223372036854775807L || i10 >= this.f49059w.d(1);
        if (this.f49052D && z10) {
            p037c1.r.j("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f49053E = true;
            cVarH = l.f1226f;
        } else {
            cVarH = jA != -9223372036854775807L ? l.h(false, jA) : l.f1227g;
        }
        l.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.f49060x.v(c3284y, 1, -1, this.f49051C, 0, null, 0L, this.f49049A, iOException, !zC);
        if (!zC) {
            this.f49059w.c(cVar.f49066a);
        }
        return cVar2;
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f49050B.j();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        aVar.i(this);
    }

    @Override // p356x1.C
    public long n(long j10) {
        for (int i10 = 0; i10 < this.f49062z.size(); i10++) {
            this.f49062z.get(i10).c();
        }
        return j10;
    }

    public void o() {
        this.f49050B.l();
    }

    @Override // p356x1.C
    public long r() {
        return -9223372036854775807L;
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            if (b0Var != null && (zVarArr[i10] == null || !zArr[i10])) {
                this.f49062z.remove(b0Var);
                b0VarArr[i10] = null;
            }
            if (b0VarArr[i10] == null && zVarArr[i10] != null) {
                b bVar = new b();
                this.f49062z.add(bVar);
                b0VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // p356x1.C
    public m0 t() {
        return this.f49061y;
    }

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    static final class c implements l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f49066a = C3284y.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f49067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final F f49068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f49069d;

        public c(o oVar, InterfaceC2176g interfaceC2176g) {
            this.f49067b = oVar;
            this.f49068c = new F(interfaceC2176g);
        }

        @Override // C1.l.e
        public void b() {
            this.f49068c.r();
            try {
                this.f49068c.a(this.f49067b);
                int i10 = 0;
                while (i10 != -1) {
                    int iO = (int) this.f49068c.o();
                    byte[] bArr = this.f49069d;
                    if (bArr == null) {
                        this.f49069d = new byte[1024];
                    } else if (iO == bArr.length) {
                        this.f49069d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    F f10 = this.f49068c;
                    byte[] bArr2 = this.f49069d;
                    i10 = f10.read(bArr2, iO, bArr2.length - iO);
                }
            } finally {
                n.a(this.f49068c);
            }
        }

        @Override // C1.l.e
        public void c() {
        }
    }

    @Override // p356x1.C
    public void k() {
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        return j10;
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
    }
}
