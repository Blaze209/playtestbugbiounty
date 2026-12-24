package p356x1;

import C1.j;
import C1.k;
import G1.C0711l;
import Z0.A;
import Z0.Y;
import android.os.Looper;
import p037c1.C1774a;
import p037c1.S;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p161k1.B1;
import p221o1.C3051l;
import p221o1.u;
import p221o1.w;

/* JADX INFO: compiled from: ProgressiveMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC3261a implements V.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final InterfaceC2176g.a f48928A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final P.a f48929B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final u f48930C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final k f48931D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final int f48932E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f48933F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f48934G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f48935H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f48936I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private H f48937J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private A f48938K;

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    class a extends AbstractC3282w {
        a(Y y10) {
            super(y10);
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.b k(int i10, Y.b bVar, boolean z10) {
            super.k(i10, bVar, z10);
            bVar.f12005f = true;
            return bVar;
        }

        @Override // p356x1.AbstractC3282w, Z0.Y
        public Y.d s(int i10, Y.d dVar, long j10) {
            super.s(i10, dVar, j10);
            dVar.f12037k = true;
            return dVar;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    public static final class b implements L {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InterfaceC2176g.a f48940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private P.a f48941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private w f48942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k f48943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f48944g;

        public b(InterfaceC2176g.a aVar) {
            this(aVar, new C0711l());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ P i(G1.u uVar, B1 b10) {
            return new C3264d(uVar);
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public W d(A a10) {
            C1774a.f(a10.f11673b);
            return new W(a10, this.f48940c, this.f48941d, this.f48942e.a(a10), this.f48943f, this.f48944g, null);
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b e(w wVar) {
            this.f48942e = (w) C1774a.g(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b f(k kVar) {
            this.f48943f = (k) C1774a.g(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(InterfaceC2176g.a aVar, final G1.u uVar) {
            this(aVar, new P.a() { // from class: x1.X
                @Override // x1.P.a
                public final P a(B1 b10) {
                    return W.b.i(uVar, b10);
                }
            });
        }

        public b(InterfaceC2176g.a aVar, P.a aVar2) {
            this(aVar, aVar2, new C3051l(), new j(), 1048576);
        }

        public b(InterfaceC2176g.a aVar, P.a aVar2, w wVar, k kVar, int i10) {
            this.f48940c = aVar;
            this.f48941d = aVar2;
            this.f48942e = wVar;
            this.f48943f = kVar;
            this.f48944g = i10;
        }
    }

    /* synthetic */ W(A a10, InterfaceC2176g.a aVar, P.a aVar2, u uVar, k kVar, int i10, a aVar3) {
        this(a10, aVar, aVar2, uVar, kVar, i10);
    }

    private A.h G() {
        return (A.h) C1774a.f(l().f11673b);
    }

    private void H() {
        Y e0Var = new e0(this.f48934G, this.f48935H, false, this.f48936I, null, l());
        if (this.f48933F) {
            e0Var = new a(e0Var);
        }
        E(e0Var);
    }

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        this.f48937J = h10;
        this.f48930C.a((Looper) C1774a.f(Looper.myLooper()), B());
        this.f48930C.c();
        H();
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
        this.f48930C.release();
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        InterfaceC2176g interfaceC2176gA = this.f48928A.a();
        H h10 = this.f48937J;
        if (h10 != null) {
            interfaceC2176gA.k(h10);
        }
        A.h hVarG = G();
        return new V(hVarG.f11771a, interfaceC2176gA, this.f48929B.a(B()), this.f48930C, w(bVar), this.f48931D, y(bVar), this, bVar2, hVarG.f11776f, this.f48932E, S.c1(hVarG.f11780j));
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        A.h hVarG = G();
        A.h hVar = a10.f11673b;
        return hVar != null && hVar.f11771a.equals(hVarG.f11771a) && hVar.f11780j == hVarG.f11780j && S.f(hVar.f11776f, hVarG.f11776f);
    }

    @Override // p356x1.D
    public void e(C c10) {
        ((V) c10).g0();
    }

    @Override // x1.V.c
    public void k(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f48934G;
        }
        if (!this.f48933F && this.f48934G == j10 && this.f48935H == z10 && this.f48936I == z11) {
            return;
        }
        this.f48934G = j10;
        this.f48935H = z10;
        this.f48936I = z11;
        this.f48933F = false;
        H();
    }

    @Override // p356x1.D
    public synchronized A l() {
        return this.f48938K;
    }

    @Override // p356x1.D
    public synchronized void u(A a10) {
        this.f48938K = a10;
    }

    private W(A a10, InterfaceC2176g.a aVar, P.a aVar2, u uVar, k kVar, int i10) {
        this.f48938K = a10;
        this.f48928A = aVar;
        this.f48929B = aVar2;
        this.f48930C = uVar;
        this.f48931D = kVar;
        this.f48932E = i10;
        this.f48933F = true;
        this.f48934G = -9223372036854775807L;
    }

    @Override // p356x1.D
    public void m() {
    }
}
