package p249q;

import A.AbstractC0603a;
import A.AbstractC0616g0;
import A.B;
import A.C0647w0;
import A.D0;
import A.E;
import A.F;
import A.I;
import A.J;
import A.J0;
import A.T;
import A.X;
import A.Z0;
import A.b1;
import A.e1;
import A.p1;
import A.q1;
import A.r1;
import F.n;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.concurrent.futures.c;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p264r.C3145a;
import p264r.C3151g;
import p264r.O;
import p354x.C3236g0;
import p354x.C3253s;
import p354x.K0;
import p354x.r;
import p354x.r0;

/* JADX INFO: compiled from: Camera2CameraImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class Q implements J {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C3123v f44094A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final j f44095B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final Y f44096C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    CameraDevice f44097D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    int f44098E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    InterfaceC3075e1 f44099F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final AtomicInteger f44100G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    q<Void> f44101H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    androidx.concurrent.futures.c.a<Void> f44102I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    final Map<InterfaceC3075e1, q<Void>> f44103J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f44104K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    final e f44105L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final f f44106M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final p369y.a f44107N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    final T f44108O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final boolean f44109P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final boolean f44110Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f44111R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f44112S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f44113T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private J1 f44114U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final C3084h1 f44115V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final U1.b f44116W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final Set<String> f44117X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private B f44118Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    final Object f44119Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private b1 f44120a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    boolean f44121b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final C3090j1 f44122c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final p264r.B f44123d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final p279s.g f44124e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final T1 f44125f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final h f44126g0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p1 f44127q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final O f44128u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Executor f44129v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ScheduledExecutorService f44130w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    volatile i f44131x = i.INITIALIZED;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final D0<J.a> f44132y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final U0 f44133z;

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class a implements InterfaceC3076f {
        a() {
        }

        @Override // p249q.InterfaceC3076f
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p249q.InterfaceC3076f
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f44135a;

        b(androidx.concurrent.futures.c.a aVar) {
            this.f44135a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Q.this.X("openCameraConfigAndClose camera closed");
            this.f44135a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Q.this.X("openCameraConfigAndClose camera disconnected");
            this.f44135a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Q.this.X("openCameraConfigAndClose camera error " + i10);
            this.f44135a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            Q.this.X("openCameraConfigAndClose camera opened");
            q qVarU = Q.this.U(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            qVarU.d(new Runnable() { // from class: q.S
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, Q.this.f44129v);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class d implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3075e1 f44139a;

        d(InterfaceC3075e1 interfaceC3075e1) {
            this.f44139a = interfaceC3075e1;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (th instanceof AbstractC0616g0.a) {
                Z0 z0Z = Q.this.Z(((AbstractC0616g0.a) th).a());
                if (z0Z != null) {
                    Q.this.J0(z0Z);
                    return;
                }
                return;
            }
            if (th instanceof CancellationException) {
                Q.this.X("Unable to configure camera cancelled");
                return;
            }
            i iVar = Q.this.f44131x;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                Q.this.Q0(iVar2, r.a.b(4, th));
            }
            C3236g0.d("Camera2CameraImpl", "Unable to configure camera " + Q.this, th);
            Q q10 = Q.this;
            if (q10.f44099F == this.f44139a) {
                q10.N0(false);
            }
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            if (Q.this.f44107N.a() == 2 && Q.this.f44131x == i.OPENED) {
                Q.this.P0(i.CONFIGURED);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class e extends CameraManager.AvailabilityCallback implements T.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f44141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f44142b = true;

        e(String str) {
            this.f44141a = str;
        }

        @Override // A.T.c
        public void a() {
            if (Q.this.f44131x == i.PENDING_OPEN) {
                Q.this.Y0(false);
            }
        }

        boolean b() {
            return this.f44142b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f44141a.equals(str)) {
                this.f44142b = true;
                if (Q.this.f44131x == i.PENDING_OPEN) {
                    Q.this.Y0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f44141a.equals(str)) {
                this.f44142b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class f implements T.b {
        f() {
        }

        @Override // A.T.b
        public void a() {
            if (Q.this.f44131x == i.OPENED) {
                Q.this.H0();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class g implements F.d {
        g() {
        }

        @Override // A.F.d
        public void a() {
            Q.this.Z0();
        }

        @Override // A.F.d
        public void b(List<X> list) {
            Q.this.S0((List) p340w0.f.g(list));
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    enum i {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f44162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f44163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f44164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ScheduledFuture<?> f44165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f44166e;

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f44168a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f44169b = -1;

            a(long j10) {
                this.f44168a = j10;
            }

            boolean a() {
                if (b() < d()) {
                    return true;
                }
                e();
                return false;
            }

            long b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f44169b == -1) {
                    this.f44169b = jUptimeMillis;
                }
                return jUptimeMillis - this.f44169b;
            }

            int c() {
                if (!j.this.f()) {
                    return 700;
                }
                long jB = b();
                if (jB <= 120000) {
                    return 1000;
                }
                return jB <= 300000 ? 2000 : 4000;
            }

            int d() {
                if (j.this.f()) {
                    long j10 = this.f44168a;
                    if (j10 > 0) {
                        return Math.min((int) j10, 1800000);
                    }
                    return 1800000;
                }
                long j11 = this.f44168a;
                if (j11 > 0) {
                    return Math.min((int) j11, 10000);
                }
                return 10000;
            }

            void e() {
                this.f44169b = -1L;
            }
        }

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private Executor f44171q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private boolean f44172u = false;

            b(Executor executor) {
                this.f44171q = executor;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void c() {
                if (this.f44172u) {
                    return;
                }
                p340w0.f.i(Q.this.f44131x == i.REOPENING || Q.this.f44131x == i.REOPENING_QUIRK);
                if (j.this.f()) {
                    Q.this.X0(true);
                } else {
                    Q.this.Y0(true);
                }
            }

            void b() {
                this.f44172u = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f44171q.execute(new Runnable() { // from class: q.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f44216q.c();
                    }
                });
            }
        }

        j(Executor executor, ScheduledExecutorService scheduledExecutorService, long j10) {
            this.f44162a = executor;
            this.f44163b = scheduledExecutorService;
            this.f44166e = new a(j10);
        }

        private void b(CameraDevice cameraDevice, int i10) {
            p340w0.f.j(Q.this.f44131x == i.OPENING || Q.this.f44131x == i.OPENED || Q.this.f44131x == i.CONFIGURED || Q.this.f44131x == i.REOPENING || Q.this.f44131x == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + Q.this.f44131x);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                C3236g0.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), Q.d0(i10)));
                c(i10);
                return;
            }
            C3236g0.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + Q.d0(i10) + " closing camera.");
            Q.this.Q0(i.CLOSING, r.a.a(i10 == 3 ? 5 : 6));
            Q.this.S(false);
        }

        private void c(int i10) {
            int i11 = 1;
            p340w0.f.j(Q.this.f44098E != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            Q.this.Q0(i.REOPENING, r.a.a(i11));
            Q.this.S(false);
        }

        boolean a() {
            if (this.f44165d == null) {
                return false;
            }
            Q.this.X("Cancelling scheduled re-open: " + this.f44164c);
            this.f44164c.b();
            this.f44164c = null;
            this.f44165d.cancel(false);
            this.f44165d = null;
            return true;
        }

        void d() {
            this.f44166e.e();
        }

        void e() {
            p340w0.f.i(this.f44164c == null);
            p340w0.f.i(this.f44165d == null);
            if (!this.f44166e.a()) {
                C3236g0.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f44166e.d() + "ms without success.");
                Q.this.R0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f44164c = new b(this.f44162a);
            Q.this.X("Attempting camera re-open in " + this.f44166e.c() + "ms: " + this.f44164c + " activeResuming = " + Q.this.f44121b0);
            this.f44165d = this.f44163b.schedule(this.f44164c, (long) this.f44166e.c(), TimeUnit.MILLISECONDS);
        }

        boolean f() {
            int i10;
            Q q10 = Q.this;
            return q10.f44121b0 && ((i10 = q10.f44098E) == 1 || i10 == 2);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Q.this.X("CameraDevice.onClosed()");
            p340w0.f.j(Q.this.f44097D == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = Q.this.f44131x.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                p340w0.f.i(Q.this.i0());
                Q.this.V();
                return;
            }
            if (iOrdinal != 5 && iOrdinal != 6) {
                throw new IllegalStateException("Camera closed while in state: " + Q.this.f44131x);
            }
            Q q10 = Q.this;
            if (q10.f44098E == 0) {
                q10.Y0(false);
                return;
            }
            q10.X("Camera closed due to error: " + Q.d0(Q.this.f44098E));
            e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Q.this.X("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Q q10 = Q.this;
            q10.f44097D = cameraDevice;
            q10.f44098E = i10;
            q10.f44126g0.b();
            int iOrdinal = Q.this.f44131x.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 4:
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    case 9:
                        C3236g0.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), Q.d0(i10), Q.this.f44131x.name()));
                        b(cameraDevice, i10);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + Q.this.f44131x);
                }
            }
            C3236g0.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), Q.d0(i10), Q.this.f44131x.name()));
            Q.this.S(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Q.this.X("CameraDevice.onOpened()");
            Q q10 = Q.this;
            q10.f44097D = cameraDevice;
            q10.f44098E = 0;
            d();
            int iOrdinal = Q.this.f44131x.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                p340w0.f.i(Q.this.i0());
                Q.this.f44097D.close();
                Q.this.f44097D = null;
            } else {
                if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + Q.this.f44131x);
                }
                Q.this.P0(i.OPENED);
                T t10 = Q.this.f44108O;
                String id2 = cameraDevice.getId();
                Q q11 = Q.this;
                if (t10.j(id2, q11.f44107N.c(q11.f44097D.getId()))) {
                    Q.this.H0();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    static abstract class k {
        k() {
        }

        static k a(String str, Class<?> cls, Z0 z10, q1<?> q1Var, Size size, e1 e1Var, List<r1.b> list) {
            return new C3070d(str, cls, z10, q1Var, size, e1Var, list);
        }

        static k b(K0 k10, boolean z10) {
            return a(Q.g0(k10), k10.getClass(), z10 ? k10.x() : k10.v(), k10.k(), k10.g(), k10.f(), Q.c0(k10));
        }

        abstract List<r1.b> c();

        abstract Z0 d();

        abstract e1 e();

        abstract Size f();

        abstract q1<?> g();

        abstract String h();

        abstract Class<?> i();
    }

    Q(Context context, O o10, String str, Y y10, p369y.a aVar, T t10, Executor executor, Handler handler, C3090j1 c3090j1, long j10) throws C3253s {
        D0<J.a> d10 = new D0<>();
        this.f44132y = d10;
        this.f44098E = 0;
        this.f44100G = new AtomicInteger(0);
        this.f44103J = new LinkedHashMap();
        this.f44104K = 0;
        this.f44111R = false;
        this.f44112S = false;
        this.f44113T = true;
        this.f44117X = new HashSet();
        this.f44118Y = E.a();
        this.f44119Z = new Object();
        this.f44121b0 = false;
        this.f44126g0 = new h(this, null);
        this.f44128u = o10;
        this.f44107N = aVar;
        this.f44108O = t10;
        ScheduledExecutorService scheduledExecutorServiceF = E.c.f(handler);
        this.f44130w = scheduledExecutorServiceF;
        Executor executorG = E.c.g(executor);
        this.f44129v = executorG;
        this.f44095B = new j(executorG, scheduledExecutorServiceF, j10);
        this.f44127q = new p1(str);
        d10.m(J.a.CLOSED);
        U0 u10 = new U0(t10);
        this.f44133z = u10;
        C3084h1 c3084h1 = new C3084h1(executorG);
        this.f44115V = c3084h1;
        this.f44122c0 = c3090j1;
        try {
            p264r.B bC = o10.c(str);
            this.f44123d0 = bC;
            C3123v c3123v = new C3123v(bC, scheduledExecutorServiceF, executorG, new g(), y10.t());
            this.f44094A = c3123v;
            this.f44096C = y10;
            y10.D(c3123v);
            y10.G(u10.a());
            this.f44124e0 = p279s.g.a(bC);
            this.f44099F = C0();
            this.f44116W = new U1.b(executorG, scheduledExecutorServiceF, handler, c3084h1, y10.t(), androidx.camera.camera2.internal.compat.quirk.b.c());
            this.f44109P = p309u.c.a(y10.t());
            this.f44110Q = y10.t().a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f44105L = eVar;
            f fVar = new f();
            this.f44106M = fVar;
            t10.g(this, executorG, fVar, eVar);
            o10.g(executorG, eVar);
            this.f44125f0 = new T1(context, str, o10, new a());
        } catch (C3151g e10) {
            throw V0.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(String str, Z0 z10, q1 q1Var, e1 e1Var, List list) {
        X("Use case " + str + " RESET");
        this.f44127q.y(str, z10, q1Var, e1Var, list);
        Q();
        N0(false);
        Z0();
        if (this.f44131x == i.OPENED) {
            H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(boolean z10) {
        this.f44121b0 = z10;
        if (z10 && this.f44131x == i.PENDING_OPEN) {
            X0(false);
        }
    }

    private InterfaceC3075e1 C0() {
        synchronized (this.f44119Z) {
            try {
                if (this.f44120a0 == null) {
                    return new C3072d1(this.f44124e0, this.f44096C.t());
                }
                return new P1(this.f44120a0, this.f44096C, this.f44124e0, this.f44129v, this.f44130w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void D0(List<K0> list) {
        for (K0 k10 : list) {
            String strG0 = g0(k10);
            if (!this.f44117X.contains(strG0)) {
                this.f44117X.add(strG0);
                k10.N();
                k10.L();
            }
        }
    }

    private void E0(List<K0> list) {
        for (K0 k10 : list) {
            String strG0 = g0(k10);
            if (this.f44117X.contains(strG0)) {
                k10.O();
                this.f44117X.remove(strG0);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private q<Void> F0() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.z
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44587a.w0(aVar);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    private void G0(boolean z10) {
        if (!z10) {
            this.f44095B.d();
        }
        this.f44095B.a();
        this.f44126g0.a();
        X("Opening camera.");
        P0(i.OPENING);
        try {
            this.f44128u.f(this.f44096C.e(), this.f44129v, W());
        } catch (SecurityException e10) {
            X("Unable to open camera due to " + e10.getMessage());
            P0(i.REOPENING);
            this.f44095B.e();
        } catch (C3151g e11) {
            X("Unable to open camera due to " + e11.getMessage());
            if (e11.d() != 10001) {
                this.f44126g0.d();
            } else {
                Q0(i.INITIALIZED, r.a.b(7, e11));
            }
        }
    }

    private void I0() {
        int iOrdinal = this.f44131x.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            X0(false);
            return;
        }
        if (iOrdinal != 4) {
            X("open() ignored due to being in state: " + this.f44131x);
            return;
        }
        P0(i.REOPENING);
        if (i0() || this.f44112S || this.f44098E != 0) {
            return;
        }
        p340w0.f.j(this.f44097D != null, "Camera Device should be open if session close is not complete");
        P0(i.OPENED);
        H0();
    }

    private q<Void> K0() {
        q<Void> qVarF0 = f0();
        boolean z10 = true;
        switch (this.f44131x.ordinal()) {
            case 1:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                if (!this.f44095B.a() && !this.f44126g0.c()) {
                    z10 = false;
                }
                this.f44126g0.a();
                P0(i.RELEASING);
                if (z10) {
                    p340w0.f.i(i0());
                    V();
                }
                return qVarF0;
            case 2:
            case 3:
                p340w0.f.i(this.f44097D == null);
                P0(i.RELEASING);
                p340w0.f.i(i0());
                V();
                return qVarF0;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                P0(i.RELEASING);
                S(false);
                return qVarF0;
            default:
                X("release() ignored due to being in state: " + this.f44131x);
                return qVarF0;
        }
    }

    private void M0() {
        if (this.f44114U != null) {
            this.f44127q.w(this.f44114U.f() + this.f44114U.hashCode());
            this.f44127q.x(this.f44114U.f() + this.f44114U.hashCode());
            this.f44114U.c();
            this.f44114U = null;
        }
    }

    private void O0(final String str, final Z0 z10, final q1<?> q1Var, final e1 e1Var, final List<r1.b> list) {
        this.f44129v.execute(new Runnable() { // from class: q.O
            @Override // java.lang.Runnable
            public final void run() {
                this.f44055q.A0(str, z10, q1Var, e1Var, list);
            }
        });
    }

    private void P() {
        J1 j10 = this.f44114U;
        if (j10 != null) {
            String strE0 = e0(j10);
            p1 p1Var = this.f44127q;
            Z0 z0H = this.f44114U.h();
            q1<?> q1VarI = this.f44114U.i();
            r1.b bVar = r1.b.METERING_REPEATING;
            p1Var.v(strE0, z0H, q1VarI, null, Collections.singletonList(bVar));
            this.f44127q.u(strE0, this.f44114U.h(), this.f44114U.i(), null, Collections.singletonList(bVar));
        }
    }

    private void Q() {
        Z0 z0C = this.f44127q.g().c();
        X xK = z0C.k();
        int size = xK.i().size();
        int size2 = z0C.o().size();
        if (z0C.o().isEmpty()) {
            return;
        }
        if (xK.i().isEmpty()) {
            if (this.f44114U == null) {
                this.f44114U = new J1(this.f44096C.z(), this.f44122c0, new J1.c() { // from class: q.B
                    @Override // q.J1.c
                    public final void a() {
                        this.f43943a.k0();
                    }
                });
            }
            if (j0()) {
                P();
                return;
            } else {
                C3236g0.c("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
                return;
            }
        }
        if (size2 == 1 && size == 1) {
            M0();
            return;
        }
        if (size >= 2) {
            M0();
            return;
        }
        if (this.f44114U != null && !j0()) {
            M0();
            return;
        }
        C3236g0.a("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
    }

    private boolean R(X.a aVar) {
        if (!aVar.m().isEmpty()) {
            C3236g0.l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<Z0> it = this.f44127q.f().iterator();
        while (it.hasNext()) {
            X xK = it.next().k();
            List<AbstractC0616g0> listI = xK.i();
            if (!listI.isEmpty()) {
                if (xK.h() != 0) {
                    aVar.u(xK.h());
                }
                if (xK.l() != 0) {
                    aVar.x(xK.l());
                }
                Iterator<AbstractC0616g0> it2 = listI.iterator();
                while (it2.hasNext()) {
                    aVar.f(it2.next());
                }
            }
        }
        if (!aVar.m().isEmpty()) {
            return true;
        }
        C3236g0.l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    private void T() {
        X("Closing camera.");
        boolean z10 = true;
        switch (this.f44131x.ordinal()) {
            case 3:
                p340w0.f.i(this.f44097D == null);
                P0(i.INITIALIZED);
                break;
            case 4:
            default:
                X("close() ignored due to being in state: " + this.f44131x);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                if (!this.f44095B.a() && !this.f44126g0.c()) {
                    z10 = false;
                }
                this.f44126g0.a();
                P0(i.CLOSING);
                if (z10) {
                    p340w0.f.i(i0());
                    V();
                }
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                P0(i.CLOSING);
                S(false);
                break;
        }
    }

    private Collection<k> T0(Collection<K0> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<K0> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.b(it.next(), this.f44113T));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<Void> U(CameraDevice cameraDevice) {
        final C3072d1 c3072d1 = new C3072d1(this.f44124e0);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final C0647w0 c0647w0 = new C0647w0(surface);
        c0647w0.k().d(new Runnable() { // from class: q.F
            @Override // java.lang.Runnable
            public final void run() {
                Q.m0(surface, surfaceTexture);
            }
        }, E.c.b());
        Z0.b bVar = new Z0.b();
        bVar.h(c0647w0);
        bVar.z(1);
        X("Start configAndClose.");
        return F.d.a(n.I(c3072d1.c(bVar.o(), cameraDevice, this.f44116W.a()))).f(new F.a() { // from class: q.G
            @Override // F.a
            public final q apply(Object obj) {
                return Q.n0(c3072d1, c0647w0, (Void) obj);
            }
        }, this.f44129v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        p340w0.f.i(this.f44131x == i.RELEASING || this.f44131x == i.CLOSING);
        p340w0.f.i(this.f44103J.isEmpty());
        if (!this.f44111R) {
            a0();
            return;
        }
        if (this.f44112S) {
            X("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f44105L.b()) {
            this.f44111R = false;
            a0();
            X("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            X("Open camera to configAndClose");
            q<Void> qVarF0 = F0();
            this.f44112S = true;
            qVarF0.d(new Runnable() { // from class: q.H
                @Override // java.lang.Runnable
                public final void run() {
                    this.f43994q.o0();
                }
            }, this.f44129v);
        }
    }

    private void V0(Collection<k> collection) {
        Size sizeF;
        boolean zIsEmpty = this.f44127q.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f44127q.o(kVar.h())) {
                this.f44127q.v(kVar.h(), kVar.d(), kVar.g(), kVar.e(), kVar.c());
                arrayList.add(kVar.h());
                if (kVar.i() == r0.class && (sizeF = kVar.f()) != null) {
                    rational = new Rational(sizeF.getWidth(), sizeF.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        X("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.f44094A.o0(true);
            this.f44094A.V();
        }
        Q();
        a1();
        Z0();
        N0(false);
        if (this.f44131x == i.OPENED) {
            H0();
        } else {
            I0();
        }
        if (rational != null) {
            this.f44094A.p0(rational);
        }
    }

    private CameraDevice.StateCallback W() {
        ArrayList arrayList = new ArrayList(this.f44127q.g().c().c());
        arrayList.add(this.f44115V.c());
        arrayList.add(this.f44095B);
        return R0.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public void p0(Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (k kVar : collection) {
            if (this.f44127q.o(kVar.h())) {
                this.f44127q.t(kVar.h());
                arrayList.add(kVar.h());
                if (kVar.i() == r0.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        X("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z10) {
            this.f44094A.p0(null);
        }
        Q();
        if (this.f44127q.i().isEmpty()) {
            this.f44094A.r0(false);
        } else {
            a1();
        }
        if (this.f44127q.h().isEmpty()) {
            this.f44094A.B();
            N0(false);
            this.f44094A.o0(false);
            this.f44099F = C0();
            T();
            return;
        }
        Z0();
        N0(false);
        if (this.f44131x == i.OPENED) {
            H0();
        }
    }

    private void Y(String str, Throwable th) {
        C3236g0.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    private void a1() {
        Iterator<q1<?>> it = this.f44127q.i().iterator();
        boolean zX = false;
        while (it.hasNext()) {
            zX |= it.next().x(false);
        }
        this.f44094A.r0(zX);
    }

    private int b0() {
        synchronized (this.f44119Z) {
            try {
                return this.f44107N.a() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static List<r1.b> c0(K0 k10) {
        if (k10.h() == null) {
            return null;
        }
        return P.h.j0(k10);
    }

    static String d0(int i10) {
        if (i10 == 0) {
            return "ERROR_NONE";
        }
        if (i10 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i10 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i10 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i10 != 4) {
            return i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    static String e0(J1 j10) {
        return j10.f() + j10.hashCode();
    }

    private q<Void> f0() {
        if (this.f44101H == null) {
            if (this.f44131x != i.RELEASED) {
                this.f44101H = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.E
                    @Override // androidx.concurrent.futures.c.InterfaceC0194c
                    public final Object a(c.a aVar) {
                        return this.f43985a.q0(aVar);
                    }
                });
            } else {
                this.f44101H = n.p(null);
            }
        }
        return this.f44101H;
    }

    static String g0(K0 k10) {
        return k10.p() + k10.hashCode();
    }

    private boolean j0() {
        ArrayList arrayList = new ArrayList();
        int iB0 = b0();
        for (p1.b bVar : this.f44127q.j()) {
            if (bVar.c() == null || bVar.c().get(0) != r1.b.METERING_REPEATING) {
                if (bVar.e() == null || bVar.c() == null) {
                    C3236g0.l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                Z0 z0D = bVar.d();
                q1<?> q1VarF = bVar.f();
                for (AbstractC0616g0 abstractC0616g0 : z0D.o()) {
                    arrayList.add(AbstractC0603a.a(this.f44125f0.M(iB0, q1VarF.s(), abstractC0616g0.h()), q1VarF.s(), abstractC0616g0.h(), bVar.e().b(), bVar.c(), bVar.e().d(), q1VarF.I(null)));
                }
            }
        }
        p340w0.f.g(this.f44114U);
        HashMap map = new HashMap();
        map.put(this.f44114U.i(), Collections.singletonList(this.f44114U.e()));
        try {
            this.f44125f0.A(iB0, arrayList, map, false, false);
            X("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e10) {
            Y("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0() {
        if (h0()) {
            O0(e0(this.f44114U), this.f44114U.h(), this.f44114U.i(), null, Collections.singletonList(r1.b.METERING_REPEATING));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(List list) {
        try {
            V0(list);
        } finally {
            this.f44094A.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m0(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ q n0(C3072d1 c3072d1, AbstractC0616g0 abstractC0616g0, Void r10) {
        c3072d1.close();
        abstractC0616g0.d();
        return c3072d1.d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0() {
        this.f44112S = false;
        this.f44111R = false;
        X("OpenCameraConfigAndClose is done, state: " + this.f44131x);
        int iOrdinal = this.f44131x.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            p340w0.f.i(i0());
            a0();
            return;
        }
        if (iOrdinal != 6) {
            X("OpenCameraConfigAndClose finished while in state: " + this.f44131x);
            return;
        }
        if (this.f44098E == 0) {
            Y0(false);
            return;
        }
        X("OpenCameraConfigAndClose in error: " + d0(this.f44098E));
        this.f44095B.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q0(androidx.concurrent.futures.c.a aVar) {
        p340w0.f.j(this.f44102I == null, "Camera can only be released once, so release completer should be null on creation.");
        this.f44102I = aVar;
        return "Release[camera=" + this + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(androidx.concurrent.futures.c.a aVar) {
        J1 j10 = this.f44114U;
        if (j10 == null) {
            aVar.c(Boolean.FALSE);
        } else {
            aVar.c(Boolean.valueOf(this.f44127q.o(e0(j10))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s0(final androidx.concurrent.futures.c.a aVar) {
        try {
            this.f44129v.execute(new Runnable() { // from class: q.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44581q.r0(aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(String str, Z0 z10, q1 q1Var, e1 e1Var, List list) {
        X("Use case " + str + " ACTIVE");
        this.f44127q.u(str, z10, q1Var, e1Var, list);
        this.f44127q.y(str, z10, q1Var, e1Var, list);
        Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(String str) {
        X("Use case " + str + " INACTIVE");
        this.f44127q.x(str);
        Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(String str, Z0 z10, q1 q1Var, e1 e1Var, List list) {
        X("Use case " + str + " UPDATED");
        this.f44127q.y(str, z10, q1Var, e1Var, list);
        Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object w0(androidx.concurrent.futures.c.a aVar) {
        try {
            ArrayList arrayList = new ArrayList(this.f44127q.g().c().c());
            arrayList.add(this.f44115V.c());
            arrayList.add(new b(aVar));
            this.f44128u.f(this.f44096C.e(), this.f44129v, R0.a(arrayList));
            return "configAndCloseTask";
        } catch (SecurityException | C3151g e10) {
            Y("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            aVar.f(e10);
            return "configAndCloseTask";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x0(Z0.d dVar, Z0 z10) {
        dVar.a(z10, Z0.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(androidx.concurrent.futures.c.a aVar) {
        n.C(K0(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object z0(final androidx.concurrent.futures.c.a aVar) {
        this.f44129v.execute(new Runnable() { // from class: q.C
            @Override // java.lang.Runnable
            public final void run() {
                this.f43948q.y0(aVar);
            }
        });
        return "Release[request=" + this.f44100G.getAndIncrement() + "]";
    }

    void H0() {
        p340w0.f.i(this.f44131x == i.OPENED);
        Z0.h hVarG = this.f44127q.g();
        if (!hVarG.f()) {
            X("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.f44108O.j(this.f44097D.getId(), this.f44107N.c(this.f44097D.getId()))) {
            X("Unable to create capture session in camera operating mode = " + this.f44107N.a());
            return;
        }
        HashMap map = new HashMap();
        R1.m(this.f44127q.h(), this.f44127q.i(), map);
        this.f44099F.i(map);
        InterfaceC3075e1 interfaceC3075e1 = this.f44099F;
        n.j(interfaceC3075e1.c(hVarG.c(), (CameraDevice) p340w0.f.g(this.f44097D), this.f44116W.a()), new d(interfaceC3075e1), this.f44129v);
    }

    void J0(final Z0 z10) {
        ScheduledExecutorService scheduledExecutorServiceE = E.c.e();
        final Z0.d dVarD = z10.d();
        if (dVarD != null) {
            Y("Posting surface closed", new Throwable());
            scheduledExecutorServiceE.execute(new Runnable() { // from class: q.M
                @Override // java.lang.Runnable
                public final void run() {
                    Q.x0(dVarD, z10);
                }
            });
        }
    }

    q<Void> L0(InterfaceC3075e1 interfaceC3075e1, boolean z10) {
        interfaceC3075e1.close();
        q<Void> qVarD = interfaceC3075e1.d(z10);
        X("Releasing session in state " + this.f44131x.name());
        this.f44103J.put(interfaceC3075e1, qVarD);
        n.j(qVarD, new c(interfaceC3075e1), E.c.b());
        return qVarD;
    }

    void N0(boolean z10) {
        p340w0.f.i(this.f44099F != null);
        X("Resetting Capture Session");
        InterfaceC3075e1 interfaceC3075e1 = this.f44099F;
        Z0 z0G = interfaceC3075e1.g();
        List<X> listE = interfaceC3075e1.e();
        InterfaceC3075e1 interfaceC3075e1C0 = C0();
        this.f44099F = interfaceC3075e1C0;
        interfaceC3075e1C0.a(z0G);
        this.f44099F.f(listE);
        if (this.f44131x.ordinal() != 8) {
            X("Skipping Capture Session state check due to current camera state: " + this.f44131x + " and previous session status: " + interfaceC3075e1.h());
        } else if (this.f44109P && interfaceC3075e1.h()) {
            X("Close camera before creating new session");
            P0(i.REOPENING_QUIRK);
        }
        if (this.f44110Q && interfaceC3075e1.h()) {
            X("ConfigAndClose is required when close the camera.");
            this.f44111R = true;
        }
        L0(interfaceC3075e1, z10);
    }

    void P0(i iVar) {
        Q0(iVar, null);
    }

    void Q0(i iVar, r.a aVar) {
        R0(iVar, aVar, true);
    }

    void R0(i iVar, r.a aVar, boolean z10) {
        J.a aVar2;
        X("Transitioning camera internal state: " + this.f44131x + " --> " + iVar);
        U0(iVar, aVar);
        this.f44131x = iVar;
        switch (iVar.ordinal()) {
            case 0:
                aVar2 = J.a.RELEASED;
                break;
            case 1:
                aVar2 = J.a.RELEASING;
                break;
            case 2:
                aVar2 = J.a.CLOSED;
                break;
            case 3:
                aVar2 = J.a.PENDING_OPEN;
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                aVar2 = J.a.CLOSING;
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                aVar2 = J.a.OPENING;
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                aVar2 = J.a.OPEN;
                break;
            case 9:
                aVar2 = J.a.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + iVar);
        }
        this.f44108O.e(this, aVar2, z10);
        this.f44132y.m(aVar2);
        this.f44133z.c(aVar2, aVar);
    }

    void S(boolean z10) {
        p340w0.f.j(this.f44131x == i.CLOSING || this.f44131x == i.RELEASING || (this.f44131x == i.REOPENING && this.f44098E != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f44131x + " (error: " + d0(this.f44098E) + ")");
        N0(z10);
        this.f44099F.b();
    }

    void S0(List<X> list) {
        ArrayList arrayList = new ArrayList();
        for (X x10 : list) {
            X.a aVarK = X.a.k(x10);
            if (x10.k() == 5 && x10.d() != null) {
                aVarK.p(x10.d());
            }
            if (!x10.i().isEmpty() || !x10.n() || R(aVarK)) {
                arrayList.add(aVarK.h());
            }
        }
        X("Issue capture request");
        this.f44099F.f(arrayList);
    }

    void U0(i iVar, r.a aVar) {
        if (C2.a.h()) {
            C2.a.j("CX:C2State[" + this + "]", iVar.ordinal());
            if (aVar != null) {
                this.f44104K++;
            }
            if (this.f44104K > 0) {
                C2.a.j("CX:C2StateErrorCode[" + this + "]", aVar != null ? aVar.d() : 0);
            }
        }
    }

    void X(String str) {
        Y(str, null);
    }

    void X0(boolean z10) {
        X("Attempting to force open the camera.");
        if (this.f44108O.i(this)) {
            G0(z10);
        } else {
            X("No cameras available. Waiting for available camera before opening camera.");
            P0(i.PENDING_OPEN);
        }
    }

    void Y0(boolean z10) {
        X("Attempting to open the camera.");
        if (this.f44105L.b() && this.f44108O.i(this)) {
            G0(z10);
        } else {
            X("No cameras available. Waiting for available camera before opening camera.");
            P0(i.PENDING_OPEN);
        }
    }

    Z0 Z(AbstractC0616g0 abstractC0616g0) {
        for (Z0 z10 : this.f44127q.h()) {
            if (z10.o().contains(abstractC0616g0)) {
                return z10;
            }
        }
        return null;
    }

    void Z0() {
        Z0.h hVarE = this.f44127q.e();
        if (!hVarE.f()) {
            this.f44094A.n0();
            this.f44099F.a(this.f44094A.L());
            return;
        }
        this.f44094A.q0(hVarE.c().p());
        hVarE.b(this.f44094A.L());
        this.f44099F.a(hVarE.c());
    }

    void a0() {
        p340w0.f.i(this.f44131x == i.RELEASING || this.f44131x == i.CLOSING);
        p340w0.f.i(this.f44103J.isEmpty());
        this.f44097D = null;
        if (this.f44131x == i.CLOSING) {
            P0(i.INITIALIZED);
            return;
        }
        this.f44128u.h(this.f44105L);
        P0(i.RELEASED);
        androidx.concurrent.futures.c.a<Void> aVar = this.f44102I;
        if (aVar != null) {
            aVar.c(null);
            this.f44102I = null;
        }
    }

    @Override // x.K0.b
    public void b(K0 k10) {
        p340w0.f.g(k10);
        final String strG0 = g0(k10);
        final Z0 z0X = this.f44113T ? k10.x() : k10.v();
        final q1<?> q1VarK = k10.k();
        final e1 e1VarF = k10.f();
        final List<r1.b> listC0 = c0(k10);
        this.f44129v.execute(new Runnable() { // from class: q.J
            @Override // java.lang.Runnable
            public final void run() {
                this.f43998q.v0(strG0, z0X, q1VarK, e1VarF, listC0);
            }
        });
    }

    @Override // A.J
    public J0<J.a> c() {
        return this.f44132y;
    }

    @Override // x.K0.b
    public void f(K0 k10) {
        p340w0.f.g(k10);
        O0(g0(k10), this.f44113T ? k10.x() : k10.v(), k10.k(), k10.f(), c0(k10));
    }

    @Override // x.K0.b
    public void g(K0 k10) {
        p340w0.f.g(k10);
        final String strG0 = g0(k10);
        final Z0 z0X = this.f44113T ? k10.x() : k10.v();
        final q1<?> q1VarK = k10.k();
        final e1 e1VarF = k10.f();
        final List<r1.b> listC0 = c0(k10);
        this.f44129v.execute(new Runnable() { // from class: q.L
            @Override // java.lang.Runnable
            public final void run() {
                this.f44025q.t0(strG0, z0X, q1VarK, e1VarF, listC0);
            }
        });
    }

    @Override // A.J
    public F h() {
        return this.f44094A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean h0() {
        try {
            return ((Boolean) androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.D
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f43955a.s0(aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    @Override // A.J
    public B i() {
        return this.f44118Y;
    }

    boolean i0() {
        return this.f44103J.isEmpty();
    }

    @Override // A.J
    public void j(final boolean z10) {
        this.f44129v.execute(new Runnable() { // from class: q.P
            @Override // java.lang.Runnable
            public final void run() {
                this.f44063q.B0(z10);
            }
        });
    }

    @Override // A.J
    public void k(Collection<K0> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f44094A.V();
        D0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(T0(arrayList));
        try {
            this.f44129v.execute(new Runnable() { // from class: q.I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f43996q.l0(arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            Y("Unable to attach use cases.", e10);
            this.f44094A.B();
        }
    }

    @Override // A.J
    public void l(Collection<K0> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(T0(arrayList));
        E0(new ArrayList(arrayList));
        this.f44129v.execute(new Runnable() { // from class: q.N
            @Override // java.lang.Runnable
            public final void run() {
                this.f44050q.p0(arrayList2);
            }
        });
    }

    @Override // x.K0.b
    public void n(K0 k10) {
        p340w0.f.g(k10);
        final String strG0 = g0(k10);
        this.f44129v.execute(new Runnable() { // from class: q.K
            @Override // java.lang.Runnable
            public final void run() {
                this.f44017q.u0(strG0);
            }
        });
    }

    @Override // A.J
    public void o(boolean z10) {
        this.f44113T = z10;
    }

    @Override // A.J
    public I q() {
        return this.f44096C;
    }

    @Override // A.J
    public void r(B b10) {
        if (b10 == null) {
            b10 = E.a();
        }
        b1 b1VarT = b10.T(null);
        this.f44118Y = b10;
        synchronized (this.f44119Z) {
            this.f44120a0 = b1VarT;
        }
    }

    @Override // A.J
    public q<Void> release() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.A
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f43939a.z0(aVar);
            }
        });
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f44096C.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f44146a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ScheduledFuture<?> f44148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicBoolean f44149b = new AtomicBoolean(false);

            a() {
                this.f44148a = Q.this.f44130w.schedule(new Runnable() { // from class: q.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f44180q.d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                if (this.f44149b.getAndSet(true)) {
                    return;
                }
                Q.this.f44129v.execute(new Runnable() { // from class: q.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f44206q.e();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                if (Q.this.f44131x == i.OPENING) {
                    Q.this.X("Camera onError timeout, reopen it.");
                    Q.this.P0(i.REOPENING);
                    Q.this.f44095B.e();
                } else {
                    Q.this.X("Camera skip reopen at state: " + Q.this.f44131x);
                }
            }

            public void c() {
                this.f44149b.set(true);
                this.f44148a.cancel(true);
            }

            public boolean f() {
                return this.f44149b.get();
            }
        }

        private h() {
            this.f44146a = null;
        }

        public void a() {
            a aVar = this.f44146a;
            if (aVar != null) {
                aVar.c();
            }
            this.f44146a = null;
        }

        public void b() {
            Q.this.X("Camera receive onErrorCallback");
            a();
        }

        public boolean c() {
            a aVar = this.f44146a;
            return (aVar == null || aVar.f()) ? false : true;
        }

        public void d() {
            if (Q.this.f44131x != i.OPENING) {
                Q.this.X("Don't need the onError timeout handler.");
                return;
            }
            Q.this.X("Camera waiting for onError.");
            a();
            this.f44146a = new a();
        }

        /* synthetic */ h(Q q10, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class c implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3075e1 f44137a;

        c(InterfaceC3075e1 interfaceC3075e1) {
            this.f44137a = interfaceC3075e1;
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            Q.this.f44103J.remove(this.f44137a);
            int iOrdinal = Q.this.f44131x.ordinal();
            if (iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal != 5 && (iOrdinal != 6 || Q.this.f44098E == 0)) {
                    return;
                } else {
                    Q.this.X("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (Q.this.i0()) {
                Q q10 = Q.this;
                if (q10.f44097D != null) {
                    q10.X("closing camera");
                    C3145a.a(Q.this.f44097D);
                    Q.this.f44097D = null;
                }
            }
        }

        @Override // F.c
        public void a(Throwable th) {
        }
    }
}
