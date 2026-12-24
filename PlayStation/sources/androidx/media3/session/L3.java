package androidx.media3.session;

import T8.AbstractC1093y;
import Z0.C1259c;
import Z0.C1270n;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p037c1.C1774a;
import p037c1.InterfaceC1776c;

/* JADX INFO: compiled from: MediaSessionImpl.java */
/* JADX INFO: loaded from: classes.dex */
class L3 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final a7 f18470D = new a7(1);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f18471A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC1093y<C1483b> f18472B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Bundle f18473C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18474a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f18475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f18476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1575m3.d f18478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f18479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MediaSessionStub f18480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O4 f18481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f18482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b7 f18483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C1575m3 f18484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f18485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC1776c f18486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Runnable f18487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f18488o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f18489p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f18490q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PlayerInfo f18491r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private N6 f18492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PendingIntent f18493t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private e f18494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C1575m3.h f18495v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1575m3.g f18496w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Z4 f18497x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18498y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f18499z;

    /* JADX INFO: compiled from: MediaSessionImpl.java */
    class a implements com.google.common.util.concurrent.j<C1575m3.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1575m3.g f18500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Z0.N.b f18502c;

        a(C1575m3.g gVar, boolean z10, Z0.N.b bVar) {
            this.f18500a = gVar;
            this.f18501b = z10;
            this.f18502c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(C1575m3.i iVar, boolean z10, C1575m3.g gVar, Z0.N.b bVar) {
            K6.i(L3.this.f18492s, iVar);
            p037c1.S.E0(L3.this.f18492s);
            if (z10) {
                L3.this.Q0(gVar, bVar);
            }
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            if (th instanceof UnsupportedOperationException) {
                p037c1.r.j("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
            } else {
                p037c1.r.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
            }
            p037c1.S.E0(L3.this.f18492s);
            if (this.f18501b) {
                L3.this.Q0(this.f18500a, this.f18502c);
            }
        }

        @Override // com.google.common.util.concurrent.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final C1575m3.i iVar) {
            L3 l10 = L3.this;
            final C1575m3.g gVar = this.f18500a;
            final boolean z10 = this.f18501b;
            final Z0.N.b bVar = this.f18502c;
            l10.I(gVar, new Runnable() { // from class: androidx.media3.session.K3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18457q.c(iVar, z10, gVar, bVar);
                }
            }).run();
        }
    }

    /* JADX INFO: compiled from: MediaSessionImpl.java */
    private static final class b {
        public static boolean a(Context context) {
            return context.getPackageManager().hasSystemFeature("android.software.leanback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSessionImpl.java */
    class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f18504a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(C1575m3.g gVar, KeyEvent keyEvent) {
            if (L3.this.j0(gVar)) {
                L3.this.H(keyEvent, false);
            } else {
                L3.this.f18481h.D0((androidx.media3.session.legacy.m.e) C1774a.f(gVar.g()));
            }
            this.f18504a = null;
        }

        public Runnable b() {
            Runnable runnable = this.f18504a;
            if (runnable == null) {
                return null;
            }
            removeCallbacks(runnable);
            Runnable runnable2 = this.f18504a;
            this.f18504a = null;
            return runnable2;
        }

        public void c() {
            Runnable runnableB = b();
            if (runnableB != null) {
                p037c1.S.l1(this, runnableB);
            }
        }

        public boolean d() {
            return this.f18504a != null;
        }

        public void f(final C1575m3.g gVar, final KeyEvent keyEvent) {
            Runnable runnable = new Runnable() { // from class: androidx.media3.session.M3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18521q.e(gVar, keyEvent);
                }
            };
            this.f18504a = runnable;
            postDelayed(runnable, ViewConfiguration.getDoubleTapTimeout());
        }
    }

    /* JADX INFO: compiled from: MediaSessionImpl.java */
    private class d extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18507b;

        public d(Looper looper) {
            super(looper);
            this.f18506a = true;
            this.f18507b = true;
        }

        public boolean a() {
            return hasMessages(1);
        }

        public void b(boolean z10, boolean z11) {
            boolean z12 = false;
            this.f18506a = this.f18506a && z10;
            if (this.f18507b && z11) {
                z12 = true;
            }
            this.f18507b = z12;
            if (hasMessages(1)) {
                return;
            }
            sendEmptyMessage(1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                throw new IllegalStateException("Invalid message what=" + message.what);
            }
            L3 l10 = L3.this;
            l10.f18491r = l10.f18491r.w(L3.this.a0().o1(), L3.this.a0().h1(), L3.this.f18491r.f18771k);
            L3 l11 = L3.this;
            l11.O(l11.f18491r, this.f18506a, this.f18507b);
            this.f18506a = true;
            this.f18507b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSessionImpl.java */
    static class e implements Z0.N.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final WeakReference<L3> f18509q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final WeakReference<N6> f18510u;

        public e(L3 l10, N6 n10) {
            this.f18509q = new WeakReference<>(l10);
            this.f18510u = new WeakReference<>(n10);
        }

        private L3 G0() {
            return this.f18509q.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void Q0(int i10, N6 n10, C1575m3.f fVar, int i11) {
            fVar.t(i11, i10, n10.k());
        }

        @Override // Z0.N.d
        public void C(final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.j(l3G0.f18491r.f18780t, l3G0.f18491r.f18781u, i10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.k4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.r(i11, i10);
                }
            });
        }

        @Override // Z0.N.d
        public void D(final Z0.d0 d0Var) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.x(d0Var);
            l3G0.f18476c.b(true, true);
            l3G0.R(new f() { // from class: androidx.media3.session.O3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.y(i10, d0Var);
                }
            });
        }

        @Override // Z0.N.d
        public void G(final Z0.N.e eVar, final Z0.N.e eVar2, final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.o(eVar, eVar2, i10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.g4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.j(i11, eVar, eVar2, i10);
                }
            });
        }

        @Override // Z0.N.d
        public void J(final C1259c c1259c) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.a(c1259c);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.V3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.n(i10, c1259c);
                }
            });
        }

        @Override // Z0.N.d
        public void K(final boolean z10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.e(z10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.P3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.D(i10, z10);
                }
            });
            l3G0.Y0();
        }

        @Override // Z0.N.d
        public void L(final Z0.L l10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.m(l10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.h4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.k(i10, l10);
                }
            });
        }

        @Override // Z0.N.d
        public void M(final float f10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            l3G0.f18491r = l3G0.f18491r.z(f10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.W3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.o(i10, f10);
                }
            });
        }

        @Override // Z0.N.d
        public void N(final Z0.G g10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            l3G0.f18491r = l3G0.f18491r.n(g10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.N3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.e(i10, g10);
                }
            });
        }

        @Override // Z0.N.d
        public void O(final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            final N6 n10 = this.f18510u.get();
            if (n10 == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.l(i10, n10.k());
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.T3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    L3.e.Q0(i10, n10, fVar, i11);
                }
            });
        }

        @Override // Z0.N.d
        public void P(final Z0.A a10, final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.h(i10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.d4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.B(i11, a10, i10);
                }
            });
        }

        @Override // Z0.N.d
        public void T(final boolean z10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.t(z10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.Q3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.E(i10, z10);
                }
            });
        }

        @Override // Z0.N.d
        public void U(final C1270n c1270n) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.c(c1270n);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.R3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.p(i10, c1270n);
                }
            });
        }

        @Override // Z0.N.d
        public void V(final int i10, final boolean z10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.d(i10, z10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.e4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.u(i11, i10, z10);
                }
            });
        }

        @Override // Z0.N.d
        public void Z(final long j10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.q(j10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.f4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.f(i10, j10);
                }
            });
        }

        @Override // Z0.N.d
        public void a(final Z0.l0 l0Var) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            l3G0.f18491r = l3G0.f18491r.y(l0Var);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.j4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.l(i10, l0Var);
                }
            });
        }

        @Override // Z0.N.d
        public void b0(final long j10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.r(j10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.b4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.g(i10, j10);
                }
            });
        }

        @Override // Z0.N.d
        public void g(p021b1.d dVar) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = new PlayerInfo.b(l3G0.f18491r).c(dVar).a();
            l3G0.f18476c.b(true, true);
        }

        @Override // Z0.N.d
        public void g0() {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            l3G0.R(new f() { // from class: androidx.media3.session.c4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.A(i10);
                }
            });
        }

        @Override // Z0.N.d
        public void h0(final Z0.h0 h0Var) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.b(h0Var);
            l3G0.f18476c.b(true, false);
            l3G0.R(new f() { // from class: androidx.media3.session.S3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.C(i10, h0Var);
                }
            });
        }

        @Override // Z0.N.d
        public void j0(final Z0.Y y10, final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            N6 n10 = this.f18510u.get();
            if (n10 == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.w(y10, n10.h1(), i10);
            l3G0.f18476c.b(false, true);
            l3G0.P(new f() { // from class: androidx.media3.session.U3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.c(i11, y10, i10);
                }
            });
        }

        @Override // Z0.N.d
        public void l0(Z0.N.b bVar) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.g0(bVar);
        }

        @Override // Z0.N.d
        public void m0(long j10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.g(j10);
            l3G0.f18476c.b(true, true);
        }

        @Override // Z0.N.d
        public void n0(final boolean z10, final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.j(z10, i10, l3G0.f18491r.f18784x);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.i4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.s(i11, z10, i10);
                }
            });
        }

        @Override // Z0.N.d
        public void p(final int i10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.p(i10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.Z3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    fVar.i(i11, i10);
                }
            });
        }

        @Override // Z0.N.d
        public void q0(final Z0.G g10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.i(g10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.a4
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.d(i10, g10);
                }
            });
        }

        @Override // Z0.N.d
        public void r(final Z0.M m10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.k(m10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.X3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.w(i10, m10);
                }
            });
        }

        @Override // Z0.N.d
        public void w0(final boolean z10) {
            L3 l3G0 = G0();
            if (l3G0 == null) {
                return;
            }
            l3G0.d1();
            if (this.f18510u.get() == null) {
                return;
            }
            l3G0.f18491r = l3G0.f18491r.f(z10);
            l3G0.f18476c.b(true, true);
            l3G0.P(new f() { // from class: androidx.media3.session.Y3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i10) {
                    fVar.a(i10, z10);
                }
            });
            l3G0.Y0();
        }
    }

    /* JADX INFO: compiled from: MediaSessionImpl.java */
    interface f {
        void a(C1575m3.f fVar, int i10);
    }

    public L3(C1575m3 c1575m3, Context context, String str, Z0.N n10, PendingIntent pendingIntent, AbstractC1093y<C1483b> abstractC1093y, C1575m3.d dVar, Bundle bundle, Bundle bundle2, InterfaceC1776c interfaceC1776c, boolean z10, boolean z11) {
        p037c1.r.g("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p037c1.S.f22451e + "]");
        this.f18484k = c1575m3;
        this.f18479f = context;
        this.f18482i = str;
        this.f18493t = pendingIntent;
        this.f18472B = abstractC1093y;
        this.f18478e = dVar;
        this.f18473C = bundle2;
        this.f18486m = interfaceC1776c;
        this.f18489p = z10;
        this.f18490q = z11;
        MediaSessionStub mediaSessionStub = new MediaSessionStub(this);
        this.f18480g = mediaSessionStub;
        this.f18488o = new Handler(Looper.getMainLooper());
        Looper looperV0 = n10.V0();
        Handler handler = new Handler(looperV0);
        this.f18485l = handler;
        this.f18491r = PlayerInfo.f18723F;
        this.f18476c = new d(looperV0);
        this.f18477d = new c(looperV0);
        Uri uriBuild = new Uri.Builder().scheme(L3.class.getName()).appendPath(str).appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.f18475b = uriBuild;
        this.f18483j = new b7(Process.myUid(), 0, 1004001300, 4, context.getPackageName(), mediaSessionStub, bundle);
        this.f18481h = new O4(this, uriBuild, handler);
        C1575m3.e eVarA = new C1575m3.e.a(c1575m3).a();
        final N6 n11 = new N6(n10, z10, abstractC1093y, eVarA.f19652b, eVarA.f19653c, bundle2);
        this.f18492s = n11;
        p037c1.S.l1(handler, new Runnable() { // from class: androidx.media3.session.q3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19770q.b1(null, n11);
            }
        });
        this.f18499z = 3000L;
        this.f18487n = new Runnable() { // from class: androidx.media3.session.r3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19782q.G0();
            }
        };
        p037c1.S.l1(handler, new Runnable() { // from class: androidx.media3.session.s3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19796q.Y0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(C1575m3.f fVar, int i10) {
        fVar.p(i10, this.f18491r.f18777q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0() {
        C1575m3.h hVar = this.f18495v;
        if (hVar != null) {
            hVar.a(this.f18484k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(com.google.common.util.concurrent.x xVar) {
        xVar.E(Boolean.valueOf(O0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0() {
        e eVar = this.f18494u;
        if (eVar != null) {
            this.f18492s.s0(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        synchronized (this.f18474a) {
            try {
                if (this.f18498y) {
                    return;
                }
                Z6 z6H1 = this.f18492s.h1();
                if (!this.f18476c.a() && K6.b(z6H1, this.f18491r.f18763c)) {
                    N(z6H1);
                }
                Y0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public boolean H(KeyEvent keyEvent, boolean z10) {
        final Runnable runnable;
        final C1575m3.g gVar = (C1575m3.g) C1774a.f(this.f18484k.h());
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z10) {
            keyCode = 87;
        }
        if (keyCode == 126) {
            runnable = new Runnable() { // from class: androidx.media3.session.D3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18303q.p0(gVar);
                }
            };
        } else if (keyCode == 127) {
            runnable = new Runnable() { // from class: androidx.media3.session.E3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18322q.q0(gVar);
                }
            };
        } else if (keyCode == 272) {
            runnable = new Runnable() { // from class: androidx.media3.session.F3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18338q.r0(gVar);
                }
            };
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    runnable = !a0().w() ? new Runnable() { // from class: androidx.media3.session.C3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18261q.o0(gVar);
                        }
                    } : new Runnable() { // from class: androidx.media3.session.z3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f19906q.n0(gVar);
                        }
                    };
                    break;
                case 86:
                    runnable = new Runnable() { // from class: androidx.media3.session.J3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18436q.v0(gVar);
                        }
                    };
                    break;
                case 87:
                    runnable = new Runnable() { // from class: androidx.media3.session.F3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18338q.r0(gVar);
                        }
                    };
                    break;
                case 88:
                    runnable = new Runnable() { // from class: androidx.media3.session.G3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18389q.s0(gVar);
                        }
                    };
                    break;
                case 89:
                    runnable = new Runnable() { // from class: androidx.media3.session.I3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18414q.u0(gVar);
                        }
                    };
                    break;
                case 90:
                    runnable = new Runnable() { // from class: androidx.media3.session.H3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18402q.t0(gVar);
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            runnable = new Runnable() { // from class: androidx.media3.session.G3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18389q.s0(gVar);
                }
            };
        }
        p037c1.S.l1(S(), new Runnable() { // from class: androidx.media3.session.p3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19746q.w0(runnable, gVar);
            }
        });
        return true;
    }

    private void K0(C1575m3.g gVar) {
        this.f18480g.d6().v(gVar);
    }

    private void N(final Z6 z10) {
        C1523g<IBinder> c1523gD6 = this.f18480g.d6();
        AbstractC1093y<C1575m3.g> abstractC1093yJ = this.f18480g.d6().j();
        for (int i10 = 0; i10 < abstractC1093yJ.size(); i10++) {
            final C1575m3.g gVar = abstractC1093yJ.get(i10);
            final boolean zO = c1523gD6.o(gVar, 16);
            final boolean zO2 = c1523gD6.o(gVar, 17);
            Q(gVar, new f() { // from class: androidx.media3.session.x3
                @Override // androidx.media3.session.L3.f
                public final void a(C1575m3.f fVar, int i11) {
                    L3.y0(z10, zO, zO2, gVar, fVar, i11);
                }
            });
        }
        try {
            this.f18481h.A0().q(0, z10, true, true, 0);
        } catch (RemoteException e10) {
            p037c1.r.e("MediaSessionImpl", "Exception in using media1 API", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(PlayerInfo playerInfo, boolean z10, boolean z11) {
        int iC;
        PlayerInfo playerInfoB6 = this.f18480g.b6(playerInfo);
        AbstractC1093y<C1575m3.g> abstractC1093yJ = this.f18480g.d6().j();
        for (int i10 = 0; i10 < abstractC1093yJ.size(); i10++) {
            C1575m3.g gVar = abstractC1093yJ.get(i10);
            try {
                C1523g<IBinder> c1523gD6 = this.f18480g.d6();
                V6 v6L = c1523gD6.l(gVar);
                if (v6L != null) {
                    iC = v6L.c();
                } else if (!i0(gVar)) {
                    return;
                } else {
                    iC = 0;
                }
                ((C1575m3.f) C1774a.j(gVar.c())).b(iC, playerInfoB6, K6.f(c1523gD6.i(gVar), a0().u()), z10, z11, gVar.e());
            } catch (DeadObjectException unused) {
                K0(gVar);
            } catch (RemoteException e10) {
                p037c1.r.j("MediaSessionImpl", "Exception in " + gVar.toString(), e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(f fVar) {
        try {
            fVar.a(this.f18481h.A0(), 0);
        } catch (RemoteException e10) {
            p037c1.r.e("MediaSessionImpl", "Exception in using media1 API", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(Runnable runnable) {
        p037c1.S.l1(S(), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0() {
        this.f18485l.removeCallbacks(this.f18487n);
        if (!this.f18490q || this.f18499z <= 0) {
            return;
        }
        if (this.f18492s.k0() || this.f18492s.l()) {
            this.f18485l.postDelayed(this.f18487n, this.f18499z);
        }
    }

    private void Z0(X6 x10, Z0.N.b bVar) {
        boolean z10 = this.f18492s.k1().c(17) != bVar.c(17);
        this.f18492s.B1(x10, bVar);
        if (z10) {
            this.f18481h.v1(this.f18492s);
        } else {
            this.f18481h.u1(this.f18492s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1(final N6 n10, final N6 n11) {
        this.f18492s = n11;
        if (n10 != null) {
            n10.s0((Z0.N.d) C1774a.j(this.f18494u));
        }
        e eVar = new e(this, n11);
        n11.F(eVar);
        this.f18494u = eVar;
        P(new f() { // from class: androidx.media3.session.u3
            @Override // androidx.media3.session.L3.f
            public final void a(C1575m3.f fVar, int i10) {
                fVar.z(i10, n10, n11);
            }
        });
        if (n10 == null) {
            this.f18481h.s1();
        }
        this.f18491r = n11.f1();
        g0(n11.u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d1() {
        if (Looper.myLooper() != this.f18485l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(final Z0.N.b bVar) {
        this.f18476c.b(false, false);
        R(new f() { // from class: androidx.media3.session.y3
            @Override // androidx.media3.session.L3.f
            public final void a(C1575m3.f fVar, int i10) {
                fVar.h(i10, bVar);
            }
        });
        P(new f() { // from class: androidx.media3.session.A3
            @Override // androidx.media3.session.L3.f
            public final void a(C1575m3.f fVar, int i10) {
                this.f18222a.A0(fVar, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(C1575m3.g gVar) {
        this.f18480g.D7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(C1575m3.g gVar) {
        this.f18480g.E7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(C1575m3.g gVar) {
        this.f18480g.E7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(C1575m3.g gVar) {
        this.f18480g.D7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(C1575m3.g gVar) {
        this.f18480g.K7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(C1575m3.g gVar) {
        this.f18480g.L7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(C1575m3.g gVar) {
        this.f18480g.J7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(C1575m3.g gVar) {
        this.f18480g.I7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(C1575m3.g gVar) {
        this.f18480g.S7(gVar, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(Runnable runnable, C1575m3.g gVar) {
        runnable.run();
        this.f18480g.d6().h(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(C1575m3.g gVar, Runnable runnable) {
        this.f18496w = gVar;
        runnable.run();
        this.f18496w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y0(Z6 z10, boolean z11, boolean z12, C1575m3.g gVar, C1575m3.f fVar, int i10) {
        fVar.q(i10, z10, z11, z12, gVar.e());
    }

    protected com.google.common.util.concurrent.q<List<Z0.A>> H0(C1575m3.g gVar, List<Z0.A> list) {
        return (com.google.common.util.concurrent.q) C1774a.g(this.f18478e.b(this.f18484k, X0(gVar), list), "Callback.onAddMediaItems must return a non-null future");
    }

    public Runnable I(final C1575m3.g gVar, final Runnable runnable) {
        return new Runnable() { // from class: androidx.media3.session.v3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19835q.x0(gVar, runnable);
            }
        };
    }

    public C1575m3.e I0(C1575m3.g gVar) {
        if (this.f18471A && m0(gVar)) {
            return new C1575m3.e.a(this.f18484k).c(this.f18492s.l1()).b(this.f18492s.k1()).d(this.f18492s.q1()).a();
        }
        C1575m3.e eVar = (C1575m3.e) C1774a.g(this.f18478e.n(this.f18484k, gVar), "Callback.onConnect must return non-null future");
        if (j0(gVar) && eVar.f19651a) {
            this.f18471A = true;
            N6 n10 = this.f18492s;
            AbstractC1093y<C1483b> abstractC1093yD = eVar.f19654d;
            if (abstractC1093yD == null) {
                abstractC1093yD = this.f18484k.d();
            }
            n10.C1(abstractC1093yD);
            Z0(eVar.f19652b, eVar.f19653c);
        }
        return eVar;
    }

    boolean J() {
        return this.f18481h.s0();
    }

    public com.google.common.util.concurrent.q<a7> J0(C1575m3.g gVar, W6 w10, Bundle bundle) {
        return (com.google.common.util.concurrent.q) C1774a.g(this.f18478e.a(this.f18484k, X0(gVar), w10, bundle), "Callback.onCustomCommandOnHandler must return non-null future");
    }

    void K() {
        this.f18495v = null;
    }

    public void L(IMediaController iMediaController, C1575m3.g gVar) {
        this.f18480g.X5(iMediaController, gVar);
    }

    public void L0(C1575m3.g gVar) {
        if (this.f18471A) {
            if (m0(gVar)) {
                return;
            }
            if (j0(gVar)) {
                this.f18471A = false;
            }
        }
        this.f18478e.e(this.f18484k, gVar);
    }

    protected Z4 M(MediaSessionCompat.j jVar) {
        Z4 z10 = new Z4(this);
        z10.y(jVar);
        return z10;
    }

    boolean M0(C1575m3.g gVar, Intent intent) {
        boolean z10;
        KeyEvent keyEventG = C1555k.g(intent);
        ComponentName component = intent.getComponent();
        if (!Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") || ((component != null && !Objects.equals(component.getPackageName(), this.f18479f.getPackageName())) || keyEventG == null || keyEventG.getAction() != 0)) {
            return false;
        }
        d1();
        if (this.f18478e.j(this.f18484k, gVar, intent)) {
            return true;
        }
        int keyCode = keyEventG.getKeyCode();
        boolean z11 = p037c1.S.f22447a >= 21 && b.a(this.f18479f);
        if ((keyCode != 79 && keyCode != 85) || z11 || gVar.d() != 0 || keyEventG.getRepeatCount() != 0) {
            this.f18477d.c();
            z10 = false;
        } else {
            if (!this.f18477d.d()) {
                this.f18477d.f(gVar, keyEventG);
                return true;
            }
            this.f18477d.b();
            z10 = true;
        }
        if (k0()) {
            return H(keyEventG, z10);
        }
        if ((keyCode == 85 || keyCode == 79) && z10) {
            this.f18481h.z();
            return true;
        }
        if (gVar.d() == 0) {
            return false;
        }
        this.f18481h.C0().b().c(keyEventG);
        return true;
    }

    void N0() {
        p037c1.S.l1(this.f18488o, new Runnable() { // from class: androidx.media3.session.B3
            @Override // java.lang.Runnable
            public final void run() {
                this.f18241q.C0();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean O0() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C1575m3.h hVar = this.f18495v;
            if (hVar != null) {
                return hVar.b(this.f18484k);
            }
            return true;
        }
        final com.google.common.util.concurrent.x xVarI = com.google.common.util.concurrent.x.I();
        this.f18488o.post(new Runnable() { // from class: androidx.media3.session.w3
            @Override // java.lang.Runnable
            public final void run() {
                this.f19852q.D0(xVarI);
            }
        });
        try {
            return ((Boolean) xVarI.get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public int P0(C1575m3.g gVar, int i10) {
        return this.f18478e.i(this.f18484k, X0(gVar), i10);
    }

    protected void Q(C1575m3.g gVar, f fVar) {
        int iC;
        try {
            V6 v6L = this.f18480g.d6().l(gVar);
            if (v6L != null) {
                iC = v6L.c();
            } else if (!i0(gVar)) {
                return;
            } else {
                iC = 0;
            }
            C1575m3.f fVarC = gVar.c();
            if (fVarC != null) {
                fVar.a(fVarC, iC);
            }
        } catch (DeadObjectException unused) {
            K0(gVar);
        } catch (RemoteException e10) {
            p037c1.r.j("MediaSessionImpl", "Exception in " + gVar.toString(), e10);
        }
    }

    protected void Q0(C1575m3.g gVar, Z0.N.b bVar) {
        this.f18478e.l(this.f18484k, X0(gVar), bVar);
    }

    protected void R(f fVar) {
        AbstractC1093y<C1575m3.g> abstractC1093yJ = this.f18480g.d6().j();
        for (int i10 = 0; i10 < abstractC1093yJ.size(); i10++) {
            Q(abstractC1093yJ.get(i10), fVar);
        }
        try {
            fVar.a(this.f18481h.A0(), 0);
        } catch (RemoteException e10) {
            p037c1.r.e("MediaSessionImpl", "Exception in using media1 API", e10);
        }
    }

    public void R0(C1575m3.g gVar) {
        if (this.f18471A && m0(gVar)) {
            return;
        }
        this.f18478e.c(this.f18484k, gVar);
    }

    protected Handler S() {
        return this.f18485l;
    }

    protected com.google.common.util.concurrent.q<C1575m3.i> S0(C1575m3.g gVar, List<Z0.A> list, int i10, long j10) {
        return (com.google.common.util.concurrent.q) C1774a.g(this.f18478e.k(this.f18484k, X0(gVar), list, i10, j10), "Callback.onSetMediaItems must return a non-null future");
    }

    public InterfaceC1776c T() {
        return this.f18486m;
    }

    public com.google.common.util.concurrent.q<a7> T0(C1575m3.g gVar, Z0.Q q10) {
        return (com.google.common.util.concurrent.q) C1774a.g(this.f18478e.d(this.f18484k, X0(gVar), q10), "Callback.onSetRating must return non-null future");
    }

    protected Context U() {
        return this.f18479f;
    }

    public com.google.common.util.concurrent.q<a7> U0(C1575m3.g gVar, String str, Z0.Q q10) {
        return (com.google.common.util.concurrent.q) C1774a.g(this.f18478e.f(this.f18484k, X0(gVar), str, q10), "Callback.onSetRating must return non-null future");
    }

    public AbstractC1093y<C1483b> V() {
        return this.f18472B;
    }

    public String W() {
        return this.f18482i;
    }

    public void W0() {
        p037c1.r.g("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p037c1.S.f22451e + "] [" + Z0.F.b() + "]");
        synchronized (this.f18474a) {
            try {
                if (this.f18498y) {
                    return;
                }
                this.f18498y = true;
                this.f18477d.b();
                this.f18485l.removeCallbacksAndMessages(null);
                try {
                    p037c1.S.l1(this.f18485l, new Runnable() { // from class: androidx.media3.session.o3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f19737q.E0();
                        }
                    });
                } catch (Exception e10) {
                    p037c1.r.j("MediaSessionImpl", "Exception thrown while closing", e10);
                }
                this.f18481h.m1();
                this.f18480g.H7();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected Z4 X() {
        Z4 z10;
        synchronized (this.f18474a) {
            z10 = this.f18497x;
        }
        return z10;
    }

    protected C1575m3.g X0(C1575m3.g gVar) {
        return (this.f18471A && m0(gVar)) ? (C1575m3.g) C1774a.f(Z()) : gVar;
    }

    protected IBinder Y() {
        Z4 z10;
        synchronized (this.f18474a) {
            try {
                if (this.f18497x == null) {
                    this.f18497x = M(this.f18484k.l().e());
                }
                z10 = this.f18497x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    public C1575m3.g Z() {
        AbstractC1093y<C1575m3.g> abstractC1093yJ = this.f18480g.d6().j();
        for (int i10 = 0; i10 < abstractC1093yJ.size(); i10++) {
            C1575m3.g gVar = abstractC1093yJ.get(i10);
            if (j0(gVar)) {
                return gVar;
            }
        }
        return null;
    }

    public N6 a0() {
        return this.f18492s;
    }

    void a1(C1575m3.h hVar) {
        this.f18495v = hVar;
    }

    protected PendingIntent b0() {
        return this.f18493t;
    }

    public MediaSessionCompat c0() {
        return this.f18481h.C0();
    }

    public boolean c1() {
        return this.f18489p;
    }

    public Bundle d0() {
        return this.f18473C;
    }

    public b7 e0() {
        return this.f18483j;
    }

    public Uri f0() {
        return this.f18475b;
    }

    void h0(C1575m3.g gVar, boolean z10) {
        if (O0()) {
            boolean z11 = this.f18492s.S0(16) && this.f18492s.K0() != null;
            boolean z12 = this.f18492s.S0(31) || this.f18492s.S0(20);
            C1575m3.g gVarX0 = X0(gVar);
            Z0.N.b bVarF = new Z0.N.b.a().a(1).f();
            if (!z11 && z12) {
                com.google.common.util.concurrent.k.a((com.google.common.util.concurrent.q) C1774a.g(this.f18478e.m(this.f18484k, gVarX0), "Callback.onPlaybackResumption must return a non-null future"), new a(gVarX0, z10, bVarF), new Executor() { // from class: androidx.media3.session.t3
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        this.f19807q.V0(runnable);
                    }
                });
                return;
            }
            if (!z11) {
                p037c1.r.i("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
            }
            p037c1.S.E0(this.f18492s);
            if (z10) {
                Q0(gVarX0, bVarF);
            }
        }
    }

    public boolean i0(C1575m3.g gVar) {
        return this.f18480g.d6().n(gVar) || this.f18481h.z0().n(gVar);
    }

    public boolean j0(C1575m3.g gVar) {
        return Objects.equals(gVar.f(), this.f18479f.getPackageName()) && gVar.d() != 0 && gVar.b().getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    protected boolean k0() {
        return this.f18471A;
    }

    protected boolean l0() {
        boolean z10;
        synchronized (this.f18474a) {
            z10 = this.f18498y;
        }
        return z10;
    }

    protected boolean m0(C1575m3.g gVar) {
        return gVar != null && gVar.d() == 0 && Objects.equals(gVar.f(), "com.android.systemui");
    }
}
