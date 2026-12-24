package androidx.media3.exoplayer;

import T8.AbstractC1093y;
import Z0.C1276u;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p037c1.C1774a;
import p037c1.InterfaceC1778e;
import p037c1.InterfaceC1787n;
import p161k1.B1;
import p161k1.InterfaceC2855a;
import p221o1.InterfaceC3052m;
import p356x1.C3262b;

/* JADX INFO: compiled from: ExoPlayerImplInternal.java */
/* JADX INFO: loaded from: classes.dex */
final class V implements Handler.Callback, x1.C.a, B1.F.a, q0.d, C1456g.a, s0.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final long f17431q0 = p037c1.S.M1(10000);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final InterfaceC1787n f17432A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final HandlerThread f17433B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Looper f17434C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Z0.Y.d f17435D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Z0.Y.b f17436E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f17437F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f17438G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final C1456g f17439H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final ArrayList<d> f17440I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final InterfaceC1778e f17441J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final f f17442K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final b0 f17443L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final q0 f17444M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final p146j1.s f17445N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final long f17446O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final B1 f17447P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final boolean f17448Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private p146j1.w f17449R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private r0 f17450S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private e f17451T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f17452U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f17453V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f17454W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f17455X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f17457Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f17458a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f17459b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f17460c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f17461d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f17462e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f17463f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private h f17464g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private long f17465h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f17466i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f17467j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f17468k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private C1457h f17469l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f17470m0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ExoPlayer.c f17472o0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u0[] f17474q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Set<u0> f17475u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final v0[] f17476v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final B1.F f17477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final B1.G f17478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final W f17479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C1.d f17480z;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f17471n0 = -9223372036854775807L;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private long f17456Y = -9223372036854775807L;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Z0.Y f17473p0 = Z0.Y.f11991a;

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    class a implements u0.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.u0.a
        public void a() {
            V.this.f17461d0 = true;
        }

        @Override // androidx.media3.exoplayer.u0.a
        public void b() {
            if (V.this.f17448Q || V.this.f17462e0) {
                V.this.f17432A.f(2);
            }
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<q0.c> f17482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p356x1.d0 f17483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f17485d;

        /* synthetic */ b(List list, p356x1.d0 d0Var, int i10, long j10, a aVar) {
            this(list, d0Var, i10, j10);
        }

        private b(List<q0.c> list, p356x1.d0 d0Var, int i10, long j10) {
            this.f17482a = list;
            this.f17483b = d0Var;
            this.f17484c = i10;
            this.f17485d = j10;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p356x1.d0 f17489d;

        public c(int i10, int i11, int i12, p356x1.d0 d0Var) {
            this.f17486a = i10;
            this.f17487b = i11;
            this.f17488c = i12;
            this.f17489d = d0Var;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final s0 f17490q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f17491u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public long f17492v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f17493w;

        public d(s0 s0Var) {
            this.f17490q = s0Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f17493w;
            if ((obj == null) != (dVar.f17493w == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f17491u - dVar.f17491u;
            return i10 != 0 ? i10 : p037c1.S.q(this.f17492v, dVar.f17492v);
        }

        public void d(int i10, long j10, Object obj) {
            this.f17491u = i10;
            this.f17492v = j10;
            this.f17493w = obj;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f17494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r0 f17495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f17497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17498e;

        public e(r0 r0Var) {
            this.f17495b = r0Var;
        }

        public void b(int i10) {
            this.f17494a |= i10 > 0;
            this.f17496c += i10;
        }

        public void c(r0 r0Var) {
            this.f17494a |= this.f17495b != r0Var;
            this.f17495b = r0Var;
        }

        public void d(int i10) {
            if (this.f17497d && this.f17498e != 5) {
                C1774a.a(i10 == 5);
                return;
            }
            this.f17494a = true;
            this.f17497d = true;
            this.f17498e = i10;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public interface f {
        void a(e eVar);
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x1.D.b f17499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f17500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f17501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f17502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f17503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f17504f;

        public g(x1.D.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f17499a = bVar;
            this.f17500b = j10;
            this.f17501c = j11;
            this.f17502d = z10;
            this.f17503e = z11;
            this.f17504f = z12;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z0.Y f17505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f17507c;

        public h(Z0.Y y10, int i10, long j10) {
            this.f17505a = y10;
            this.f17506b = i10;
            this.f17507c = j10;
        }
    }

    public V(u0[] u0VarArr, B1.F f10, B1.G g10, W w10, C1.d dVar, int i10, boolean z10, InterfaceC2855a interfaceC2855a, p146j1.w wVar, p146j1.s sVar, long j10, boolean z11, boolean z12, Looper looper, InterfaceC1778e interfaceC1778e, f fVar, B1 b10, Looper looper2, ExoPlayer.c cVar) {
        this.f17442K = fVar;
        this.f17474q = u0VarArr;
        this.f17477w = f10;
        this.f17478x = g10;
        this.f17479y = w10;
        this.f17480z = dVar;
        this.f17458a0 = i10;
        this.f17459b0 = z10;
        this.f17449R = wVar;
        this.f17445N = sVar;
        this.f17446O = j10;
        this.f17470m0 = j10;
        this.f17453V = z11;
        this.f17448Q = z12;
        this.f17441J = interfaceC1778e;
        this.f17447P = b10;
        this.f17472o0 = cVar;
        this.f17437F = w10.j(b10);
        this.f17438G = w10.o(b10);
        r0 r0VarK = r0.k(g10);
        this.f17450S = r0VarK;
        this.f17451T = new e(r0VarK);
        this.f17476v = new v0[u0VarArr.length];
        v0.a aVarD = f10.d();
        for (int i11 = 0; i11 < u0VarArr.length; i11++) {
            u0VarArr[i11].D(i11, b10, interfaceC1778e);
            this.f17476v[i11] = u0VarArr[i11].v();
            if (aVarD != null) {
                this.f17476v[i11].w(aVarD);
            }
        }
        this.f17439H = new C1456g(this, interfaceC1778e);
        this.f17440I = new ArrayList<>();
        this.f17475u = T8.a0.h();
        this.f17435D = new Z0.Y.d();
        this.f17436E = new Z0.Y.b();
        f10.e(this, dVar);
        this.f17468k0 = true;
        InterfaceC1787n interfaceC1787nE = interfaceC1778e.e(looper, null);
        this.f17443L = new b0(interfaceC2855a, interfaceC1787nE, new Y.a() { // from class: androidx.media3.exoplayer.U
            @Override // androidx.media3.exoplayer.Y.a
            public final Y a(Z z13, long j11) {
                return this.f17430a.u(z13, j11);
            }
        }, cVar);
        this.f17444M = new q0(this, interfaceC2855a, interfaceC1787nE, b10);
        if (looper2 != null) {
            this.f17433B = null;
            this.f17434C = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f17433B = handlerThread;
            handlerThread.start();
            this.f17434C = handlerThread.getLooper();
        }
        this.f17432A = interfaceC1778e.e(this.f17434C, this);
    }

    private void A(boolean[] zArr, long j10) throws C1457h {
        Y yU = this.f17443L.u();
        B1.G gP = yU.p();
        for (int i10 = 0; i10 < this.f17474q.length; i10++) {
            if (!gP.c(i10) && this.f17475u.remove(this.f17474q[i10])) {
                this.f17474q[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.f17474q.length; i11++) {
            if (gP.c(i11)) {
                y(i11, zArr[i11], j10);
            }
        }
        yU.f17530g = true;
    }

    private boolean A0() {
        Y yU = this.f17443L.u();
        B1.G gP = yU.p();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            u0[] u0VarArr = this.f17474q;
            if (i10 >= u0VarArr.length) {
                return !z10;
            }
            u0 u0Var = u0VarArr[i10];
            if (Y(u0Var)) {
                boolean z11 = u0Var.H() != yU.f17526c[i10];
                if (!gP.c(i10) || z11) {
                    if (!u0Var.N()) {
                        u0Var.C(F(gP.f732c[i10]), yU.f17526c[i10], yU.n(), yU.m(), yU.f17529f.f17539a);
                        if (this.f17462e0) {
                            b1(false);
                        }
                    } else if (u0Var.f()) {
                        w(u0Var);
                    } else {
                        z10 = true;
                    }
                }
            }
            i10++;
        }
    }

    private void B(u0 u0Var) {
        if (u0Var.getState() == 2) {
            u0Var.stop();
        }
    }

    private void B0() throws C1457h {
        float f10 = this.f17439H.m().f11943a;
        Y yU = this.f17443L.u();
        B1.G g10 = null;
        boolean z10 = true;
        for (Y yT = this.f17443L.t(); yT != null && yT.f17527d; yT = yT.k()) {
            B1.G gX = yT.x(f10, this.f17450S.f18082a);
            if (yT == this.f17443L.t()) {
                g10 = gX;
            }
            if (!gX.a(yT.p())) {
                if (z10) {
                    Y yT2 = this.f17443L.t();
                    boolean zI = this.f17443L.I(yT2);
                    boolean[] zArr = new boolean[this.f17474q.length];
                    long jB = yT2.b((B1.G) C1774a.f(g10), this.f17450S.f18100s, zI, zArr);
                    r0 r0Var = this.f17450S;
                    boolean z11 = (r0Var.f18086e == 4 || jB == r0Var.f18100s) ? false : true;
                    r0 r0Var2 = this.f17450S;
                    this.f17450S = T(r0Var2.f18083b, jB, r0Var2.f18084c, r0Var2.f18085d, z11, 5);
                    if (z11) {
                        F0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f17474q.length];
                    int i10 = 0;
                    while (true) {
                        u0[] u0VarArr = this.f17474q;
                        if (i10 >= u0VarArr.length) {
                            break;
                        }
                        u0 u0Var = u0VarArr[i10];
                        boolean zY = Y(u0Var);
                        zArr2[i10] = zY;
                        p356x1.b0 b0Var = yT2.f17526c[i10];
                        if (zY) {
                            if (b0Var != u0Var.H()) {
                                w(u0Var);
                            } else if (zArr[i10]) {
                                u0Var.M(this.f17465h0);
                            }
                        }
                        i10++;
                    }
                    A(zArr2, this.f17465h0);
                } else {
                    this.f17443L.I(yT);
                    if (yT.f17527d) {
                        yT.a(gX, Math.max(yT.f17529f.f17540b, yT.A(this.f17465h0)), false);
                    }
                }
                O(true);
                if (this.f17450S.f18086e != 4) {
                    d0();
                    D1();
                    this.f17432A.f(2);
                    return;
                }
                return;
            }
            if (yT == yU) {
                z10 = false;
            }
        }
    }

    private void B1(int i10, int i11, List<Z0.A> list) throws Throwable {
        this.f17451T.b(1);
        P(this.f17444M.F(i10, i11, list), false);
    }

    private void C0() throws C1457h {
        B0();
        O0(true);
    }

    private void C1() throws C1457h {
        if (this.f17450S.f18082a.u() || !this.f17444M.t()) {
            return;
        }
        boolean zG0 = g0();
        k0();
        l0();
        i0();
        j0(zG0);
    }

    private AbstractC1093y<Z0.H> D(B1.z[] zVarArr) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        boolean z10 = false;
        for (B1.z zVar : zVarArr) {
            if (zVar != null) {
                Z0.H h10 = zVar.h(0).f12334k;
                if (h10 == null) {
                    aVar.a(new Z0.H(new Z0.H.b[0]));
                } else {
                    aVar.a(h10);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.k() : AbstractC1093y.z();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[PHI: r5 r6 r8
      0x00a6: PHI (r5v3 x1.D$b) = (r5v2 x1.D$b), (r5v6 x1.D$b) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r6v2 long) = (r6v1 long), (r6v9 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r8v3 long) = (r8v2 long), (r8v6 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee A[PHI: r0
      0x00ee: PHI (r0v10 Z0.Y) = (r0v9 Z0.Y), (r0v9 Z0.Y), (r0v15 Z0.Y), (r0v15 Z0.Y) binds: [B:36:0x00b3, B:38:0x00b7, B:40:0x00c8, B:42:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    private void D0(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        Z0.Y y10;
        x1.D.b bVar;
        this.f17432A.i(2);
        this.f17469l0 = null;
        F1(false, true);
        this.f17439H.f();
        this.f17465h0 = 1000000000000L;
        for (u0 u0Var : this.f17474q) {
            try {
                w(u0Var);
            } catch (C1457h | RuntimeException e10) {
                p037c1.r.e("ExoPlayerImplInternal", "Disable failed.", e10);
            }
        }
        if (z10) {
            for (u0 u0Var2 : this.f17474q) {
                if (this.f17475u.remove(u0Var2)) {
                    try {
                        u0Var2.reset();
                    } catch (RuntimeException e11) {
                        p037c1.r.e("ExoPlayerImplInternal", "Reset failed.", e11);
                    }
                }
            }
        }
        this.f17463f0 = 0;
        r0 r0Var = this.f17450S;
        x1.D.b bVar2 = r0Var.f18083b;
        long jLongValue = r0Var.f18100s;
        long j10 = (this.f17450S.f18083b.b() || a0(this.f17450S, this.f17436E)) ? this.f17450S.f18084c : this.f17450S.f18100s;
        if (z11) {
            this.f17464g0 = null;
            Pair<x1.D.b, Long> pairI = I(this.f17450S.f18082a);
            bVar2 = (x1.D.b) pairI.first;
            jLongValue = ((Long) pairI.second).longValue();
            j10 = -9223372036854775807L;
            z14 = bVar2.equals(this.f17450S.f18083b) ? false : true;
        }
        long j11 = jLongValue;
        long j12 = j10;
        this.f17443L.f();
        this.f17457Z = false;
        Z0.Y yJ = this.f17450S.f18082a;
        if (z12 && (yJ instanceof t0)) {
            yJ = ((t0) yJ).J(this.f17444M.q());
            if (bVar2.f48797b != -1) {
                yJ.l(bVar2.f48796a, this.f17436E);
                if (yJ.r(this.f17436E.f12002c, this.f17435D).g()) {
                    y10 = yJ;
                    bVar = new x1.D.b(bVar2.f48796a, bVar2.f48799d);
                } else {
                    y10 = yJ;
                    bVar = bVar2;
                }
            } else {
                y10 = yJ;
                bVar = bVar2;
            }
        } else {
            y10 = yJ;
            bVar = bVar2;
        }
        r0 r0Var2 = this.f17450S;
        int i10 = r0Var2.f18086e;
        C1457h c1457h = z13 ? null : r0Var2.f18087f;
        p356x1.m0 m0Var = z14 ? p356x1.m0.f49113d : r0Var2.f18089h;
        B1.G g10 = z14 ? this.f17478x : r0Var2.f18090i;
        List listZ = z14 ? AbstractC1093y.z() : r0Var2.f18091j;
        r0 r0Var3 = this.f17450S;
        this.f17450S = new r0(y10, bVar, j12, j11, i10, c1457h, false, m0Var, g10, listZ, bVar, r0Var3.f18093l, r0Var3.f18094m, r0Var3.f18095n, r0Var3.f18096o, j11, 0L, j11, 0L, false);
        if (z12) {
            this.f17443L.H();
            this.f17444M.z();
        }
    }

    private void D1() {
        Y yT = this.f17443L.t();
        if (yT == null) {
            return;
        }
        long jR = yT.f17527d ? yT.f17524a.r() : -9223372036854775807L;
        if (jR != -9223372036854775807L) {
            if (!yT.s()) {
                this.f17443L.I(yT);
                O(false);
                d0();
            }
            F0(jR);
            if (jR != this.f17450S.f18100s) {
                r0 r0Var = this.f17450S;
                this.f17450S = T(r0Var.f18083b, jR, r0Var.f18084c, jR, true, 5);
            }
        } else {
            long jG = this.f17439H.g(yT != this.f17443L.u());
            this.f17465h0 = jG;
            long jA = yT.A(jG);
            f0(this.f17450S.f18100s, jA);
            if (this.f17439H.E()) {
                boolean z10 = !this.f17451T.f17497d;
                r0 r0Var2 = this.f17450S;
                this.f17450S = T(r0Var2.f18083b, jA, r0Var2.f18084c, jA, z10, 6);
            } else {
                this.f17450S.o(jA);
            }
        }
        this.f17450S.f18098q = this.f17443L.m().j();
        this.f17450S.f18099r = K();
        r0 r0Var3 = this.f17450S;
        if (r0Var3.f18093l && r0Var3.f18086e == 3 && t1(r0Var3.f18082a, r0Var3.f18083b) && this.f17450S.f18096o.f11943a == 1.0f) {
            float fA = this.f17445N.a(E(), K());
            if (this.f17439H.m().f11943a != fA) {
                Y0(this.f17450S.f18096o.d(fA));
                R(this.f17450S.f18096o, this.f17439H.m().f11943a, false, false);
            }
        }
    }

    private long E() {
        r0 r0Var = this.f17450S;
        return G(r0Var.f18082a, r0Var.f18083b.f48796a, r0Var.f18100s);
    }

    private void E0() {
        Y yT = this.f17443L.t();
        this.f17454W = yT != null && yT.f17529f.f17546h && this.f17453V;
    }

    private void E1(Z0.Y y10, x1.D.b bVar, Z0.Y y11, x1.D.b bVar2, long j10, boolean z10) {
        if (!t1(y10, bVar)) {
            Z0.M m10 = bVar.b() ? Z0.M.f11940d : this.f17450S.f18096o;
            if (this.f17439H.m().equals(m10)) {
                return;
            }
            Y0(m10);
            R(this.f17450S.f18096o, m10.f11943a, false, false);
            return;
        }
        y10.r(y10.l(bVar.f48796a, this.f17436E).f12002c, this.f17435D);
        this.f17445N.d((Z0.A.g) p037c1.S.l(this.f17435D.f12036j));
        if (j10 != -9223372036854775807L) {
            this.f17445N.e(G(y10, bVar.f48796a, j10));
            return;
        }
        if (!p037c1.S.f(!y11.u() ? y11.r(y11.l(bVar2.f48796a, this.f17436E).f12002c, this.f17435D).f12027a : null, this.f17435D.f12027a) || z10) {
            this.f17445N.e(-9223372036854775807L);
        }
    }

    private static C1276u[] F(B1.z zVar) {
        int length = zVar != null ? zVar.length() : 0;
        C1276u[] c1276uArr = new C1276u[length];
        for (int i10 = 0; i10 < length; i10++) {
            c1276uArr[i10] = zVar.h(i10);
        }
        return c1276uArr;
    }

    private void F0(long j10) {
        Y yT = this.f17443L.t();
        long jB = yT == null ? j10 + 1000000000000L : yT.B(j10);
        this.f17465h0 = jB;
        this.f17439H.c(jB);
        for (u0 u0Var : this.f17474q) {
            if (Y(u0Var)) {
                u0Var.M(this.f17465h0);
            }
        }
        p0();
    }

    private void F1(boolean z10, boolean z11) {
        this.f17455X = z10;
        this.f17456Y = (!z10 || z11) ? -9223372036854775807L : this.f17441J.b();
    }

    private long G(Z0.Y y10, Object obj, long j10) {
        y10.r(y10.l(obj, this.f17436E).f12002c, this.f17435D);
        Z0.Y.d dVar = this.f17435D;
        if (dVar.f12032f != -9223372036854775807L && dVar.g()) {
            Z0.Y.d dVar2 = this.f17435D;
            if (dVar2.f12035i) {
                return p037c1.S.c1(dVar2.b() - this.f17435D.f12032f) - (j10 + this.f17436E.q());
            }
        }
        return -9223372036854775807L;
    }

    private static void G0(Z0.Y y10, d dVar, Z0.Y.d dVar2, Z0.Y.b bVar) {
        int i10 = y10.r(y10.l(dVar.f17493w, bVar).f12002c, dVar2).f12041o;
        Object obj = y10.k(i10, bVar, true).f12001b;
        long j10 = bVar.f12003d;
        dVar.d(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    private void G1(float f10) {
        for (Y yT = this.f17443L.t(); yT != null; yT = yT.k()) {
            for (B1.z zVar : yT.p().f732c) {
                if (zVar != null) {
                    zVar.p(f10);
                }
            }
        }
    }

    private long H() {
        Y yU = this.f17443L.u();
        if (yU == null) {
            return 0L;
        }
        long jM = yU.m();
        if (!yU.f17527d) {
            return jM;
        }
        int i10 = 0;
        while (true) {
            u0[] u0VarArr = this.f17474q;
            if (i10 >= u0VarArr.length) {
                return jM;
            }
            if (Y(u0VarArr[i10]) && this.f17474q[i10].H() == yU.f17526c[i10]) {
                long J10 = this.f17474q[i10].J();
                if (J10 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(J10, jM);
            }
            i10++;
        }
    }

    private static boolean H0(d dVar, Z0.Y y10, Z0.Y y11, int i10, boolean z10, Z0.Y.d dVar2, Z0.Y.b bVar) {
        Object obj = dVar.f17493w;
        if (obj == null) {
            Pair<Object, Long> pairK0 = K0(y10, new h(dVar.f17490q.h(), dVar.f17490q.d(), dVar.f17490q.f() == Long.MIN_VALUE ? -9223372036854775807L : p037c1.S.c1(dVar.f17490q.f())), false, i10, z10, dVar2, bVar);
            if (pairK0 == null) {
                return false;
            }
            dVar.d(y10.f(pairK0.first), ((Long) pairK0.second).longValue(), pairK0.first);
            if (dVar.f17490q.f() == Long.MIN_VALUE) {
                G0(y10, dVar, dVar2, bVar);
            }
            return true;
        }
        int iF = y10.f(obj);
        if (iF == -1) {
            return false;
        }
        if (dVar.f17490q.f() == Long.MIN_VALUE) {
            G0(y10, dVar, dVar2, bVar);
            return true;
        }
        dVar.f17491u = iF;
        y11.l(dVar.f17493w, bVar);
        if (bVar.f12005f && y11.r(bVar.f12002c, dVar2).f12040n == y11.f(dVar.f17493w)) {
            Pair<Object, Long> pairN = y10.n(dVar2, bVar, y10.l(dVar.f17493w, bVar).f12002c, dVar.f17492v + bVar.q());
            dVar.d(y10.f(pairN.first), ((Long) pairN.second).longValue(), pairN.first);
        }
        return true;
    }

    private synchronized void H1(S8.s<Boolean> sVar, long j10) {
        long jB = this.f17441J.b() + j10;
        boolean z10 = false;
        while (!sVar.get().booleanValue() && j10 > 0) {
            try {
                this.f17441J.f();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jB - this.f17441J.b();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private Pair<x1.D.b, Long> I(Z0.Y y10) {
        if (y10.u()) {
            return Pair.create(r0.l(), 0L);
        }
        Pair<Object, Long> pairN = y10.n(this.f17435D, this.f17436E, y10.e(this.f17459b0), -9223372036854775807L);
        x1.D.b bVarL = this.f17443L.L(y10, pairN.first, 0L);
        long jLongValue = ((Long) pairN.second).longValue();
        if (bVarL.b()) {
            y10.l(bVarL.f48796a, this.f17436E);
            jLongValue = bVarL.f48798c == this.f17436E.n(bVarL.f48797b) ? this.f17436E.i() : 0L;
        }
        return Pair.create(bVarL, Long.valueOf(jLongValue));
    }

    private void I0(Z0.Y y10, Z0.Y y11) {
        if (y10.u() && y11.u()) {
            return;
        }
        for (int size = this.f17440I.size() - 1; size >= 0; size--) {
            if (!H0(this.f17440I.get(size), y10, y11, this.f17458a0, this.f17459b0, this.f17435D, this.f17436E)) {
                this.f17440I.get(size).f17490q.k(false);
                this.f17440I.remove(size);
            }
        }
        Collections.sort(this.f17440I);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:52:0x016e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0184  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    private static g J0(Z0.Y y10, r0 r0Var, h hVar, b0 b0Var, int i10, boolean z10, Z0.Y.d dVar, Z0.Y.b bVar) {
        x1.D.b bVar2;
        int i11;
        x1.D.b bVar3;
        int i12;
        long jLongValue;
        boolean z11;
        boolean z12;
        boolean z13;
        int iE;
        boolean z14;
        long j10;
        x1.D.b bVarL;
        int i13;
        boolean z15;
        boolean z16;
        x1.D.b bVar4;
        int i14;
        int iE2;
        boolean z17;
        boolean z18;
        boolean z19;
        if (y10.u()) {
            return new g(r0.l(), 0L, -9223372036854775807L, false, true, false);
        }
        x1.D.b bVar5 = r0Var.f18083b;
        Object obj = bVar5.f48796a;
        boolean zA0 = a0(r0Var, bVar);
        long j11 = (r0Var.f18083b.b() || zA0) ? r0Var.f18084c : r0Var.f18100s;
        if (hVar != null) {
            bVar2 = bVar5;
            i11 = -1;
            Pair<Object, Long> pairK0 = K0(y10, hVar, true, i10, z10, dVar, bVar);
            if (pairK0 == null) {
                iE2 = y10.e(z10);
                jLongValue = j11;
                z17 = false;
                z18 = false;
                z19 = true;
            } else {
                if (hVar.f17507c == -9223372036854775807L) {
                    iE2 = y10.l(pairK0.first, bVar).f12002c;
                    jLongValue = j11;
                    z17 = false;
                } else {
                    obj = pairK0.first;
                    jLongValue = ((Long) pairK0.second).longValue();
                    iE2 = -1;
                    z17 = true;
                }
                z18 = r0Var.f18086e == 4;
                z19 = false;
            }
            z13 = z17;
            z11 = z18;
            z12 = z19;
            i12 = iE2;
        } else {
            bVar2 = bVar5;
            i11 = -1;
            if (!r0Var.f18082a.u()) {
                if (y10.f(obj) == -1) {
                    int iL0 = L0(dVar, bVar, i10, z10, obj, r0Var.f18082a, y10);
                    if (iL0 == -1) {
                        iL0 = y10.e(z10);
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i12 = iL0;
                    z12 = z14;
                    jLongValue = j11;
                    z11 = false;
                    z13 = false;
                } else if (j11 == -9223372036854775807L) {
                    iE = y10.l(obj, bVar).f12002c;
                } else if (zA0) {
                    bVar3 = bVar2;
                    r0Var.f18082a.l(bVar3.f48796a, bVar);
                    if (r0Var.f18082a.r(bVar.f12002c, dVar).f12040n == r0Var.f18082a.f(bVar3.f48796a)) {
                        Pair<Object, Long> pairN = y10.n(dVar, bVar, y10.l(obj, bVar).f12002c, j11 + bVar.q());
                        obj = pairN.first;
                        jLongValue = ((Long) pairN.second).longValue();
                    } else {
                        jLongValue = j11;
                    }
                    i12 = -1;
                    z11 = false;
                    z12 = false;
                    z13 = true;
                } else {
                    bVar3 = bVar2;
                    i12 = -1;
                    jLongValue = j11;
                    z11 = false;
                    z12 = false;
                    z13 = false;
                }
                if (i12 != i11) {
                    Pair<Object, Long> pairN2 = y10.n(dVar, bVar, i12, -9223372036854775807L);
                    obj = pairN2.first;
                    jLongValue = ((Long) pairN2.second).longValue();
                    j10 = -9223372036854775807L;
                } else {
                    j10 = jLongValue;
                }
                bVarL = b0Var.L(y10, obj, jLongValue);
                i13 = bVarL.f48800e;
                if (i13 != i11 || ((i14 = bVar3.f48800e) != i11 && i13 >= i14)) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = (bVar3.f48796a.equals(obj) || bVar3.b() || bVarL.b() || !z15) ? false : true;
                bVar4 = bVar3;
                boolean zW = W(zA0, bVar3, j11, bVarL, y10.l(obj, bVar), j10);
                if (z16 || zW) {
                    bVarL = bVar4;
                }
                if (bVarL.b()) {
                    if (bVarL.equals(bVar4)) {
                        jLongValue = r0Var.f18100s;
                    } else {
                        y10.l(bVarL.f48796a, bVar);
                        if (bVarL.f48798c == bVar.n(bVarL.f48797b)) {
                            jLongValue = bVar.i();
                        } else {
                            jLongValue = 0;
                        }
                    }
                }
                return new g(bVarL, jLongValue, j10, z11, z12, z13);
            }
            iE = y10.e(z10);
            i12 = iE;
            jLongValue = j11;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        bVar3 = bVar2;
        if (i12 != i11) {
            Pair<Object, Long> pairN3 = y10.n(dVar, bVar, i12, -9223372036854775807L);
            obj = pairN3.first;
            jLongValue = ((Long) pairN3.second).longValue();
            j10 = -9223372036854775807L;
        } else {
            j10 = jLongValue;
        }
        bVarL = b0Var.L(y10, obj, jLongValue);
        i13 = bVarL.f48800e;
        if (i13 != i11) {
            z15 = true;
        } else {
            z15 = true;
        }
        if (bVar3.f48796a.equals(obj)) {
        }
        bVar4 = bVar3;
        boolean zW2 = W(zA0, bVar3, j11, bVarL, y10.l(obj, bVar), j10);
        if (z16) {
            bVarL = bVar4;
        } else {
            bVarL = bVar4;
        }
        if (bVarL.b()) {
            if (bVarL.equals(bVar4)) {
                jLongValue = r0Var.f18100s;
            } else {
                y10.l(bVarL.f48796a, bVar);
                if (bVarL.f48798c == bVar.n(bVarL.f48797b)) {
                    jLongValue = bVar.i();
                } else {
                    jLongValue = 0;
                }
            }
        }
        return new g(bVarL, jLongValue, j10, z11, z12, z13);
    }

    private long K() {
        return L(this.f17450S.f18098q);
    }

    private static Pair<Object, Long> K0(Z0.Y y10, h hVar, boolean z10, int i10, boolean z11, Z0.Y.d dVar, Z0.Y.b bVar) {
        int iL0;
        Z0.Y y11 = hVar.f17505a;
        if (y10.u()) {
            return null;
        }
        Z0.Y y12 = y11.u() ? y10 : y11;
        try {
            Pair<Object, Long> pairN = y12.n(dVar, bVar, hVar.f17506b, hVar.f17507c);
            if (y10.equals(y12)) {
                return pairN;
            }
            if (y10.f(pairN.first) != -1) {
                return (y12.l(pairN.first, bVar).f12005f && y12.r(bVar.f12002c, dVar).f12040n == y12.f(pairN.first)) ? y10.n(dVar, bVar, y10.l(pairN.first, bVar).f12002c, hVar.f17507c) : pairN;
            }
            if (z10 && (iL0 = L0(dVar, bVar, i10, z11, pairN.first, y12, y10)) != -1) {
                return y10.n(dVar, bVar, iL0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private long L(long j10) {
        Y yM = this.f17443L.m();
        if (yM == null) {
            return 0L;
        }
        return Math.max(0L, j10 - yM.A(this.f17465h0));
    }

    static int L0(Z0.Y.d dVar, Z0.Y.b bVar, int i10, boolean z10, Object obj, Z0.Y y10, Z0.Y y11) {
        Object obj2 = y10.r(y10.l(obj, bVar).f12002c, dVar).f12027a;
        for (int i11 = 0; i11 < y11.t(); i11++) {
            if (y11.r(i11, dVar).f12027a.equals(obj2)) {
                return i11;
            }
        }
        int iF = y10.f(obj);
        int iM = y10.m();
        int iH = iF;
        int iF2 = -1;
        for (int i12 = 0; i12 < iM && iF2 == -1; i12++) {
            iH = y10.h(iH, bVar, dVar, i10, z10);
            if (iH == -1) {
                break;
            }
            iF2 = y11.f(y10.q(iH));
        }
        if (iF2 == -1) {
            return -1;
        }
        return y11.j(iF2, bVar).f12002c;
    }

    private void M(p356x1.C c10) {
        if (this.f17443L.B(c10)) {
            this.f17443L.F(this.f17465h0);
            d0();
        }
    }

    private void M0(long j10) {
        long jMin = (this.f17450S.f18086e != 3 || (!this.f17448Q && r1())) ? f17431q0 : 1000L;
        if (this.f17448Q && r1()) {
            for (u0 u0Var : this.f17474q) {
                if (Y(u0Var)) {
                    jMin = Math.min(jMin, p037c1.S.M1(u0Var.n(this.f17465h0, this.f17466i0)));
                }
            }
        }
        this.f17432A.h(2, j10 + jMin);
    }

    private void N(IOException iOException, int i10) {
        C1457h c1457hL = C1457h.l(iOException, i10);
        Y yT = this.f17443L.t();
        if (yT != null) {
            c1457hL = c1457hL.j(yT.f17529f.f17539a);
        }
        p037c1.r.e("ExoPlayerImplInternal", "Playback error", c1457hL);
        w1(false, false);
        this.f17450S = this.f17450S.f(c1457hL);
    }

    private void O(boolean z10) {
        Y yM = this.f17443L.m();
        x1.D.b bVar = yM == null ? this.f17450S.f18083b : yM.f17529f.f17539a;
        boolean zEquals = this.f17450S.f18092k.equals(bVar);
        if (!zEquals) {
            this.f17450S = this.f17450S.c(bVar);
        }
        r0 r0Var = this.f17450S;
        r0Var.f18098q = yM == null ? r0Var.f18100s : yM.j();
        this.f17450S.f18099r = K();
        if ((!zEquals || z10) && yM != null && yM.f17527d) {
            z1(yM.f17529f.f17539a, yM.o(), yM.p());
        }
    }

    private void O0(boolean z10) throws C1457h {
        x1.D.b bVar = this.f17443L.t().f17529f.f17539a;
        long jR0 = R0(bVar, this.f17450S.f18100s, true, false);
        if (jR0 != this.f17450S.f18100s) {
            r0 r0Var = this.f17450S;
            this.f17450S = T(bVar, jR0, r0Var.f18084c, r0Var.f18085d, z10, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01be  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0170  */
    /* JADX WARN: Code duplicated, block: B:89:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b2  */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x0093: MOVE (r5 I:??[long, double]) = (r25 I:??[long, double]) (LINE:148), block:B:33:0x0092 */
    private void P(Z0.Y y10, boolean z10) throws Throwable {
        int i10;
        h hVar;
        long j10;
        h hVar2;
        Object obj;
        boolean z11;
        int i11;
        long j11;
        long j12;
        long jQ0;
        g gVarJ0 = J0(y10, this.f17450S, this.f17464g0, this.f17443L, this.f17458a0, this.f17459b0, this.f17435D, this.f17436E);
        x1.D.b bVar = gVarJ0.f17499a;
        long j13 = gVarJ0.f17501c;
        boolean z12 = gVarJ0.f17502d;
        long j14 = gVarJ0.f17500b;
        int i12 = 1;
        boolean z13 = (this.f17450S.f18083b.equals(bVar) && j14 == this.f17450S.f18100s) ? false : true;
        try {
            if (gVarJ0.f17503e) {
                if (this.f17450S.f18086e != 1) {
                    o1(4);
                }
                D0(false, false, false, true);
            }
            try {
                for (u0 u0Var : this.f17474q) {
                    u0Var.P(y10);
                }
                try {
                    if (z13) {
                        j12 = j14;
                        i12 = -1;
                        i10 = 4;
                        if (y10.u()) {
                            jQ0 = j12;
                        } else {
                            try {
                                for (Y yT = this.f17443L.t(); yT != null; yT = yT.k()) {
                                    if (yT.f17529f.f17539a.equals(bVar)) {
                                        yT.f17529f = this.f17443L.v(y10, yT.f17529f);
                                        yT.C();
                                    }
                                }
                                j14 = j12;
                                try {
                                    jQ0 = Q0(bVar, j14, z12);
                                } catch (Throwable th) {
                                    th = th;
                                    hVar = null;
                                    r0 r0Var = this.f17450S;
                                    j10 = j14;
                                    hVar2 = hVar;
                                    E1(y10, bVar, r0Var.f18082a, r0Var.f18083b, gVarJ0.f17504f ? j14 : -9223372036854775807L, false);
                                    if (z13 || j13 != this.f17450S.f18084c) {
                                        r0 r0Var2 = this.f17450S;
                                        obj = r0Var2.f18083b.f48796a;
                                        Z0.Y y11 = r0Var2.f18082a;
                                        if (z13 || !z10 || y11.u() || y11.l(obj, this.f17436E).f12005f) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                        long j15 = this.f17450S.f18085d;
                                        if (y10.f(obj) == i12) {
                                            i11 = i10;
                                        } else {
                                            i11 = 3;
                                        }
                                        this.f17450S = T(bVar, j10, j13, j15, z11, i11);
                                    }
                                    E0();
                                    I0(y10, this.f17450S.f18082a);
                                    this.f17450S = this.f17450S.j(y10);
                                    if (!y10.u()) {
                                        this.f17464g0 = hVar2;
                                    }
                                    O(false);
                                    this.f17432A.f(2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j14 = j12;
                            }
                        }
                    } else {
                        try {
                            i10 = 4;
                            i12 = -1;
                            j12 = j14;
                            if (!this.f17443L.R(y10, this.f17465h0, H())) {
                                O0(false);
                            }
                            jQ0 = j12;
                        } catch (Throwable th3) {
                            th = th3;
                            i12 = -1;
                            i10 = 4;
                            hVar = null;
                            r0 r0Var3 = this.f17450S;
                            j10 = j14;
                            hVar2 = hVar;
                            E1(y10, bVar, r0Var3.f18082a, r0Var3.f18083b, gVarJ0.f17504f ? j14 : -9223372036854775807L, false);
                            if (z13) {
                                r0 r0Var4 = this.f17450S;
                                obj = r0Var4.f18083b.f48796a;
                                Z0.Y y12 = r0Var4.f18082a;
                                if (z13) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                long j16 = this.f17450S.f18085d;
                                if (y10.f(obj) == i12) {
                                    i11 = i10;
                                } else {
                                    i11 = 3;
                                }
                                this.f17450S = T(bVar, j10, j13, j16, z11, i11);
                            } else {
                                r0 r0Var5 = this.f17450S;
                                obj = r0Var5.f18083b.f48796a;
                                Z0.Y y13 = r0Var5.f18082a;
                                if (z13) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                long j17 = this.f17450S.f18085d;
                                if (y10.f(obj) == i12) {
                                    i11 = i10;
                                } else {
                                    i11 = 3;
                                }
                                this.f17450S = T(bVar, j10, j13, j17, z11, i11);
                            }
                            E0();
                            I0(y10, this.f17450S.f18082a);
                            this.f17450S = this.f17450S.j(y10);
                            if (!y10.u()) {
                                this.f17464g0 = hVar2;
                            }
                            O(false);
                            this.f17432A.f(2);
                            throw th;
                        }
                    }
                    r0 r0Var6 = this.f17450S;
                    E1(y10, bVar, r0Var6.f18082a, r0Var6.f18083b, gVarJ0.f17504f ? jQ0 : -9223372036854775807L, false);
                    if (z13 || j13 != this.f17450S.f18084c) {
                        r0 r0Var7 = this.f17450S;
                        Object obj2 = r0Var7.f18083b.f48796a;
                        Z0.Y y14 = r0Var7.f18082a;
                        this.f17450S = T(bVar, jQ0, j13, this.f17450S.f18085d, z13 && z10 && !y14.u() && !y14.l(obj2, this.f17436E).f12005f, y10.f(obj2) == i12 ? i10 : 3);
                    }
                    E0();
                    I0(y10, this.f17450S.f18082a);
                    this.f17450S = this.f17450S.j(y10);
                    if (!y10.u()) {
                        this.f17464g0 = null;
                    }
                    O(false);
                    this.f17432A.f(2);
                } catch (Throwable th4) {
                    th = th4;
                    j14 = j11;
                }
            } catch (Throwable th5) {
                th = th5;
                hVar = null;
                i12 = -1;
                i10 = 4;
            }
        } catch (Throwable th6) {
            th = th6;
            i10 = 4;
            hVar = null;
            i12 = -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ac A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5 A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114  */
    /* JADX WARN: Code duplicated, block: B:56:0x011b  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    private void P0(h hVar) throws Throwable {
        long jLongValue;
        long j10;
        boolean z10;
        x1.D.b bVar;
        long jI;
        long j11;
        long j12;
        long jB;
        boolean z11;
        long jQ0;
        long j13;
        Y yT;
        r0 r0Var;
        int i10;
        this.f17451T.b(1);
        Pair<Object, Long> pairK0 = K0(this.f17450S.f18082a, hVar, true, this.f17458a0, this.f17459b0, this.f17435D, this.f17436E);
        try {
            if (pairK0 != null) {
                Object obj = pairK0.first;
                jLongValue = ((Long) pairK0.second).longValue();
                long j14 = hVar.f17507c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                x1.D.b bVarL = this.f17443L.L(this.f17450S.f18082a, obj, jLongValue);
                if (bVarL.b()) {
                    this.f17450S.f18082a.l(bVarL.f48796a, this.f17436E);
                    jI = this.f17436E.n(bVarL.f48797b) == bVarL.f48798c ? this.f17436E.i() : 0L;
                    j11 = j14;
                    bVar = bVarL;
                    z10 = true;
                } else {
                    j10 = j14;
                    z10 = hVar.f17507c == -9223372036854775807L;
                    bVar = bVarL;
                }
                if (this.f17450S.f18082a.u()) {
                    if (pairK0 == null) {
                        if (this.f17450S.f18086e != 1) {
                            o1(4);
                        }
                        D0(false, true, false, true);
                    } else {
                        if (bVar.equals(this.f17450S.f18083b)) {
                            yT = this.f17443L.t();
                            if (yT == null && yT.f17527d && jI != 0) {
                                jB = yT.f17524a.b(jI, this.f17449R);
                            } else {
                                jB = jI;
                            }
                            if (p037c1.S.M1(jB) == p037c1.S.M1(this.f17450S.f18100s) && ((i10 = (r0Var = this.f17450S).f18086e) == 2 || i10 == 3)) {
                                long j15 = r0Var.f18100s;
                                this.f17450S = T(bVar, j15, j11, j15, z10, 2);
                                return;
                            }
                        } else {
                            jB = jI;
                        }
                        if (this.f17450S.f18086e == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        jQ0 = Q0(bVar, jB, z11);
                        z10 |= jI != jQ0;
                        try {
                            r0 r0Var2 = this.f17450S;
                            Z0.Y y10 = r0Var2.f18082a;
                            E1(y10, bVar, y10, r0Var2.f18083b, j11, true);
                            j13 = jQ0;
                        } catch (Throwable th) {
                            th = th;
                            j12 = jQ0;
                            this.f17450S = T(bVar, j12, j11, j12, z10, 2);
                            throw th;
                        }
                    }
                    this.f17450S = T(bVar, j13, j11, j13, z10, 2);
                    return;
                }
                this.f17464g0 = hVar;
                j13 = jI;
                this.f17450S = T(bVar, j13, j11, j13, z10, 2);
                return;
            }
            Pair<x1.D.b, Long> pairI = I(this.f17450S.f18082a);
            bVar = (x1.D.b) pairI.first;
            jLongValue = ((Long) pairI.second).longValue();
            z10 = !this.f17450S.f18082a.u();
            j10 = -9223372036854775807L;
            if (this.f17450S.f18082a.u()) {
                if (pairK0 == null) {
                    if (this.f17450S.f18086e != 1) {
                        o1(4);
                    }
                    D0(false, true, false, true);
                } else {
                    if (bVar.equals(this.f17450S.f18083b)) {
                        yT = this.f17443L.t();
                        if (yT == null) {
                            jB = jI;
                        } else {
                            jB = jI;
                        }
                        if (p037c1.S.M1(jB) == p037c1.S.M1(this.f17450S.f18100s)) {
                            long j16 = r0Var.f18100s;
                            this.f17450S = T(bVar, j16, j11, j16, z10, 2);
                            return;
                        }
                    } else {
                        jB = jI;
                    }
                    if (this.f17450S.f18086e == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    jQ0 = Q0(bVar, jB, z11);
                    z10 |= jI != jQ0;
                    r0 r0Var3 = this.f17450S;
                    Z0.Y y11 = r0Var3.f18082a;
                    E1(y11, bVar, y11, r0Var3.f18083b, j11, true);
                    j13 = jQ0;
                }
                this.f17450S = T(bVar, j13, j11, j13, z10, 2);
                return;
            }
            this.f17464g0 = hVar;
            j13 = jI;
            this.f17450S = T(bVar, j13, j11, j13, z10, 2);
            return;
        } catch (Throwable th2) {
            th = th2;
            j12 = jI;
        }
        jI = jLongValue;
        j11 = j10;
    }

    private void Q(p356x1.C c10) throws C1457h {
        if (this.f17443L.B(c10)) {
            Y yM = this.f17443L.m();
            yM.q(this.f17439H.m().f11943a, this.f17450S.f18082a);
            z1(yM.f17529f.f17539a, yM.o(), yM.p());
            if (yM == this.f17443L.t()) {
                F0(yM.f17529f.f17540b);
                z();
                r0 r0Var = this.f17450S;
                x1.D.b bVar = r0Var.f18083b;
                long j10 = yM.f17529f.f17540b;
                this.f17450S = T(bVar, j10, r0Var.f18084c, j10, false, 5);
            }
            d0();
        }
    }

    private long Q0(x1.D.b bVar, long j10, boolean z10) {
        return R0(bVar, j10, this.f17443L.t() != this.f17443L.u(), z10);
    }

    private void R(Z0.M m10, float f10, boolean z10, boolean z11) {
        if (z10) {
            if (z11) {
                this.f17451T.b(1);
            }
            this.f17450S = this.f17450S.g(m10);
        }
        G1(m10.f11943a);
        for (u0 u0Var : this.f17474q) {
            if (u0Var != null) {
                u0Var.y(f10, m10.f11943a);
            }
        }
    }

    private long R0(x1.D.b bVar, long j10, boolean z10, boolean z11) throws C1457h {
        x1();
        F1(false, true);
        if (z11 || this.f17450S.f18086e == 3) {
            o1(2);
        }
        Y yT = this.f17443L.t();
        Y yK = yT;
        while (yK != null && !bVar.equals(yK.f17529f.f17539a)) {
            yK = yK.k();
        }
        if (z10 || yT != yK || (yK != null && yK.B(j10) < 0)) {
            for (u0 u0Var : this.f17474q) {
                w(u0Var);
            }
            if (yK != null) {
                while (this.f17443L.t() != yK) {
                    this.f17443L.b();
                }
                this.f17443L.I(yK);
                yK.z(1000000000000L);
                z();
            }
        }
        if (yK != null) {
            this.f17443L.I(yK);
            if (!yK.f17527d) {
                yK.f17529f = yK.f17529f.b(j10);
            } else if (yK.f17528e) {
                j10 = yK.f17524a.n(j10);
                yK.f17524a.u(j10 - this.f17437F, this.f17438G);
            }
            F0(j10);
            d0();
        } else {
            this.f17443L.f();
            F0(j10);
        }
        O(false);
        this.f17432A.f(2);
        return j10;
    }

    private void S(Z0.M m10, boolean z10) {
        R(m10, m10.f11943a, true, z10);
    }

    private void S0(s0 s0Var) {
        if (s0Var.f() == -9223372036854775807L) {
            T0(s0Var);
            return;
        }
        if (this.f17450S.f18082a.u()) {
            this.f17440I.add(new d(s0Var));
            return;
        }
        d dVar = new d(s0Var);
        Z0.Y y10 = this.f17450S.f18082a;
        if (!H0(dVar, y10, y10, this.f17458a0, this.f17459b0, this.f17435D, this.f17436E)) {
            s0Var.k(false);
        } else {
            this.f17440I.add(dVar);
            Collections.sort(this.f17440I);
        }
    }

    private r0 T(x1.D.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List<Z0.H> listZ;
        p356x1.m0 m0Var;
        B1.G g10;
        this.f17468k0 = (!this.f17468k0 && j10 == this.f17450S.f18100s && bVar.equals(this.f17450S.f18083b)) ? false : true;
        E0();
        r0 r0Var = this.f17450S;
        p356x1.m0 m0Var2 = r0Var.f18089h;
        B1.G g11 = r0Var.f18090i;
        List<Z0.H> list = r0Var.f18091j;
        if (this.f17444M.t()) {
            Y yT = this.f17443L.t();
            p356x1.m0 m0VarO = yT == null ? p356x1.m0.f49113d : yT.o();
            B1.G gP = yT == null ? this.f17478x : yT.p();
            AbstractC1093y<Z0.H> abstractC1093yD = D(gP.f732c);
            if (yT != null) {
                Z z11 = yT.f17529f;
                if (z11.f17541c != j11) {
                    yT.f17529f = z11.a(j11);
                }
            }
            h0();
            m0Var = m0VarO;
            g10 = gP;
            listZ = abstractC1093yD;
        } else if (bVar.equals(this.f17450S.f18083b)) {
            listZ = list;
            m0Var = m0Var2;
            g10 = g11;
        } else {
            m0Var = p356x1.m0.f49113d;
            g10 = this.f17478x;
            listZ = AbstractC1093y.z();
        }
        if (z10) {
            this.f17451T.d(i10);
        }
        return this.f17450S.d(bVar, j10, j11, j12, K(), m0Var, g10, listZ);
    }

    private void T0(s0 s0Var) {
        if (s0Var.c() != this.f17434C) {
            this.f17432A.j(15, s0Var).a();
            return;
        }
        v(s0Var);
        int i10 = this.f17450S.f18086e;
        if (i10 == 3 || i10 == 2) {
            this.f17432A.f(2);
        }
    }

    private boolean U(u0 u0Var, Y y10) {
        Y yK = y10.k();
        return y10.f17529f.f17544f && yK.f17527d && ((u0Var instanceof A1.i) || (u0Var instanceof p296t1.c) || u0Var.J() >= yK.n());
    }

    private void U0(final s0 s0Var) {
        Looper looperC = s0Var.c();
        if (looperC.getThread().isAlive()) {
            this.f17441J.e(looperC, null).c(new Runnable() { // from class: androidx.media3.exoplayer.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17428q.c0(s0Var);
                }
            });
        } else {
            p037c1.r.i("TAG", "Trying to send message on a dead thread.");
            s0Var.k(false);
        }
    }

    private boolean V() {
        Y yU = this.f17443L.u();
        if (!yU.f17527d) {
            return false;
        }
        int i10 = 0;
        while (true) {
            u0[] u0VarArr = this.f17474q;
            if (i10 >= u0VarArr.length) {
                return true;
            }
            u0 u0Var = u0VarArr[i10];
            p356x1.b0 b0Var = yU.f17526c[i10];
            if (u0Var.H() != b0Var || (b0Var != null && !u0Var.h() && !U(u0Var, yU))) {
                return false;
            }
            i10++;
        }
    }

    private void V0(long j10) {
        for (u0 u0Var : this.f17474q) {
            if (u0Var.H() != null) {
                W0(u0Var, j10);
            }
        }
    }

    private static boolean W(boolean z10, x1.D.b bVar, long j10, x1.D.b bVar2, Z0.Y.b bVar3, long j11) {
        if (z10 || j10 != j11 || !bVar.f48796a.equals(bVar2.f48796a)) {
            return false;
        }
        if (bVar.b() && bVar3.u(bVar.f48797b)) {
            return (bVar3.j(bVar.f48797b, bVar.f48798c) == 4 || bVar3.j(bVar.f48797b, bVar.f48798c) == 2) ? false : true;
        }
        return bVar2.b() && bVar3.u(bVar2.f48797b);
    }

    private void W0(u0 u0Var, long j10) {
        u0Var.p();
        if (u0Var instanceof A1.i) {
            ((A1.i) u0Var).E0(j10);
        }
    }

    private boolean X() {
        Y yM = this.f17443L.m();
        return (yM == null || yM.r() || yM.l() == Long.MIN_VALUE) ? false : true;
    }

    private void X0(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.f17460c0 != z10) {
            this.f17460c0 = z10;
            if (!z10) {
                for (u0 u0Var : this.f17474q) {
                    if (!Y(u0Var) && this.f17475u.remove(u0Var)) {
                        u0Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private static boolean Y(u0 u0Var) {
        return u0Var.getState() != 0;
    }

    private void Y0(Z0.M m10) {
        this.f17432A.i(16);
        this.f17439H.i(m10);
    }

    private boolean Z() {
        Y yT = this.f17443L.t();
        long j10 = yT.f17529f.f17543e;
        return yT.f17527d && (j10 == -9223372036854775807L || this.f17450S.f18100s < j10 || !r1());
    }

    private void Z0(b bVar) throws Throwable {
        this.f17451T.b(1);
        if (bVar.f17484c != -1) {
            this.f17464g0 = new h(new t0(bVar.f17482a, bVar.f17483b), bVar.f17484c, bVar.f17485d);
        }
        P(this.f17444M.D(bVar.f17482a, bVar.f17483b), false);
    }

    private static boolean a0(r0 r0Var, Z0.Y.b bVar) {
        x1.D.b bVar2 = r0Var.f18083b;
        Z0.Y y10 = r0Var.f18082a;
        return y10.u() || y10.l(bVar2.f48796a, bVar).f12005f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean b0() {
        return Boolean.valueOf(this.f17452U);
    }

    private void b1(boolean z10) {
        if (z10 == this.f17462e0) {
            return;
        }
        this.f17462e0 = z10;
        if (z10 || !this.f17450S.f18097p) {
            return;
        }
        this.f17432A.f(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(s0 s0Var) {
        try {
            v(s0Var);
        } catch (C1457h e10) {
            p037c1.r.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private void c1(boolean z10) throws C1457h {
        this.f17453V = z10;
        E0();
        if (!this.f17454W || this.f17443L.u() == this.f17443L.t()) {
            return;
        }
        O0(true);
        O(false);
    }

    private void d0() {
        boolean zQ1 = q1();
        this.f17457Z = zQ1;
        if (zQ1) {
            this.f17443L.m().e(this.f17465h0, this.f17439H.m().f11943a, this.f17456Y);
        }
        y1();
    }

    private void e0() {
        this.f17451T.c(this.f17450S);
        if (this.f17451T.f17494a) {
            this.f17442K.a(this.f17451T);
            this.f17451T = new e(this.f17450S);
        }
    }

    private void e1(boolean z10, int i10, boolean z11, int i11) {
        this.f17451T.b(z11 ? 1 : 0);
        this.f17450S = this.f17450S.e(z10, i11, i10);
        F1(false, false);
        q0(z10);
        if (!r1()) {
            x1();
            D1();
            return;
        }
        int i12 = this.f17450S.f18086e;
        if (i12 == 3) {
            this.f17439H.e();
            u1();
            this.f17432A.f(2);
        } else if (i12 == 2) {
            this.f17432A.f(2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.V.f0(long, long):void");
    }

    private boolean g0() {
        Z zS;
        this.f17443L.F(this.f17465h0);
        boolean z10 = false;
        if (this.f17443L.O() && (zS = this.f17443L.s(this.f17465h0, this.f17450S)) != null) {
            Y yG = this.f17443L.g(zS);
            yG.f17524a.m(this, zS.f17540b);
            if (this.f17443L.t() == yG) {
                F0(zS.f17540b);
            }
            O(false);
            z10 = true;
        }
        if (this.f17457Z) {
            this.f17457Z = X();
            y1();
        } else {
            d0();
        }
        return z10;
    }

    private void g1(Z0.M m10) {
        Y0(m10);
        S(this.f17439H.m(), true);
    }

    private void h0() {
        boolean z10;
        Y yT = this.f17443L.t();
        if (yT != null) {
            B1.G gP = yT.p();
            boolean z11 = false;
            int i10 = 0;
            boolean z12 = false;
            while (true) {
                if (i10 >= this.f17474q.length) {
                    z10 = true;
                    break;
                }
                if (gP.c(i10)) {
                    if (this.f17474q[i10].a() != 1) {
                        z10 = false;
                        break;
                    } else if (gP.f731b[i10].f37514a != 0) {
                        z12 = true;
                    }
                }
                i10++;
            }
            if (z12 && z10) {
                z11 = true;
            }
            b1(z11);
        }
    }

    private void h1(ExoPlayer.c cVar) {
        this.f17472o0 = cVar;
        this.f17443L.Q(this.f17450S.f18082a, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    private void i0() {
        boolean z10;
        boolean z11 = false;
        while (p1()) {
            if (z11) {
                e0();
            }
            Y y10 = (Y) C1774a.f(this.f17443L.b());
            if (this.f17450S.f18083b.f48796a.equals(y10.f17529f.f17539a.f48796a)) {
                x1.D.b bVar = this.f17450S.f18083b;
                if (bVar.f48797b == -1) {
                    x1.D.b bVar2 = y10.f17529f.f17539a;
                    if (bVar2.f48797b != -1 || bVar.f48800e == bVar2.f48800e) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            Z z12 = y10.f17529f;
            x1.D.b bVar3 = z12.f17539a;
            long j10 = z12.f17540b;
            this.f17450S = T(bVar3, j10, z12.f17541c, j10, !z10, 0);
            E0();
            D1();
            if (this.f17450S.f18086e == 3) {
                u1();
            }
            s();
            z11 = true;
        }
    }

    private void j0(boolean z10) {
        if (this.f17472o0.f17328a != -9223372036854775807L) {
            if (z10 || !this.f17450S.f18082a.equals(this.f17473p0)) {
                Z0.Y y10 = this.f17450S.f18082a;
                this.f17473p0 = y10;
                this.f17443L.x(y10);
            }
        }
    }

    private void j1(int i10) throws C1457h {
        this.f17458a0 = i10;
        if (!this.f17443L.S(this.f17450S.f18082a, i10)) {
            O0(true);
        }
        O(false);
    }

    private void k0() {
        Y yU = this.f17443L.u();
        if (yU == null) {
            return;
        }
        int i10 = 0;
        if (yU.k() != null && !this.f17454W) {
            if (V()) {
                if (yU.k().f17527d || this.f17465h0 >= yU.k().n()) {
                    B1.G gP = yU.p();
                    Y yC = this.f17443L.c();
                    B1.G gP2 = yC.p();
                    Z0.Y y10 = this.f17450S.f18082a;
                    E1(y10, yC.f17529f.f17539a, y10, yU.f17529f.f17539a, -9223372036854775807L, false);
                    if (yC.f17527d && yC.f17524a.r() != -9223372036854775807L) {
                        V0(yC.n());
                        if (yC.s()) {
                            return;
                        }
                        this.f17443L.I(yC);
                        O(false);
                        d0();
                        return;
                    }
                    for (int i11 = 0; i11 < this.f17474q.length; i11++) {
                        boolean zC = gP.c(i11);
                        boolean zC2 = gP2.c(i11);
                        if (zC && !this.f17474q[i11].N()) {
                            boolean z10 = this.f17476v[i11].a() == -2;
                            p146j1.u uVar = gP.f731b[i11];
                            p146j1.u uVar2 = gP2.f731b[i11];
                            if (!zC2 || !uVar2.equals(uVar) || z10) {
                                W0(this.f17474q[i11], yC.n());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!yU.f17529f.f17547i && !this.f17454W) {
            return;
        }
        while (true) {
            u0[] u0VarArr = this.f17474q;
            if (i10 >= u0VarArr.length) {
                return;
            }
            u0 u0Var = u0VarArr[i10];
            p356x1.b0 b0Var = yU.f17526c[i10];
            if (b0Var != null && u0Var.H() == b0Var && u0Var.h()) {
                long j10 = yU.f17529f.f17543e;
                W0(u0Var, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : yU.m() + yU.f17529f.f17543e);
            }
            i10++;
        }
    }

    private void k1(p146j1.w wVar) {
        this.f17449R = wVar;
    }

    private void l0() throws C1457h {
        Y yU = this.f17443L.u();
        if (yU == null || this.f17443L.t() == yU || yU.f17530g || !A0()) {
            return;
        }
        z();
    }

    private void m0() throws Throwable {
        P(this.f17444M.i(), true);
    }

    private void m1(boolean z10) throws C1457h {
        this.f17459b0 = z10;
        if (!this.f17443L.T(this.f17450S.f18082a, z10)) {
            O0(true);
        }
        O(false);
    }

    private void n0(c cVar) throws Throwable {
        this.f17451T.b(1);
        P(this.f17444M.w(cVar.f17486a, cVar.f17487b, cVar.f17488c, cVar.f17489d), false);
    }

    private void n1(p356x1.d0 d0Var) throws Throwable {
        this.f17451T.b(1);
        P(this.f17444M.E(d0Var), false);
    }

    private void o1(int i10) {
        r0 r0Var = this.f17450S;
        if (r0Var.f18086e != i10) {
            if (i10 != 2) {
                this.f17471n0 = -9223372036854775807L;
            }
            this.f17450S = r0Var.h(i10);
        }
    }

    private void p(b bVar, int i10) throws Throwable {
        this.f17451T.b(1);
        q0 q0Var = this.f17444M;
        if (i10 == -1) {
            i10 = q0Var.r();
        }
        P(q0Var.f(i10, bVar.f17482a, bVar.f17483b), false);
    }

    private void p0() {
        for (Y yT = this.f17443L.t(); yT != null; yT = yT.k()) {
            for (B1.z zVar : yT.p().f732c) {
                if (zVar != null) {
                    zVar.r();
                }
            }
        }
    }

    private boolean p1() {
        Y yT;
        Y yK;
        return r1() && !this.f17454W && (yT = this.f17443L.t()) != null && (yK = yT.k()) != null && this.f17465h0 >= yK.n() && yK.f17530g;
    }

    private void q0(boolean z10) {
        for (Y yT = this.f17443L.t(); yT != null; yT = yT.k()) {
            for (B1.z zVar : yT.p().f732c) {
                if (zVar != null) {
                    zVar.g(z10);
                }
            }
        }
    }

    private boolean q1() {
        if (!X()) {
            return false;
        }
        Y yM = this.f17443L.m();
        long jL = L(yM.l());
        W.a aVar = new W.a(this.f17447P, this.f17450S.f18082a, yM.f17529f.f17539a, yM == this.f17443L.t() ? yM.A(this.f17465h0) : yM.A(this.f17465h0) - yM.f17529f.f17540b, jL, this.f17439H.m().f11943a, this.f17450S.f18093l, this.f17455X, t1(this.f17450S.f18082a, yM.f17529f.f17539a) ? this.f17445N.b() : -9223372036854775807L);
        boolean zL = this.f17479y.l(aVar);
        Y yT = this.f17443L.t();
        if (zL || !yT.f17527d || jL >= 500000) {
            return zL;
        }
        if (this.f17437F <= 0 && !this.f17438G) {
            return zL;
        }
        yT.f17524a.u(this.f17450S.f18100s, false);
        return this.f17479y.l(aVar);
    }

    private void r0() {
        for (Y yT = this.f17443L.t(); yT != null; yT = yT.k()) {
            for (B1.z zVar : yT.p().f732c) {
                if (zVar != null) {
                    zVar.s();
                }
            }
        }
    }

    private boolean r1() {
        r0 r0Var = this.f17450S;
        return r0Var.f18093l && r0Var.f18095n == 0;
    }

    private void s() {
        B1.G gP = this.f17443L.t().p();
        for (int i10 = 0; i10 < this.f17474q.length; i10++) {
            if (gP.c(i10)) {
                this.f17474q[i10].j();
            }
        }
    }

    private boolean s1(boolean z10) {
        if (this.f17463f0 == 0) {
            return Z();
        }
        if (!z10) {
            return false;
        }
        if (!this.f17450S.f18088g) {
            return true;
        }
        Y yT = this.f17443L.t();
        long jB = t1(this.f17450S.f18082a, yT.f17529f.f17539a) ? this.f17445N.b() : -9223372036854775807L;
        Y yM = this.f17443L.m();
        return (yM.s() && yM.f17529f.f17547i) || (yM.f17529f.f17539a.b() && !yM.f17527d) || this.f17479y.f(new W.a(this.f17447P, this.f17450S.f18082a, yT.f17529f.f17539a, yT.A(this.f17465h0), K(), this.f17439H.m().f11943a, this.f17450S.f18093l, this.f17455X, jB));
    }

    private void t() throws C1457h {
        C0();
    }

    private boolean t1(Z0.Y y10, x1.D.b bVar) {
        if (bVar.b() || y10.u()) {
            return false;
        }
        y10.r(y10.l(bVar.f48796a, this.f17436E).f12002c, this.f17435D);
        if (!this.f17435D.g()) {
            return false;
        }
        Z0.Y.d dVar = this.f17435D;
        return dVar.f12035i && dVar.f12032f != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Y u(Z z10, long j10) {
        return new Y(this.f17476v, j10, this.f17477w, this.f17479y.u(), this.f17444M, z10, this.f17478x);
    }

    private void u0() {
        this.f17451T.b(1);
        D0(false, false, false, true);
        this.f17479y.m(this.f17447P);
        o1(this.f17450S.f18082a.u() ? 4 : 2);
        this.f17444M.x(this.f17480z.d());
        this.f17432A.f(2);
    }

    private void u1() {
        Y yT = this.f17443L.t();
        if (yT == null) {
            return;
        }
        B1.G gP = yT.p();
        for (int i10 = 0; i10 < this.f17474q.length; i10++) {
            if (gP.c(i10) && this.f17474q[i10].getState() == 1) {
                this.f17474q[i10].start();
            }
        }
    }

    private void v(s0 s0Var) {
        if (s0Var.j()) {
            return;
        }
        try {
            s0Var.g().G(s0Var.i(), s0Var.e());
        } finally {
            s0Var.k(true);
        }
    }

    private void w(u0 u0Var) {
        if (Y(u0Var)) {
            this.f17439H.a(u0Var);
            B(u0Var);
            u0Var.disable();
            this.f17463f0--;
        }
    }

    private void w0() {
        try {
            D0(true, false, true, false);
            x0();
            this.f17479y.s(this.f17447P);
            o1(1);
            HandlerThread handlerThread = this.f17433B;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.f17452U = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.f17433B;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.f17452U = true;
                notifyAll();
                throw th;
            }
        }
    }

    private void w1(boolean z10, boolean z11) {
        D0(z10 || !this.f17460c0, false, true, false);
        this.f17451T.b(z11 ? 1 : 0);
        this.f17479y.v(this.f17447P);
        o1(1);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01b0  */
    private void x() throws C1457h {
        boolean z10;
        boolean z11;
        int i10;
        long jD = this.f17441J.d();
        this.f17432A.i(2);
        C1();
        int i11 = this.f17450S.f18086e;
        if (i11 == 1 || i11 == 4) {
            return;
        }
        Y yT = this.f17443L.t();
        if (yT == null) {
            M0(jD);
            return;
        }
        p037c1.J.a("doSomeWork");
        D1();
        if (yT.f17527d) {
            this.f17466i0 = p037c1.S.c1(this.f17441J.b());
            yT.f17524a.u(this.f17450S.f18100s - this.f17437F, this.f17438G);
            z10 = true;
            z11 = true;
            int i12 = 0;
            while (true) {
                u0[] u0VarArr = this.f17474q;
                if (i12 >= u0VarArr.length) {
                    break;
                }
                u0 u0Var = u0VarArr[i12];
                if (Y(u0Var)) {
                    u0Var.k(this.f17465h0, this.f17466i0);
                    z10 = z10 && u0Var.f();
                    boolean z12 = yT.f17526c[i12] != u0Var.H();
                    boolean z13 = z12 || (!z12 && u0Var.h()) || u0Var.g() || u0Var.f();
                    z11 = z11 && z13;
                    if (!z13) {
                        u0Var.I();
                    }
                }
                i12++;
            }
        } else {
            yT.f17524a.k();
            z10 = true;
            z11 = true;
        }
        long j10 = yT.f17529f.f17543e;
        boolean z14 = z10 && yT.f17527d && (j10 == -9223372036854775807L || j10 <= this.f17450S.f18100s);
        if (z14 && this.f17454W) {
            this.f17454W = false;
            e1(false, this.f17450S.f18095n, false, 5);
        }
        if (z14 && yT.f17529f.f17547i) {
            o1(4);
            x1();
        } else if (this.f17450S.f18086e == 2 && s1(z11)) {
            o1(3);
            this.f17469l0 = null;
            if (r1()) {
                F1(false, false);
                this.f17439H.e();
                u1();
            }
        } else if (this.f17450S.f18086e == 3 && (this.f17463f0 != 0 ? !z11 : !Z())) {
            F1(r1(), false);
            o1(2);
            if (this.f17455X) {
                r0();
                this.f17445N.c();
            }
            x1();
        }
        if (this.f17450S.f18086e == 2) {
            int i13 = 0;
            while (true) {
                u0[] u0VarArr2 = this.f17474q;
                if (i13 >= u0VarArr2.length) {
                    break;
                }
                if (Y(u0VarArr2[i13]) && this.f17474q[i13].H() == yT.f17526c[i13]) {
                    this.f17474q[i13].I();
                }
                i13++;
            }
            r0 r0Var = this.f17450S;
            if (r0Var.f18088g || r0Var.f18099r >= 500000 || !X()) {
                this.f17471n0 = -9223372036854775807L;
            } else if (this.f17471n0 == -9223372036854775807L) {
                this.f17471n0 = this.f17441J.b();
            } else if (this.f17441J.b() - this.f17471n0 >= 4000) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        } else {
            this.f17471n0 = -9223372036854775807L;
        }
        boolean z15 = r1() && this.f17450S.f18086e == 3;
        boolean z16 = this.f17462e0 && this.f17461d0 && z15;
        r0 r0Var2 = this.f17450S;
        if (r0Var2.f18097p != z16) {
            this.f17450S = r0Var2.i(z16);
        }
        this.f17461d0 = false;
        if (!z16 && (i10 = this.f17450S.f18086e) != 4 && (z15 || i10 == 2 || (i10 == 3 && this.f17463f0 != 0))) {
            M0(jD);
        }
        p037c1.J.b();
    }

    private void x0() {
        for (int i10 = 0; i10 < this.f17474q.length; i10++) {
            this.f17476v[i10].d();
            this.f17474q[i10].release();
        }
    }

    private void x1() {
        this.f17439H.f();
        for (u0 u0Var : this.f17474q) {
            if (Y(u0Var)) {
                B(u0Var);
            }
        }
    }

    private void y(int i10, boolean z10, long j10) throws C1457h {
        u0 u0Var = this.f17474q[i10];
        if (Y(u0Var)) {
            return;
        }
        Y yU = this.f17443L.u();
        boolean z11 = yU == this.f17443L.t();
        B1.G gP = yU.p();
        p146j1.u uVar = gP.f731b[i10];
        C1276u[] c1276uArrF = F(gP.f732c[i10]);
        boolean z12 = r1() && this.f17450S.f18086e == 3;
        boolean z13 = !z10 && z12;
        this.f17463f0++;
        this.f17475u.add(u0Var);
        u0Var.r(uVar, c1276uArrF, yU.f17526c[i10], this.f17465h0, z13, z11, j10, yU.m(), yU.f17529f.f17539a);
        u0Var.G(11, new a());
        this.f17439H.b(u0Var);
        if (z12 && z11) {
            u0Var.start();
        }
    }

    private void y0(int i10, int i11, p356x1.d0 d0Var) throws Throwable {
        this.f17451T.b(1);
        P(this.f17444M.B(i10, i11, d0Var), false);
    }

    private void y1() {
        Y yM = this.f17443L.m();
        boolean z10 = this.f17457Z || (yM != null && yM.f17524a.l());
        r0 r0Var = this.f17450S;
        if (z10 != r0Var.f18088g) {
            this.f17450S = r0Var.b(z10);
        }
    }

    private void z() throws C1457h {
        A(new boolean[this.f17474q.length], this.f17443L.u().n());
    }

    private void z1(x1.D.b bVar, p356x1.m0 m0Var, B1.G g10) {
        this.f17479y.k(this.f17447P, this.f17450S.f18082a, bVar, this.f17474q, m0Var, g10.f732c);
    }

    public void A1(int i10, int i11, List<Z0.A> list) {
        this.f17432A.g(27, i10, i11, list).a();
    }

    public void C(long j10) {
        this.f17470m0 = j10;
    }

    public Looper J() {
        return this.f17434C;
    }

    public void N0(Z0.Y y10, int i10, long j10) {
        this.f17432A.j(3, new h(y10, i10, j10)).a();
    }

    @Override // B1.F.a
    public void a(u0 u0Var) {
        this.f17432A.f(26);
    }

    public void a1(List<q0.c> list, int i10, long j10, p356x1.d0 d0Var) {
        this.f17432A.j(17, new b(list, d0Var, i10, j10, null)).a();
    }

    @Override // B1.F.a
    public void b() {
        this.f17432A.f(10);
    }

    @Override // androidx.media3.exoplayer.q0.d
    public void c() {
        this.f17432A.i(2);
        this.f17432A.f(22);
    }

    @Override // androidx.media3.exoplayer.s0.a
    public synchronized void d(s0 s0Var) {
        if (!this.f17452U && this.f17434C.getThread().isAlive()) {
            this.f17432A.j(14, s0Var).a();
            return;
        }
        p037c1.r.i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        s0Var.k(false);
    }

    public void d1(boolean z10, int i10, int i11) {
        this.f17432A.a(1, z10 ? 1 : 0, i10 | (i11 << 4)).a();
    }

    public void f1(Z0.M m10) {
        this.f17432A.j(4, m10).a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i10;
        Y yU;
        int i11;
        int i12 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i13 = message.arg2;
                    e1(z10, i13 >> 4, true, i13 & 15);
                    break;
                case 2:
                    x();
                    break;
                case 3:
                    P0((h) message.obj);
                    break;
                case 4:
                    g1((Z0.M) message.obj);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    k1((p146j1.w) message.obj);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    w1(false, true);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    w0();
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    Q((p356x1.C) message.obj);
                    break;
                case 9:
                    M((p356x1.C) message.obj);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    B0();
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    j1(message.arg1);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    m1(message.arg1 != 0);
                    break;
                case 13:
                    X0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    S0((s0) message.obj);
                    break;
                case 15:
                    U0((s0) message.obj);
                    break;
                case 16:
                    S((Z0.M) message.obj, false);
                    break;
                case 17:
                    Z0((b) message.obj);
                    break;
                case 18:
                    p((b) message.obj, message.arg1);
                    break;
                case 19:
                    n0((c) message.obj);
                    break;
                case 20:
                    y0(message.arg1, message.arg2, (p356x1.d0) message.obj);
                    break;
                case 21:
                    n1((p356x1.d0) message.obj);
                    break;
                case 22:
                    m0();
                    break;
                case 23:
                    c1(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    t();
                    break;
                case 26:
                    C0();
                    break;
                case 27:
                    B1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    h1((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    u0();
                    break;
            }
        } catch (Z0.J e10) {
            int i14 = e10.f11928u;
            if (i14 == 1) {
                i11 = e10.f11927q ? 3001 : 3003;
            } else {
                if (i14 == 4) {
                    i11 = e10.f11927q ? 3002 : 3004;
                }
                N(e10, i12);
            }
            i12 = i11;
            N(e10, i12);
        } catch (C1457h e11) {
            C1457h c1457hJ = e11;
            if (c1457hJ.f17811C == 1 && (yU = this.f17443L.u()) != null) {
                c1457hJ = c1457hJ.j(yU.f17529f.f17539a);
            }
            if (c1457hJ.f17817I && (this.f17469l0 == null || (i10 = c1457hJ.f11937q) == 5004 || i10 == 5003)) {
                p037c1.r.j("ExoPlayerImplInternal", "Recoverable renderer error", c1457hJ);
                C1457h c1457h = this.f17469l0;
                if (c1457h != null) {
                    c1457h.addSuppressed(c1457hJ);
                    c1457hJ = this.f17469l0;
                } else {
                    this.f17469l0 = c1457hJ;
                }
                InterfaceC1787n interfaceC1787n = this.f17432A;
                interfaceC1787n.b(interfaceC1787n.j(25, c1457hJ));
            } else {
                C1457h c1457h2 = this.f17469l0;
                if (c1457h2 != null) {
                    c1457h2.addSuppressed(c1457hJ);
                    c1457hJ = this.f17469l0;
                }
                C1457h c1457h3 = c1457hJ;
                p037c1.r.e("ExoPlayerImplInternal", "Playback error", c1457h3);
                if (c1457h3.f17811C == 1 && this.f17443L.t() != this.f17443L.u()) {
                    while (this.f17443L.t() != this.f17443L.u()) {
                        this.f17443L.b();
                    }
                    Y y10 = (Y) C1774a.f(this.f17443L.t());
                    e0();
                    Z z11 = y10.f17529f;
                    x1.D.b bVar = z11.f17539a;
                    long j10 = z11.f17540b;
                    this.f17450S = T(bVar, j10, z11.f17541c, j10, true, 0);
                }
                w1(true, false);
                this.f17450S = this.f17450S.f(c1457h3);
            }
        } catch (p085f1.l e12) {
            N(e12, e12.f32401q);
        } catch (RuntimeException e13) {
            C1457h c1457hM = C1457h.m(e13, ((e13 instanceof IllegalStateException) || (e13 instanceof IllegalArgumentException)) ? 1004 : 1000);
            p037c1.r.e("ExoPlayerImplInternal", "Playback error", c1457hM);
            w1(true, false);
            this.f17450S = this.f17450S.f(c1457hM);
        } catch (InterfaceC3052m.a e14) {
            N(e14, e14.f41618q);
        } catch (C3262b e15) {
            N(e15, 1002);
        } catch (IOException e16) {
            N(e16, 2000);
        }
        e0();
        return true;
    }

    @Override // x1.C.a
    public void i(p356x1.C c10) {
        this.f17432A.j(8, c10).a();
    }

    public void i1(int i10) {
        this.f17432A.a(11, i10, 0).a();
    }

    public void l1(boolean z10) {
        this.f17432A.a(12, z10 ? 1 : 0, 0).a();
    }

    public void o0(int i10, int i11, int i12, p356x1.d0 d0Var) {
        this.f17432A.j(19, new c(i10, i11, i12, d0Var)).a();
    }

    public void q(int i10, List<q0.c> list, p356x1.d0 d0Var) {
        this.f17432A.g(18, i10, 0, new b(list, d0Var, -1, -9223372036854775807L, null)).a();
    }

    @Override // androidx.media3.exoplayer.C1456g.a
    public void r(Z0.M m10) {
        this.f17432A.j(16, m10).a();
    }

    @Override // x1.c0.a
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public void g(p356x1.C c10) {
        this.f17432A.j(9, c10).a();
    }

    public void t0() {
        this.f17432A.d(29).a();
    }

    public synchronized boolean v0() {
        if (!this.f17452U && this.f17434C.getThread().isAlive()) {
            this.f17432A.f(7);
            H1(new S8.s() { // from class: androidx.media3.exoplayer.S
                @Override // S8.s
                public final Object get() {
                    return this.f17427q.b0();
                }
            }, this.f17446O);
            return this.f17452U;
        }
        return true;
    }

    public void v1() {
        this.f17432A.d(6).a();
    }

    public void z0(int i10, int i11, p356x1.d0 d0Var) {
        this.f17432A.g(20, i10, i11, d0Var).a();
    }
}
