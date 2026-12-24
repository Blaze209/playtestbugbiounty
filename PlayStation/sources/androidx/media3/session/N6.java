package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import Z0.C1277v;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: PlayerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class N6 extends C1277v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f18565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f18566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC1093y<C1483b> f18567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private X6 f18568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Z0.N.b f18569g;

    /* JADX INFO: compiled from: PlayerWrapper.java */
    class a extends androidx.media3.session.legacy.t {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Handler f18570g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f18571h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, int i11, int i12, String str, Handler handler, int i13) {
            super(i10, i11, i12, str);
            this.f18570g = handler;
            this.f18571h = i13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(int i10, int i11) {
            if (N6.this.S0(26) || N6.this.S0(34)) {
                if (i10 == -100) {
                    if (N6.this.S0(34)) {
                        N6.this.v(true, i11);
                        return;
                    } else {
                        N6.this.p0(true);
                        return;
                    }
                }
                if (i10 == -1) {
                    if (N6.this.S0(34)) {
                        N6.this.g0(i11);
                        return;
                    } else {
                        N6.this.N();
                        return;
                    }
                }
                if (i10 == 1) {
                    if (N6.this.S0(34)) {
                        N6.this.Q(i11);
                        return;
                    } else {
                        N6.this.y0();
                        return;
                    }
                }
                if (i10 == 100) {
                    if (N6.this.S0(34)) {
                        N6.this.v(false, i11);
                        return;
                    } else {
                        N6.this.p0(false);
                        return;
                    }
                }
                if (i10 != 101) {
                    p037c1.r.i("VolumeProviderCompat", "onAdjustVolume: Ignoring unknown direction: " + i10);
                    return;
                }
                if (N6.this.S0(34)) {
                    N6 n10 = N6.this;
                    n10.v(!n10.x1(), i11);
                } else {
                    N6 n11 = N6.this;
                    n11.p0(!n11.x1());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(int i10, int i11) {
            if (N6.this.S0(25) || N6.this.S0(33)) {
                if (N6.this.S0(33)) {
                    N6.this.O(i10, i11);
                } else {
                    N6.this.C0(i10);
                }
            }
        }

        @Override // androidx.media3.session.legacy.t
        public void e(final int i10) {
            Handler handler = this.f18570g;
            final int i11 = this.f18571h;
            p037c1.S.l1(handler, new Runnable() { // from class: androidx.media3.session.M6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18528q.k(i10, i11);
                }
            });
        }

        @Override // androidx.media3.session.legacy.t
        public void f(final int i10) {
            Handler handler = this.f18570g;
            final int i11 = this.f18571h;
            p037c1.S.l1(handler, new Runnable() { // from class: androidx.media3.session.L6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18514q.l(i10, i11);
                }
            });
        }
    }

    /* JADX INFO: compiled from: PlayerWrapper.java */
    private static final class b extends Z0.Y {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f18573j = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Z0.A f18574e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f18575f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f18576g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Z0.A.g f18577h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f18578i;

        public b(N6 n10) {
            this.f18574e = n10.K0();
            this.f18575f = n10.Q0();
            this.f18576g = n10.U0();
            this.f18577h = n10.b1() ? Z0.A.g.f11747f : null;
            this.f18578i = p037c1.S.c1(n10.C());
        }

        @Override // Z0.Y
        public int f(Object obj) {
            return f18573j.equals(obj) ? 0 : -1;
        }

        @Override // Z0.Y
        public Z0.Y.b k(int i10, Z0.Y.b bVar, boolean z10) {
            Object obj = f18573j;
            bVar.v(obj, obj, 0, this.f18578i, 0L);
            return bVar;
        }

        @Override // Z0.Y
        public int m() {
            return 1;
        }

        @Override // Z0.Y
        public Object q(int i10) {
            return f18573j;
        }

        @Override // Z0.Y
        public Z0.Y.d s(int i10, Z0.Y.d dVar, long j10) {
            dVar.h(f18573j, this.f18574e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f18575f, this.f18576g, this.f18577h, 0L, this.f18578i, 0, 0, 0L);
            return dVar;
        }

        @Override // Z0.Y
        public int t() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: PlayerWrapper.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f18579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f18580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f18581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f18582d;
    }

    public N6(Z0.N n10, boolean z10, AbstractC1093y<C1483b> abstractC1093y, X6 x10, Z0.N.b bVar, Bundle bundle) {
        super(n10);
        this.f18564b = z10;
        this.f18567e = abstractC1093y;
        this.f18568f = x10;
        this.f18569g = bVar;
        this.f18566d = bundle;
    }

    private void D1() {
        C1774a.h(Looper.myLooper() == V0());
    }

    private static long d1(int i10) {
        if (i10 == 1) {
            return 518L;
        }
        if (i10 == 2) {
            return 16384L;
        }
        if (i10 == 3) {
            return 1L;
        }
        if (i10 == 31) {
            return 240640L;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 256L;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 16L;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                return 32L;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return 4096L;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return 8L;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return 64L;
            case 13:
                return 4194304L;
            case 14:
                return 2621440L;
            case 15:
                return 262144L;
            default:
                return 0L;
        }
    }

    @Override // Z0.C1277v, Z0.N
    public int A() {
        D1();
        return super.A();
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.d0 A0() {
        D1();
        return super.A0();
    }

    public void A1() {
        if (S0(4)) {
            J();
        }
    }

    @Override // Z0.C1277v, Z0.N
    public long B() {
        D1();
        return super.B();
    }

    @Override // Z0.C1277v, Z0.N
    public long B0() {
        D1();
        return super.B0();
    }

    public void B1(X6 x10, Z0.N.b bVar) {
        this.f18568f = x10;
        this.f18569g = bVar;
    }

    @Override // Z0.C1277v, Z0.N
    public long C() {
        D1();
        return super.C();
    }

    @Override // Z0.C1277v, Z0.N
    @Deprecated
    public void C0(int i10) {
        D1();
        super.C0(i10);
    }

    public void C1(AbstractC1093y<C1483b> abstractC1093y) {
        this.f18567e = abstractC1093y;
    }

    @Override // Z0.C1277v, Z0.N
    public int D() {
        D1();
        return super.D();
    }

    @Override // Z0.C1277v, Z0.N
    public void D0() {
        D1();
        super.D0();
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.l0 E() {
        D1();
        return super.E();
    }

    @Override // Z0.C1277v, Z0.N
    public void E0() {
        D1();
        super.E0();
    }

    @Override // Z0.C1277v, Z0.N
    public void F(Z0.N.d dVar) {
        D1();
        super.F(dVar);
    }

    @Override // Z0.C1277v, Z0.N
    public void F0() {
        D1();
        super.F0();
    }

    @Override // Z0.C1277v, Z0.N
    public void G(Z0.G g10) {
        D1();
        super.G(g10);
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.G G0() {
        D1();
        return super.G0();
    }

    @Override // Z0.C1277v, Z0.N
    public void H() {
        D1();
        super.H();
    }

    @Override // Z0.C1277v, Z0.N
    public void H0(int i10, Z0.A a10) {
        D1();
        super.H0(i10, a10);
    }

    @Override // Z0.C1277v, Z0.N
    public float I() {
        D1();
        return super.I();
    }

    @Override // Z0.C1277v, Z0.N
    public long I0() {
        D1();
        return super.I0();
    }

    @Override // Z0.C1277v, Z0.N
    public void J() {
        D1();
        super.J();
    }

    @Override // Z0.C1277v, Z0.N
    public long J0() {
        D1();
        return super.J0();
    }

    @Override // Z0.C1277v, Z0.N
    public C1259c K() {
        D1();
        return super.K();
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.A K0() {
        D1();
        return super.K0();
    }

    @Override // Z0.C1277v, Z0.N
    public void L(List<Z0.A> list, boolean z10) {
        D1();
        super.L(list, z10);
    }

    @Override // Z0.C1277v, Z0.N
    public C1270n M() {
        D1();
        return super.M();
    }

    @Override // Z0.C1277v, Z0.N
    @Deprecated
    public void N() {
        D1();
        super.N();
    }

    @Override // Z0.C1277v, Z0.N
    public void O(int i10, int i11) {
        D1();
        super.O(i10, i11);
    }

    @Override // Z0.C1277v, Z0.N
    public boolean P() {
        D1();
        return super.P();
    }

    @Override // Z0.C1277v, Z0.N
    public void Q(int i10) {
        D1();
        super.Q(i10);
    }

    @Override // Z0.C1277v, Z0.N
    public boolean Q0() {
        D1();
        return super.Q0();
    }

    @Override // Z0.C1277v, Z0.N
    public int R() {
        D1();
        return super.R();
    }

    @Override // Z0.C1277v, Z0.N
    public void S(int i10, int i11, List<Z0.A> list) {
        D1();
        super.S(i10, i11, list);
    }

    @Override // Z0.C1277v, Z0.N
    public boolean S0(int i10) {
        D1();
        return super.S0(i10);
    }

    @Override // Z0.C1277v, Z0.N
    public void T(int i10) {
        D1();
        super.T(i10);
    }

    @Override // Z0.C1277v, Z0.N
    public void U(int i10, int i11) {
        D1();
        super.U(i10, i11);
    }

    @Override // Z0.C1277v, Z0.N
    public boolean U0() {
        D1();
        return super.U0();
    }

    @Override // Z0.C1277v, Z0.N
    public void V(Z0.A a10, long j10) {
        D1();
        super.V(a10, j10);
    }

    @Override // Z0.C1277v, Z0.N
    public void W() {
        D1();
        super.W();
    }

    @Override // Z0.C1277v, Z0.N
    public void X(List<Z0.A> list, int i10, long j10) {
        D1();
        super.X(list, i10, j10);
    }

    @Override // Z0.C1277v, Z0.N
    public void Y(boolean z10) {
        D1();
        super.Y(z10);
    }

    @Override // Z0.C1277v, Z0.N
    public void Z(int i10) {
        D1();
        super.Z(i10);
    }

    @Override // Z0.C1277v, Z0.N
    public void a() {
        D1();
        super.a();
    }

    @Override // Z0.C1277v, Z0.N
    public long a0() {
        D1();
        return super.a0();
    }

    @Override // Z0.C1277v, Z0.N
    public int b() {
        D1();
        return super.b();
    }

    @Override // Z0.C1277v, Z0.N
    public void b0(Z0.A a10, boolean z10) {
        D1();
        super.b0(a10, z10);
    }

    @Override // Z0.C1277v, Z0.N
    public boolean b1() {
        D1();
        return super.b1();
    }

    @Override // Z0.C1277v, Z0.N
    public void c() {
        D1();
        super.c();
    }

    @Override // Z0.C1277v, Z0.N
    public long c0() {
        D1();
        return super.c0();
    }

    @Override // Z0.C1277v, Z0.N
    public void d(float f10) {
        D1();
        super.d(f10);
    }

    @Override // Z0.C1277v, Z0.N
    public void d0(int i10, List<Z0.A> list) {
        D1();
        super.d0(i10, list);
    }

    @Override // Z0.C1277v, Z0.N
    public void e() {
        D1();
        super.e();
    }

    @Override // Z0.C1277v, Z0.N
    public long e0() {
        D1();
        return super.e0();
    }

    public androidx.media3.session.legacy.r e1() {
        Z0.L lK = k();
        int iO = C1579n.O(this, this.f18564b);
        Z0.N.b bVarF = K6.f(this.f18569g, u());
        long jD1 = 128;
        for (int i10 = 0; i10 < bVarF.g(); i10++) {
            jD1 |= d1(bVarF.f(i10));
        }
        long jR = S0(17) ? C1579n.R(n0()) : -1L;
        float f10 = m().f11943a;
        float f11 = k0() ? f10 : 0.0f;
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f18566d;
        if (bundle2 != null && !bundle2.isEmpty()) {
            bundle.putAll(this.f18566d);
        }
        bundle.putFloat("EXO_SPEED", f10);
        Z0.A aN1 = n1();
        if (aN1 != null && !"".equals(aN1.f11672a)) {
            bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", aN1.f11672a);
        }
        boolean zS0 = S0(16);
        androidx.media3.session.legacy.r.d dVarG = new androidx.media3.session.legacy.r.d().h(iO, zS0 ? I0() : -1L, f11, SystemClock.elapsedRealtime()).c(jD1).d(jR).e(zS0 ? e0() : 0L).g(bundle);
        for (int i11 = 0; i11 < this.f18567e.size(); i11++) {
            C1483b c1483b = this.f18567e.get(i11);
            W6 w10 = c1483b.f19070a;
            if (w10 != null && c1483b.f19077h && w10.f18956a == 0 && C1483b.e(c1483b, this.f18568f, this.f18569g)) {
                Bundle bundle3 = w10.f18958c;
                if (c1483b.f19072c != 0) {
                    bundle3 = new Bundle(w10.f18958c);
                    bundle3.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", c1483b.f19072c);
                }
                dVarG.a(new androidx.media3.session.legacy.r.e.b(w10.f18957b, c1483b.f19075f, c1483b.f19073d).b(bundle3).a());
            }
        }
        if (lK != null) {
            dVarG.f(C1579n.s(lK), lK.getMessage());
        }
        return dVarG.b();
    }

    @Override // Z0.C1277v, Z0.N
    public void f(int i10) {
        D1();
        super.f(i10);
    }

    @Override // Z0.C1277v, Z0.N
    public void f0() {
        D1();
        super.f0();
    }

    public PlayerInfo f1() {
        return new PlayerInfo(k(), 0, h1(), g1(), g1(), 0, m(), h(), z0(), E(), o1(), 0, u1(), v1(), j1(), m1(), M(), r1(), x1(), w(), 1, t0(), b(), k0(), l(), t1(), J0(), a0(), B(), p1(), A0());
    }

    @Override // Z0.C1277v, Z0.N
    public void g0(int i10) {
        D1();
        super.g0(i10);
    }

    public Z0.N.e g1() {
        boolean zS0 = S0(16);
        boolean zS1 = S0(17);
        return new Z0.N.e(null, zS1 ? n0() : 0, zS0 ? K0() : null, null, zS1 ? D() : 0, zS0 ? I0() : 0L, zS0 ? c0() : 0L, zS0 ? m0() : -1, zS0 ? R() : -1);
    }

    @Override // Z0.C1277v, Z0.N
    public int h() {
        D1();
        return super.h();
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.h0 h0() {
        D1();
        return super.h0();
    }

    public Z6 h1() {
        boolean zS0 = S0(16);
        return new Z6(g1(), zS0 && q(), SystemClock.elapsedRealtime(), zS0 ? v0() : -9223372036854775807L, zS0 ? e0() : 0L, zS0 ? A() : 0, zS0 ? s() : 0L, zS0 ? r() : -9223372036854775807L, zS0 ? C() : -9223372036854775807L, zS0 ? B0() : 0L);
    }

    @Override // Z0.C1277v, Z0.N
    public void i(Z0.M m10) {
        D1();
        super.i(m10);
    }

    @Override // Z0.C1277v, Z0.N
    public boolean i0() {
        D1();
        return super.i0();
    }

    public androidx.media3.session.legacy.t i1() {
        int i10;
        if (M().f12258a == 0) {
            return null;
        }
        Z0.N.b bVarU = u();
        if (bVarU.d(26, 34)) {
            i10 = bVarU.d(25, 33) ? 2 : 1;
        } else {
            i10 = 0;
        }
        int i11 = i10;
        Handler handler = new Handler(V0());
        int iR1 = r1();
        C1270n c1270nM = M();
        return new a(i11, c1270nM.f12260c, iR1, c1270nM.f12261d, handler, 1);
    }

    @Override // Z0.C1277v, Z0.N
    public void j(long j10) {
        D1();
        super.j(j10);
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.G j0() {
        D1();
        return super.j0();
    }

    public C1259c j1() {
        return S0(21) ? K() : C1259c.f12084g;
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.L k() {
        D1();
        return super.k();
    }

    @Override // Z0.C1277v, Z0.N
    public boolean k0() {
        D1();
        return super.k0();
    }

    public Z0.N.b k1() {
        return this.f18569g;
    }

    @Override // Z0.C1277v, Z0.N
    public boolean l() {
        D1();
        return super.l();
    }

    @Override // Z0.C1277v, Z0.N
    public p021b1.d l0() {
        D1();
        return super.l0();
    }

    public X6 l1() {
        return this.f18568f;
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.M m() {
        D1();
        return super.m();
    }

    @Override // Z0.C1277v, Z0.N
    public int m0() {
        D1();
        return super.m0();
    }

    public p021b1.d m1() {
        return S0(28) ? l0() : p021b1.d.f21780c;
    }

    @Override // Z0.C1277v, Z0.N
    public void n(float f10) {
        D1();
        super.n(f10);
    }

    @Override // Z0.C1277v, Z0.N
    public int n0() {
        D1();
        return super.n0();
    }

    public Z0.A n1() {
        if (S0(16)) {
            return K0();
        }
        return null;
    }

    @Override // Z0.C1277v, Z0.N
    public int o() {
        D1();
        return super.o();
    }

    @Override // Z0.C1277v, Z0.N
    public void o0(Z0.d0 d0Var) {
        D1();
        super.o0(d0Var);
    }

    public Z0.Y o1() {
        if (S0(17)) {
            return w0();
        }
        return S0(16) ? new b(this) : Z0.Y.f11991a;
    }

    @Override // Z0.C1277v, Z0.N
    public void p(Surface surface) {
        D1();
        super.p(surface);
    }

    @Override // Z0.C1277v, Z0.N
    @Deprecated
    public void p0(boolean z10) {
        D1();
        super.p0(z10);
    }

    public Z0.h0 p1() {
        return S0(30) ? h0() : Z0.h0.f12204b;
    }

    @Override // Z0.C1277v, Z0.N
    public boolean q() {
        D1();
        return super.q();
    }

    @Override // Z0.C1277v, Z0.N
    public void q0(int i10, int i11) {
        D1();
        super.q0(i10, i11);
    }

    AbstractC1093y<C1483b> q1() {
        return this.f18567e;
    }

    @Override // Z0.C1277v, Z0.N
    public long r() {
        D1();
        return super.r();
    }

    @Override // Z0.C1277v, Z0.N
    public void r0(int i10, int i11, int i12) {
        D1();
        super.r0(i10, i11, i12);
    }

    public int r1() {
        if (S0(23)) {
            return o();
        }
        return 0;
    }

    @Override // Z0.C1277v, Z0.N
    public long s() {
        D1();
        return super.s();
    }

    @Override // Z0.C1277v, Z0.N
    public void s0(Z0.N.d dVar) {
        D1();
        super.s0(dVar);
    }

    public long s1() {
        if (S0(16)) {
            return v0();
        }
        return -9223372036854775807L;
    }

    @Override // Z0.C1277v, Z0.N
    public void stop() {
        D1();
        super.stop();
    }

    @Override // Z0.C1277v, Z0.N
    public void t(int i10, long j10) {
        D1();
        super.t(i10, j10);
    }

    @Override // Z0.C1277v, Z0.N
    public int t0() {
        D1();
        return super.t0();
    }

    public Z0.G t1() {
        return S0(18) ? G0() : Z0.G.f11814J;
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.N.b u() {
        D1();
        return super.u();
    }

    @Override // Z0.C1277v, Z0.N
    public void u0(List<Z0.A> list) {
        D1();
        super.u0(list);
    }

    public Z0.G u1() {
        return S0(18) ? j0() : Z0.G.f11814J;
    }

    @Override // Z0.C1277v, Z0.N
    public void v(boolean z10, int i10) {
        D1();
        super.v(z10, i10);
    }

    @Override // Z0.C1277v, Z0.N
    public long v0() {
        D1();
        return super.v0();
    }

    public float v1() {
        if (S0(22)) {
            return I();
        }
        return 0.0f;
    }

    @Override // Z0.C1277v, Z0.N
    public boolean w() {
        D1();
        return super.w();
    }

    @Override // Z0.C1277v, Z0.N
    public Z0.Y w0() {
        D1();
        return super.w0();
    }

    public boolean w1() {
        return S0(16) && b1();
    }

    @Override // Z0.C1277v, Z0.N
    public void x() {
        D1();
        super.x();
    }

    @Override // Z0.C1277v, Z0.N
    public boolean x0() {
        D1();
        return super.x0();
    }

    public boolean x1() {
        return S0(23) && x0();
    }

    @Override // Z0.C1277v, Z0.N
    public void y(boolean z10) {
        D1();
        super.y(z10);
    }

    @Override // Z0.C1277v, Z0.N
    @Deprecated
    public void y0() {
        D1();
        super.y0();
    }

    public void y1() {
        if (S0(1)) {
            e();
        }
    }

    @Override // Z0.C1277v, Z0.N
    public boolean z0() {
        D1();
        return super.z0();
    }

    public void z1() {
        if (S0(2)) {
            c();
        }
    }
}
