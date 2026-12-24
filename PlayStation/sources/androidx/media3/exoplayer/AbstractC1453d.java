package androidx.media3.exoplayer;

import Z0.C1276u;
import p037c1.C1774a;
import p037c1.InterfaceC1778e;
import p161k1.B1;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1453d implements u0, v0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17586A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private p356x1.b0 f17587B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C1276u[] f17588C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f17589D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f17590E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f17592G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f17593H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private v0.a f17595J;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f17597u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p146j1.u f17599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f17600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private B1 f17601y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InterfaceC1778e f17602z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f17596q = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p146j1.r f17598v = new p146j1.r();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f17591F = Long.MIN_VALUE;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Z0.Y f17594I = Z0.Y.f11991a;

    public AbstractC1453d(int i10) {
        this.f17597u = i10;
    }

    private void n0(long j10, boolean z10) {
        this.f17592G = false;
        this.f17590E = j10;
        this.f17591F = j10;
        e0(j10, z10);
    }

    @Override // androidx.media3.exoplayer.u0
    public final void C(C1276u[] c1276uArr, p356x1.b0 b0Var, long j10, long j11, x1.D.b bVar) {
        C1774a.h(!this.f17592G);
        this.f17587B = b0Var;
        if (this.f17591F == Long.MIN_VALUE) {
            this.f17591F = j10;
        }
        this.f17588C = c1276uArr;
        this.f17589D = j11;
        k0(c1276uArr, j10, j11, bVar);
    }

    @Override // androidx.media3.exoplayer.u0
    public final void D(int i10, B1 b10, InterfaceC1778e interfaceC1778e) {
        this.f17600x = i10;
        this.f17601y = b10;
        this.f17602z = interfaceC1778e;
        d0();
    }

    @Override // androidx.media3.exoplayer.v0
    public int F() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.u0
    public final p356x1.b0 H() {
        return this.f17587B;
    }

    @Override // androidx.media3.exoplayer.u0
    public final void I() {
        ((p356x1.b0) C1774a.f(this.f17587B)).a();
    }

    @Override // androidx.media3.exoplayer.u0
    public final long J() {
        return this.f17591F;
    }

    @Override // androidx.media3.exoplayer.u0
    public final void M(long j10) {
        n0(j10, false);
    }

    @Override // androidx.media3.exoplayer.u0
    public final boolean N() {
        return this.f17592G;
    }

    @Override // androidx.media3.exoplayer.u0
    public p146j1.t O() {
        return null;
    }

    @Override // androidx.media3.exoplayer.u0
    public final void P(Z0.Y y10) {
        if (p037c1.S.f(this.f17594I, y10)) {
            return;
        }
        this.f17594I = y10;
        l0(y10);
    }

    protected final C1457h R(Throwable th, C1276u c1276u, int i10) {
        return S(th, c1276u, false, i10);
    }

    protected final C1457h S(Throwable th, C1276u c1276u, boolean z10, int i10) {
        int iQ;
        if (c1276u == null || this.f17593H) {
            iQ = 4;
        } else {
            this.f17593H = true;
            try {
                iQ = v0.Q(b(c1276u));
                this.f17593H = false;
            } catch (C1457h unused) {
                this.f17593H = false;
                iQ = 4;
            } catch (Throwable th2) {
                this.f17593H = false;
                throw th2;
            }
        }
        return C1457h.k(th, getName(), W(), c1276u, iQ, z10, i10);
    }

    protected final InterfaceC1778e T() {
        return (InterfaceC1778e) C1774a.f(this.f17602z);
    }

    protected final p146j1.u U() {
        return (p146j1.u) C1774a.f(this.f17599w);
    }

    protected final p146j1.r V() {
        this.f17598v.a();
        return this.f17598v;
    }

    protected final int W() {
        return this.f17600x;
    }

    protected final long X() {
        return this.f17590E;
    }

    protected final B1 Y() {
        return (B1) C1774a.f(this.f17601y);
    }

    protected final C1276u[] Z() {
        return (C1276u[]) C1774a.f(this.f17588C);
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public final int a() {
        return this.f17597u;
    }

    protected final boolean a0() {
        return h() ? this.f17592G : ((p356x1.b0) C1774a.f(this.f17587B)).g();
    }

    protected abstract void b0();

    @Override // androidx.media3.exoplayer.v0
    public final void d() {
        synchronized (this.f17596q) {
            this.f17595J = null;
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public final void disable() {
        C1774a.h(this.f17586A == 1);
        this.f17598v.a();
        this.f17586A = 0;
        this.f17587B = null;
        this.f17588C = null;
        this.f17592G = false;
        b0();
    }

    protected abstract void e0(long j10, boolean z10);

    protected final void g0() {
        v0.a aVar;
        synchronized (this.f17596q) {
            aVar = this.f17595J;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public final int getState() {
        return this.f17586A;
    }

    @Override // androidx.media3.exoplayer.u0
    public final boolean h() {
        return this.f17591F == Long.MIN_VALUE;
    }

    protected final int m0(p146j1.r rVar, p131i1.f fVar, int i10) {
        int iE = ((p356x1.b0) C1774a.f(this.f17587B)).e(rVar, fVar, i10);
        if (iE == -4) {
            if (fVar.m()) {
                this.f17591F = Long.MIN_VALUE;
                return this.f17592G ? -4 : -3;
            }
            long j10 = fVar.f36817y + this.f17589D;
            fVar.f36817y = j10;
            this.f17591F = Math.max(this.f17591F, j10);
        } else if (iE == -5) {
            C1276u c1276u = (C1276u) C1774a.f(rVar.f37512b);
            if (c1276u.f12342s != Long.MAX_VALUE) {
                rVar.f37512b = c1276u.a().s0(c1276u.f12342s + this.f17589D).K();
            }
        }
        return iE;
    }

    protected int o0(long j10) {
        return ((p356x1.b0) C1774a.f(this.f17587B)).o(j10 - this.f17589D);
    }

    @Override // androidx.media3.exoplayer.u0
    public final void p() {
        this.f17592G = true;
    }

    @Override // androidx.media3.exoplayer.u0
    public final void r(p146j1.u uVar, C1276u[] c1276uArr, p356x1.b0 b0Var, long j10, boolean z10, boolean z11, long j11, long j12, x1.D.b bVar) {
        C1774a.h(this.f17586A == 0);
        this.f17599w = uVar;
        this.f17586A = 1;
        c0(z10, z11);
        C(c1276uArr, b0Var, j11, j12, bVar);
        n0(j11, z10);
    }

    @Override // androidx.media3.exoplayer.u0
    public final void release() {
        C1774a.h(this.f17586A == 0);
        f0();
    }

    @Override // androidx.media3.exoplayer.u0
    public final void reset() {
        C1774a.h(this.f17586A == 0);
        this.f17598v.a();
        h0();
    }

    @Override // androidx.media3.exoplayer.u0
    public final void start() {
        C1774a.h(this.f17586A == 1);
        this.f17586A = 2;
        i0();
    }

    @Override // androidx.media3.exoplayer.u0
    public final void stop() {
        C1774a.h(this.f17586A == 2);
        this.f17586A = 1;
        j0();
    }

    @Override // androidx.media3.exoplayer.v0
    public final void w(v0.a aVar) {
        synchronized (this.f17596q) {
            this.f17595J = aVar;
        }
    }

    protected void d0() {
    }

    protected void f0() {
    }

    protected void h0() {
    }

    protected void i0() {
    }

    protected void j0() {
    }

    @Override // androidx.media3.exoplayer.u0
    public final v0 v() {
        return this;
    }

    protected void l0(Z0.Y y10) {
    }

    @Override // androidx.media3.exoplayer.s0.b
    public void G(int i10, Object obj) {
    }

    protected void c0(boolean z10, boolean z11) {
    }

    protected void k0(C1276u[] c1276uArr, long j10, long j11, x1.D.b bVar) {
    }
}
