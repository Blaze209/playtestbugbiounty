package p020b0;

import A.J0;
import A.j1;
import F.n;
import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import androidx.concurrent.futures.c;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.common.util.concurrent.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p354x.C3236g0;

/* JADX INFO: compiled from: EncoderImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class H implements InterfaceC1722l {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Range<Long> f21535E = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Future<?> f21539D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f21540a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f21542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediaFormat f21543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final MediaCodec f21544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final InterfaceC1722l.b f21545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f0 f21546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Executor f21547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q<Void> f21548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f21549j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final j1 f21555p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    d f21559t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f21541b = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Queue<Integer> f21550k = new ArrayDeque();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Queue<androidx.concurrent.futures.c.a<h0>> f21551l = new ArrayDeque();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<h0> f21552m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Set<C1721k> f21553n = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Deque<Range<Long>> f21554o = new ArrayDeque();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final o0 f21556q = new n0();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    InterfaceC1723m f21557r = InterfaceC1723m.f21703a;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Executor f21558s = E.c.b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Range<Long> f21560u = f21535E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f21561v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f21562w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Long f21563x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Future<?> f21564y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f21565z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f21536A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f21537B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f21538C = false;

    /* JADX INFO: compiled from: EncoderImpl.java */
    private static class b {
        static Surface a() {
            return MediaCodec.createPersistentInputSurface();
        }

        static void b(MediaCodec mediaCodec, Surface surface) {
            mediaCodec.setInputSurface(surface);
        }
    }

    /* JADX INFO: compiled from: EncoderImpl.java */
    class c implements InterfaceC1722l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<J0.a<? super W.c.a>, Executor> f21568a = new LinkedHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private W.c.a f21569b = W.c.a.INACTIVE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<q<h0>> f21570c = new ArrayList();

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void q(q<h0> qVar) {
            if (qVar.cancel(true)) {
                return;
            }
            p340w0.f.i(qVar.isDone());
            try {
                qVar.get().cancel();
            } catch (InterruptedException | CancellationException | ExecutionException e10) {
                C3236g0.l(H.this.f21540a, "Unable to cancel the input buffer: " + e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(q qVar) {
            this.f21570c.remove(qVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(androidx.concurrent.futures.c.a aVar) {
            W.c.a aVar2 = this.f21569b;
            if (aVar2 == W.c.a.ACTIVE) {
                final q<h0> qVarC = H.this.C();
                n.C(qVarC, aVar);
                aVar.a(new Runnable() { // from class: b0.Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21617q.q(qVarC);
                    }
                }, E.c.b());
                this.f21570c.add(qVarC);
                qVarC.d(new Runnable() { // from class: b0.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21619q.r(qVarC);
                    }
                }, H.this.f21547h);
                return;
            }
            if (aVar2 == W.c.a.INACTIVE) {
                aVar.f(new IllegalStateException("BufferProvider is not active."));
                return;
            }
            aVar.f(new IllegalStateException("Unknown state: " + this.f21569b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object t(final androidx.concurrent.futures.c.a aVar) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.O
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21613q.s(aVar);
                }
            });
            return "acquireBuffer";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(final J0.a aVar, Executor executor) {
            this.f21568a.put((J0.a) p340w0.f.g(aVar), (Executor) p340w0.f.g(executor));
            final W.c.a aVar2 = this.f21569b;
            executor.execute(new Runnable() { // from class: b0.P
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a(aVar2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(androidx.concurrent.futures.c.a aVar) {
            aVar.c(this.f21569b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object x(final androidx.concurrent.futures.c.a aVar) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.M
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21609q.w(aVar);
                }
            });
            return "fetchData";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(J0.a aVar) {
            this.f21568a.remove(p340w0.f.g(aVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void z(Map.Entry entry, W.c.a aVar) {
            ((J0.a) entry.getKey()).a(aVar);
        }

        void A(boolean z10) {
            final W.c.a aVar = z10 ? W.c.a.ACTIVE : W.c.a.INACTIVE;
            if (this.f21569b == aVar) {
                return;
            }
            this.f21569b = aVar;
            if (aVar == W.c.a.INACTIVE) {
                Iterator<q<h0>> it = this.f21570c.iterator();
                while (it.hasNext()) {
                    it.next().cancel(true);
                }
                this.f21570c.clear();
            }
            for (final Map.Entry<J0.a<? super W.c.a>, Executor> entry : this.f21568a.entrySet()) {
                try {
                    entry.getValue().execute(new Runnable() { // from class: b0.J
                        @Override // java.lang.Runnable
                        public final void run() {
                            H.c.z(entry, aVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C3236g0.d(H.this.f21540a, "Unable to post to the supplied executor.", e10);
                }
            }
        }

        @Override // A.J0
        public void a(final J0.a<? super W.c.a> aVar) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.N
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21611q.y(aVar);
                }
            });
        }

        @Override // W.c
        public q<h0> b() {
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: b0.L
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f21608a.t(aVar);
                }
            });
        }

        @Override // A.J0
        public void c(final Executor executor, final J0.a<? super W.c.a> aVar) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.K
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21605q.v(aVar, executor);
                }
            });
        }

        @Override // A.J0
        public q<W.c.a> e() {
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: b0.I
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f21602a.x(aVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: EncoderImpl.java */
    enum d {
        CONFIGURED,
        STARTED,
        PAUSED,
        STOPPING,
        PENDING_START,
        PENDING_START_PAUSED,
        PENDING_RELEASE,
        ERROR,
        RELEASED
    }

    /* JADX INFO: compiled from: EncoderImpl.java */
    class f implements InterfaceC1722l.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Surface f21597b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC1722l.c.a f21599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Executor f21600e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f21596a = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<Surface> f21598c = new HashSet();

        f() {
        }

        private void c(Executor executor, final InterfaceC1722l.c.a aVar, final Surface surface) {
            try {
                executor.execute(new Runnable() { // from class: b0.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.a(surface);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.d(H.this.f21540a, "Unable to post to the supplied executor.", e10);
            }
        }

        @Override // p020b0.InterfaceC1722l.c
        public void d(Executor executor, InterfaceC1722l.c.a aVar) {
            Surface surface;
            synchronized (this.f21596a) {
                this.f21599d = (InterfaceC1722l.c.a) p340w0.f.g(aVar);
                this.f21600e = (Executor) p340w0.f.g(executor);
                surface = this.f21597b;
            }
            if (surface != null) {
                c(executor, aVar, surface);
            }
        }

        void e() {
            Surface surface;
            HashSet hashSet;
            synchronized (this.f21596a) {
                surface = this.f21597b;
                this.f21597b = null;
                hashSet = new HashSet(this.f21598c);
                this.f21598c.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }

        @SuppressLint({"NewApi"})
        void f() {
            Surface surfaceCreateInputSurface;
            InterfaceC1722l.c.a aVar;
            Executor executor;
            EncoderNotUsePersistentInputSurfaceQuirk encoderNotUsePersistentInputSurfaceQuirk = (EncoderNotUsePersistentInputSurfaceQuirk) androidx.camera.video.internal.compat.quirk.a.b(EncoderNotUsePersistentInputSurfaceQuirk.class);
            synchronized (this.f21596a) {
                try {
                    if (encoderNotUsePersistentInputSurfaceQuirk == null) {
                        if (this.f21597b == null) {
                            surfaceCreateInputSurface = b.a();
                            this.f21597b = surfaceCreateInputSurface;
                        } else {
                            surfaceCreateInputSurface = null;
                        }
                        b.b(H.this.f21544e, this.f21597b);
                    } else {
                        Surface surface = this.f21597b;
                        if (surface != null) {
                            this.f21598c.add(surface);
                        }
                        surfaceCreateInputSurface = H.this.f21544e.createInputSurface();
                        this.f21597b = surfaceCreateInputSurface;
                    }
                    aVar = this.f21599d;
                    executor = this.f21600e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (surfaceCreateInputSurface == null || aVar == null || executor == null) {
                return;
            }
            c(executor, aVar, surfaceCreateInputSurface);
        }
    }

    public H(Executor executor, InterfaceC1724n interfaceC1724n) throws k0 {
        p340w0.f.g(executor);
        p340w0.f.g(interfaceC1724n);
        MediaCodec mediaCodecA = p036c0.a.a(interfaceC1724n);
        this.f21544e = mediaCodecA;
        MediaCodecInfo codecInfo = mediaCodecA.getCodecInfo();
        this.f21547h = E.c.g(executor);
        MediaFormat mediaFormatA = interfaceC1724n.a();
        this.f21543d = mediaFormatA;
        j1 j1VarB = interfaceC1724n.b();
        this.f21555p = j1VarB;
        if (interfaceC1724n instanceof AbstractC1711a) {
            this.f21540a = "AudioEncoder";
            this.f21542c = false;
            this.f21545f = new c();
            this.f21546g = new C1712b(codecInfo, interfaceC1724n.c());
        } else {
            if (!(interfaceC1724n instanceof p0)) {
                throw new k0("Unknown encoder config type");
            }
            this.f21540a = "VideoEncoder";
            this.f21542c = true;
            this.f21545f = new f();
            t0 t0Var = new t0(codecInfo, interfaceC1724n.c());
            E(t0Var, mediaFormatA);
            this.f21546g = t0Var;
        }
        C3236g0.a(this.f21540a, "mInputTimebase = " + j1VarB);
        C3236g0.a(this.f21540a, "mMediaFormat = " + mediaFormatA);
        try {
            i0();
            final AtomicReference atomicReference = new AtomicReference();
            this.f21548i = n.B(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: b0.B
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return H.T(atomicReference, aVar);
                }
            }));
            this.f21549j = (androidx.concurrent.futures.c.a) p340w0.f.g((androidx.concurrent.futures.c.a) atomicReference.get());
            k0(d.CONFIGURED);
        } catch (MediaCodec.CodecException e10) {
            throw new k0(e10);
        }
    }

    private void D() {
        if (androidx.camera.video.internal.compat.quirk.a.b(SignalEosOutputBufferNotComeQuirk.class) != null) {
            final e eVar = this.f21565z;
            final Executor executor = this.f21547h;
            Future<?> future = this.f21539D;
            if (future != null) {
                future.cancel(false);
            }
            this.f21539D = E.c.e().schedule(new Runnable() { // from class: b0.v
                @Override // java.lang.Runnable
                public final void run() {
                    H.Q(executor, eVar);
                }
            }, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    private void E(r0 r0Var, MediaFormat mediaFormat) {
        p340w0.f.i(this.f21542c);
        if (mediaFormat.containsKey("bitrate")) {
            int integer = mediaFormat.getInteger("bitrate");
            int iIntValue = ((Integer) r0Var.c().clamp(Integer.valueOf(integer))).intValue();
            if (integer != iIntValue) {
                mediaFormat.setInteger("bitrate", iIntValue);
                C3236g0.a(this.f21540a, "updated bitrate from " + integer + " to " + iIntValue);
            }
        }
    }

    static boolean K(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 4) != 0;
    }

    private boolean L() {
        return androidx.camera.video.internal.compat.quirk.a.b(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class) != null;
    }

    static boolean N(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object O(AtomicReference atomicReference, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return "acquireInputBuffer";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(androidx.concurrent.futures.c.a aVar) {
        this.f21551l.remove(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(Executor executor, final e eVar) {
        Objects.requireNonNull(eVar);
        executor.execute(new Runnable() { // from class: b0.p
            @Override // java.lang.Runnable
            public final void run() {
                eVar.t();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(j0 j0Var) {
        this.f21552m.remove(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object T(AtomicReference atomicReference, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return "mReleasedFuture";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U(InterfaceC1723m interfaceC1723m, int i10, String str, Throwable th) {
        interfaceC1723m.d(new C1718h(i10, str, th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(long j10) {
        switch (this.f21559t.ordinal()) {
            case 0:
            case 2:
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return;
            case 1:
                C3236g0.a(this.f21540a, "Pause on " + W.d.c(j10));
                this.f21554o.addLast(Range.create(Long.valueOf(j10), Long.MAX_VALUE));
                k0(d.PAUSED);
                return;
            case 4:
                k0(d.PENDING_START_PAUSED);
                return;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + this.f21559t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() {
        switch (this.f21559t.ordinal()) {
            case 0:
            case 1:
            case 2:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                g0();
                return;
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                k0(d.PENDING_RELEASE);
                return;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return;
            default:
                throw new IllegalStateException("Unknown state: " + this.f21559t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X() {
        int iOrdinal = this.f21559t.ordinal();
        if (iOrdinal == 1) {
            h0();
        } else if (iOrdinal == 6 || iOrdinal == 8) {
            throw new IllegalStateException("Encoder is released");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y() {
        this.f21537B = true;
        if (this.f21536A) {
            this.f21544e.stop();
            i0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(long j10) {
        switch (this.f21559t.ordinal()) {
            case 0:
                this.f21563x = null;
                C3236g0.a(this.f21540a, "Start on " + W.d.c(j10));
                try {
                    if (this.f21536A) {
                        i0();
                    }
                    this.f21560u = Range.create(Long.valueOf(j10), Long.MAX_VALUE);
                    this.f21544e.start();
                    InterfaceC1722l.b bVar = this.f21545f;
                    if (bVar instanceof c) {
                        ((c) bVar).A(true);
                    }
                    k0(d.STARTED);
                    return;
                } catch (MediaCodec.CodecException e10) {
                    I(e10);
                    return;
                }
            case 1:
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return;
            case 2:
                this.f21563x = null;
                Range<Long> rangeRemoveLast = this.f21554o.removeLast();
                p340w0.f.j(rangeRemoveLast != null && ((Long) rangeRemoveLast.getUpper()).longValue() == Long.MAX_VALUE, "There should be a \"pause\" before \"resume\"");
                Long l10 = (Long) rangeRemoveLast.getLower();
                long jLongValue = l10.longValue();
                this.f21554o.addLast(Range.create(l10, Long.valueOf(j10)));
                C3236g0.a(this.f21540a, "Resume on " + W.d.c(j10) + "\nPaused duration = " + W.d.c(j10 - jLongValue));
                if ((this.f21542c || androidx.camera.video.internal.compat.quirk.a.b(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!this.f21542c || androidx.camera.video.internal.compat.quirk.a.b(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null)) {
                    j0(false);
                    InterfaceC1722l.b bVar2 = this.f21545f;
                    if (bVar2 instanceof c) {
                        ((c) bVar2).A(true);
                    }
                }
                if (this.f21542c) {
                    h0();
                }
                k0(d.STARTED);
                return;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                k0(d.PENDING_START);
                return;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + this.f21559t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() {
        if (this.f21562w) {
            C3236g0.l(this.f21540a, "The data didn't reach the expected timestamp before timeout, stop the codec.");
            this.f21563x = null;
            l0();
            this.f21562w = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() {
        this.f21547h.execute(new Runnable() { // from class: b0.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f21714q.a0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(long j10, long j11) {
        switch (this.f21559t.ordinal()) {
            case 0:
            case 3:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return;
            case 1:
            case 2:
                d dVar = this.f21559t;
                k0(d.STOPPING);
                Long l10 = (Long) this.f21560u.getLower();
                long jLongValue = l10.longValue();
                if (jLongValue == Long.MAX_VALUE) {
                    throw new AssertionError("There should be a \"start\" before \"stop\"");
                }
                if (j10 == -1) {
                    j10 = j11;
                } else if (j10 < jLongValue) {
                    C3236g0.l(this.f21540a, "The expected stop time is less than the start time. Use current time as stop time.");
                    j10 = j11;
                }
                if (j10 < jLongValue) {
                    throw new AssertionError("The start time should be before the stop time.");
                }
                this.f21560u = Range.create(l10, Long.valueOf(j10));
                C3236g0.a(this.f21540a, "Stop on " + W.d.c(j10));
                if (dVar == d.PAUSED && this.f21563x != null) {
                    l0();
                    return;
                } else {
                    this.f21562w = true;
                    this.f21564y = E.c.e().schedule(new Runnable() { // from class: b0.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f21713q.b0();
                        }
                    }, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                k0(d.CONFIGURED);
                return;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + this.f21559t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(List list, Runnable runnable) {
        if (this.f21559t != d.ERROR) {
            if (!list.isEmpty()) {
                C3236g0.a(this.f21540a, "encoded data and input buffers are returned");
            }
            if (!(this.f21545f instanceof f) || this.f21537B || L()) {
                this.f21544e.stop();
            } else {
                this.f21544e.flush();
                this.f21536A = true;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        J();
    }

    private void g0() {
        if (this.f21536A) {
            this.f21544e.stop();
            this.f21536A = false;
        }
        this.f21544e.release();
        InterfaceC1722l.b bVar = this.f21545f;
        if (bVar instanceof f) {
            ((f) bVar).e();
        }
        k0(d.RELEASED);
        this.f21549j.c(null);
    }

    private void i0() {
        this.f21560u = f21535E;
        this.f21561v = 0L;
        this.f21554o.clear();
        this.f21550k.clear();
        Iterator<androidx.concurrent.futures.c.a<h0>> it = this.f21551l.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        this.f21551l.clear();
        this.f21544e.reset();
        this.f21536A = false;
        this.f21537B = false;
        this.f21538C = false;
        this.f21562w = false;
        Future<?> future = this.f21564y;
        if (future != null) {
            future.cancel(true);
            this.f21564y = null;
        }
        Future<?> future2 = this.f21539D;
        if (future2 != null) {
            future2.cancel(false);
            this.f21539D = null;
        }
        e eVar = this.f21565z;
        if (eVar != null) {
            eVar.x();
        }
        e eVar2 = new e();
        this.f21565z = eVar2;
        this.f21544e.setCallback(eVar2);
        this.f21544e.configure(this.f21543d, (Surface) null, (MediaCrypto) null, 1);
        InterfaceC1722l.b bVar = this.f21545f;
        if (bVar instanceof f) {
            ((f) bVar).f();
        }
    }

    private void k0(d dVar) {
        if (this.f21559t == dVar) {
            return;
        }
        C3236g0.a(this.f21540a, "Transitioning encoder internal state: " + this.f21559t + " --> " + dVar);
        this.f21559t = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        n.j(C(), new a(), this.f21547h);
    }

    q<h0> C() {
        switch (this.f21559t.ordinal()) {
            case 0:
                return n.n(new IllegalStateException("Encoder is not started yet."));
            case 1:
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                final AtomicReference atomicReference = new AtomicReference();
                q<h0> qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: b0.w
                    @Override // androidx.concurrent.futures.c.InterfaceC0194c
                    public final Object a(c.a aVar) {
                        return H.O(atomicReference, aVar);
                    }
                });
                final androidx.concurrent.futures.c.a<h0> aVar = (androidx.concurrent.futures.c.a) p340w0.f.g((androidx.concurrent.futures.c.a) atomicReference.get());
                this.f21551l.offer(aVar);
                aVar.a(new Runnable() { // from class: b0.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21721q.P(aVar);
                    }
                }, this.f21547h);
                e0();
                return qVarA;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return n.n(new IllegalStateException("Encoder is in error state."));
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return n.n(new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: " + this.f21559t);
        }
    }

    long F() {
        return this.f21556q.a();
    }

    long G(MediaCodec.BufferInfo bufferInfo) {
        long j10 = this.f21561v;
        return j10 > 0 ? bufferInfo.presentationTimeUs - j10 : bufferInfo.presentationTimeUs;
    }

    void H(final int i10, final String str, final Throwable th) {
        switch (this.f21559t.ordinal()) {
            case 0:
                R(i10, str, th);
                i0();
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                k0(d.ERROR);
                o0(new Runnable() { // from class: b0.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21520q.R(i10, str, th);
                    }
                });
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                C3236g0.m(this.f21540a, "Get more than one error: " + str + "(" + i10 + ")", th);
                break;
        }
    }

    void I(MediaCodec.CodecException codecException) {
        H(1, codecException.getMessage(), codecException);
    }

    void J() {
        d dVar = this.f21559t;
        if (dVar == d.PENDING_RELEASE) {
            g0();
            return;
        }
        if (!this.f21536A) {
            i0();
        }
        k0(d.CONFIGURED);
        if (dVar == d.PENDING_START || dVar == d.PENDING_START_PAUSED) {
            start();
            if (dVar == d.PENDING_START_PAUSED) {
                a();
            }
        }
    }

    boolean M(long j10) {
        for (Range<Long> range : this.f21554o) {
            if (range.contains(Long.valueOf(j10))) {
                return true;
            }
            if (j10 < ((Long) range.getLower()).longValue()) {
                break;
            }
        }
        return false;
    }

    @Override // p020b0.InterfaceC1722l
    public void a() {
        final long jF = F();
        this.f21547h.execute(new Runnable() { // from class: b0.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f21723q.V(jF);
            }
        });
    }

    @Override // p020b0.InterfaceC1722l
    public void b(final long j10) {
        final long jF = F();
        this.f21547h.execute(new Runnable() { // from class: b0.G
            @Override // java.lang.Runnable
            public final void run() {
                this.f21532q.c0(j10, jF);
            }
        });
    }

    @Override // p020b0.InterfaceC1722l
    public InterfaceC1722l.b c() {
        return this.f21545f;
    }

    @Override // p020b0.InterfaceC1722l
    public void d(InterfaceC1723m interfaceC1723m, Executor executor) {
        synchronized (this.f21541b) {
            this.f21557r = interfaceC1723m;
            this.f21558s = executor;
        }
    }

    @Override // p020b0.InterfaceC1722l
    public f0 e() {
        return this.f21546g;
    }

    void e0() {
        while (!this.f21551l.isEmpty() && !this.f21550k.isEmpty()) {
            androidx.concurrent.futures.c.a aVarPoll = this.f21551l.poll();
            Objects.requireNonNull(aVarPoll);
            Integer numPoll = this.f21550k.poll();
            Objects.requireNonNull(numPoll);
            try {
                final j0 j0Var = new j0(this.f21544e, numPoll.intValue());
                if (aVarPoll.c(j0Var)) {
                    this.f21552m.add(j0Var);
                    j0Var.a().d(new Runnable() { // from class: b0.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f21706q.S(j0Var);
                        }
                    }, this.f21547h);
                } else {
                    j0Var.cancel();
                }
            } catch (MediaCodec.CodecException e10) {
                I(e10);
                return;
            }
        }
    }

    @Override // p020b0.InterfaceC1722l
    public q<Void> f() {
        return this.f21548i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void R(final int i10, final String str, final Throwable th) {
        final InterfaceC1723m interfaceC1723m;
        Executor executor;
        synchronized (this.f21541b) {
            interfaceC1723m = this.f21557r;
            executor = this.f21558s;
        }
        try {
            executor.execute(new Runnable() { // from class: b0.D
                @Override // java.lang.Runnable
                public final void run() {
                    H.U(interfaceC1723m, i10, str, th);
                }
            });
        } catch (RejectedExecutionException e10) {
            C3236g0.d(this.f21540a, "Unable to post to the supplied executor.", e10);
        }
    }

    @Override // p020b0.InterfaceC1722l
    public void g() {
        this.f21547h.execute(new Runnable() { // from class: b0.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f21717q.X();
            }
        });
    }

    @Override // p020b0.InterfaceC1722l
    public int h() {
        if (this.f21543d.containsKey("bitrate")) {
            return this.f21543d.getInteger("bitrate");
        }
        return 0;
    }

    void h0() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.f21544e.setParameters(bundle);
    }

    void j0(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", z10 ? 1 : 0);
        this.f21544e.setParameters(bundle);
    }

    void l0() {
        C3236g0.a(this.f21540a, "signalCodecStop");
        InterfaceC1722l.b bVar = this.f21545f;
        if (bVar instanceof c) {
            ((c) bVar).A(false);
            ArrayList arrayList = new ArrayList();
            Iterator<h0> it = this.f21552m.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
            n.F(arrayList).d(new Runnable() { // from class: b0.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21712q.m0();
                }
            }, this.f21547h);
            return;
        }
        if (bVar instanceof f) {
            try {
                D();
                this.f21544e.signalEndOfInputStream();
                this.f21538C = true;
            } catch (MediaCodec.CodecException e10) {
                I(e10);
            }
        }
    }

    public void n0() {
        this.f21547h.execute(new Runnable() { // from class: b0.E
            @Override // java.lang.Runnable
            public final void run() {
                this.f21528q.Y();
            }
        });
    }

    void o0(final Runnable runnable) {
        C3236g0.a(this.f21540a, "stopMediaCodec");
        final ArrayList arrayList = new ArrayList();
        Iterator<C1721k> it = this.f21553n.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        Iterator<h0> it2 = this.f21552m.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().a());
        }
        if (!arrayList.isEmpty()) {
            C3236g0.a(this.f21540a, "Waiting for resources to return. encoded data = " + this.f21553n.size() + ", input buffers = " + this.f21552m.size());
        }
        n.F(arrayList).d(new Runnable() { // from class: b0.F
            @Override // java.lang.Runnable
            public final void run() {
                this.f21529q.d0(arrayList, runnable);
            }
        }, this.f21547h);
    }

    void p0(long j10) {
        while (!this.f21554o.isEmpty()) {
            Range<Long> first = this.f21554o.getFirst();
            if (j10 <= ((Long) first.getUpper()).longValue()) {
                return;
            }
            this.f21554o.removeFirst();
            this.f21561v += ((Long) first.getUpper()).longValue() - ((Long) first.getLower()).longValue();
            C3236g0.a(this.f21540a, "Total paused duration = " + W.d.c(this.f21561v));
        }
    }

    @Override // p020b0.InterfaceC1722l
    public void release() {
        this.f21547h.execute(new Runnable() { // from class: b0.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f21725q.W();
            }
        });
    }

    @Override // p020b0.InterfaceC1722l
    public void start() {
        final long jF = F();
        this.f21547h.execute(new Runnable() { // from class: b0.A
            @Override // java.lang.Runnable
            public final void run() {
                this.f21517q.Z(jF);
            }
        });
    }

    /* JADX INFO: compiled from: EncoderImpl.java */
    class a implements F.c<h0> {
        a() {
        }

        @Override // F.c
        public void a(Throwable th) {
            H.this.H(0, "Unable to acquire InputBuffer.", th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(h0 h0Var) {
            h0Var.e(H.this.F());
            h0Var.b(true);
            h0Var.c();
            n.j(h0Var.a(), new C0270a(), H.this.f21547h);
        }

        /* JADX INFO: renamed from: b0.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EncoderImpl.java */
        class C0270a implements F.c<Void> {
            C0270a() {
            }

            @Override // F.c
            public void a(Throwable th) {
                if (th instanceof MediaCodec.CodecException) {
                    H.this.I((MediaCodec.CodecException) th);
                } else {
                    H.this.H(0, th.getMessage(), th);
                }
            }

            @Override // F.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r10) {
            }
        }
    }

    /* JADX INFO: compiled from: EncoderImpl.java */
    class e extends MediaCodec.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p052d0.f f21582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f21584c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21585d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f21586e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f21587f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f21588g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f21589h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f21590i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f21591j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f21592k;

        /* JADX INFO: compiled from: EncoderImpl.java */
        class a implements F.c<Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C1721k f21594a;

            a(C1721k c1721k) {
                this.f21594a = c1721k;
            }

            @Override // F.c
            public void a(Throwable th) {
                H.this.f21553n.remove(this.f21594a);
                if (th instanceof MediaCodec.CodecException) {
                    H.this.I((MediaCodec.CodecException) th);
                } else {
                    H.this.H(0, th.getMessage(), th);
                }
            }

            @Override // F.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r10) {
                H.this.f21553n.remove(this.f21594a);
            }
        }

        e() {
            this.f21583b = true;
            boolean z10 = H.this.f21542c;
            this.f21592k = z10;
            if (z10) {
                this.f21582a = new p052d0.f(H.this.f21556q, H.this.f21555p, (CameraUseInconsistentTimebaseQuirk) androidx.camera.video.internal.compat.quirk.a.b(CameraUseInconsistentTimebaseQuirk.class));
            } else {
                this.f21582a = null;
            }
            CodecStuckOnFlushQuirk codecStuckOnFlushQuirk = (CodecStuckOnFlushQuirk) androidx.camera.video.internal.compat.quirk.a.b(CodecStuckOnFlushQuirk.class);
            if (codecStuckOnFlushQuirk == null || !codecStuckOnFlushQuirk.h(H.this.f21543d.getString("mime"))) {
                return;
            }
            this.f21583b = false;
        }

        private boolean i(MediaCodec.BufferInfo bufferInfo) {
            if (this.f21586e) {
                C3236g0.a(H.this.f21540a, "Drop buffer by already reach end of stream.");
                return false;
            }
            if (bufferInfo.size <= 0) {
                C3236g0.a(H.this.f21540a, "Drop buffer by invalid buffer size.");
                return false;
            }
            if ((bufferInfo.flags & 2) != 0) {
                C3236g0.a(H.this.f21540a, "Drop buffer by codec config.");
                return false;
            }
            p052d0.f fVar = this.f21582a;
            if (fVar != null) {
                bufferInfo.presentationTimeUs = fVar.b(bufferInfo.presentationTimeUs);
            }
            long j10 = bufferInfo.presentationTimeUs;
            if (j10 <= this.f21587f) {
                C3236g0.a(H.this.f21540a, "Drop buffer by out of order buffer from MediaCodec.");
                return false;
            }
            this.f21587f = j10;
            if (!H.this.f21560u.contains(Long.valueOf(j10))) {
                C3236g0.a(H.this.f21540a, "Drop buffer by not in start-stop range.");
                H h10 = H.this;
                if (h10.f21562w && bufferInfo.presentationTimeUs >= ((Long) h10.f21560u.getUpper()).longValue()) {
                    Future<?> future = H.this.f21564y;
                    if (future != null) {
                        future.cancel(true);
                    }
                    H.this.f21563x = Long.valueOf(bufferInfo.presentationTimeUs);
                    H.this.l0();
                    H.this.f21562w = false;
                }
                return false;
            }
            if (y(bufferInfo)) {
                C3236g0.a(H.this.f21540a, "Drop buffer by pause.");
                return false;
            }
            if (H.this.G(bufferInfo) <= this.f21588g) {
                C3236g0.a(H.this.f21540a, "Drop buffer by adjusted time is less than the last sent time.");
                if (H.this.f21542c && H.N(bufferInfo)) {
                    this.f21590i = true;
                }
                return false;
            }
            if (!this.f21585d && !this.f21590i && H.this.f21542c) {
                this.f21590i = true;
            }
            if (this.f21590i) {
                if (!H.N(bufferInfo)) {
                    C3236g0.a(H.this.f21540a, "Drop buffer by not a key frame.");
                    H.this.h0();
                    return false;
                }
                this.f21590i = false;
            }
            return true;
        }

        private boolean j(MediaCodec.BufferInfo bufferInfo) {
            return (H.K(bufferInfo) && !w()) || (this.f21583b && k(bufferInfo));
        }

        private boolean k(MediaCodec.BufferInfo bufferInfo) {
            H h10 = H.this;
            return h10.f21538C && bufferInfo.presentationTimeUs > ((Long) h10.f21560u.getUpper()).longValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(MediaCodec.CodecException codecException) {
            switch (H.this.f21559t.ordinal()) {
                case 0:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    H.this.I(codecException);
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + H.this.f21559t);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(int i10) {
            if (this.f21591j) {
                C3236g0.l(H.this.f21540a, "Receives input frame after codec is reset.");
                return;
            }
            switch (H.this.f21559t.ordinal()) {
                case 0:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    H.this.f21550k.offer(Integer.valueOf(i10));
                    H.this.e0();
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + H.this.f21559t);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i10) {
            final InterfaceC1723m interfaceC1723m;
            Executor executor;
            if (this.f21591j) {
                C3236g0.l(H.this.f21540a, "Receives frame after codec is reset.");
                return;
            }
            switch (H.this.f21559t.ordinal()) {
                case 0:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    synchronized (H.this.f21541b) {
                        H h10 = H.this;
                        interfaceC1723m = h10.f21557r;
                        executor = h10.f21558s;
                        break;
                    }
                    if (!this.f21584c) {
                        this.f21584c = true;
                        try {
                            Objects.requireNonNull(interfaceC1723m);
                            executor.execute(new Runnable() { // from class: b0.Y
                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC1723m.a();
                                }
                            });
                        } catch (RejectedExecutionException e10) {
                            C3236g0.d(H.this.f21540a, "Unable to post to the supplied executor.", e10);
                        }
                        break;
                    }
                    if (!i(bufferInfo)) {
                        try {
                            H.this.f21544e.releaseOutputBuffer(i10, false);
                        } catch (MediaCodec.CodecException e11) {
                            H.this.I(e11);
                            return;
                        }
                        break;
                    } else {
                        if (!this.f21585d) {
                            this.f21585d = true;
                            C3236g0.a(H.this.f21540a, "data timestampUs = " + bufferInfo.presentationTimeUs + ", data timebase = " + H.this.f21555p + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
                        }
                        MediaCodec.BufferInfo bufferInfoU = u(bufferInfo);
                        this.f21588g = bufferInfoU.presentationTimeUs;
                        try {
                            v(new C1721k(mediaCodec, i10, bufferInfoU), interfaceC1723m, executor);
                        } catch (MediaCodec.CodecException e12) {
                            H.this.I(e12);
                            return;
                        }
                        break;
                    }
                    if (!this.f21586e && j(bufferInfo)) {
                        t();
                    }
                    if (this.f21592k) {
                        this.f21592k = false;
                        return;
                    }
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + H.this.f21559t);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void p(InterfaceC1723m interfaceC1723m, final MediaFormat mediaFormat) {
            interfaceC1723m.e(new l0() { // from class: b0.c0
                @Override // p020b0.l0
                public final MediaFormat a() {
                    return H.e.o(mediaFormat);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(final MediaFormat mediaFormat) {
            final InterfaceC1723m interfaceC1723m;
            Executor executor;
            if (this.f21591j) {
                C3236g0.l(H.this.f21540a, "Receives onOutputFormatChanged after codec is reset.");
                return;
            }
            switch (H.this.f21559t.ordinal()) {
                case 0:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    synchronized (H.this.f21541b) {
                        H h10 = H.this;
                        interfaceC1723m = h10.f21557r;
                        executor = h10.f21558s;
                        break;
                    }
                    try {
                        executor.execute(new Runnable() { // from class: b0.Z
                            @Override // java.lang.Runnable
                            public final void run() {
                                H.e.p(interfaceC1723m, mediaFormat);
                            }
                        });
                        return;
                    } catch (RejectedExecutionException e10) {
                        C3236g0.d(H.this.f21540a, "Unable to post to the supplied executor.", e10);
                        return;
                    }
                default:
                    throw new IllegalStateException("Unknown state: " + H.this.f21559t);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Executor executor, final InterfaceC1723m interfaceC1723m) {
            if (H.this.f21559t == d.ERROR) {
                return;
            }
            try {
                Objects.requireNonNull(interfaceC1723m);
                executor.execute(new Runnable() { // from class: b0.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1723m.b();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.d(H.this.f21540a, "Unable to post to the supplied executor.", e10);
            }
        }

        private MediaCodec.BufferInfo u(MediaCodec.BufferInfo bufferInfo) {
            long jG = H.this.G(bufferInfo);
            if (bufferInfo.presentationTimeUs == jG) {
                return bufferInfo;
            }
            p340w0.f.i(jG > this.f21588g);
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, jG, bufferInfo.flags);
            return bufferInfo2;
        }

        private void v(final C1721k c1721k, final InterfaceC1723m interfaceC1723m, Executor executor) {
            H.this.f21553n.add(c1721k);
            n.j(c1721k.c(), new a(c1721k), H.this.f21547h);
            try {
                executor.execute(new Runnable() { // from class: b0.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1723m.c(c1721k);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.d(H.this.f21540a, "Unable to post to the supplied executor.", e10);
                c1721k.close();
            }
        }

        private boolean w() {
            return this.f21592k && androidx.camera.video.internal.compat.quirk.a.b(PrematureEndOfStreamVideoQuirk.class) != null;
        }

        private boolean y(MediaCodec.BufferInfo bufferInfo) {
            Executor executor;
            final InterfaceC1723m interfaceC1723m;
            H.this.p0(bufferInfo.presentationTimeUs);
            boolean zM = H.this.M(bufferInfo.presentationTimeUs);
            boolean z10 = this.f21589h;
            if (!z10 && zM) {
                C3236g0.a(H.this.f21540a, "Switch to pause state");
                this.f21589h = true;
                synchronized (H.this.f21541b) {
                    H h10 = H.this;
                    executor = h10.f21558s;
                    interfaceC1723m = h10.f21557r;
                }
                Objects.requireNonNull(interfaceC1723m);
                executor.execute(new Runnable() { // from class: b0.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1723m.f();
                    }
                });
                H h11 = H.this;
                if (h11.f21559t == d.PAUSED && ((h11.f21542c || androidx.camera.video.internal.compat.quirk.a.b(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!H.this.f21542c || androidx.camera.video.internal.compat.quirk.a.b(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null))) {
                    InterfaceC1722l.b bVar = H.this.f21545f;
                    if (bVar instanceof c) {
                        ((c) bVar).A(false);
                    }
                    H.this.j0(true);
                }
                H.this.f21563x = Long.valueOf(bufferInfo.presentationTimeUs);
                H h12 = H.this;
                if (h12.f21562w) {
                    Future<?> future = h12.f21564y;
                    if (future != null) {
                        future.cancel(true);
                    }
                    H.this.l0();
                    H.this.f21562w = false;
                }
            } else if (z10 && !zM) {
                C3236g0.a(H.this.f21540a, "Switch to resume state");
                this.f21589h = false;
                if (H.this.f21542c && !H.N(bufferInfo)) {
                    this.f21590i = true;
                }
            }
            return this.f21589h;
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, final MediaCodec.CodecException codecException) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.W
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21628q.l(codecException);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, final int i10) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21621q.m(i10);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(final MediaCodec mediaCodec, final int i10, final MediaCodec.BufferInfo bufferInfo) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.V
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21624q.n(bufferInfo, mediaCodec, i10);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, final MediaFormat mediaFormat) {
            H.this.f21547h.execute(new Runnable() { // from class: b0.X
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21630q.q(mediaFormat);
                }
            });
        }

        void t() {
            H h10;
            final InterfaceC1723m interfaceC1723m;
            final Executor executor;
            if (this.f21586e) {
                return;
            }
            this.f21586e = true;
            if (H.this.f21539D != null) {
                H.this.f21539D.cancel(false);
                H.this.f21539D = null;
            }
            synchronized (H.this.f21541b) {
                h10 = H.this;
                interfaceC1723m = h10.f21557r;
                executor = h10.f21558s;
            }
            h10.o0(new Runnable() { // from class: b0.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21635q.r(executor, interfaceC1723m);
                }
            });
        }

        void x() {
            this.f21591j = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ MediaFormat o(MediaFormat mediaFormat) {
            return mediaFormat;
        }
    }
}
