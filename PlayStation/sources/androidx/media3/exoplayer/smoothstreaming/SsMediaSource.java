package androidx.media3.exoplayer.smoothstreaming;

import C1.e;
import C1.j;
import C1.k;
import C1.l;
import C1.m;
import C1.n;
import Z0.A;
import Z0.F;
import Z0.T;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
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
import p356x1.B;
import p356x1.C;
import p356x1.C3271k;
import p356x1.C3284y;
import p356x1.D;
import p356x1.InterfaceC3270j;
import p356x1.K;
import p356x1.L;
import p356x1.e0;

/* JADX INFO: loaded from: classes.dex */
public final class SsMediaSource extends AbstractC3261a implements l.b<n<p341w1.a>> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f18118A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Uri f18119B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final InterfaceC2176g.a f18120C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final b.a f18121D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final InterfaceC3270j f18122E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final e f18123F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final u f18124G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final k f18125H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final long f18126I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final K.a f18127J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final n.a<? extends p341w1.a> f18128K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final ArrayList<d> f18129L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private InterfaceC2176g f18130M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private l f18131N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private m f18132O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private H f18133P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f18134Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private p341w1.a f18135R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Handler f18136S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private A f18137T;

    public static final class Factory implements L {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ int f18138k = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f18139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC2176g.a f18140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC3270j f18141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private e.a f18142f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private w f18143g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private k f18144h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f18145i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private n.a<? extends p341w1.a> f18146j;

        public Factory(InterfaceC2176g.a aVar) {
            this(new androidx.media3.exoplayer.smoothstreaming.a.C0234a(aVar), aVar);
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SsMediaSource d(A a10) {
            C1774a.f(a10.f11673b);
            n.a bVar = this.f18146j;
            if (bVar == null) {
                bVar = new p341w1.b();
            }
            List<T> list = a10.f11673b.f11775e;
            n.a bVar2 = !list.isEmpty() ? new p311u1.b(bVar, list) : bVar;
            e.a aVar = this.f18142f;
            return new SsMediaSource(a10, null, this.f18140d, bVar2, this.f18139c, this.f18141e, aVar == null ? null : aVar.a(a10), this.f18143g.a(a10), this.f18144h, this.f18145i);
        }

        @Override // x1.D.a
        @Deprecated
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f18139c.b(z10);
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory c(e.a aVar) {
            this.f18142f = (e.a) C1774a.f(aVar);
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory e(w wVar) {
            this.f18143g = (w) C1774a.g(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory f(k kVar) {
            this.f18144h = (k) C1774a.g(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory a(r.a aVar) {
            this.f18139c.a((r.a) C1774a.f(aVar));
            return this;
        }

        public Factory(b.a aVar, InterfaceC2176g.a aVar2) {
            this.f18139c = (b.a) C1774a.f(aVar);
            this.f18140d = aVar2;
            this.f18143g = new C3051l();
            this.f18144h = new j();
            this.f18145i = 30000L;
            this.f18141e = new C3271k();
            b(true);
        }
    }

    static {
        F.a("media3.exoplayer.smoothstreaming");
    }

    private void K() {
        e0 e0Var;
        for (int i10 = 0; i10 < this.f18129L.size(); i10++) {
            this.f18129L.get(i10).y(this.f18135R);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (w1.a.b bVar : this.f18135R.f47950f) {
            if (bVar.f47966k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.f47966k - 1) + bVar.c(bVar.f47966k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j10 = this.f18135R.f47948d ? -9223372036854775807L : 0L;
            p341w1.a aVar = this.f18135R;
            boolean z10 = aVar.f47948d;
            e0Var = new e0(j10, 0L, 0L, 0L, true, z10, z10, aVar, l());
        } else {
            p341w1.a aVar2 = this.f18135R;
            if (aVar2.f47948d) {
                long j11 = aVar2.f47952h;
                if (j11 != -9223372036854775807L && j11 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j11);
                }
                long j12 = jMax2;
                long j13 = jMax - j12;
                long jC1 = j13 - S.c1(this.f18126I);
                if (jC1 < 5000000) {
                    jC1 = Math.min(5000000L, j13 / 2);
                }
                e0Var = new e0(-9223372036854775807L, j13, j12, jC1, true, true, true, this.f18135R, l());
            } else {
                long j14 = aVar2.f47951g;
                long j15 = j14 != -9223372036854775807L ? j14 : jMax - jMax2;
                e0Var = new e0(jMax2 + j15, j15, jMax2, 0L, true, false, false, this.f18135R, l());
            }
        }
        E(e0Var);
    }

    private void L() {
        if (this.f18135R.f47948d) {
            this.f18136S.postDelayed(new Runnable() { // from class: v1.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47761q.M();
                }
            }, Math.max(0L, (this.f18134Q + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        if (this.f18131N.i()) {
            return;
        }
        n nVar = new n(this.f18130M, this.f18119B, 4, this.f18128K);
        this.f18127J.y(new C3284y(nVar.f1244a, nVar.f1245b, this.f18131N.n(nVar, this, this.f18125H.d(nVar.f1246c))), nVar.f1246c);
    }

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        this.f18133P = h10;
        this.f18124G.a(Looper.myLooper(), B());
        this.f18124G.c();
        if (this.f18118A) {
            this.f18132O = new m.a();
            K();
            return;
        }
        this.f18130M = this.f18120C.a();
        l lVar = new l("SsMediaSource");
        this.f18131N = lVar;
        this.f18132O = lVar;
        this.f18136S = S.D();
        M();
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
        this.f18135R = this.f18118A ? this.f18135R : null;
        this.f18130M = null;
        this.f18134Q = 0L;
        l lVar = this.f18131N;
        if (lVar != null) {
            lVar.l();
            this.f18131N = null;
        }
        Handler handler = this.f18136S;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f18136S = null;
        }
        this.f18124G.release();
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void j(n<p341w1.a> nVar, long j10, long j11, boolean z10) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        this.f18125H.c(nVar.f1244a);
        this.f18127J.p(c3284y, nVar.f1246c);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void q(n<p341w1.a> nVar, long j10, long j11) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        this.f18125H.c(nVar.f1244a);
        this.f18127J.s(c3284y, nVar.f1246c);
        this.f18135R = nVar.e();
        this.f18134Q = j10 - j11;
        K();
        L();
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public l.c p(n<p341w1.a> nVar, long j10, long j11, IOException iOException, int i10) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        long jA = this.f18125H.a(new k.c(c3284y, new B(nVar.f1246c), iOException, i10));
        l.c cVarH = jA == -9223372036854775807L ? l.f1227g : l.h(false, jA);
        boolean zC = cVarH.c();
        this.f18127J.w(c3284y, nVar.f1246c, iOException, !zC);
        if (!zC) {
            this.f18125H.c(nVar.f1244a);
        }
        return cVarH;
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        K.a aVarY = y(bVar);
        d dVar = new d(this.f18135R, this.f18121D, this.f18133P, this.f18122E, this.f18123F, this.f18124G, w(bVar), this.f18125H, aVarY, this.f18132O, bVar2);
        this.f18129L.add(dVar);
        return dVar;
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        A.h hVar = (A.h) C1774a.f(l().f11673b);
        A.h hVar2 = a10.f11673b;
        return hVar2 != null && hVar2.f11771a.equals(hVar.f11771a) && hVar2.f11775e.equals(hVar.f11775e) && S.f(hVar2.f11773c, hVar.f11773c);
    }

    @Override // p356x1.D
    public void e(C c10) {
        ((d) c10).x();
        this.f18129L.remove(c10);
    }

    @Override // p356x1.D
    public synchronized A l() {
        return this.f18137T;
    }

    @Override // p356x1.D
    public void m() {
        this.f18132O.a();
    }

    @Override // p356x1.D
    public synchronized void u(A a10) {
        this.f18137T = a10;
    }

    private SsMediaSource(A a10, p341w1.a aVar, InterfaceC2176g.a aVar2, n.a<? extends p341w1.a> aVar3, b.a aVar4, InterfaceC3270j interfaceC3270j, e eVar, u uVar, k kVar, long j10) {
        C1774a.h(aVar == null || !aVar.f47948d);
        this.f18137T = a10;
        A.h hVar = (A.h) C1774a.f(a10.f11673b);
        this.f18135R = aVar;
        this.f18119B = hVar.f11771a.equals(Uri.EMPTY) ? null : S.J(hVar.f11771a);
        this.f18120C = aVar2;
        this.f18128K = aVar3;
        this.f18121D = aVar4;
        this.f18122E = interfaceC3270j;
        this.f18123F = eVar;
        this.f18124G = uVar;
        this.f18125H = kVar;
        this.f18126I = j10;
        this.f18127J = y(null);
        this.f18118A = aVar != null;
        this.f18129L = new ArrayList<>();
    }
}
