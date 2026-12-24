package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p037c1.C1774a;
import p037c1.InterfaceC1776c;
import p037c1.InterfaceC1782i;

/* JADX INFO: renamed from: androidx.media3.session.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaController.java */
/* JADX INFO: loaded from: classes.dex */
public class C1658x implements Z0.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z0.Y.d f19860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f19862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final c f19863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Handler f19864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f19865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final b f19867h;

    /* JADX INFO: renamed from: androidx.media3.session.x$a */
    /* JADX INFO: compiled from: MediaController.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f19868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b7 f19869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f19870c = Bundle.EMPTY;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f19871d = new C0246a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Looper f19872e = p037c1.S.b0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private InterfaceC1776c f19873f;

        /* JADX INFO: renamed from: androidx.media3.session.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaController.java */
        class C0246a implements c {
            C0246a() {
            }
        }

        public a(Context context, b7 b7Var) {
            this.f19868a = (Context) C1774a.f(context);
            this.f19869b = (b7) C1774a.f(b7Var);
        }

        public com.google.common.util.concurrent.q<C1658x> b() {
            final A a10 = new A(this.f19872e);
            if (this.f19869b.i() && this.f19873f == null) {
                this.f19873f = new C1475a(new p085f1.k(this.f19868a));
            }
            final C1658x c1658x = new C1658x(this.f19868a, this.f19869b, this.f19870c, this.f19871d, this.f19872e, a10, this.f19873f);
            p037c1.S.l1(new Handler(this.f19872e), new Runnable() { // from class: androidx.media3.session.w
                @Override // java.lang.Runnable
                public final void run() {
                    a10.O(c1658x);
                }
            });
            return a10;
        }

        public a d(Looper looper) {
            this.f19872e = (Looper) C1774a.f(looper);
            return this;
        }

        public a e(Bundle bundle) {
            this.f19870c = new Bundle((Bundle) C1774a.f(bundle));
            return this;
        }

        public a f(c cVar) {
            this.f19871d = (c) C1774a.f(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.x$b */
    /* JADX INFO: compiled from: MediaController.java */
    interface b {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: androidx.media3.session.x$d */
    /* JADX INFO: compiled from: MediaController.java */
    interface d {
        int A();

        Z0.d0 A0();

        long B();

        long B0();

        long C();

        void C0(int i10);

        int D();

        void D0();

        Z0.l0 E();

        void E0();

        void F(Z0.N.d dVar);

        void F0();

        void G(Z0.G g10);

        Z0.G G0();

        void H();

        void H0(int i10, Z0.A a10);

        float I();

        long I0();

        void J();

        long J0();

        C1259c K();

        X6 K0();

        void L(List<Z0.A> list, boolean z10);

        com.google.common.util.concurrent.q<a7> L0(W6 w10, Bundle bundle);

        C1270n M();

        AbstractC1093y<C1483b> M0();

        void N();

        void O(int i10, int i11);

        boolean P();

        void Q(int i10);

        int R();

        void S(int i10, int i11, List<Z0.A> list);

        void T(int i10);

        void U(int i10, int i11);

        void V(Z0.A a10, long j10);

        void W();

        void X(List<Z0.A> list, int i10, long j10);

        void Y(boolean z10);

        void Z(int i10);

        void a();

        long a0();

        int b();

        void b0(Z0.A a10, boolean z10);

        void c();

        long c0();

        void connect();

        void d(float f10);

        void d0(int i10, List<Z0.A> list);

        void e();

        long e0();

        void f(int i10);

        void f0();

        boolean g();

        void g0(int i10);

        int h();

        Z0.h0 h0();

        void i(Z0.M m10);

        boolean i0();

        void j(long j10);

        Z0.G j0();

        Z0.L k();

        boolean k0();

        boolean l();

        p021b1.d l0();

        Z0.M m();

        int m0();

        void n(float f10);

        int n0();

        int o();

        void o0(Z0.d0 d0Var);

        void p(Surface surface);

        void p0(boolean z10);

        boolean q();

        void q0(int i10, int i11);

        long r();

        void r0(int i10, int i11, int i12);

        void release();

        long s();

        void s0(Z0.N.d dVar);

        void stop();

        void t(int i10, long j10);

        int t0();

        Z0.N.b u();

        void u0(List<Z0.A> list);

        void v(boolean z10, int i10);

        long v0();

        boolean w();

        Z0.Y w0();

        void x();

        boolean x0();

        void y(boolean z10);

        void y0();

        void z(C1259c c1259c, boolean z10);

        boolean z0();
    }

    C1658x(Context context, b7 b7Var, Bundle bundle, c cVar, Looper looper, b bVar, InterfaceC1776c interfaceC1776c) {
        C1774a.g(context, "context must not be null");
        C1774a.g(b7Var, "token must not be null");
        p037c1.r.g("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p037c1.S.f22451e + "]");
        this.f19860a = new Z0.Y.d();
        this.f19865f = -9223372036854775807L;
        this.f19863d = cVar;
        this.f19864e = new Handler(looper);
        this.f19867h = bVar;
        d dVarE1 = e1(context, b7Var, bundle, looper, interfaceC1776c);
        this.f19862c = dVarE1;
        dVarE1.connect();
    }

    private static com.google.common.util.concurrent.q<a7> d1() {
        return com.google.common.util.concurrent.k.d(new a7(-100));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(c cVar) {
        cVar.a0(this);
    }

    public static void m1(Future<? extends C1658x> future) {
        if (future.cancel(false)) {
            return;
        }
        try {
            ((C1658x) com.google.common.util.concurrent.k.b(future)).release();
        } catch (CancellationException | ExecutionException e10) {
            p037c1.r.j("MediaController", "MediaController future failed (so we couldn't release it)", e10);
        }
    }

    private void p1() {
        C1774a.i(Looper.myLooper() == V0(), "MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
    }

    @Override // Z0.N
    public final int A() {
        p1();
        if (i1()) {
            return this.f19862c.A();
        }
        return 0;
    }

    @Override // Z0.N
    public final Z0.d0 A0() {
        p1();
        return !i1() ? Z0.d0.f12102C : this.f19862c.A0();
    }

    @Override // Z0.N
    public final long B() {
        p1();
        if (i1()) {
            return this.f19862c.B();
        }
        return 0L;
    }

    @Override // Z0.N
    public final long B0() {
        p1();
        if (i1()) {
            return this.f19862c.B0();
        }
        return 0L;
    }

    @Override // Z0.N
    public final long C() {
        p1();
        if (i1()) {
            return this.f19862c.C();
        }
        return -9223372036854775807L;
    }

    @Override // Z0.N
    @Deprecated
    public final void C0(int i10) {
        p1();
        if (i1()) {
            this.f19862c.C0(i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // Z0.N
    public final int D() {
        p1();
        if (i1()) {
            return this.f19862c.D();
        }
        return -1;
    }

    @Override // Z0.N
    public final void D0() {
        p1();
        if (i1()) {
            this.f19862c.D0();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekToNext().");
        }
    }

    @Override // Z0.N
    public final Z0.l0 E() {
        p1();
        return i1() ? this.f19862c.E() : Z0.l0.f12243e;
    }

    @Override // Z0.N
    public final void E0() {
        p1();
        if (i1()) {
            this.f19862c.E0();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // Z0.N
    public final void F(Z0.N.d dVar) {
        C1774a.g(dVar, "listener must not be null");
        this.f19862c.F(dVar);
    }

    @Override // Z0.N
    public final void F0() {
        p1();
        if (i1()) {
            this.f19862c.F0();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // Z0.N
    public final void G(Z0.G g10) {
        p1();
        C1774a.g(g10, "playlistMetadata must not be null");
        if (i1()) {
            this.f19862c.G(g10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // Z0.N
    public final Z0.G G0() {
        p1();
        return i1() ? this.f19862c.G0() : Z0.G.f11814J;
    }

    @Override // Z0.N
    public final void H() {
        p1();
        if (i1()) {
            this.f19862c.H();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    @Override // Z0.N
    public final void H0(int i10, Z0.A a10) {
        p1();
        if (i1()) {
            this.f19862c.H0(i10, a10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // Z0.N
    public final float I() {
        p1();
        if (i1()) {
            return this.f19862c.I();
        }
        return 1.0f;
    }

    @Override // Z0.N
    public final long I0() {
        p1();
        if (i1()) {
            return this.f19862c.I0();
        }
        return 0L;
    }

    @Override // Z0.N
    public final void J() {
        p1();
        if (i1()) {
            this.f19862c.J();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // Z0.N
    public final long J0() {
        p1();
        if (i1()) {
            return this.f19862c.J0();
        }
        return 0L;
    }

    @Override // Z0.N
    public final C1259c K() {
        p1();
        return !i1() ? C1259c.f12084g : this.f19862c.K();
    }

    @Override // Z0.N
    public final Z0.A K0() {
        Z0.Y yW0 = w0();
        if (yW0.u()) {
            return null;
        }
        return yW0.r(n0(), this.f19860a).f12029c;
    }

    @Override // Z0.N
    public final void L(List<Z0.A> list, boolean z10) {
        p1();
        C1774a.g(list, "mediaItems must not be null");
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1774a.b(list.get(i10) != null, "items must not contain null, index=" + i10);
        }
        if (i1()) {
            this.f19862c.L(list, z10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // Z0.N
    public final C1270n M() {
        p1();
        return !i1() ? C1270n.f12253e : this.f19862c.M();
    }

    @Override // Z0.N
    @Deprecated
    public final void N() {
        p1();
        if (i1()) {
            this.f19862c.N();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // Z0.N
    public final void O(int i10, int i11) {
        p1();
        if (i1()) {
            this.f19862c.O(i10, i11);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // Z0.N
    public final boolean P() {
        p1();
        return i1() && this.f19862c.P();
    }

    @Override // Z0.N
    public final boolean P0() {
        return false;
    }

    @Override // Z0.N
    public final void Q(int i10) {
        p1();
        if (i1()) {
            this.f19862c.Q(i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // Z0.N
    public final boolean Q0() {
        p1();
        Z0.Y yW0 = w0();
        return !yW0.u() && yW0.r(n0(), this.f19860a).f12034h;
    }

    @Override // Z0.N
    public final int R() {
        p1();
        if (i1()) {
            return this.f19862c.R();
        }
        return -1;
    }

    @Override // Z0.N
    public final void S(int i10, int i11, List<Z0.A> list) {
        p1();
        if (i1()) {
            this.f19862c.S(i10, i11, list);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // Z0.N
    public final boolean S0(int i10) {
        return u().c(i10);
    }

    @Override // Z0.N
    public final void T(int i10) {
        p1();
        if (i1()) {
            this.f19862c.T(i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // Z0.N
    public final void U(int i10, int i11) {
        p1();
        if (i1()) {
            this.f19862c.U(i10, i11);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // Z0.N
    public final boolean U0() {
        p1();
        Z0.Y yW0 = w0();
        return !yW0.u() && yW0.r(n0(), this.f19860a).f12035i;
    }

    @Override // Z0.N
    public final void V(Z0.A a10, long j10) {
        p1();
        C1774a.g(a10, "mediaItems must not be null");
        if (i1()) {
            this.f19862c.V(a10, j10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // Z0.N
    public final Looper V0() {
        return this.f19864e.getLooper();
    }

    @Override // Z0.N
    public final void W() {
        p1();
        if (i1()) {
            this.f19862c.W();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // Z0.N
    public final void X(List<Z0.A> list, int i10, long j10) {
        p1();
        C1774a.g(list, "mediaItems must not be null");
        for (int i11 = 0; i11 < list.size(); i11++) {
            C1774a.b(list.get(i11) != null, "items must not contain null, index=" + i11);
        }
        if (i1()) {
            this.f19862c.X(list, i10, j10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // Z0.N
    public final void Y(boolean z10) {
        p1();
        if (i1()) {
            this.f19862c.Y(z10);
        }
    }

    @Override // Z0.N
    public final void Z(int i10) {
        p1();
        if (i1()) {
            this.f19862c.Z(i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // Z0.N
    public final void a() {
        p1();
        if (i1()) {
            this.f19862c.a();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring pause().");
        }
    }

    @Override // Z0.N
    public final long a0() {
        p1();
        if (i1()) {
            return this.f19862c.a0();
        }
        return 0L;
    }

    @Override // Z0.N
    public final int b() {
        p1();
        if (i1()) {
            return this.f19862c.b();
        }
        return 1;
    }

    @Override // Z0.N
    public final void b0(Z0.A a10, boolean z10) {
        p1();
        C1774a.g(a10, "mediaItems must not be null");
        if (i1()) {
            this.f19862c.b0(a10, z10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // Z0.N
    public final boolean b1() {
        p1();
        Z0.Y yW0 = w0();
        return !yW0.u() && yW0.r(n0(), this.f19860a).g();
    }

    @Override // Z0.N
    public final void c() {
        p1();
        if (i1()) {
            this.f19862c.c();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // Z0.N
    public final long c0() {
        p1();
        if (i1()) {
            return this.f19862c.c0();
        }
        return 0L;
    }

    @Override // Z0.N
    public final void d(float f10) {
        p1();
        if (i1()) {
            this.f19862c.d(f10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // Z0.N
    public final void d0(int i10, List<Z0.A> list) {
        p1();
        if (i1()) {
            this.f19862c.d0(i10, list);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // Z0.N
    public final void e() {
        p1();
        if (i1()) {
            this.f19862c.e();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring play().");
        }
    }

    @Override // Z0.N
    public final long e0() {
        p1();
        if (i1()) {
            return this.f19862c.e0();
        }
        return 0L;
    }

    d e1(Context context, b7 b7Var, Bundle bundle, Looper looper, InterfaceC1776c interfaceC1776c) {
        return b7Var.i() ? new C1582n2(context, this, b7Var, looper, (InterfaceC1776c) C1774a.f(interfaceC1776c)) : new G1(context, this, b7Var, bundle, looper);
    }

    @Override // Z0.N
    public final void f(int i10) {
        p1();
        if (i1()) {
            this.f19862c.f(i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // Z0.N
    public final void f0() {
        p1();
        if (i1()) {
            this.f19862c.f0();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    public final X6 f1() {
        p1();
        return !i1() ? X6.f18972b : this.f19862c.K0();
    }

    @Override // Z0.N
    public final void g0(int i10) {
        p1();
        if (i1()) {
            this.f19862c.g0(i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    public final AbstractC1093y<C1483b> g1() {
        p1();
        return i1() ? this.f19862c.M0() : AbstractC1093y.z();
    }

    @Override // Z0.N
    public final int h() {
        p1();
        if (i1()) {
            return this.f19862c.h();
        }
        return 0;
    }

    @Override // Z0.N
    public final Z0.h0 h0() {
        p1();
        return i1() ? this.f19862c.h0() : Z0.h0.f12204b;
    }

    final long h1() {
        return this.f19865f;
    }

    @Override // Z0.N
    public final void i(Z0.M m10) {
        p1();
        C1774a.g(m10, "playbackParameters must not be null");
        if (i1()) {
            this.f19862c.i(m10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // Z0.N
    public final boolean i0() {
        p1();
        return i1() && this.f19862c.i0();
    }

    public final boolean i1() {
        return this.f19862c.g();
    }

    @Override // Z0.N
    public final void j(long j10) {
        p1();
        if (i1()) {
            this.f19862c.j(j10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // Z0.N
    public final Z0.G j0() {
        p1();
        return i1() ? this.f19862c.j0() : Z0.G.f11814J;
    }

    @Override // Z0.N
    public final Z0.L k() {
        p1();
        if (i1()) {
            return this.f19862c.k();
        }
        return null;
    }

    @Override // Z0.N
    public final boolean k0() {
        p1();
        return i1() && this.f19862c.k0();
    }

    final void k1() {
        C1774a.h(Looper.myLooper() == V0());
        C1774a.h(!this.f19866g);
        this.f19866g = true;
        this.f19867h.a();
    }

    @Override // Z0.N
    public final boolean l() {
        p1();
        return i1() && this.f19862c.l();
    }

    @Override // Z0.N
    public final p021b1.d l0() {
        p1();
        return i1() ? this.f19862c.l0() : p021b1.d.f21780c;
    }

    final void l1(InterfaceC1782i<c> interfaceC1782i) {
        C1774a.h(Looper.myLooper() == V0());
        interfaceC1782i.accept(this.f19863d);
    }

    @Override // Z0.N
    public final Z0.M m() {
        p1();
        return i1() ? this.f19862c.m() : Z0.M.f11940d;
    }

    @Override // Z0.N
    public final int m0() {
        p1();
        if (i1()) {
            return this.f19862c.m0();
        }
        return -1;
    }

    @Override // Z0.N
    public final void n(float f10) {
        p1();
        C1774a.b(f10 >= 0.0f && f10 <= 1.0f, "volume must be between 0 and 1");
        if (i1()) {
            this.f19862c.n(f10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // Z0.N
    public final int n0() {
        p1();
        if (i1()) {
            return this.f19862c.n0();
        }
        return -1;
    }

    final void n1(Runnable runnable) {
        p037c1.S.l1(this.f19864e, runnable);
    }

    @Override // Z0.N
    public final int o() {
        p1();
        if (i1()) {
            return this.f19862c.o();
        }
        return 0;
    }

    @Override // Z0.N
    public final void o0(Z0.d0 d0Var) {
        p1();
        if (!i1()) {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        this.f19862c.o0(d0Var);
    }

    public final com.google.common.util.concurrent.q<a7> o1(W6 w10, Bundle bundle) {
        p1();
        C1774a.g(w10, "command must not be null");
        C1774a.b(w10.f18956a == 0, "command must be a custom command");
        return i1() ? this.f19862c.L0(w10, bundle) : d1();
    }

    @Override // Z0.N
    public final void p(Surface surface) {
        p1();
        if (i1()) {
            this.f19862c.p(surface);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // Z0.N
    @Deprecated
    public final void p0(boolean z10) {
        p1();
        if (i1()) {
            this.f19862c.p0(z10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // Z0.N
    public final boolean q() {
        p1();
        return i1() && this.f19862c.q();
    }

    @Override // Z0.N
    public final void q0(int i10, int i11) {
        p1();
        if (i1()) {
            this.f19862c.q0(i10, i11);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // Z0.N
    public final long r() {
        p1();
        if (i1()) {
            return this.f19862c.r();
        }
        return -9223372036854775807L;
    }

    @Override // Z0.N
    public final void r0(int i10, int i11, int i12) {
        p1();
        if (i1()) {
            this.f19862c.r0(i10, i11, i12);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    public final void release() {
        p1();
        if (this.f19861b) {
            return;
        }
        p037c1.r.g("MediaController", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p037c1.S.f22451e + "] [" + Z0.F.b() + "]");
        this.f19861b = true;
        this.f19864e.removeCallbacksAndMessages(null);
        try {
            this.f19862c.release();
        } catch (Exception e10) {
            p037c1.r.c("MediaController", "Exception while releasing impl", e10);
        }
        if (this.f19866g) {
            l1(new InterfaceC1782i() { // from class: androidx.media3.session.v
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f19825a.j1((C1658x.c) obj);
                }
            });
        } else {
            this.f19866g = true;
            this.f19867h.b();
        }
    }

    @Override // Z0.N
    public final long s() {
        p1();
        if (i1()) {
            return this.f19862c.s();
        }
        return 0L;
    }

    @Override // Z0.N
    public final void s0(Z0.N.d dVar) {
        p1();
        C1774a.g(dVar, "listener must not be null");
        this.f19862c.s0(dVar);
    }

    @Override // Z0.N
    public final void stop() {
        p1();
        if (i1()) {
            this.f19862c.stop();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring stop().");
        }
    }

    @Override // Z0.N
    public final void t(int i10, long j10) {
        p1();
        if (i1()) {
            this.f19862c.t(i10, j10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // Z0.N
    public final int t0() {
        p1();
        if (i1()) {
            return this.f19862c.t0();
        }
        return 0;
    }

    @Override // Z0.N
    public final Z0.N.b u() {
        p1();
        return !i1() ? Z0.N.b.f11946b : this.f19862c.u();
    }

    @Override // Z0.N
    public final void u0(List<Z0.A> list) {
        p1();
        if (i1()) {
            this.f19862c.u0(list);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // Z0.N
    public final void v(boolean z10, int i10) {
        p1();
        if (i1()) {
            this.f19862c.v(z10, i10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // Z0.N
    public final long v0() {
        p1();
        if (i1()) {
            return this.f19862c.v0();
        }
        return -9223372036854775807L;
    }

    @Override // Z0.N
    public final boolean w() {
        p1();
        return i1() && this.f19862c.w();
    }

    @Override // Z0.N
    public final Z0.Y w0() {
        p1();
        return i1() ? this.f19862c.w0() : Z0.Y.f11991a;
    }

    @Override // Z0.N
    public final void x() {
        p1();
        if (i1()) {
            this.f19862c.x();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // Z0.N
    public final boolean x0() {
        p1();
        if (i1()) {
            return this.f19862c.x0();
        }
        return false;
    }

    @Override // Z0.N
    public final void y(boolean z10) {
        p1();
        if (i1()) {
            this.f19862c.y(z10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // Z0.N
    @Deprecated
    public final void y0() {
        p1();
        if (i1()) {
            this.f19862c.y0();
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // Z0.N
    public final void z(C1259c c1259c, boolean z10) {
        p1();
        if (i1()) {
            this.f19862c.z(c1259c, z10);
        } else {
            p037c1.r.i("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // Z0.N
    public final boolean z0() {
        p1();
        return i1() && this.f19862c.z0();
    }

    /* JADX INFO: renamed from: androidx.media3.session.x$c */
    /* JADX INFO: compiled from: MediaController.java */
    public interface c {
        default com.google.common.util.concurrent.q<a7> W(C1658x c1658x, W6 w10, Bundle bundle) {
            return com.google.common.util.concurrent.k.d(new a7(-6));
        }

        default com.google.common.util.concurrent.q<a7> f0(C1658x c1658x, List<C1483b> list) {
            return com.google.common.util.concurrent.k.d(new a7(-6));
        }

        default void a0(C1658x c1658x) {
        }

        default void I(C1658x c1658x, X6 x10) {
        }

        default void X(C1658x c1658x, PendingIntent pendingIntent) {
        }

        default void d0(C1658x c1658x, List<C1483b> list) {
        }

        default void i0(C1658x c1658x, Bundle bundle) {
        }

        default void s(C1658x c1658x, Y6 y10) {
        }
    }
}
