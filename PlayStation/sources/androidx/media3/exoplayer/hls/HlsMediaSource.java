package androidx.media3.exoplayer.hls;

import Z0.A;
import Z0.F;
import Z0.T;
import android.os.Looper;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;
import p054d2.r;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p221o1.C3051l;
import p221o1.u;
import p221o1.w;
import p356x1.AbstractC3261a;
import p356x1.C;
import p356x1.C3271k;
import p356x1.D;
import p356x1.InterfaceC3270j;
import p356x1.K;
import p356x1.L;
import p356x1.e0;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC3261a implements q1.k.e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p236p1.e f17822A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p236p1.d f17823B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final InterfaceC3270j f17824C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final C1.e f17825D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final u f17826E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C1.k f17827F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f17828G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final int f17829H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f17830I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p251q1.k f17831J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final long f17832K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final long f17833L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private A.g f17834M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private H f17835N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private A f17836O;

    public static final class Factory implements L {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final /* synthetic */ int f17837p = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p236p1.d f17838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p236p1.e f17839d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p251q1.j f17840e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private q1.k.a f17841f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC3270j f17842g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private C1.e.a f17843h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f17844i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private C1.k f17845j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f17846k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f17847l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f17848m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f17849n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f17850o;

        public Factory(InterfaceC2176g.a aVar) {
            this(new p236p1.b(aVar));
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource d(A a10) {
            C1774a.f(a10.f11673b);
            p251q1.j jVar = this.f17840e;
            List<T> list = a10.f11673b.f11775e;
            p251q1.j eVar = !list.isEmpty() ? new p251q1.e(jVar, list) : jVar;
            C1.e.a aVar = this.f17843h;
            C1.e eVarA = aVar == null ? null : aVar.a(a10);
            p236p1.d dVar = this.f17838c;
            p236p1.e eVar2 = this.f17839d;
            InterfaceC3270j interfaceC3270j = this.f17842g;
            u uVarA = this.f17844i.a(a10);
            C1.k kVar = this.f17845j;
            return new HlsMediaSource(a10, dVar, eVar2, interfaceC3270j, eVarA, uVarA, kVar, this.f17841f.a(this.f17838c, kVar, eVar), this.f17849n, this.f17846k, this.f17847l, this.f17848m, this.f17850o);
        }

        @Override // x1.D.a
        @Deprecated
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f17839d.b(z10);
            return this;
        }

        public Factory i(boolean z10) {
            this.f17846k = z10;
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory c(C1.e.a aVar) {
            this.f17843h = (C1.e.a) C1774a.f(aVar);
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory e(w wVar) {
            this.f17844i = (w) C1774a.g(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory f(C1.k kVar) {
            this.f17845j = (C1.k) C1774a.g(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory a(r.a aVar) {
            this.f17839d.a((r.a) C1774a.f(aVar));
            return this;
        }

        public Factory(p236p1.d dVar) {
            this.f17838c = (p236p1.d) C1774a.f(dVar);
            this.f17844i = new C3051l();
            this.f17840e = new p251q1.a();
            this.f17841f = p251q1.c.f44606I;
            this.f17839d = p236p1.e.f42259a;
            this.f17845j = new C1.j();
            this.f17842g = new C3271k();
            this.f17847l = 1;
            this.f17849n = -9223372036854775807L;
            this.f17846k = true;
            b(true);
        }
    }

    static {
        F.a("media3.exoplayer.hls");
    }

    private e0 G(p251q1.f fVar, long j10, long j11, d dVar) {
        long jD = fVar.f44643h - this.f17831J.d();
        long j12 = fVar.f44650o ? jD + fVar.f44656u : -9223372036854775807L;
        long jK = K(fVar);
        long j13 = this.f17834M.f11753a;
        N(fVar, S.t(j13 != -9223372036854775807L ? S.c1(j13) : M(fVar, jK), jK, fVar.f44656u + jK));
        return new e0(j10, j11, -9223372036854775807L, j12, fVar.f44656u, jD, L(fVar, jK), true, !fVar.f44650o, fVar.f44639d == 2 && fVar.f44641f, dVar, l(), this.f17834M);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    private e0 H(p251q1.f fVar, long j10, long j11, d dVar) {
        long j12;
        if (fVar.f44640e == -9223372036854775807L || fVar.f44653r.isEmpty()) {
            j12 = 0;
        } else if (fVar.f44642g) {
            j12 = fVar.f44640e;
        } else {
            long j13 = fVar.f44640e;
            if (j13 == fVar.f44656u) {
                j12 = fVar.f44640e;
            } else {
                j12 = J(fVar.f44653r, j13).f44673x;
            }
        }
        long j14 = j12;
        long j15 = fVar.f44656u;
        return new e0(j10, j11, -9223372036854775807L, j15, j15, 0L, j14, true, false, true, dVar, l(), null);
    }

    private static q1.f.b I(List<q1.f.b> list, long j10) {
        q1.f.b bVar = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            q1.f.b bVar2 = list.get(i10);
            long j11 = bVar2.f44673x;
            if (j11 > j10 || !bVar2.f44658E) {
                if (j11 > j10) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    private static q1.f.d J(List<q1.f.d> list, long j10) {
        return list.get(S.i(list, Long.valueOf(j10), true, true));
    }

    private long K(p251q1.f fVar) {
        if (fVar.f44651p) {
            return S.c1(S.n0(this.f17832K)) - fVar.e();
        }
        return 0L;
    }

    private long L(p251q1.f fVar, long j10) {
        long jC1 = fVar.f44640e;
        if (jC1 == -9223372036854775807L) {
            jC1 = (fVar.f44656u + j10) - S.c1(this.f17834M.f11753a);
        }
        if (fVar.f44642g) {
            return jC1;
        }
        q1.f.b bVarI = I(fVar.f44654s, jC1);
        if (bVarI != null) {
            return bVarI.f44673x;
        }
        if (fVar.f44653r.isEmpty()) {
            return 0L;
        }
        q1.f.d dVarJ = J(fVar.f44653r, jC1);
        q1.f.b bVarI2 = I(dVarJ.f44664F, jC1);
        return bVarI2 != null ? bVarI2.f44673x : dVarJ.f44673x;
    }

    private static long M(p251q1.f fVar, long j10) {
        long j11;
        p251q1.f.C0495f c0495f = fVar.f44657v;
        long j12 = fVar.f44640e;
        if (j12 != -9223372036854775807L) {
            j11 = fVar.f44656u - j12;
        } else {
            long j13 = c0495f.f44679d;
            if (j13 == -9223372036854775807L || fVar.f44649n == -9223372036854775807L) {
                long j14 = c0495f.f44678c;
                j11 = j14 != -9223372036854775807L ? j14 : fVar.f44648m * 3;
            } else {
                j11 = j13;
            }
        }
        return j11 + j10;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    private void N(p251q1.f fVar, long j10) {
        boolean z10;
        A.g gVar = l().f11675d;
        if (gVar.f11756d == -3.4028235E38f && gVar.f11757e == -3.4028235E38f) {
            p251q1.f.C0495f c0495f = fVar.f44657v;
            if (c0495f.f44678c == -9223372036854775807L && c0495f.f44679d == -9223372036854775807L) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f17834M = new A.g.a().k(S.M1(j10)).j(z10 ? 1.0f : this.f17834M.f11756d).h(z10 ? 1.0f : this.f17834M.f11757e).f();
    }

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        this.f17835N = h10;
        this.f17826E.a((Looper) C1774a.f(Looper.myLooper()), B());
        this.f17826E.c();
        this.f17831J.n(((A.h) C1774a.f(l().f11673b)).f11771a, y(null), this);
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
        this.f17831J.stop();
        this.f17826E.release();
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        K.a aVarY = y(bVar);
        return new g(this.f17822A, this.f17831J, this.f17823B, this.f17835N, this.f17825D, this.f17826E, w(bVar), this.f17827F, aVarY, bVar2, this.f17824C, this.f17828G, this.f17829H, this.f17830I, B(), this.f17833L);
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        A aL = l();
        A.h hVar = (A.h) C1774a.f(aL.f11673b);
        A.h hVar2 = a10.f11673b;
        return hVar2 != null && hVar2.f11771a.equals(hVar.f11771a) && hVar2.f11775e.equals(hVar.f11775e) && S.f(hVar2.f11773c, hVar.f11773c) && aL.f11675d.equals(a10.f11675d);
    }

    @Override // p356x1.D
    public void e(C c10) {
        ((g) c10).D();
    }

    @Override // q1.k.e
    public void f(p251q1.f fVar) {
        long jM1 = fVar.f44651p ? S.M1(fVar.f44643h) : -9223372036854775807L;
        int i10 = fVar.f44639d;
        long j10 = (i10 == 2 || i10 == 1) ? jM1 : -9223372036854775807L;
        d dVar = new d((p251q1.g) C1774a.f(this.f17831J.f()), fVar);
        E(this.f17831J.e() ? G(fVar, j10, jM1, dVar) : H(fVar, j10, jM1, dVar));
    }

    @Override // p356x1.D
    public synchronized A l() {
        return this.f17836O;
    }

    @Override // p356x1.D
    public void m() {
        this.f17831J.i();
    }

    @Override // p356x1.D
    public synchronized void u(A a10) {
        this.f17836O = a10;
    }

    private HlsMediaSource(A a10, p236p1.d dVar, p236p1.e eVar, InterfaceC3270j interfaceC3270j, C1.e eVar2, u uVar, C1.k kVar, p251q1.k kVar2, long j10, boolean z10, int i10, boolean z11, long j11) {
        this.f17836O = a10;
        this.f17834M = a10.f11675d;
        this.f17823B = dVar;
        this.f17822A = eVar;
        this.f17824C = interfaceC3270j;
        this.f17825D = eVar2;
        this.f17826E = uVar;
        this.f17827F = kVar;
        this.f17831J = kVar2;
        this.f17832K = j10;
        this.f17828G = z10;
        this.f17829H = i10;
        this.f17830I = z11;
        this.f17833L = j11;
    }
}
