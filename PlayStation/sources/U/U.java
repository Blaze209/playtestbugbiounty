package U;

import A.d1;
import A.j1;
import X.AbstractC1187a;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.location.Location;
import android.media.MediaMuxer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p020b0.C1717g;
import p020b0.C1718h;
import p020b0.InterfaceC1719i;
import p020b0.InterfaceC1722l;
import p020b0.InterfaceC1723m;
import p020b0.InterfaceC1724n;
import p020b0.InterfaceC1725o;
import p354x.C3236g0;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: Recorder.java */
/* JADX INFO: loaded from: classes.dex */
public final class U implements I0 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final Set<l> f9048n0 = Collections.unmodifiableSet(EnumSet.of(l.PENDING_RECORDING, l.PENDING_PAUSED));

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Set<l> f9049o0 = Collections.unmodifiableSet(EnumSet.of(l.CONFIGURING, l.IDLING, l.RESETTING, l.STOPPING, l.ERROR));

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final A f9050p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final K0 f9051q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final AbstractC1124s f9052r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Exception f9053s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    static final InterfaceC1725o f9054t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final W.f.a f9055u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Executor f9056v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    static int f9057w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    static long f9058x0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    p354x.J0 f9059A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    j1 f9060B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    Surface f9061C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    Surface f9062D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    MediaMuxer f9063E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final A.H0<AbstractC1124s> f9064F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    X.n f9065G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    InterfaceC1722l f9066H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    p020b0.l0 f9067I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    InterfaceC1722l f9068J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    p020b0.l0 f9069K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    h f9070L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    Uri f9071M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    long f9072N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    long f9073O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    long f9074P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    int f9075Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    Range<Integer> f9076R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    long f9077S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    long f9078T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    long f9079U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    long f9080V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    long f9081W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    int f9082X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    Throwable f9083Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    InterfaceC1719i f9084Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A.H0<AbstractC1115j0> f9085a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    final K.c<InterfaceC1719i> f9086a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A.H0<Boolean> f9087b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    Throwable f9088b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f9089c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    boolean f9090c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f9091d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    I0.a f9092d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Executor f9093e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    ScheduledFuture<?> f9094e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC1725o f9095f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f9096f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC1725o f9097g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    H0 f9098g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final W.f.a f9099h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    H0 f9100h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f9101i = new Object();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    double f9102i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f9103j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f9104j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9105k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private k f9106k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f9107l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private W.f f9108l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l f9109m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f9110m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l f9111n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f9112o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    j f9113p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    j f9114q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f9115r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    j f9116s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f9117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private x.J0.h f9118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private x.J0.h f9119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private W.i f9120w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final List<com.google.common.util.concurrent.q<Void>> f9121x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Integer f9122y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Integer f9123z;

    /* JADX INFO: compiled from: Recorder.java */
    class a implements F.c<InterfaceC1722l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ H0 f9124a;

        a(H0 h10) {
            this.f9124a = h10;
        }

        @Override // F.c
        public void a(Throwable th) {
            C3236g0.a("Recorder", "Error in ReadyToReleaseFuture: " + th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC1722l interfaceC1722l) {
            InterfaceC1722l interfaceC1722l2;
            C3236g0.a("Recorder", "VideoEncoder can be released: " + interfaceC1722l);
            if (interfaceC1722l == null) {
                return;
            }
            ScheduledFuture<?> scheduledFuture = U.this.f9094e0;
            if (scheduledFuture != null && scheduledFuture.cancel(false) && (interfaceC1722l2 = U.this.f9066H) != null && interfaceC1722l2 == interfaceC1722l) {
                U.h0(interfaceC1722l2);
            }
            U u10 = U.this;
            u10.f9100h0 = this.f9124a;
            u10.F0(null);
            U u11 = U.this;
            u11.v0(4, null, u11.Q());
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    class b implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ X.n f9126a;

        b(X.n nVar) {
            this.f9126a = nVar;
        }

        @Override // F.c
        public void a(Throwable th) {
            C3236g0.a("Recorder", String.format("An error occurred while attempting to release audio source: 0x%x", Integer.valueOf(this.f9126a.hashCode())));
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C3236g0.a("Recorder", String.format("Released audio source successfully: 0x%x", Integer.valueOf(this.f9126a.hashCode())));
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    class d implements X.n.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p340w0.a f9131a;

        d(p340w0.a aVar) {
            this.f9131a = aVar;
        }

        @Override // X.n.c
        public void a(boolean z10) {
            U u10 = U.this;
            if (u10.f9090c0 != z10) {
                u10.f9090c0 = z10;
                u10.U0();
            } else {
                C3236g0.l("Recorder", "Audio source silenced transitions to the same state " + z10);
            }
        }

        @Override // X.n.c
        public void c(double d10) {
            U.this.f9102i0 = d10;
        }

        @Override // X.n.c
        public void onError(Throwable th) {
            C3236g0.d("Recorder", "Error occurred after audio source started.", th);
            if (th instanceof X.o) {
                this.f9131a.accept(th);
            }
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    class f implements F.c<List<Void>> {
        f() {
        }

        @Override // F.c
        public void a(Throwable th) {
            p340w0.f.j(U.this.f9116s != null, "In-progress recording shouldn't be null");
            if (U.this.f9116s.V0()) {
                return;
            }
            C3236g0.a("Recorder", "Encodings end with error: " + th);
            U u10 = U.this;
            u10.F(u10.f9063E == null ? 8 : 6, th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Void> list) {
            C3236g0.a("Recorder", "Encodings end successfully.");
            U u10 = U.this;
            u10.F(u10.f9082X, u10.f9083Y);
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    class g implements A.J0.a<Boolean> {
        g() {
        }

        @Override // A.J0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            U.this.f9087b.k(bool);
        }

        @Override // A.J0.a
        public void onError(Throwable th) {
            U.this.f9087b.j(th);
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    enum h {
        INITIALIZING,
        IDLING,
        DISABLED,
        ENABLED,
        ERROR_ENCODER,
        ERROR_SOURCE
    }

    /* JADX INFO: compiled from: Recorder.java */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1124s.a f9146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9147b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f9148c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC1725o f9149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC1725o f9150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private W.f.a f9151f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f9152g;

        public i() {
            InterfaceC1725o interfaceC1725o = U.f9054t0;
            this.f9149d = interfaceC1725o;
            this.f9150e = interfaceC1725o;
            this.f9151f = U.f9055u0;
            this.f9152g = -1L;
            this.f9146a = AbstractC1124s.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(int i10, K0.a aVar) {
            aVar.c(new Range<>(Integer.valueOf(i10), Integer.valueOf(i10)));
        }

        public U c() {
            return new U(this.f9148c, this.f9146a.a(), this.f9147b, this.f9149d, this.f9150e, this.f9151f, this.f9152g);
        }

        public i f(final A a10) {
            p340w0.f.h(a10, "The specified quality selector can't be null.");
            this.f9146a.b(new p340w0.a() { // from class: U.W
                @Override // p340w0.a
                public final void accept(Object obj) {
                    ((K0.a) obj).e(a10);
                }
            });
            return this;
        }

        public i g(final int i10) {
            if (i10 > 0) {
                this.f9146a.b(new p340w0.a() { // from class: U.V
                    @Override // p340w0.a
                    public final void accept(Object obj) {
                        U.i.e(i10, (K0.a) obj);
                    }
                });
                return this;
            }
            throw new IllegalArgumentException("The requested target bitrate " + i10 + " is not supported. Target bitrate must be greater than 0.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Recorder.java */
    class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p354x.J0 f9163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j1 f9164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f9166d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9167e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ScheduledFuture<?> f9168f = null;

        /* JADX INFO: compiled from: Recorder.java */
        class a implements F.c<InterfaceC1722l> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ H0 f9170a;

            a(H0 h10) {
                this.f9170a = h10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void c() {
                if (k.this.f9166d) {
                    return;
                }
                C3236g0.a("Recorder", "Retry setupVideo #" + k.this.f9167e);
                k kVar = k.this;
                kVar.l(kVar.f9163a, k.this.f9164b);
            }

            @Override // F.c
            public void a(Throwable th) {
                C3236g0.m("Recorder", "VideoEncoder Setup error: " + th, th);
                if (k.this.f9167e >= k.this.f9165c) {
                    U.this.j0(th);
                    return;
                }
                k.e(k.this);
                k.this.f9168f = U.C0(new Runnable() { // from class: U.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9222q.c();
                    }
                }, U.this.f9093e, U.f9058x0, TimeUnit.MILLISECONDS);
            }

            @Override // F.c
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void onSuccess(InterfaceC1722l interfaceC1722l) {
                C3236g0.a("Recorder", "VideoEncoder is created. " + interfaceC1722l);
                if (interfaceC1722l == null) {
                    return;
                }
                p340w0.f.i(U.this.f9098g0 == this.f9170a);
                p340w0.f.i(U.this.f9066H == null);
                U.this.p0(this.f9170a);
                U.this.i0();
            }
        }

        k(p354x.J0 j10, j1 j1Var, int i10) {
            this.f9163a = j10;
            this.f9164b = j1Var;
            this.f9165c = i10;
        }

        static /* synthetic */ int e(k kVar) {
            int i10 = kVar.f9167e;
            kVar.f9167e = i10 + 1;
            return i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(p354x.J0 j10, j1 j1Var) {
            if (!j10.t() && (!U.this.f9098g0.n(j10) || U.this.Q())) {
                InterfaceC1725o interfaceC1725o = U.this.f9095f;
                U u10 = U.this;
                H0 h10 = new H0(interfaceC1725o, u10.f9093e, u10.f9091d);
                U u11 = U.this;
                com.google.common.util.concurrent.q<InterfaceC1722l> qVarI = h10.i(j10, j1Var, (AbstractC1124s) u11.J(u11.f9064F), U.this.f9120w);
                U.this.f9098g0 = h10;
                F.n.j(qVarI, new a(h10), U.this.f9093e);
                return;
            }
            C3236g0.l("Recorder", "Ignore the SurfaceRequest " + j10 + " isServiced: " + j10.t() + " VideoEncoderSession: " + U.this.f9098g0 + " has been configured with a persistent in-progress recording.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(final p354x.J0 j10, final j1 j1Var) {
            U.this.B0().d(new Runnable() { // from class: U.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9211q.k(j10, j1Var);
                }
            }, U.this.f9093e);
        }

        void j() {
            if (this.f9166d) {
                return;
            }
            this.f9166d = true;
            ScheduledFuture<?> scheduledFuture = this.f9168f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f9168f = null;
            }
        }

        void m() {
            l(this.f9163a, this.f9164b);
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    enum l {
        CONFIGURING,
        PENDING_RECORDING,
        PENDING_PAUSED,
        IDLING,
        RECORDING,
        PAUSED,
        STOPPING,
        RESETTING,
        ERROR
    }

    static {
        C1129x c1129x = C1129x.f9307c;
        A aE = A.e(Arrays.asList(c1129x, C1129x.f9306b, C1129x.f9305a), C1122p.a(c1129x));
        f9050p0 = aE;
        K0 k0A = K0.a().e(aE).b(-1).a();
        f9051q0 = k0A;
        f9052r0 = AbstractC1124s.a().e(-1).f(k0A).a();
        f9053s0 = new RuntimeException("The video frame producer became inactive before any data was received.");
        f9054t0 = new InterfaceC1725o() { // from class: U.B
            @Override // p020b0.InterfaceC1725o
            public final InterfaceC1722l a(Executor executor, InterfaceC1724n interfaceC1724n) {
                return new p020b0.H(executor, interfaceC1724n);
            }
        };
        f9055u0 = new W.f.a() { // from class: U.K
            @Override // W.f.a
            public final W.f a(AbstractC1126u abstractC1126u) {
                return new W.g(abstractC1126u);
            }
        };
        f9056v0 = E.c.g(E.c.d());
        f9057w0 = 3;
        f9058x0 = 1000L;
    }

    U(Executor executor, AbstractC1124s abstractC1124s, int i10, InterfaceC1725o interfaceC1725o, InterfaceC1725o interfaceC1725o2, W.f.a aVar, long j10) {
        this.f9103j = androidx.camera.video.internal.compat.quirk.a.b(EncoderNotUsePersistentInputSurfaceQuirk.class) != null;
        this.f9109m = l.CONFIGURING;
        this.f9111n = null;
        this.f9112o = 0;
        this.f9113p = null;
        this.f9114q = null;
        this.f9115r = 0L;
        this.f9116s = null;
        this.f9117t = false;
        this.f9118u = null;
        this.f9119v = null;
        this.f9120w = null;
        this.f9121x = new ArrayList();
        this.f9122y = null;
        this.f9123z = null;
        this.f9061C = null;
        this.f9062D = null;
        this.f9063E = null;
        this.f9065G = null;
        this.f9066H = null;
        this.f9067I = null;
        this.f9068J = null;
        this.f9069K = null;
        this.f9070L = h.INITIALIZING;
        this.f9071M = Uri.EMPTY;
        this.f9072N = 0L;
        this.f9073O = 0L;
        this.f9074P = Long.MAX_VALUE;
        this.f9075Q = 0;
        this.f9076R = null;
        this.f9077S = Long.MAX_VALUE;
        this.f9078T = Long.MAX_VALUE;
        this.f9079U = Long.MAX_VALUE;
        this.f9080V = 0L;
        this.f9081W = 0L;
        this.f9082X = 1;
        this.f9083Y = null;
        this.f9084Z = null;
        this.f9086a0 = new K.a(60);
        this.f9088b0 = null;
        this.f9090c0 = false;
        this.f9092d0 = I0.a.INACTIVE;
        this.f9094e0 = null;
        this.f9096f0 = false;
        this.f9100h0 = null;
        this.f9102i0 = 0.0d;
        this.f9104j0 = false;
        this.f9106k0 = null;
        this.f9108l0 = null;
        this.f9110m0 = Long.MAX_VALUE;
        this.f9089c = executor;
        executor = executor == null ? E.c.d() : executor;
        this.f9091d = executor;
        Executor executorG = E.c.g(executor);
        this.f9093e = executorG;
        this.f9064F = A.H0.l(D(abstractC1124s));
        this.f9105k = i10;
        this.f9085a = A.H0.l(AbstractC1115j0.d(this.f9112o, N(this.f9109m)));
        this.f9087b = A.H0.l(Boolean.FALSE);
        this.f9095f = interfaceC1725o;
        this.f9097g = interfaceC1725o2;
        this.f9099h = aVar;
        this.f9098g0 = new H0(interfaceC1725o, executorG, executor);
        j10 = j10 == -1 ? 52428800L : j10;
        this.f9107l = j10;
        C3236g0.a("Recorder", "mRequiredFreeStorageBytes = " + p036c0.e.a(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public void X(j jVar) {
        if (this.f9116s != jVar || this.f9117t) {
            return;
        }
        if (O()) {
            this.f9068J.start();
        }
        InterfaceC1722l interfaceC1722l = this.f9066H;
        if (interfaceC1722l == null) {
            this.f9104j0 = true;
            return;
        }
        interfaceC1722l.start();
        j jVar2 = this.f9116s;
        jVar2.N1(J0.f(jVar2.j0(), I()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.q<Void> B0() {
        C3236g0.a("Recorder", "Try to safely release video encoder: " + this.f9066H);
        return this.f9098g0.w();
    }

    private void C() {
        while (!this.f9086a0.isEmpty()) {
            this.f9086a0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledFuture<?> C0(final Runnable runnable, final Executor executor, long j10, TimeUnit timeUnit) {
        return E.c.e().schedule(new Runnable() { // from class: U.G
            @Override // java.lang.Runnable
            public final void run() {
                executor.execute(runnable);
            }
        }, j10, timeUnit);
    }

    private AbstractC1124s D(AbstractC1124s abstractC1124s) {
        AbstractC1124s.a aVarI = abstractC1124s.i();
        if (abstractC1124s.d().b() == -1) {
            aVarI.b(new p340w0.a() { // from class: U.L
                @Override // p340w0.a
                public final void accept(Object obj) {
                    U.S((K0.a) obj);
                }
            });
        }
        return aVarI.a();
    }

    private void E(p354x.J0 j10, j1 j1Var, boolean z10) {
        if (j10.t()) {
            C3236g0.l("Recorder", "Ignore the SurfaceRequest since it is already served.");
            return;
        }
        j10.E(this.f9093e, new x.J0.i() { // from class: U.O
            @Override // x.J0.i
            public final void a(x.J0.h hVar) {
                this.f9036a.T(hVar);
            }
        });
        Size sizeP = j10.p();
        p354x.C cN = j10.n();
        InterfaceC1117k0 interfaceC1117k0K = K(j10.l().d());
        C1129x c1129xF = interfaceC1117k0K.f(sizeP, cN);
        C3236g0.a("Recorder", "Using supported quality of " + c1129xF + " for surface size " + sizeP);
        if (c1129xF != C1129x.f9311g) {
            W.i iVarE = interfaceC1117k0K.e(c1129xF, cN);
            this.f9120w = iVarE;
            if (iVarE == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        k kVar = this.f9106k0;
        if (kVar != null) {
            kVar.j();
        }
        k kVar2 = new k(j10, j1Var, z10 ? f9057w0 : 0);
        this.f9106k0 = kVar2;
        kVar2.m();
    }

    private void G(j jVar, int i10, Throwable th) {
        Uri uri = Uri.EMPTY;
        jVar.S(uri);
        jVar.N1(J0.b(jVar.j0(), AbstractC1113i0.d(0L, 0L, AbstractC1098b.d(1, this.f9088b0, 0.0d)), AbstractC1127v.b(uri), i10, th));
    }

    private List<InterfaceC1719i> H(long j10) {
        ArrayList arrayList = new ArrayList();
        while (!this.f9086a0.isEmpty()) {
            InterfaceC1719i interfaceC1719iA = this.f9086a0.a();
            if (interfaceC1719iA.f1() >= j10) {
                arrayList.add(interfaceC1719iA);
            }
        }
        return arrayList;
    }

    private void H0(int i10) {
        if (this.f9112o == i10) {
            return;
        }
        C3236g0.a("Recorder", "Transitioning streamId: " + this.f9112o + " --> " + i10);
        this.f9112o = i10;
        this.f9085a.k(AbstractC1115j0.e(i10, N(this.f9109m), this.f9118u));
    }

    private void J0(j jVar) {
        AbstractC1124s abstractC1124s = (AbstractC1124s) J(this.f9064F);
        p003a0.e eVarD = p003a0.b.d(abstractC1124s, this.f9120w);
        j1 j1Var = j1.UPTIME;
        AbstractC1187a abstractC1187aE = p003a0.b.e(eVarD, abstractC1124s.b());
        if (this.f9065G != null) {
            u0();
        }
        X.n nVarK0 = K0(jVar, abstractC1187aE);
        this.f9065G = nVarK0;
        C3236g0.a("Recorder", String.format("Set up new audio source: 0x%x", Integer.valueOf(nVarK0.hashCode())));
        InterfaceC1722l interfaceC1722lA = this.f9097g.a(this.f9091d, p003a0.b.c(eVarD, j1Var, abstractC1187aE, abstractC1124s.b()));
        this.f9068J = interfaceC1722lA;
        InterfaceC1722l.b bVarC = interfaceC1722lA.c();
        if (!(bVarC instanceof InterfaceC1722l.a)) {
            throw new AssertionError("The EncoderInput of audio isn't a ByteBufferInput.");
        }
        this.f9065G.M((InterfaceC1722l.a) bVarC);
    }

    public static InterfaceC1117k0 K(InterfaceC3250o interfaceC3250o) {
        return L(interfaceC3250o, 0);
    }

    private X.n K0(j jVar, AbstractC1187a abstractC1187a) {
        return jVar.K1(abstractC1187a, f9056v0);
    }

    public static InterfaceC1117k0 L(InterfaceC3250o interfaceC3250o, int i10) {
        return new C1109g0(i10, (A.I) interfaceC3250o, p020b0.t0.f21715d);
    }

    private int M(h hVar) {
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            return 1;
        }
        if (iOrdinal == 3) {
            j jVar = this.f9116s;
            if (jVar == null || !jVar.T0()) {
                return this.f9090c0 ? 2 : 0;
            }
            return 5;
        }
        if (iOrdinal == 4) {
            return 3;
        }
        if (iOrdinal == 5) {
            return 4;
        }
        throw new AssertionError("Invalid internal audio state: " + hVar);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    @SuppressLint({"MissingPermission"})
    private void M0(j jVar) {
        h hVar;
        if (this.f9116s != null) {
            throw new AssertionError("Attempted to start a new recording while another was in progress.");
        }
        this.f9116s = jVar;
        W.f fVarA = this.f9099h.a(jVar.j0());
        this.f9108l0 = fVarA;
        long jA = fVarA.a();
        C3236g0.a("Recorder", "availableBytes = " + p036c0.e.a(jA));
        long j10 = this.f9107l;
        if (jA < j10) {
            F(3, new IOException(String.format("Insufficient storage space. The available storage (%d bytes) is below the required threshold of %d bytes.", Long.valueOf(jA), Long.valueOf(this.f9107l))));
            return;
        }
        this.f9110m0 = jA - j10;
        if (jVar.j0().b() > 0) {
            this.f9080V = Math.round(jVar.j0().b() * 0.95d);
            C3236g0.a("Recorder", "File size limit in bytes: " + this.f9080V);
        } else {
            this.f9080V = 0L;
        }
        if (jVar.j0().a() > 0) {
            this.f9081W = TimeUnit.MILLISECONDS.toNanos(jVar.j0().a());
            C3236g0.a("Recorder", "Duration limit in nanoseconds: " + this.f9081W);
        } else {
            this.f9081W = 0L;
        }
        int iOrdinal = this.f9070L.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                D0(jVar.B0() ? h.ENABLED : h.DISABLED);
            } else if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state " + this.f9070L);
            }
        } else if (jVar.B0()) {
            if (!P()) {
                throw new AssertionError("The Recorder doesn't support recording with audio");
            }
            try {
                if (!this.f9116s.V0() || this.f9068J == null) {
                    J0(jVar);
                }
                D0(h.ENABLED);
            } catch (X.o e10) {
                e = e10;
                C3236g0.d("Recorder", "Unable to create audio resource with error: ", e);
                if (e instanceof p020b0.k0) {
                    hVar = h.ERROR_ENCODER;
                } else {
                    hVar = h.ERROR_SOURCE;
                }
                D0(hVar);
                this.f9088b0 = e;
            } catch (p020b0.k0 e11) {
                e = e11;
                C3236g0.d("Recorder", "Unable to create audio resource with error: ", e);
                if (e instanceof p020b0.k0) {
                    hVar = h.ERROR_ENCODER;
                } else {
                    hVar = h.ERROR_SOURCE;
                }
                D0(hVar);
                this.f9088b0 = e;
            }
        }
        T0(jVar, false);
        if (O()) {
            this.f9065G.O(jVar.T0());
            this.f9068J.start();
        }
        this.f9066H.start();
        j jVar2 = this.f9116s;
        jVar2.N1(J0.g(jVar2.j0(), I()));
    }

    private AbstractC1115j0.a N(l lVar) {
        return (lVar == l.RECORDING || (lVar == l.STOPPING && ((DeactivateEncoderSurfaceBeforeStopEncoderQuirk) androidx.camera.video.internal.compat.quirk.a.b(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class)) == null)) ? AbstractC1115j0.a.ACTIVE : AbstractC1115j0.a.INACTIVE;
    }

    private void N0(j jVar, boolean z10) {
        M0(jVar);
        if (z10) {
            W(jVar);
        }
    }

    private static int Q0(W.i iVar, int i10) {
        if (iVar != null) {
            int iB = iVar.b();
            if (iB == 1) {
                return 2;
            }
            if (iB == 2) {
                return 0;
            }
            if (iB == 9) {
                return 1;
            }
        }
        return i10;
    }

    private static boolean R(C1111h0 c1111h0, j jVar) {
        return jVar != null && c1111h0.t() == jVar.m0();
    }

    private void R0() {
        H0 h10 = this.f9100h0;
        if (h10 == null) {
            B0();
            return;
        }
        p340w0.f.i(h10.m() == this.f9066H);
        C3236g0.a("Recorder", "Releasing video encoder: " + this.f9066H);
        this.f9100h0.x();
        this.f9100h0 = null;
        this.f9066H = null;
        this.f9067I = null;
        F0(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S(K0.a aVar) {
        aVar.b(f9051q0.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(x.J0.h hVar) {
        this.f9119v = hVar;
    }

    private void T0(final j jVar, boolean z10) {
        if (!this.f9121x.isEmpty()) {
            com.google.common.util.concurrent.q qVarK = F.n.k(this.f9121x);
            if (!qVarK.isDone()) {
                qVarK.cancel(true);
            }
            this.f9121x.clear();
        }
        this.f9121x.add(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: U.S
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f9044a.d0(jVar, aVar);
            }
        }));
        if (O() && !z10) {
            this.f9121x.add(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: U.T
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return this.f9046a.f0(jVar, aVar);
                }
            }));
        }
        F.n.j(F.n.k(this.f9121x), new f(), E.c.b());
    }

    private void V0(l lVar) {
        if (!f9048n0.contains(this.f9109m)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.f9109m);
        }
        if (!f9049o0.contains(lVar)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + lVar);
        }
        if (this.f9111n != lVar) {
            this.f9111n = lVar;
            this.f9085a.k(AbstractC1115j0.e(this.f9112o, N(lVar), this.f9118u));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Uri uri) {
        this.f9071M = uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() {
        p354x.J0 j10 = this.f9059A;
        if (j10 == null) {
            throw new AssertionError("surface request is required to retry initialization.");
        }
        E(j10, this.f9060B, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c0(InterfaceC1722l interfaceC1722l) {
        C3236g0.a("Recorder", "The source didn't become non-streaming before timeout. Waited 1000ms");
        if (androidx.camera.video.internal.compat.quirk.a.b(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class) != null) {
            h0(interfaceC1722l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d0(j jVar, androidx.concurrent.futures.c.a aVar) {
        this.f9066H.d(new c(aVar, jVar), this.f9093e);
        return "videoEncodingFuture";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(androidx.concurrent.futures.c.a aVar, Throwable th) {
        if (this.f9088b0 == null) {
            if (th instanceof C1718h) {
                D0(h.ERROR_ENCODER);
            } else {
                D0(h.ERROR_SOURCE);
            }
            this.f9088b0 = th;
            U0();
            aVar.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object f0(j jVar, final androidx.concurrent.futures.c.a aVar) {
        p340w0.a aVar2 = new p340w0.a() { // from class: U.F
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f8990a.e0(aVar, (Throwable) obj);
            }
        };
        this.f9065G.L(this.f9093e, new d(aVar2));
        this.f9068J.d(new e(aVar, aVar2, jVar), this.f9093e);
        return "audioEncodingFuture";
    }

    private j g0(l lVar) {
        boolean z10;
        if (lVar == l.PENDING_PAUSED) {
            z10 = true;
        } else {
            if (lVar != l.PENDING_RECORDING) {
                throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
            }
            z10 = false;
        }
        if (this.f9113p != null) {
            throw new AssertionError("Cannot make pending recording active because another recording is already active.");
        }
        j jVar = this.f9114q;
        if (jVar == null) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        this.f9113p = jVar;
        jVar.v0().c(E.c.b(), new g());
        this.f9114q = null;
        if (z10) {
            G0(l.PAUSED);
        } else {
            G0(l.RECORDING);
        }
        return jVar;
    }

    static void h0(InterfaceC1722l interfaceC1722l) {
        if (interfaceC1722l instanceof p020b0.H) {
            ((p020b0.H) interfaceC1722l).n0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:60:0x00dd, B:61:0x00e4), top: B:64:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:60:0x00dd, B:61:0x00e4), top: B:64:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:60:0x00dd, B:61:0x00e4), top: B:64:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:60:0x00dd, B:61:0x00e4), top: B:64:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:60:0x00dd, B:61:0x00e4), top: B:64:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [U.U$j] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r8v0, types: [U.U] */
    private void l0(j jVar) {
        j jVarG0;
        boolean z10;
        Object obj;
        Exception exc;
        int i10;
        int i11;
        int i12;
        p354x.J0 j10;
        ?? r10;
        synchronized (this.f9101i) {
            try {
                j jVar2 = this.f9113p;
                if (jVar2 != jVar) {
                    throw new AssertionError("Active recording did not match finalized recording on finalize.");
                }
                jVar2.v0().f();
                jVarG0 = null;
                exc = null;
                jVarG0 = null;
                jVarG0 = null;
                jVarG0 = null;
                this.f9113p = null;
                int i13 = 1;
                switch (this.f9109m.ordinal()) {
                    case 1:
                        z10 = false;
                        if (this.f9092d0 == I0.a.INACTIVE) {
                            j jVar3 = this.f9114q;
                            this.f9114q = null;
                            G0(l.CONFIGURING);
                            exc = f9053s0;
                            i11 = 0;
                            i12 = 4;
                            i10 = 0;
                            r10 = jVar3;
                        } else {
                            if (this.f9103j) {
                                this.f9062D = null;
                                j10 = this.f9059A;
                                if (j10 != null || j10.t()) {
                                    i13 = 0;
                                }
                                V0(l.CONFIGURING);
                                i10 = i13;
                                i11 = 0;
                                i12 = i11;
                            } else if (this.f9066H != null) {
                                exc = null;
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                jVarG0 = g0(this.f9109m);
                            } else {
                                obj = null;
                                exc = null;
                                i10 = 0;
                                i11 = i10;
                                i12 = i11;
                                r10 = obj;
                            }
                            r10 = exc;
                        }
                        break;
                    case 2:
                        z10 = true;
                        if (this.f9092d0 == I0.a.INACTIVE) {
                            j jVar4 = this.f9114q;
                            this.f9114q = null;
                            G0(l.CONFIGURING);
                            exc = f9053s0;
                            i11 = 0;
                            i12 = 4;
                            i10 = 0;
                            r10 = jVar4;
                        } else {
                            if (this.f9103j) {
                                this.f9062D = null;
                                j10 = this.f9059A;
                                if (j10 != null) {
                                    i13 = 0;
                                } else {
                                    i13 = 0;
                                }
                                V0(l.CONFIGURING);
                                i10 = i13;
                                i11 = 0;
                                i12 = i11;
                            } else if (this.f9066H != null) {
                                exc = null;
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                jVarG0 = g0(this.f9109m);
                            } else {
                                obj = null;
                                exc = null;
                                i10 = 0;
                                i11 = i10;
                                i12 = i11;
                                r10 = obj;
                            }
                            r10 = exc;
                        }
                        break;
                    case 3:
                        throw new AssertionError("Unexpected state on finalize of recording: " + this.f9109m);
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        if (!this.f9103j) {
                            G0(l.IDLING);
                            obj = null;
                            exc = null;
                            z10 = false;
                            i10 = 0;
                            i11 = i10;
                            i12 = i11;
                            r10 = obj;
                        } else {
                            this.f9062D = null;
                            p354x.J0 j11 = this.f9059A;
                            if (j11 == null || j11.t()) {
                                i13 = 0;
                            }
                            G0(l.CONFIGURING);
                            i10 = i13;
                            z10 = false;
                            i11 = 0;
                            i12 = i11;
                            r10 = exc;
                        }
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        exc = null;
                        i11 = 1;
                        z10 = false;
                        i10 = 0;
                        i12 = 0;
                        r10 = exc;
                        break;
                    default:
                        obj = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        i12 = i11;
                        r10 = obj;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i10 != 0) {
            E(this.f9059A, this.f9060B, false);
            return;
        }
        if (i11 != 0) {
            w0();
            return;
        }
        if (jVarG0 != null) {
            if (this.f9103j) {
                throw new AssertionError("Attempt to start a pending recording while the Recorder is waiting for a new surface request.");
            }
            N0(jVarG0, z10);
        } else if (r10 != 0) {
            G(r10, i12, exc);
        }
    }

    private void m0() {
        boolean z10;
        p354x.J0 j10;
        synchronized (this.f9101i) {
            try {
                switch (this.f9109m.ordinal()) {
                    case 1:
                    case 2:
                        V0(l.CONFIGURING);
                        z10 = true;
                        break;
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        if (Q()) {
                            z10 = false;
                            break;
                        }
                    case 3:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        G0(l.CONFIGURING);
                        z10 = true;
                        break;
                    default:
                        z10 = true;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f9096f0 = false;
        if (!z10 || (j10 = this.f9059A) == null || j10.t()) {
            return;
        }
        E(this.f9059A, this.f9060B, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public void V(p354x.J0 j10, j1 j1Var) {
        p354x.J0 j11 = this.f9059A;
        if (j11 != null && !j11.t()) {
            this.f9059A.G();
        }
        this.f9059A = j10;
        this.f9060B = j1Var;
        E(j10, j1Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public void W(j jVar) {
        if (this.f9116s != jVar || this.f9117t) {
            return;
        }
        if (O()) {
            this.f9068J.a();
        }
        this.f9066H.a();
        j jVar2 = this.f9116s;
        jVar2.N1(J0.e(jVar2.j0(), I()));
    }

    private C1128w t0(Context context, AbstractC1126u abstractC1126u) {
        p340w0.f.h(abstractC1126u, "The OutputOptions cannot be null.");
        return new C1128w(context, this, abstractC1126u);
    }

    private void u0() {
        X.n nVar = this.f9065G;
        if (nVar == null) {
            throw new AssertionError("Cannot release null audio source.");
        }
        this.f9065G = null;
        C3236g0.a("Recorder", String.format("Releasing audio source: 0x%x", Integer.valueOf(nVar.hashCode())));
        F.n.j(nVar.H(), new b(nVar), E.c.b());
    }

    private void w0() {
        if (this.f9068J != null) {
            C3236g0.a("Recorder", "Releasing audio encoder.");
            this.f9068J.release();
            this.f9068J = null;
            this.f9069K = null;
        }
        if (this.f9065G != null) {
            u0();
        }
        D0(h.INITIALIZING);
        x0();
    }

    private void x0() {
        if (this.f9066H != null) {
            C3236g0.a("Recorder", "Releasing video encoder.");
            R0();
        }
        m0();
    }

    private void y0() {
        if (f9048n0.contains(this.f9109m)) {
            G0(this.f9111n);
            return;
        }
        throw new AssertionError("Cannot restore non-pending state when in state " + this.f9109m);
    }

    void D0(h hVar) {
        C3236g0.a("Recorder", "Transitioning audio state: " + this.f9070L + " --> " + hVar);
        this.f9070L = hVar;
    }

    void E0(x.J0.h hVar) {
        C3236g0.a("Recorder", "Update stream transformation info: " + hVar);
        this.f9118u = hVar;
        synchronized (this.f9101i) {
            this.f9085a.k(AbstractC1115j0.e(this.f9112o, N(this.f9109m), hVar));
        }
    }

    void F(int i10, Throwable th) {
        if (this.f9116s == null) {
            throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
        }
        MediaMuxer mediaMuxer = this.f9063E;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.f9063E.release();
            } catch (IllegalStateException e10) {
                C3236g0.d("Recorder", "MediaMuxer failed to stop or release with error: " + e10.getMessage(), e10);
                if (i10 == 0) {
                    i10 = ((W.f) p340w0.f.g(this.f9108l0)).a() < this.f9107l ? 3 : 1;
                }
            }
            this.f9063E = null;
        } else if (i10 == 0) {
            i10 = 8;
        }
        this.f9116s.S(this.f9071M);
        AbstractC1126u abstractC1126uJ0 = this.f9116s.j0();
        AbstractC1113i0 abstractC1113i0I = I();
        AbstractC1127v abstractC1127vB = AbstractC1127v.b(this.f9071M);
        this.f9116s.N1(i10 == 0 ? J0.a(abstractC1126uJ0, abstractC1113i0I, abstractC1127vB) : J0.b(abstractC1126uJ0, abstractC1113i0I, abstractC1127vB, i10, th));
        j jVar = this.f9116s;
        this.f9116s = null;
        this.f9117t = false;
        this.f9122y = null;
        this.f9123z = null;
        this.f9121x.clear();
        this.f9071M = Uri.EMPTY;
        this.f9072N = 0L;
        this.f9073O = 0L;
        this.f9074P = Long.MAX_VALUE;
        this.f9077S = Long.MAX_VALUE;
        this.f9078T = Long.MAX_VALUE;
        this.f9079U = Long.MAX_VALUE;
        this.f9082X = 1;
        this.f9083Y = null;
        this.f9088b0 = null;
        this.f9102i0 = 0.0d;
        this.f9108l0 = null;
        this.f9110m0 = Long.MAX_VALUE;
        C();
        E0(null);
        int iOrdinal = this.f9070L.ordinal();
        if (iOrdinal == 1) {
            throw new AssertionError("Incorrectly finalize recording when audio state is IDLING");
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            D0(h.IDLING);
            this.f9065G.Q();
        } else if (iOrdinal == 4 || iOrdinal == 5) {
            D0(h.INITIALIZING);
        }
        l0(jVar);
    }

    void F0(Surface surface) {
        int iHashCode;
        if (this.f9061C == surface) {
            return;
        }
        this.f9061C = surface;
        synchronized (this.f9101i) {
            if (surface != null) {
                try {
                    iHashCode = surface.hashCode();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                iHashCode = 0;
            }
            H0(iHashCode);
        }
    }

    void G0(l lVar) {
        if (this.f9109m == lVar) {
            throw new AssertionError("Attempted to transition to state " + lVar + ", but Recorder is already in state " + lVar);
        }
        C3236g0.a("Recorder", "Transitioning Recorder internal state: " + this.f9109m + " --> " + lVar);
        Set<l> set = f9048n0;
        AbstractC1115j0.a aVarN = null;
        if (set.contains(lVar)) {
            if (!set.contains(this.f9109m)) {
                if (!f9049o0.contains(this.f9109m)) {
                    throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.f9109m);
                }
                l lVar2 = this.f9109m;
                this.f9111n = lVar2;
                aVarN = N(lVar2);
            }
        } else if (this.f9111n != null) {
            this.f9111n = null;
        }
        this.f9109m = lVar;
        if (aVarN == null) {
            aVarN = N(lVar);
        }
        this.f9085a.k(AbstractC1115j0.e(this.f9112o, aVarN, this.f9118u));
    }

    AbstractC1113i0 I() {
        return AbstractC1113i0.d(this.f9073O, this.f9072N, AbstractC1098b.d(M(this.f9070L), this.f9088b0, this.f9102i0));
    }

    void I0(j jVar) {
        if (this.f9063E != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        }
        if (O() && this.f9086a0.isEmpty()) {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
        InterfaceC1719i interfaceC1719i = this.f9084Z;
        if (interfaceC1719i == null) {
            throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
        }
        try {
            this.f9084Z = null;
            List<InterfaceC1719i> listH = H(interfaceC1719i.f1());
            long size = interfaceC1719i.size();
            Iterator<InterfaceC1719i> it = listH.iterator();
            while (it.hasNext()) {
                size += it.next().size();
            }
            long j10 = this.f9080V;
            if (j10 != 0 && size > j10) {
                C3236g0.a("Recorder", String.format("Initial data exceeds file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f9080V)));
                k0(jVar, 2, null);
                interfaceC1719i.close();
                return;
            }
            int i10 = 3;
            try {
                AbstractC1124s abstractC1124s = (AbstractC1124s) J(this.f9064F);
                MediaMuxer mediaMuxerL1 = jVar.L1(abstractC1124s.c() == -1 ? Q0(this.f9120w, AbstractC1124s.g(f9052r0.c())) : AbstractC1124s.g(abstractC1124s.c()), new p340w0.a() { // from class: U.J
                    @Override // p340w0.a
                    public final void accept(Object obj) {
                        this.f9025a.Z((Uri) obj);
                    }
                });
                x.J0.h hVar = this.f9119v;
                if (hVar != null) {
                    E0(hVar);
                    mediaMuxerL1.setOrientationHint(hVar.b());
                }
                Location locationC = jVar.j0().c();
                if (locationC != null) {
                    try {
                        Pair<Double, Double> pairA = p052d0.a.a(locationC.getLatitude(), locationC.getLongitude());
                        mediaMuxerL1.setLocation((float) ((Double) pairA.first).doubleValue(), (float) ((Double) pairA.second).doubleValue());
                    } catch (IllegalArgumentException e10) {
                        mediaMuxerL1.release();
                        k0(jVar, 5, e10);
                        interfaceC1719i.close();
                        return;
                    }
                }
                this.f9123z = Integer.valueOf(mediaMuxerL1.addTrack(this.f9067I.a()));
                if (O()) {
                    this.f9122y = Integer.valueOf(mediaMuxerL1.addTrack(this.f9069K.a()));
                }
                try {
                    mediaMuxerL1.start();
                    this.f9063E = mediaMuxerL1;
                    X0(interfaceC1719i, jVar);
                    Iterator<InterfaceC1719i> it2 = listH.iterator();
                    while (it2.hasNext()) {
                        W0(it2.next(), jVar);
                    }
                    interfaceC1719i.close();
                } catch (IllegalStateException e11) {
                    if (((W.f) p340w0.f.g(this.f9108l0)).a() >= this.f9107l) {
                        i10 = 1;
                    }
                    k0(jVar, i10, e11);
                    interfaceC1719i.close();
                }
            } catch (IOException e12) {
                if (!p036c0.e.e(e12)) {
                    i10 = 5;
                }
                k0(jVar, i10, e12);
                interfaceC1719i.close();
            }
        } catch (Throwable th) {
            if (interfaceC1719i != null) {
                try {
                    interfaceC1719i.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    <T> T J(d1<T> d1Var) {
        try {
            return d1Var.e().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    C1111h0 L0(C1128w c1128w) {
        long j10;
        j jVar;
        int i10;
        j jVar2;
        p340w0.f.h(c1128w, "The given PendingRecording cannot be null.");
        synchronized (this.f9101i) {
            try {
                j10 = this.f9115r + 1;
                this.f9115r = j10;
                jVar = null;
                i10 = 0;
                switch (this.f9109m.ordinal()) {
                    case 0:
                    case 3:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        l lVar = this.f9109m;
                        l lVar2 = l.IDLING;
                        if (lVar == lVar2) {
                            p340w0.f.j(this.f9113p == null && this.f9114q == null, "Expected recorder to be idle but a recording is either pending or in progress.");
                        }
                        try {
                            j jVarB0 = j.b0(c1128w, j10);
                            jVarB0.L0(c1128w.getApplicationContext());
                            this.f9114q = jVarB0;
                            l lVar3 = this.f9109m;
                            if (lVar3 == lVar2) {
                                G0(l.PENDING_RECORDING);
                                this.f9093e.execute(new Runnable() { // from class: U.M
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f9034q.S0();
                                    }
                                });
                            } else if (lVar3 == l.ERROR) {
                                G0(l.PENDING_RECORDING);
                                this.f9093e.execute(new Runnable() { // from class: U.N
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f9035q.a0();
                                    }
                                });
                            } else {
                                G0(l.PENDING_RECORDING);
                            }
                            e = null;
                        } catch (IOException e10) {
                            e = e10;
                            i10 = 5;
                        }
                        break;
                    case 1:
                    case 2:
                        jVar2 = (j) p340w0.f.g(this.f9114q);
                        jVar = jVar2;
                        e = null;
                        break;
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        jVar2 = this.f9113p;
                        jVar = jVar2;
                        e = null;
                        break;
                    default:
                        e = null;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVar != null) {
            throw new IllegalStateException("A recording is already in progress. Previous recordings must be stopped before a new recording can be started.");
        }
        if (i10 == 0) {
            return C1111h0.c(c1128w, j10);
        }
        C3236g0.c("Recorder", "Recording was started when the Recorder had encountered error " + e);
        G(j.b0(c1128w, j10), i10, e);
        return C1111h0.b(c1128w, j10);
    }

    boolean O() {
        return this.f9070L == h.ENABLED;
    }

    void O0(C1111h0 c1111h0, final int i10, final Throwable th) {
        synchronized (this.f9101i) {
            try {
                if (!R(c1111h0, this.f9114q) && !R(c1111h0, this.f9113p)) {
                    C3236g0.a("Recorder", "stop() called on a recording that is no longer active: " + c1111h0.p());
                    return;
                }
                j jVar = null;
                switch (this.f9109m.ordinal()) {
                    case 0:
                    case 3:
                        throw new IllegalStateException("Calling stop() while idling or initializing is invalid.");
                    case 1:
                    case 2:
                        p340w0.f.i(R(c1111h0, this.f9114q));
                        j jVar2 = this.f9114q;
                        this.f9114q = null;
                        y0();
                        jVar = jVar2;
                        break;
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        G0(l.STOPPING);
                        final long micros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
                        final j jVar3 = this.f9113p;
                        this.f9093e.execute(new Runnable() { // from class: U.Q
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f9039q.b0(jVar3, micros, i10, th);
                            }
                        });
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        p340w0.f.i(R(c1111h0, this.f9113p));
                        break;
                }
                if (jVar != null) {
                    if (i10 == 10) {
                        C3236g0.c("Recorder", "Recording was stopped due to recording being garbage collected before any valid data has been produced.");
                    }
                    G(jVar, 8, new RuntimeException("Recording was stopped before any data could be produced.", th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    boolean P() {
        return ((AbstractC1124s) J(this.f9064F)).b().c() != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public void b0(j jVar, long j10, int i10, Throwable th) {
        if (this.f9116s != jVar || this.f9117t) {
            return;
        }
        this.f9117t = true;
        this.f9082X = i10;
        this.f9083Y = th;
        if (O()) {
            C();
            this.f9068J.b(j10);
        }
        InterfaceC1719i interfaceC1719i = this.f9084Z;
        if (interfaceC1719i != null) {
            interfaceC1719i.close();
            this.f9084Z = null;
        }
        if (this.f9092d0 != I0.a.ACTIVE_NON_STREAMING) {
            final InterfaceC1722l interfaceC1722l = this.f9066H;
            this.f9094e0 = C0(new Runnable() { // from class: U.D
                @Override // java.lang.Runnable
                public final void run() {
                    U.c0(interfaceC1722l);
                }
            }, this.f9093e, 1000L, TimeUnit.MILLISECONDS);
        } else {
            h0(this.f9066H);
        }
        this.f9066H.b(j10);
    }

    boolean Q() {
        j jVar = this.f9116s;
        return jVar != null && jVar.V0();
    }

    void S0() {
        boolean z10;
        j jVarG0;
        int i10;
        Throwable th;
        synchronized (this.f9101i) {
            try {
                int iOrdinal = this.f9109m.ordinal();
                boolean z11 = true;
                z10 = false;
                i10 = 0;
                jVarG0 = null;
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                    }
                    th = jVarG0;
                } else {
                    z11 = false;
                }
                if (this.f9113p == null && !this.f9096f0) {
                    if (this.f9092d0 == I0.a.INACTIVE) {
                        jVarG0 = this.f9114q;
                        this.f9114q = null;
                        y0();
                        i10 = 4;
                        z10 = z11;
                        th = f9053s0;
                    } else if (this.f9066H != null) {
                        i10 = 0;
                        z10 = z11;
                        th = null;
                        jVarG0 = g0(this.f9109m);
                        jVarG0 = null;
                    }
                }
                z10 = z11;
                th = jVarG0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (jVarG0 != null) {
            N0(jVarG0, z10);
        } else if (jVarG0 != null) {
            G(jVarG0, i10, th);
        }
    }

    void U0() {
        j jVar = this.f9116s;
        if (jVar != null) {
            jVar.N1(J0.h(jVar.j0(), I()));
        }
    }

    void W0(InterfaceC1719i interfaceC1719i, j jVar) {
        long size = this.f9072N + interfaceC1719i.size();
        long j10 = this.f9080V;
        if (j10 != 0 && size > j10) {
            C3236g0.a("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f9080V)));
            k0(jVar, 2, null);
            return;
        }
        long jF1 = interfaceC1719i.f1();
        long j11 = this.f9077S;
        if (j11 == Long.MAX_VALUE) {
            this.f9077S = jF1;
            C3236g0.a("Recorder", String.format("First audio time: %d (%s)", Long.valueOf(jF1), W.d.c(this.f9077S)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(jF1 - Math.min(this.f9074P, j11));
            p340w0.f.j(this.f9079U != Long.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = nanos + timeUnit.toNanos(jF1 - this.f9079U);
            long j12 = this.f9081W;
            if (j12 != 0 && nanos2 > j12) {
                C3236g0.a("Recorder", String.format("Audio data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.f9081W)));
                k0(jVar, 9, null);
                return;
            }
        }
        try {
            this.f9063E.writeSampleData(this.f9122y.intValue(), interfaceC1719i.d(), interfaceC1719i.k0());
            this.f9072N = size;
            this.f9079U = jF1;
        } catch (IllegalStateException e10) {
            k0(jVar, ((W.f) p340w0.f.g(this.f9108l0)).a() < this.f9107l ? 3 : 1, e10);
        }
    }

    void X0(InterfaceC1719i interfaceC1719i, j jVar) {
        long nanos;
        String str;
        if (this.f9123z == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = this.f9072N + interfaceC1719i.size();
        long j10 = this.f9080V;
        if (j10 != 0 && size > j10) {
            C3236g0.a("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f9080V)));
            k0(jVar, 2, null);
            return;
        }
        long jF1 = interfaceC1719i.f1();
        long j11 = this.f9074P;
        if (j11 == Long.MAX_VALUE) {
            this.f9074P = jF1;
            C3236g0.a("Recorder", String.format("First video time: %d (%s)", Long.valueOf(jF1), W.d.c(this.f9074P)));
            str = "Recorder";
            nanos = 0;
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            nanos = timeUnit.toNanos(jF1 - Math.min(j11, this.f9077S));
            p340w0.f.j(this.f9078T != Long.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = timeUnit.toNanos(jF1 - this.f9078T) + nanos;
            long j12 = this.f9081W;
            if (j12 != 0 && nanos2 > j12) {
                C3236g0.a("Recorder", String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.f9081W)));
                k0(jVar, 9, null);
                return;
            }
            str = "Recorder";
        }
        try {
            this.f9063E.writeSampleData(this.f9123z.intValue(), interfaceC1719i.d(), interfaceC1719i.k0());
            this.f9072N = size;
            this.f9073O = nanos;
            this.f9078T = jF1;
            U0();
            if (size > this.f9110m0) {
                long jA = ((W.f) p340w0.f.g(this.f9108l0)).a();
                C3236g0.a(str, "availableBytes = " + p036c0.e.a(jA));
                long j13 = this.f9107l;
                if (jA < j13) {
                    k0(jVar, 3, new IOException(String.format("Insufficient storage space. The available storage (%d bytes) is below the required threshold of %d bytes.", Long.valueOf(jA), Long.valueOf(this.f9107l))));
                } else {
                    this.f9110m0 = jA - j13;
                }
            }
        } catch (IllegalStateException e10) {
            k0(jVar, ((W.f) p340w0.f.g(this.f9108l0)).a() < this.f9107l ? 3 : 1, e10);
        }
    }

    @Override // U.I0
    public void a(p354x.J0 j10) {
        g(j10, j1.UPTIME);
    }

    @Override // U.I0
    public A.J0<AbstractC1124s> b() {
        return this.f9064F;
    }

    @Override // U.I0
    public InterfaceC1117k0 c(InterfaceC3250o interfaceC3250o) {
        return L(interfaceC3250o, this.f9105k);
    }

    @Override // U.I0
    public A.J0<AbstractC1115j0> d() {
        return this.f9085a;
    }

    @Override // U.I0
    public A.J0<Boolean> e() {
        return this.f9087b;
    }

    @Override // U.I0
    public void f(final I0.a aVar) {
        this.f9093e.execute(new Runnable() { // from class: U.E
            @Override // java.lang.Runnable
            public final void run() {
                this.f8985q.U(aVar);
            }
        });
    }

    @Override // U.I0
    public void g(final p354x.J0 j10, final j1 j1Var) {
        synchronized (this.f9101i) {
            try {
                C3236g0.a("Recorder", "Surface is requested in state: " + this.f9109m + ", Current surface: " + this.f9112o);
                if (this.f9109m == l.ERROR) {
                    G0(l.CONFIGURING);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f9093e.execute(new Runnable() { // from class: U.I
            @Override // java.lang.Runnable
            public final void run() {
                this.f9018q.V(j10, j1Var);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:5:0x000c, B:32:0x0089, B:7:0x0011, B:10:0x001d, B:13:0x0023, B:14:0x002a, B:17:0x002e, B:18:0x003c, B:19:0x0054, B:22:0x0058, B:26:0x0061, B:28:0x0067, B:29:0x0073, B:30:0x007f), top: B:46:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:5:0x000c, B:32:0x0089, B:7:0x0011, B:10:0x001d, B:13:0x0023, B:14:0x002a, B:17:0x002e, B:18:0x003c, B:19:0x0054, B:22:0x0058, B:26:0x0061, B:28:0x0067, B:29:0x0073, B:30:0x007f), top: B:46:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:5:0x000c, B:32:0x0089, B:7:0x0011, B:10:0x001d, B:13:0x0023, B:14:0x002a, B:17:0x002e, B:18:0x003c, B:19:0x0054, B:22:0x0058, B:26:0x0061, B:28:0x0067, B:29:0x0073, B:30:0x007f), top: B:46:0x0003 }] */
    void i0() {
        j jVarG0;
        boolean z10;
        Exception exc;
        int i10;
        int i11;
        j jVar;
        synchronized (this.f9101i) {
            try {
                jVarG0 = null;
                switch (this.f9109m.ordinal()) {
                    case 0:
                        G0(l.IDLING);
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                    case 1:
                        z10 = false;
                        if (this.f9113p != null) {
                            jVar = null;
                            exc = null;
                            i10 = 0;
                            i11 = i10;
                        } else if (this.f9092d0 == I0.a.INACTIVE) {
                            jVar = this.f9114q;
                            this.f9114q = null;
                            y0();
                            exc = f9053s0;
                            i10 = 4;
                            i11 = 0;
                        } else {
                            exc = null;
                            i10 = 0;
                            i11 = 0;
                            jVarG0 = g0(this.f9109m);
                            jVar = null;
                        }
                        break;
                    case 2:
                        z10 = true;
                        if (this.f9113p != null) {
                            jVar = null;
                            exc = null;
                            i10 = 0;
                            i11 = i10;
                        } else if (this.f9092d0 == I0.a.INACTIVE) {
                            jVar = this.f9114q;
                            this.f9114q = null;
                            y0();
                            exc = f9053s0;
                            i10 = 4;
                            i11 = 0;
                        } else {
                            exc = null;
                            i10 = 0;
                            i11 = 0;
                            jVarG0 = g0(this.f9109m);
                            jVar = null;
                        }
                        break;
                    case 3:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        throw new AssertionError("Incorrectly invoke onConfigured() in state " + this.f9109m);
                    case 4:
                        z10 = false;
                        p340w0.f.j(Q(), "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                        i11 = 1;
                        jVar = null;
                        exc = null;
                        i10 = 0;
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        z10 = true;
                        p340w0.f.j(Q(), "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                        i11 = 1;
                        jVar = null;
                        exc = null;
                        i10 = 0;
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        if (!this.f9103j) {
                            throw new AssertionError("Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface.");
                        }
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        C3236g0.c("Recorder", "onConfigured() was invoked when the Recorder had encountered error");
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                    default:
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i11 == 0) {
            if (jVarG0 != null) {
                N0(jVarG0, z10);
                return;
            } else {
                if (jVar != null) {
                    G(jVar, i10, exc);
                    return;
                }
                return;
            }
        }
        T0(this.f9116s, true);
        this.f9066H.start();
        if (this.f9104j0) {
            j jVar2 = this.f9116s;
            jVar2.N1(J0.f(jVar2.j0(), I()));
            this.f9104j0 = false;
        }
        if (z10) {
            this.f9066H.a();
        }
    }

    void j0(Throwable th) {
        j jVar;
        synchronized (this.f9101i) {
            try {
                jVar = null;
                switch (this.f9109m.ordinal()) {
                    case 1:
                    case 2:
                        j jVar2 = this.f9114q;
                        this.f9114q = null;
                        jVar = jVar2;
                    case 0:
                        H0(-1);
                        G0(l.ERROR);
                        break;
                    case 3:
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        throw new AssertionError("Encountered encoder setup error while in unexpected state " + this.f9109m + ": " + th);
                    default:
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (jVar != null) {
            G(jVar, 7, th);
        }
    }

    void k0(j jVar, int i10, Throwable th) {
        boolean z10;
        if (jVar != this.f9116s) {
            throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
        }
        synchronized (this.f9101i) {
            try {
                z10 = false;
                switch (this.f9109m.ordinal()) {
                    case 0:
                    case 3:
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.f9109m);
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        G0(l.STOPPING);
                        z10 = true;
                    case 1:
                    case 2:
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        if (jVar != this.f9113p) {
                            throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                        }
                        break;
                    default:
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            b0(jVar, -1L, i10, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void U(I0.a aVar) {
        ScheduledFuture<?> scheduledFuture;
        InterfaceC1722l interfaceC1722l;
        I0.a aVar2 = this.f9092d0;
        this.f9092d0 = aVar;
        if (aVar2 == aVar) {
            C3236g0.a("Recorder", "Video source transitions to the same state: " + aVar);
            return;
        }
        C3236g0.a("Recorder", "Video source has transitioned to state: " + aVar);
        if (aVar != I0.a.INACTIVE) {
            if (aVar != I0.a.ACTIVE_NON_STREAMING || (scheduledFuture = this.f9094e0) == null || !scheduledFuture.cancel(false) || (interfaceC1722l = this.f9066H) == null) {
                return;
            }
            h0(interfaceC1722l);
            return;
        }
        if (this.f9062D == null) {
            k kVar = this.f9106k0;
            if (kVar != null) {
                kVar.j();
                this.f9106k0 = null;
            }
            v0(4, null, false);
            return;
        }
        this.f9096f0 = true;
        j jVar = this.f9116s;
        if (jVar == null || jVar.V0()) {
            return;
        }
        k0(this.f9116s, 4, null);
    }

    void p0(H0 h10) {
        InterfaceC1722l interfaceC1722lM = h10.m();
        this.f9066H = interfaceC1722lM;
        this.f9076R = ((p020b0.r0) interfaceC1722lM.e()).c();
        this.f9075Q = this.f9066H.h();
        Surface surfaceK = h10.k();
        this.f9062D = surfaceK;
        F0(surfaceK);
        h10.v(this.f9093e, new InterfaceC1722l.c.a() { // from class: U.H
            @Override // p020b0.InterfaceC1722l.c.a
            public final void a(Surface surface) {
                this.f8997a.F0(surface);
            }
        });
        F.n.j(h10.l(), new a(h10), this.f9093e);
    }

    void q0(C1111h0 c1111h0) {
        synchronized (this.f9101i) {
            try {
                if (!R(c1111h0, this.f9114q) && !R(c1111h0, this.f9113p)) {
                    C3236g0.a("Recorder", "pause() called on a recording that is no longer active: " + c1111h0.p());
                    return;
                }
                int iOrdinal = this.f9109m.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        G0(l.PENDING_PAUSED);
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            G0(l.PAUSED);
                            final j jVar = this.f9113p;
                            this.f9093e.execute(new Runnable() { // from class: U.P
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f9037q.W(jVar);
                                }
                            });
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Called pause() from invalid state: " + this.f9109m);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C1128w s0(Context context, r rVar) {
        return t0(context, rVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    void v0(int i10, Throwable th, boolean z10) {
        boolean z11;
        boolean z12;
        synchronized (this.f9101i) {
            try {
                z11 = true;
                z12 = false;
                switch (this.f9109m.ordinal()) {
                    case 0:
                    case 3:
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        break;
                    case 1:
                    case 2:
                        V0(l.RESETTING);
                        break;
                    case 4:
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        p340w0.f.j(this.f9116s != null, "In-progress recording shouldn't be null when in state " + this.f9109m);
                        if (this.f9113p != this.f9116s) {
                            throw new AssertionError("In-progress recording does not match the active recording. Unable to reset encoder.");
                        }
                        if (!Q()) {
                            G0(l.RESETTING);
                            z12 = true;
                            z11 = false;
                        }
                        break;
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        G0(l.RESETTING);
                        z11 = false;
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    default:
                        z11 = false;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z11) {
            if (z12) {
                b0(this.f9116s, -1L, i10, th);
            }
        } else if (z10) {
            x0();
        } else {
            w0();
        }
    }

    void z0(C1111h0 c1111h0) {
        synchronized (this.f9101i) {
            try {
                if (!R(c1111h0, this.f9114q) && !R(c1111h0, this.f9113p)) {
                    C3236g0.a("Recorder", "resume() called on a recording that is no longer active: " + c1111h0.p());
                    return;
                }
                int iOrdinal = this.f9109m.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 5) {
                        G0(l.RECORDING);
                        final j jVar = this.f9113p;
                        this.f9093e.execute(new Runnable() { // from class: U.C
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f8976q.X(jVar);
                            }
                        });
                    } else if (iOrdinal == 2) {
                        G0(l.PENDING_RECORDING);
                    } else if (iOrdinal != 3) {
                    }
                    return;
                }
                throw new IllegalStateException("Called resume() from invalid state: " + this.f9109m);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    class c implements InterfaceC1723m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f9128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f9129c;

        c(androidx.concurrent.futures.c.a aVar, j jVar) {
            this.f9128b = aVar;
            this.f9129c = jVar;
        }

        @Override // p020b0.InterfaceC1723m
        public void b() {
            this.f9128b.c(null);
        }

        @Override // p020b0.InterfaceC1723m
        public void c(InterfaceC1719i interfaceC1719i) {
            boolean z10;
            U u10 = U.this;
            if (u10.f9063E != null) {
                try {
                    u10.X0(interfaceC1719i, this.f9129c);
                    if (interfaceC1719i != null) {
                        interfaceC1719i.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (interfaceC1719i != null) {
                        try {
                            interfaceC1719i.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (u10.f9117t) {
                C3236g0.a("Recorder", "Drop video data since recording is stopping.");
                interfaceC1719i.close();
                return;
            }
            InterfaceC1719i interfaceC1719i2 = u10.f9084Z;
            if (interfaceC1719i2 != null) {
                interfaceC1719i2.close();
                U.this.f9084Z = null;
                z10 = true;
            } else {
                z10 = false;
            }
            if (!interfaceC1719i.w0()) {
                if (z10) {
                    C3236g0.a("Recorder", "Dropped cached keyframe since we have new video data and have not yet received audio data.");
                }
                C3236g0.a("Recorder", "Dropped video data since muxer has not yet started and data is not a keyframe.");
                U.this.f9066H.g();
                interfaceC1719i.close();
                return;
            }
            U u11 = U.this;
            u11.f9084Z = interfaceC1719i;
            if (!u11.O() || !U.this.f9086a0.isEmpty()) {
                C3236g0.a("Recorder", "Received video keyframe. Starting muxer...");
                U.this.I0(this.f9129c);
            } else if (z10) {
                C3236g0.a("Recorder", "Replaced cached video keyframe with newer keyframe.");
            } else {
                C3236g0.a("Recorder", "Cached video keyframe while we wait for first audio sample before starting muxer.");
            }
        }

        @Override // p020b0.InterfaceC1723m
        public void d(C1718h c1718h) {
            this.f9128b.f(c1718h);
        }

        @Override // p020b0.InterfaceC1723m
        public void e(p020b0.l0 l0Var) {
            U.this.f9067I = l0Var;
        }

        @Override // p020b0.InterfaceC1723m
        public void a() {
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    class e implements InterfaceC1723m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f9133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p340w0.a f9134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f9135d;

        e(androidx.concurrent.futures.c.a aVar, p340w0.a aVar2, j jVar) {
            this.f9133b = aVar;
            this.f9134c = aVar2;
            this.f9135d = jVar;
        }

        @Override // p020b0.InterfaceC1723m
        public void b() {
            this.f9133b.c(null);
        }

        @Override // p020b0.InterfaceC1723m
        public void c(InterfaceC1719i interfaceC1719i) {
            U u10 = U.this;
            if (u10.f9070L == h.DISABLED) {
                interfaceC1719i.close();
                throw new AssertionError("Audio is not enabled but audio encoded data is being produced.");
            }
            if (u10.f9063E == null) {
                if (u10.f9117t) {
                    C3236g0.a("Recorder", "Drop audio data since recording is stopping.");
                } else {
                    u10.f9086a0.b(new C1717g(interfaceC1719i));
                    if (U.this.f9084Z != null) {
                        C3236g0.a("Recorder", "Received audio data. Starting muxer...");
                        U.this.I0(this.f9135d);
                    } else {
                        C3236g0.a("Recorder", "Cached audio data while we wait for video keyframe before starting muxer.");
                    }
                }
                interfaceC1719i.close();
                return;
            }
            try {
                u10.W0(interfaceC1719i, this.f9135d);
                if (interfaceC1719i != null) {
                    interfaceC1719i.close();
                }
            } catch (Throwable th) {
                if (interfaceC1719i != null) {
                    try {
                        interfaceC1719i.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // p020b0.InterfaceC1723m
        public void d(C1718h c1718h) {
            if (U.this.f9088b0 == null) {
                this.f9134c.accept(c1718h);
            }
        }

        @Override // p020b0.InterfaceC1723m
        public void e(p020b0.l0 l0Var) {
            U.this.f9069K = l0Var;
        }

        @Override // p020b0.InterfaceC1723m
        public void a() {
        }
    }

    /* JADX INFO: compiled from: Recorder.java */
    static abstract class j implements AutoCloseable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final D.d f9153q = D.d.b();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final AtomicBoolean f9154u = new AtomicBoolean(false);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final AtomicReference<d> f9155v = new AtomicReference<>(null);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final AtomicReference<c> f9156w = new AtomicReference<>(null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final AtomicReference<p340w0.a<Uri>> f9157x = new AtomicReference<>(new p340w0.a() { // from class: U.b0
            @Override // p340w0.a
            public final void accept(Object obj) {
                U.j.u1((Uri) obj);
            }
        });

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final AtomicBoolean f9158y = new AtomicBoolean(false);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final A.H0<Boolean> f9159z = A.H0.l(Boolean.FALSE);

        /* JADX INFO: compiled from: Recorder.java */
        class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f9160a;

            a(Context context) {
                this.f9160a = context;
            }

            @Override // U.U.j.c
            public X.n a(AbstractC1187a abstractC1187a, Executor executor) {
                return new X.n(abstractC1187a, executor, this.f9160a);
            }
        }

        /* JADX INFO: compiled from: Recorder.java */
        class b implements c {
            b() {
            }

            @Override // U.U.j.c
            public X.n a(AbstractC1187a abstractC1187a, Executor executor) {
                return new X.n(abstractC1187a, executor, null);
            }
        }

        /* JADX INFO: compiled from: Recorder.java */
        private interface c {
            X.n a(AbstractC1187a abstractC1187a, Executor executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: Recorder.java */
        interface d {
            MediaMuxer a(int i10, p340w0.a<Uri> aVar);
        }

        j() {
        }

        private void M1(J0 j10) {
            if ((j10 instanceof J0.d) || (j10 instanceof J0.c)) {
                this.f9159z.k(Boolean.TRUE);
            } else if ((j10 instanceof J0.b) || (j10 instanceof J0.a)) {
                this.f9159z.k(Boolean.FALSE);
            }
        }

        private void T(p340w0.a<Uri> aVar, Uri uri) {
            if (aVar != null) {
                this.f9153q.a();
                aVar.accept(uri);
            } else {
                throw new AssertionError("Recording " + this + " has already been finalized");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ MediaMuxer Y0(AbstractC1126u abstractC1126u, ParcelFileDescriptor parcelFileDescriptor, int i10, p340w0.a aVar) throws IOException {
            MediaMuxer mediaMuxerA;
            Uri uriInsert = Uri.EMPTY;
            if (abstractC1126u instanceof r) {
                File fileD = ((r) abstractC1126u).d();
                if (!p036c0.d.a(fileD)) {
                    C3236g0.l("Recorder", "Failed to create folder for " + fileD.getAbsolutePath());
                }
                mediaMuxerA = new MediaMuxer(fileD.getAbsolutePath(), i10);
                uriInsert = Uri.fromFile(fileD);
            } else if (abstractC1126u instanceof C1123q) {
                mediaMuxerA = Y.c.a(parcelFileDescriptor.getFileDescriptor(), i10);
            } else {
                if (!(abstractC1126u instanceof C1125t)) {
                    throw new AssertionError("Invalid output options type: " + abstractC1126u.getClass().getSimpleName());
                }
                C1125t c1125t = (C1125t) abstractC1126u;
                ContentValues contentValues = new ContentValues(c1125t.f());
                if (Build.VERSION.SDK_INT >= 29) {
                    contentValues.put("is_pending", (Integer) 1);
                }
                try {
                    uriInsert = c1125t.e().insert(c1125t.d(), contentValues);
                    if (uriInsert == null) {
                        throw new IOException("Unable to create MediaStore entry.");
                    }
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c1125t.e().openFileDescriptor(uriInsert, "rw");
                    mediaMuxerA = Y.c.a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), i10);
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (RuntimeException e10) {
                    throw new IOException("Unable to create MediaStore entry by " + e10, e10);
                }
            }
            aVar.accept(uriInsert);
            return mediaMuxerA;
        }

        static j b0(C1128w c1128w, long j10) {
            C1116k c1116k = new C1116k(c1128w.getOutputOptions(), c1128w.getListenerExecutor(), c1128w.c(), c1128w.getIsAudioEnabled(), c1128w.getIsPersistent(), j10);
            c1116k.J1(c1128w.getIsAudioInitialMuted());
            return c1116k;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b1(C1125t c1125t, Uri uri) {
            if (uri.equals(Uri.EMPTY)) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_pending", (Integer) 0);
            c1125t.e().update(uri, contentValues, null, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d1(String str, Uri uri) {
            if (uri == null) {
                C3236g0.c("Recorder", String.format("File scanning operation failed [path: %s]", str));
            } else {
                C3236g0.a("Recorder", String.format("File scan completed successfully [path: %s, URI: %s]", str, uri));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void n1(C1125t c1125t, Context context, Uri uri) throws Throwable {
            if (uri.equals(Uri.EMPTY)) {
                return;
            }
            String strB = p036c0.d.b(c1125t.e(), uri, "_data");
            if (strB != null) {
                MediaScannerConnection.scanFile(context, new String[]{strB}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: U.d0
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str, Uri uri2) {
                        U.j.d1(str, uri2);
                    }
                });
                return;
            }
            C3236g0.a("Recorder", "Skipping media scanner scan. Unable to retrieve file path from URI: " + uri);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void t1(ParcelFileDescriptor parcelFileDescriptor, Uri uri) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e10) {
                C3236g0.d("Recorder", "Failed to close dup'd ParcelFileDescriptor", e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w1(J0 j10) {
            i0().accept(j10);
        }

        abstract boolean B0();

        void J1(boolean z10) {
            this.f9158y.set(z10);
        }

        X.n K1(AbstractC1187a abstractC1187a, Executor executor) {
            if (!B0()) {
                throw new AssertionError("Recording does not have audio enabled. Unable to create audio source for recording " + this);
            }
            c andSet = this.f9156w.getAndSet(null);
            if (andSet != null) {
                return andSet.a(abstractC1187a, executor);
            }
            throw new AssertionError("One-time audio source creation has already occurred for recording " + this);
        }

        void L0(final Context context) {
            if (this.f9154u.getAndSet(true)) {
                throw new AssertionError("Recording " + this + " has already been initialized");
            }
            final AbstractC1126u abstractC1126uJ0 = j0();
            boolean z10 = abstractC1126uJ0 instanceof C1123q;
            p340w0.a<Uri> aVar = null;
            final ParcelFileDescriptor parcelFileDescriptorDup = z10 ? ((C1123q) abstractC1126uJ0).d().dup() : null;
            this.f9153q.c("finalizeRecording");
            this.f9155v.set(new d() { // from class: U.X
                @Override // U.U.j.d
                public final MediaMuxer a(int i10, p340w0.a aVar2) {
                    return U.j.Y0(abstractC1126uJ0, parcelFileDescriptorDup, i10, aVar2);
                }
            });
            if (B0()) {
                if (Build.VERSION.SDK_INT >= 31) {
                    this.f9156w.set(new a(context));
                } else {
                    this.f9156w.set(new b());
                }
            }
            if (abstractC1126uJ0 instanceof C1125t) {
                final C1125t c1125t = (C1125t) abstractC1126uJ0;
                aVar = Build.VERSION.SDK_INT >= 29 ? new p340w0.a() { // from class: U.Y
                    @Override // p340w0.a
                    public final void accept(Object obj) {
                        U.j.b1(c1125t, (Uri) obj);
                    }
                } : new p340w0.a() { // from class: U.Z
                    @Override // p340w0.a
                    public final void accept(Object obj) throws Throwable {
                        U.j.n1(c1125t, context, (Uri) obj);
                    }
                };
            } else if (z10) {
                aVar = new p340w0.a() { // from class: U.a0
                    @Override // p340w0.a
                    public final void accept(Object obj) {
                        U.j.t1(parcelFileDescriptorDup, (Uri) obj);
                    }
                };
            }
            if (aVar != null) {
                this.f9157x.set(aVar);
            }
        }

        MediaMuxer L1(int i10, p340w0.a<Uri> aVar) throws IOException {
            if (!this.f9154u.get()) {
                throw new AssertionError("Recording " + this + " has not been initialized");
            }
            d andSet = this.f9155v.getAndSet(null);
            if (andSet == null) {
                throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
            }
            try {
                return andSet.a(i10, aVar);
            } catch (RuntimeException e10) {
                throw new IOException("Failed to create MediaMuxer by " + e10, e10);
            }
        }

        void N1(final J0 j10) {
            if (!Objects.equals(j10.c(), j0())) {
                throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + j10.c() + ", Expected: " + j0() + "]");
            }
            String str = "Sending VideoRecordEvent " + j10.getClass().getSimpleName();
            if (j10 instanceof J0.a) {
                J0.a aVar = (J0.a) j10;
                if (aVar.m()) {
                    str = str + String.format(" [error: %s]", J0.a.i(aVar.k()));
                }
            }
            C3236g0.a("Recorder", str);
            M1(j10);
            if (e0() == null || i0() == null) {
                return;
            }
            try {
                e0().execute(new Runnable() { // from class: U.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9204q.w1(j10);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.d("Recorder", "The callback executor is invalid.", e10);
            }
        }

        void S(Uri uri) {
            if (this.f9154u.get()) {
                T(this.f9157x.getAndSet(null), uri);
            }
        }

        boolean T0() {
            return this.f9158y.get();
        }

        abstract boolean V0();

        @Override // java.lang.AutoCloseable
        public void close() {
            S(Uri.EMPTY);
        }

        abstract Executor e0();

        protected void finalize() throws Throwable {
            try {
                this.f9153q.d();
                p340w0.a<Uri> andSet = this.f9157x.getAndSet(null);
                if (andSet != null) {
                    T(andSet, Uri.EMPTY);
                }
            } finally {
                super.finalize();
            }
        }

        abstract p340w0.a<J0> i0();

        abstract AbstractC1126u j0();

        abstract long m0();

        d1<Boolean> v0() {
            return this.f9159z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void u1(Uri uri) {
        }
    }
}
