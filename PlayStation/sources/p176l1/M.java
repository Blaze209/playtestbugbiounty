package p176l1;

import G1.C0701b;
import G1.C0702c;
import G1.C0714o;
import G1.F;
import G1.H;
import T8.AbstractC1093y;
import T8.e0;
import Z0.C1259c;
import Z0.C1262f;
import Z0.C1276u;
import Z0.I;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.ExoPlayer;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import p037c1.C1774a;
import p037c1.C1781h;
import p037c1.InterfaceC1778e;
import p037c1.S;
import p037c1.r;
import p161k1.B1;

/* JADX INFO: compiled from: DefaultAudioSink.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC2950y {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static boolean f38729n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Object f38730o0 = new Object();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static ExecutorService f38731p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static int f38732q0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private k f38733A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C1259c f38734B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private j f38735C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private j f38736D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Z0.M f38737E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f38738F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ByteBuffer f38739G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f38740H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f38741I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f38742J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f38743K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f38744L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f38745M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f38746N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f38747O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f38748P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f38749Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ByteBuffer f38750R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f38751S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ByteBuffer f38752T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private byte[] f38753U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f38754V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f38755W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f38756X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f38757Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f38758Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f38759a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f38760a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p004a1.c f38761b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f38762b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38763c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private C1262f f38764c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f38765d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C2936j f38766d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Z f38767e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f38768e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1093y<p004a1.b> f38769f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f38770f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC1093y<p004a1.b> f38771g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f38772g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1781h f38773h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f38774h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A f38775i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f38776i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque<j> f38777j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Looper f38778j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f38779k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private long f38780k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38781l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f38782l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f38783m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Handler f38784m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l<InterfaceC2950y.c> f38785n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l<InterfaceC2950y.f> f38786o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f38787p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f38788q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ExoPlayer.a f38789r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private B1 f38790s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private InterfaceC2950y.d f38791t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f38792u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f38793v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p004a1.a f38794w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AudioTrack f38795x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C2931e f38796y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C2935i f38797z;

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class b {
        public static void a(AudioTrack audioTrack, C2936j c2936j) {
            audioTrack.setPreferredDevice(c2936j == null ? null : c2936j.f38920a);
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class c {
        public static void a(AudioTrack audioTrack, B1 b10) {
            LogSessionId logSessionIdA = b10.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdA);
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public interface d {
        C2937k a(C1276u c1276u, C1259c c1259c);
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f38798a = new U.a().h();

        int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f38799a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p004a1.c f38801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f38802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f38803e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f38804f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f38806h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ExoPlayer.a f38807i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C2931e f38800b = C2931e.f38896c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f38805g = e.f38798a;

        public f(Context context) {
            this.f38799a = context;
        }

        public M i() {
            C1774a.h(!this.f38804f);
            this.f38804f = true;
            if (this.f38801c == null) {
                this.f38801c = new h(new p004a1.b[0]);
            }
            if (this.f38806h == null) {
                this.f38806h = new D(this.f38799a);
            }
            return new M(this);
        }

        public f j(boolean z10) {
            this.f38803e = z10;
            return this;
        }

        public f k(boolean z10) {
            this.f38802d = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1276u f38808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f38810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f38811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f38812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f38813f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f38814g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f38815h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final p004a1.a f38816i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f38817j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f38818k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f38819l;

        public g(C1276u c1276u, int i10, int i11, int i12, int i13, int i14, int i15, int i16, p004a1.a aVar, boolean z10, boolean z11, boolean z12) {
            this.f38808a = c1276u;
            this.f38809b = i10;
            this.f38810c = i11;
            this.f38811d = i12;
            this.f38812e = i13;
            this.f38813f = i14;
            this.f38814g = i15;
            this.f38815h = i16;
            this.f38816i = aVar;
            this.f38817j = z10;
            this.f38818k = z11;
            this.f38819l = z12;
        }

        private AudioTrack e(C1259c c1259c, int i10) {
            int i11 = S.f22447a;
            if (i11 >= 29) {
                return g(c1259c, i10);
            }
            return i11 >= 21 ? f(c1259c, i10) : h(c1259c, i10);
        }

        private AudioTrack f(C1259c c1259c, int i10) {
            return new AudioTrack(j(c1259c, this.f38819l), S.Q(this.f38812e, this.f38813f, this.f38814g), this.f38815h, 1, i10);
        }

        private AudioTrack g(C1259c c1259c, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(j(c1259c, this.f38819l)).setAudioFormat(S.Q(this.f38812e, this.f38813f, this.f38814g)).setTransferMode(1).setBufferSizeInBytes(this.f38815h).setSessionId(i10).setOffloadedPlayback(this.f38810c == 1).build();
        }

        private AudioTrack h(C1259c c1259c, int i10) {
            int iU0 = S.u0(c1259c.f12092c);
            return i10 == 0 ? new AudioTrack(iU0, this.f38812e, this.f38813f, this.f38814g, this.f38815h, 1) : new AudioTrack(iU0, this.f38812e, this.f38813f, this.f38814g, this.f38815h, 1, i10);
        }

        private static AudioAttributes j(C1259c c1259c, boolean z10) {
            return z10 ? k() : c1259c.b().f12096a;
        }

        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(C1259c c1259c, int i10) throws InterfaceC2950y.c {
            try {
                AudioTrack audioTrackE = e(c1259c, i10);
                int state = audioTrackE.getState();
                if (state == 1) {
                    return audioTrackE;
                }
                try {
                    audioTrackE.release();
                } catch (Exception unused) {
                }
                throw new InterfaceC2950y.c(state, this.f38812e, this.f38813f, this.f38815h, this.f38808a, m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new InterfaceC2950y.c(0, this.f38812e, this.f38813f, this.f38815h, this.f38808a, m(), e10);
            }
        }

        public InterfaceC2950y.a b() {
            return new InterfaceC2950y.a(this.f38814g, this.f38812e, this.f38813f, this.f38819l, this.f38810c == 1, this.f38815h);
        }

        public boolean c(g gVar) {
            return gVar.f38810c == this.f38810c && gVar.f38814g == this.f38814g && gVar.f38812e == this.f38812e && gVar.f38813f == this.f38813f && gVar.f38811d == this.f38811d && gVar.f38817j == this.f38817j && gVar.f38818k == this.f38818k;
        }

        public g d(int i10) {
            return new g(this.f38808a, this.f38809b, this.f38810c, this.f38811d, this.f38812e, this.f38813f, this.f38814g, i10, this.f38816i, this.f38817j, this.f38818k, this.f38819l);
        }

        public long i(long j10) {
            return S.q1(j10, this.f38812e);
        }

        public long l(long j10) {
            return S.q1(j10, this.f38808a.f12314C);
        }

        public boolean m() {
            return this.f38810c == 1;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public static class h implements p004a1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p004a1.b[] f38820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final X f38821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p004a1.f f38822c;

        public h(p004a1.b... bVarArr) {
            this(bVarArr, new X(), new p004a1.f());
        }

        @Override // p004a1.c
        public Z0.M a(Z0.M m10) {
            this.f38822c.i(m10.f11943a);
            this.f38822c.b(m10.f11944b);
            return m10;
        }

        @Override // p004a1.c
        public long b(long j10) {
            return this.f38822c.c() ? this.f38822c.a(j10) : j10;
        }

        @Override // p004a1.c
        public long c() {
            return this.f38821b.u();
        }

        @Override // p004a1.c
        public boolean d(boolean z10) {
            this.f38821b.D(z10);
            return z10;
        }

        @Override // p004a1.c
        public p004a1.b[] e() {
            return this.f38820a;
        }

        public h(p004a1.b[] bVarArr, X x10, p004a1.f fVar) {
            p004a1.b[] bVarArr2 = new p004a1.b[bVarArr.length + 2];
            this.f38820a = bVarArr2;
            System.arraycopy(bVarArr, 0, bVarArr2, 0, bVarArr.length);
            this.f38821b = x10;
            this.f38822c = fVar;
            bVarArr2[bVarArr.length] = x10;
            bVarArr2[bVarArr.length + 1] = fVar;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public static final class i extends RuntimeException {
        private i(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z0.M f38823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f38824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f38825c;

        private j(Z0.M m10, long j10, long j11) {
            this.f38823a = m10;
            this.f38824b = j10;
            this.f38825c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultAudioSink.java */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f38826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C2935i f38827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioRouting.OnRoutingChangedListener f38828c = new AudioRouting.OnRoutingChangedListener() { // from class: l1.Q
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f38838a.b(audioRouting);
            }
        };

        public k(AudioTrack audioTrack, C2935i c2935i) {
            this.f38826a = audioTrack;
            this.f38827b = c2935i;
            audioTrack.addOnRoutingChangedListener(this.f38828c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            if (this.f38828c == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.f38827b.i(audioRouting.getRoutedDevice());
        }

        public void c() {
            this.f38826a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) C1774a.f(this.f38828c));
            this.f38828c = null;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class l<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f38829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f38830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f38831c;

        public l(long j10) {
            this.f38829a = j10;
        }

        public void a() {
            this.f38830b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void b(T t10) throws T {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f38830b == null) {
                this.f38830b = t10;
                this.f38831c = this.f38829a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f38831c) {
                T t11 = this.f38830b;
                if (t11 != t10) {
                    t11.addSuppressed(t10);
                }
                T t12 = this.f38830b;
                a();
                throw t12;
            }
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private final class m implements A.a {
        private m() {
        }

        @Override // l1.A.a
        public void a(long j10) {
            if (M.this.f38791t != null) {
                M.this.f38791t.a(j10);
            }
        }

        @Override // l1.A.a
        public void b(int i10, long j10) {
            if (M.this.f38791t != null) {
                M.this.f38791t.g(i10, j10, SystemClock.elapsedRealtime() - M.this.f38772g0);
            }
        }

        @Override // l1.A.a
        public void c(long j10) {
            r.i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // l1.A.a
        public void d(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + M.this.U() + ", " + M.this.V();
            if (M.f38729n0) {
                throw new i(str);
            }
            r.i("DefaultAudioSink", str);
        }

        @Override // l1.A.a
        public void e(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + M.this.U() + ", " + M.this.V();
            if (M.f38729n0) {
                throw new i(str);
            }
            r.i("DefaultAudioSink", str);
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private final class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f38833a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f38834b;

        /* JADX INFO: compiled from: DefaultAudioSink.java */
        class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ M f38836a;

            a(M m10) {
                this.f38836a = m10;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(M.this.f38795x) && M.this.f38791t != null && M.this.f38758Z) {
                    M.this.f38791t.j();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(M.this.f38795x)) {
                    M.this.f38757Y = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(M.this.f38795x) && M.this.f38791t != null && M.this.f38758Z) {
                    M.this.f38791t.j();
                }
            }
        }

        public n() {
            this.f38834b = new a(M.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f38833a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new M0.a(handler), this.f38834b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f38834b);
            this.f38833a.removeCallbacksAndMessages(null);
        }
    }

    private void M(long j10) {
        Z0.M mA;
        if (u0()) {
            mA = Z0.M.f11940d;
        } else {
            mA = s0() ? this.f38761b.a(this.f38737E) : Z0.M.f11940d;
            this.f38737E = mA;
        }
        Z0.M m10 = mA;
        this.f38738F = s0() ? this.f38761b.d(this.f38738F) : false;
        this.f38777j.add(new j(m10, Math.max(0L, j10), this.f38793v.i(V())));
        r0();
        InterfaceC2950y.d dVar = this.f38791t;
        if (dVar != null) {
            dVar.q(this.f38738F);
        }
    }

    private long N(long j10) {
        while (!this.f38777j.isEmpty() && j10 >= this.f38777j.getFirst().f38825c) {
            this.f38736D = this.f38777j.remove();
        }
        long j11 = j10 - this.f38736D.f38825c;
        if (this.f38777j.isEmpty()) {
            return this.f38736D.f38824b + this.f38761b.b(j11);
        }
        j first = this.f38777j.getFirst();
        return first.f38824b - S.m0(first.f38825c - j10, this.f38736D.f38823a.f11943a);
    }

    private long O(long j10) {
        long jC = this.f38761b.c();
        long jI = j10 + this.f38793v.i(jC);
        long j11 = this.f38780k0;
        if (jC > j11) {
            long jI2 = this.f38793v.i(jC - j11);
            this.f38780k0 = jC;
            W(jI2);
        }
        return jI;
    }

    private AudioTrack P(g gVar) throws InterfaceC2950y.c {
        try {
            AudioTrack audioTrackA = gVar.a(this.f38734B, this.f38762b0);
            ExoPlayer.a aVar = this.f38789r;
            if (aVar != null) {
                aVar.E(a0(audioTrackA));
            }
            return audioTrackA;
        } catch (InterfaceC2950y.c e10) {
            InterfaceC2950y.d dVar = this.f38791t;
            if (dVar != null) {
                dVar.d(e10);
            }
            throw e10;
        }
    }

    private AudioTrack Q() throws InterfaceC2950y.c {
        try {
            return P((g) C1774a.f(this.f38793v));
        } catch (InterfaceC2950y.c e10) {
            g gVar = this.f38793v;
            if (gVar.f38815h > 1000000) {
                g gVarD = gVar.d(1000000);
                try {
                    AudioTrack audioTrackP = P(gVarD);
                    this.f38793v = gVarD;
                    return audioTrackP;
                } catch (InterfaceC2950y.c e11) {
                    e10.addSuppressed(e11);
                    d0();
                    throw e10;
                }
            }
            d0();
            throw e10;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    private boolean R() throws T, InterfaceC2950y.f {
        if (!this.f38794w.f()) {
            ByteBuffer byteBuffer = this.f38752T;
            if (byteBuffer == null) {
                return true;
            }
            v0(byteBuffer, Long.MIN_VALUE);
            return this.f38752T == null;
        }
        this.f38794w.h();
        i0(Long.MIN_VALUE);
        if (!this.f38794w.e()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.f38752T;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    private static int S(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        C1774a.h(minBufferSize != -2);
        return minBufferSize;
    }

    private static int T(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return H.h(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    break;
                case 9:
                    int iM = F.m(S.U(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    return 1024;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int iB = C0701b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return C0701b.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return C0702c.c(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i10);
                    }
                    break;
            }
            return C0701b.e(byteBuffer);
        }
        return C0714o.f(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long U() {
        g gVar = this.f38793v;
        return gVar.f38810c == 0 ? this.f38741I / ((long) gVar.f38809b) : this.f38742J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long V() {
        g gVar = this.f38793v;
        return gVar.f38810c == 0 ? S.o(this.f38743K, gVar.f38811d) : this.f38744L;
    }

    private void W(long j10) {
        this.f38782l0 += j10;
        if (this.f38784m0 == null) {
            this.f38784m0 = new Handler(Looper.myLooper());
        }
        this.f38784m0.removeCallbacksAndMessages(null);
        this.f38784m0.postDelayed(new Runnable() { // from class: l1.J
            @Override // java.lang.Runnable
            public final void run() {
                this.f38725q.e0();
            }
        }, 100L);
    }

    private boolean X() throws InterfaceC2950y.c {
        C2935i c2935i;
        B1 b10;
        if (!this.f38773h.d()) {
            return false;
        }
        AudioTrack audioTrackQ = Q();
        this.f38795x = audioTrackQ;
        if (a0(audioTrackQ)) {
            j0(this.f38795x);
            g gVar = this.f38793v;
            if (gVar.f38818k) {
                AudioTrack audioTrack = this.f38795x;
                C1276u c1276u = gVar.f38808a;
                audioTrack.setOffloadDelayPadding(c1276u.f12316E, c1276u.f12317F);
            }
        }
        int i10 = S.f22447a;
        if (i10 >= 31 && (b10 = this.f38790s) != null) {
            c.a(this.f38795x, b10);
        }
        this.f38762b0 = this.f38795x.getAudioSessionId();
        A a10 = this.f38775i;
        AudioTrack audioTrack2 = this.f38795x;
        g gVar2 = this.f38793v;
        a10.s(audioTrack2, gVar2.f38810c == 2, gVar2.f38814g, gVar2.f38811d, gVar2.f38815h);
        o0();
        int i11 = this.f38764c0.f12201a;
        if (i11 != 0) {
            this.f38795x.attachAuxEffect(i11);
            this.f38795x.setAuxEffectSendLevel(this.f38764c0.f12202b);
        }
        C2936j c2936j = this.f38766d0;
        if (c2936j != null && i10 >= 23) {
            b.a(this.f38795x, c2936j);
            C2935i c2935i2 = this.f38797z;
            if (c2935i2 != null) {
                c2935i2.i(this.f38766d0.f38920a);
            }
        }
        if (i10 >= 24 && (c2935i = this.f38797z) != null) {
            this.f38733A = new k(this.f38795x, c2935i);
        }
        this.f38747O = true;
        InterfaceC2950y.d dVar = this.f38791t;
        if (dVar != null) {
            dVar.b(this.f38793v.b());
        }
        return true;
    }

    private static boolean Y(int i10) {
        return (S.f22447a >= 24 && i10 == -6) || i10 == -32;
    }

    private boolean Z() {
        return this.f38795x != null;
    }

    private static boolean a0(AudioTrack audioTrack) {
        return S.f22447a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c0(AudioTrack audioTrack, final InterfaceC2950y.d dVar, Handler handler, final InterfaceC2950y.a aVar, C1781h c1781h) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: l1.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.c(aVar);
                    }
                });
            }
            c1781h.e();
            synchronized (f38730o0) {
                try {
                    int i10 = f38732q0 - 1;
                    f38732q0 = i10;
                    if (i10 == 0) {
                        f38731p0.shutdown();
                        f38731p0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: l1.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.c(aVar);
                    }
                });
            }
            c1781h.e();
            synchronized (f38730o0) {
                try {
                    int i11 = f38732q0 - 1;
                    f38732q0 = i11;
                    if (i11 == 0) {
                        f38731p0.shutdown();
                        f38731p0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void d0() {
        if (this.f38793v.m()) {
            this.f38774h0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        if (this.f38782l0 >= 300000) {
            this.f38791t.e();
            this.f38782l0 = 0L;
        }
    }

    private void f0() {
        if (this.f38797z != null || this.f38759a == null) {
            return;
        }
        this.f38778j0 = Looper.myLooper();
        C2935i c2935i = new C2935i(this.f38759a, new C2935i.f() { // from class: l1.K
            @Override // p176l1.C2935i.f
            public final void a(C2931e c2931e) {
                this.f38726a.g0(c2931e);
            }
        }, this.f38734B, this.f38766d0);
        this.f38797z = c2935i;
        this.f38796y = c2935i.g();
    }

    private void h0() {
        if (this.f38756X) {
            return;
        }
        this.f38756X = true;
        this.f38775i.g(V());
        if (a0(this.f38795x)) {
            this.f38757Y = false;
        }
        this.f38795x.stop();
        this.f38740H = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    private void i0(long j10) throws T, InterfaceC2950y.f {
        ByteBuffer byteBufferD;
        if (!this.f38794w.f()) {
            ByteBuffer byteBuffer = this.f38750R;
            if (byteBuffer == null) {
                byteBuffer = p004a1.b.f13012a;
            }
            v0(byteBuffer, j10);
            return;
        }
        while (!this.f38794w.e()) {
            do {
                byteBufferD = this.f38794w.d();
                if (byteBufferD.hasRemaining()) {
                    v0(byteBufferD, j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f38750R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f38794w.i(this.f38750R);
                    }
                }
            } while (!byteBufferD.hasRemaining());
            return;
        }
    }

    private void j0(AudioTrack audioTrack) {
        if (this.f38783m == null) {
            this.f38783m = new n();
        }
        this.f38783m.a(audioTrack);
    }

    private static void k0(final AudioTrack audioTrack, final C1781h c1781h, final InterfaceC2950y.d dVar, final InterfaceC2950y.a aVar) {
        c1781h.c();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f38730o0) {
            try {
                if (f38731p0 == null) {
                    f38731p0 = S.d1("ExoPlayer:AudioTrackReleaseThread");
                }
                f38732q0++;
                f38731p0.execute(new Runnable() { // from class: l1.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        M.c0(audioTrack, dVar, handler, aVar, c1781h);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l0() {
        this.f38741I = 0L;
        this.f38742J = 0L;
        this.f38743K = 0L;
        this.f38744L = 0L;
        this.f38776i0 = false;
        this.f38745M = 0;
        this.f38736D = new j(this.f38737E, 0L, 0L);
        this.f38748P = 0L;
        this.f38735C = null;
        this.f38777j.clear();
        this.f38750R = null;
        this.f38751S = 0;
        this.f38752T = null;
        this.f38756X = false;
        this.f38755W = false;
        this.f38757Y = false;
        this.f38739G = null;
        this.f38740H = 0;
        this.f38767e.n();
        r0();
    }

    private void m0(Z0.M m10) {
        j jVar = new j(m10, -9223372036854775807L, -9223372036854775807L);
        if (Z()) {
            this.f38735C = jVar;
        } else {
            this.f38736D = jVar;
        }
    }

    private void n0() {
        if (Z()) {
            try {
                this.f38795x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f38737E.f11943a).setPitch(this.f38737E.f11944b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                r.j("DefaultAudioSink", "Failed to set playback params", e10);
            }
            Z0.M m10 = new Z0.M(this.f38795x.getPlaybackParams().getSpeed(), this.f38795x.getPlaybackParams().getPitch());
            this.f38737E = m10;
            this.f38775i.t(m10.f11943a);
        }
    }

    private void o0() {
        if (Z()) {
            if (S.f22447a >= 21) {
                p0(this.f38795x, this.f38749Q);
            } else {
                q0(this.f38795x, this.f38749Q);
            }
        }
    }

    private static void p0(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    private static void q0(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    private void r0() {
        p004a1.a aVar = this.f38793v.f38816i;
        this.f38794w = aVar;
        aVar.b();
    }

    private boolean s0() {
        if (!this.f38768e0) {
            g gVar = this.f38793v;
            if (gVar.f38810c == 0 && !t0(gVar.f38808a.f12315D)) {
                return true;
            }
        }
        return false;
    }

    private boolean t0(int i10) {
        return this.f38763c && S.O0(i10);
    }

    private boolean u0() {
        g gVar = this.f38793v;
        return gVar != null && gVar.f38817j && S.f22447a >= 23;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    private void v0(ByteBuffer byteBuffer, long j10) throws T, InterfaceC2950y.f {
        int iW0;
        InterfaceC2950y.d dVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f38752T;
            boolean z10 = true;
            if (byteBuffer2 != null) {
                C1774a.a(byteBuffer2 == byteBuffer);
            } else {
                this.f38752T = byteBuffer;
                if (S.f22447a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f38753U;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f38753U = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f38753U, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f38754V = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (S.f22447a < 21) {
                int iC = this.f38775i.c(this.f38743K);
                if (iC > 0) {
                    iW0 = this.f38795x.write(this.f38753U, this.f38754V, Math.min(iRemaining2, iC));
                    if (iW0 > 0) {
                        this.f38754V += iW0;
                        byteBuffer.position(byteBuffer.position() + iW0);
                    }
                } else {
                    iW0 = 0;
                }
            } else if (this.f38768e0) {
                C1774a.h(j10 != -9223372036854775807L);
                if (j10 == Long.MIN_VALUE) {
                    j10 = this.f38770f0;
                } else {
                    this.f38770f0 = j10;
                }
                iW0 = x0(this.f38795x, byteBuffer, iRemaining2, j10);
            } else {
                iW0 = w0(this.f38795x, byteBuffer, iRemaining2);
            }
            this.f38772g0 = SystemClock.elapsedRealtime();
            if (iW0 < 0) {
                if (!Y(iW0)) {
                    z10 = false;
                } else if (V() <= 0) {
                    if (a0(this.f38795x)) {
                        d0();
                    } else {
                        z10 = false;
                    }
                }
                InterfaceC2950y.f fVar = new InterfaceC2950y.f(iW0, this.f38793v.f38808a, z10);
                InterfaceC2950y.d dVar2 = this.f38791t;
                if (dVar2 != null) {
                    dVar2.d(fVar);
                }
                if (fVar.f38972u) {
                    this.f38796y = C2931e.f38896c;
                    throw fVar;
                }
                this.f38786o.b(fVar);
                return;
            }
            this.f38786o.a();
            if (a0(this.f38795x)) {
                if (this.f38744L > 0) {
                    this.f38776i0 = false;
                }
                if (this.f38758Z && (dVar = this.f38791t) != null && iW0 < iRemaining2 && !this.f38776i0) {
                    dVar.f();
                }
            }
            int i10 = this.f38793v.f38810c;
            if (i10 == 0) {
                this.f38743K += (long) iW0;
            }
            if (iW0 == iRemaining2) {
                if (i10 != 0) {
                    C1774a.h(byteBuffer == this.f38750R);
                    this.f38744L += ((long) this.f38745M) * ((long) this.f38751S);
                }
                this.f38752T = null;
            }
        }
    }

    private static int w0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    private int x0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (S.f22447a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.f38739G == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f38739G = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f38739G.putInt(1431633921);
        }
        if (this.f38740H == 0) {
            this.f38739G.putInt(4, i10);
            this.f38739G.putLong(8, j10 * 1000);
            this.f38739G.position(0);
            this.f38740H = i10;
        }
        int iRemaining = this.f38739G.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f38739G, iRemaining, 1);
            if (iWrite < 0) {
                this.f38740H = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iW0 = w0(audioTrack, byteBuffer, i10);
        if (iW0 < 0) {
            this.f38740H = 0;
            return iW0;
        }
        this.f38740H -= iW0;
        return iW0;
    }

    @Override // p176l1.InterfaceC2950y
    public void A(C1262f c1262f) {
        if (this.f38764c0.equals(c1262f)) {
            return;
        }
        int i10 = c1262f.f12201a;
        float f10 = c1262f.f12202b;
        AudioTrack audioTrack = this.f38795x;
        if (audioTrack != null) {
            if (this.f38764c0.f12201a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f38795x.setAuxEffectSendLevel(f10);
            }
        }
        this.f38764c0 = c1262f;
    }

    @Override // p176l1.InterfaceC2950y
    public void B(boolean z10) {
        this.f38738F = z10;
        m0(u0() ? Z0.M.f11940d : this.f38737E);
    }

    @Override // p176l1.InterfaceC2950y
    public void a() {
        this.f38758Z = false;
        if (Z()) {
            if (this.f38775i.p() || a0(this.f38795x)) {
                this.f38795x.pause();
            }
        }
    }

    @Override // p176l1.InterfaceC2950y
    public boolean b(C1276u c1276u) {
        return y(c1276u) != 0;
    }

    @Override // p176l1.InterfaceC2950y
    public void c(AudioDeviceInfo audioDeviceInfo) {
        this.f38766d0 = audioDeviceInfo == null ? null : new C2936j(audioDeviceInfo);
        C2935i c2935i = this.f38797z;
        if (c2935i != null) {
            c2935i.i(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f38795x;
        if (audioTrack != null) {
            b.a(audioTrack, this.f38766d0);
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void d() {
        if (!this.f38755W && Z() && R()) {
            h0();
            this.f38755W = true;
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void e() {
        this.f38758Z = true;
        if (Z()) {
            this.f38775i.v();
            this.f38795x.play();
        }
    }

    @Override // p176l1.InterfaceC2950y
    public boolean f() {
        return !Z() || (this.f38755W && !g());
    }

    @Override // p176l1.InterfaceC2950y
    public void flush() {
        k kVar;
        if (Z()) {
            l0();
            if (this.f38775i.i()) {
                this.f38795x.pause();
            }
            if (a0(this.f38795x)) {
                ((n) C1774a.f(this.f38783m)).b(this.f38795x);
            }
            int i10 = S.f22447a;
            if (i10 < 21 && !this.f38760a0) {
                this.f38762b0 = 0;
            }
            InterfaceC2950y.a aVarB = this.f38793v.b();
            g gVar = this.f38792u;
            if (gVar != null) {
                this.f38793v = gVar;
                this.f38792u = null;
            }
            this.f38775i.q();
            if (i10 >= 24 && (kVar = this.f38733A) != null) {
                kVar.c();
                this.f38733A = null;
            }
            k0(this.f38795x, this.f38773h, this.f38791t, aVarB);
            this.f38795x = null;
        }
        this.f38786o.a();
        this.f38785n.a();
        this.f38780k0 = 0L;
        this.f38782l0 = 0L;
        Handler handler = this.f38784m0;
        if (handler != null) {
            ((Handler) C1774a.f(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // p176l1.InterfaceC2950y
    public boolean g() {
        return Z() && !(S.f22447a >= 29 && this.f38795x.isOffloadedPlayback() && this.f38757Y) && this.f38775i.h(V());
    }

    public void g0(C2931e c2931e) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f38778j0;
        if (looper == looperMyLooper) {
            if (c2931e.equals(this.f38796y)) {
                return;
            }
            this.f38796y = c2931e;
            InterfaceC2950y.d dVar = this.f38791t;
            if (dVar != null) {
                dVar.h();
                return;
            }
            return;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        throw new IllegalStateException("Current looper (" + (looperMyLooper != null ? looperMyLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
    }

    @Override // p176l1.InterfaceC2950y
    public C2937k h(C1276u c1276u) {
        return this.f38774h0 ? C2937k.f38921d : this.f38788q.a(c1276u, this.f38734B);
    }

    @Override // p176l1.InterfaceC2950y
    public void i(Z0.M m10) {
        this.f38737E = new Z0.M(S.r(m10.f11943a, 0.1f, 8.0f), S.r(m10.f11944b, 0.1f, 8.0f));
        if (u0()) {
            n0();
        } else {
            m0(m10);
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void j(int i10) {
        if (this.f38762b0 != i10) {
            this.f38762b0 = i10;
            this.f38760a0 = i10 != 0;
            flush();
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void k(int i10, int i11) {
        g gVar;
        AudioTrack audioTrack = this.f38795x;
        if (audioTrack == null || !a0(audioTrack) || (gVar = this.f38793v) == null || !gVar.f38818k) {
            return;
        }
        this.f38795x.setOffloadDelayPadding(i10, i11);
    }

    @Override // p176l1.InterfaceC2950y
    public void l(int i10) {
        C1774a.h(S.f22447a >= 29);
        this.f38781l = i10;
    }

    @Override // p176l1.InterfaceC2950y
    public Z0.M m() {
        return this.f38737E;
    }

    @Override // p176l1.InterfaceC2950y
    public void n(float f10) {
        if (this.f38749Q != f10) {
            this.f38749Q = f10;
            o0();
        }
    }

    @Override // p176l1.InterfaceC2950y
    public long o(boolean z10) {
        if (!Z() || this.f38747O) {
            return Long.MIN_VALUE;
        }
        return O(N(Math.min(this.f38775i.d(z10), this.f38793v.i(V()))));
    }

    @Override // p176l1.InterfaceC2950y
    public void p() {
        if (this.f38768e0) {
            this.f38768e0 = false;
            flush();
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void r(InterfaceC1778e interfaceC1778e) {
        this.f38775i.u(interfaceC1778e);
    }

    @Override // p176l1.InterfaceC2950y
    public void release() {
        C2935i c2935i = this.f38797z;
        if (c2935i != null) {
            c2935i.j();
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void reset() {
        flush();
        e0<p004a1.b> it = this.f38769f.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        e0<p004a1.b> it2 = this.f38771g.iterator();
        while (it2.hasNext()) {
            it2.next().reset();
        }
        p004a1.a aVar = this.f38794w;
        if (aVar != null) {
            aVar.j();
        }
        this.f38758Z = false;
        this.f38774h0 = false;
    }

    @Override // p176l1.InterfaceC2950y
    public void s(InterfaceC2950y.d dVar) {
        this.f38791t = dVar;
    }

    @Override // p176l1.InterfaceC2950y
    public void t() {
        this.f38746N = true;
    }

    @Override // p176l1.InterfaceC2950y
    public void u(C1276u c1276u, int i10, int[] iArr) throws InterfaceC2950y.b {
        p004a1.a aVar;
        int iQ0;
        int iQ1;
        boolean z10;
        int i11;
        int iIntValue;
        int i12;
        boolean z11;
        int i13;
        int[] iArr2;
        f0();
        if ("audio/raw".equals(c1276u.f12337n)) {
            C1774a.a(S.P0(c1276u.f12315D));
            iQ0 = S.q0(c1276u.f12315D, c1276u.f12313B);
            AbstractC1093y.a aVar2 = new AbstractC1093y.a();
            if (t0(c1276u.f12315D)) {
                aVar2.j(this.f38771g);
            } else {
                aVar2.j(this.f38769f);
                aVar2.i(this.f38761b.e());
            }
            p004a1.a aVar3 = new p004a1.a(aVar2.k());
            if (aVar3.equals(this.f38794w)) {
                aVar3 = this.f38794w;
            }
            this.f38767e.o(c1276u.f12316E, c1276u.f12317F);
            if (S.f22447a < 21 && c1276u.f12313B == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr2[i14] = i14;
                }
            } else {
                iArr2 = iArr;
            }
            this.f38765d.m(iArr2);
            try {
                a1.b.a aVarA = aVar3.a(new a1.b.a(c1276u));
                int i15 = aVarA.f13016c;
                int i16 = aVarA.f13014a;
                int iR = S.R(aVarA.f13015b);
                i13 = 0;
                z10 = false;
                iQ1 = S.q0(i15, aVarA.f13015b);
                aVar = aVar3;
                i11 = i16;
                iIntValue = iR;
                z11 = this.f38779k;
                i12 = i15;
            } catch (p004a1.b.C0179b e10) {
                throw new InterfaceC2950y.b(e10, c1276u);
            }
        } else {
            p004a1.a aVar4 = new p004a1.a(AbstractC1093y.z());
            int i17 = c1276u.f12314C;
            C2937k c2937kH = this.f38781l != 0 ? h(c1276u) : C2937k.f38921d;
            if (this.f38781l == 0 || !c2937kH.f38922a) {
                Pair<Integer, Integer> pairI = this.f38796y.i(c1276u, this.f38734B);
                if (pairI == null) {
                    throw new InterfaceC2950y.b("Unable to configure passthrough for: " + c1276u, c1276u);
                }
                int iIntValue2 = ((Integer) pairI.first).intValue();
                aVar = aVar4;
                iQ0 = -1;
                iQ1 = -1;
                z10 = false;
                i11 = i17;
                iIntValue = ((Integer) pairI.second).intValue();
                i12 = iIntValue2;
                z11 = this.f38779k;
                i13 = 2;
            } else {
                int iF = I.f((String) C1774a.f(c1276u.f12337n), c1276u.f12333j);
                int iR2 = S.R(c1276u.f12313B);
                aVar = aVar4;
                iQ0 = -1;
                iQ1 = -1;
                i13 = 1;
                z11 = true;
                i11 = i17;
                z10 = c2937kH.f38923b;
                i12 = iF;
                iIntValue = iR2;
            }
        }
        if (i12 == 0) {
            throw new InterfaceC2950y.b("Invalid output encoding (mode=" + i13 + ") for: " + c1276u, c1276u);
        }
        if (iIntValue == 0) {
            throw new InterfaceC2950y.b("Invalid output channel config (mode=" + i13 + ") for: " + c1276u, c1276u);
        }
        int i18 = c1276u.f12332i;
        if ("audio/vnd.dts.hd;profile=lbr".equals(c1276u.f12337n) && i18 == -1) {
            i18 = 768000;
        }
        int iA = i10 != 0 ? i10 : this.f38787p.a(S(i11, iIntValue, i12), i12, i13, iQ1 != -1 ? iQ1 : 1, i11, i18, z11 ? 8.0d : 1.0d);
        this.f38774h0 = false;
        g gVar = new g(c1276u, iQ0, i13, iQ1, i11, iIntValue, i12, iA, aVar, z11, z10, this.f38768e0);
        if (Z()) {
            this.f38792u = gVar;
        } else {
            this.f38793v = gVar;
        }
    }

    @Override // p176l1.InterfaceC2950y
    public void v(B1 b10) {
        this.f38790s = b10;
    }

    @Override // p176l1.InterfaceC2950y
    public void w() {
        C1774a.h(S.f22447a >= 21);
        C1774a.h(this.f38760a0);
        if (this.f38768e0) {
            return;
        }
        this.f38768e0 = true;
        flush();
    }

    @Override // p176l1.InterfaceC2950y
    public void x(C1259c c1259c) {
        if (this.f38734B.equals(c1259c)) {
            return;
        }
        this.f38734B = c1259c;
        if (this.f38768e0) {
            return;
        }
        C2935i c2935i = this.f38797z;
        if (c2935i != null) {
            c2935i.h(c1259c);
        }
        flush();
    }

    @Override // p176l1.InterfaceC2950y
    public int y(C1276u c1276u) {
        f0();
        if (!"audio/raw".equals(c1276u.f12337n)) {
            return this.f38796y.k(c1276u, this.f38734B) ? 2 : 0;
        }
        if (S.P0(c1276u.f12315D)) {
            int i10 = c1276u.f12315D;
            return (i10 == 2 || (this.f38763c && i10 == 4)) ? 2 : 1;
        }
        r.i("DefaultAudioSink", "Invalid PCM encoding: " + c1276u.f12315D);
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    @Override // p176l1.InterfaceC2950y
    public boolean z(ByteBuffer byteBuffer, long j10, int i10) throws T, InterfaceC2950y.f, InterfaceC2950y.c {
        ByteBuffer byteBuffer2 = this.f38750R;
        C1774a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f38792u != null) {
            if (!R()) {
                return false;
            }
            if (this.f38792u.c(this.f38793v)) {
                this.f38793v = this.f38792u;
                this.f38792u = null;
                AudioTrack audioTrack = this.f38795x;
                if (audioTrack != null && a0(audioTrack) && this.f38793v.f38818k) {
                    if (this.f38795x.getPlayState() == 3) {
                        this.f38795x.setOffloadEndOfStream();
                        this.f38775i.a();
                    }
                    AudioTrack audioTrack2 = this.f38795x;
                    C1276u c1276u = this.f38793v.f38808a;
                    audioTrack2.setOffloadDelayPadding(c1276u.f12316E, c1276u.f12317F);
                    this.f38776i0 = true;
                }
            } else {
                h0();
                if (g()) {
                    return false;
                }
                flush();
            }
            M(j10);
        }
        if (!Z()) {
            try {
                if (!X()) {
                    return false;
                }
            } catch (InterfaceC2950y.c e10) {
                if (e10.f38967u) {
                    throw e10;
                }
                this.f38785n.b(e10);
                return false;
            }
        }
        this.f38785n.a();
        if (this.f38747O) {
            this.f38748P = Math.max(0L, j10);
            this.f38746N = false;
            this.f38747O = false;
            if (u0()) {
                n0();
            }
            M(j10);
            if (this.f38758Z) {
                e();
            }
        }
        if (!this.f38775i.k(V())) {
            return false;
        }
        if (this.f38750R == null) {
            C1774a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.f38793v;
            if (gVar.f38810c != 0 && this.f38745M == 0) {
                int iT = T(gVar.f38814g, byteBuffer);
                this.f38745M = iT;
                if (iT == 0) {
                    return true;
                }
            }
            if (this.f38735C != null) {
                if (!R()) {
                    return false;
                }
                M(j10);
                this.f38735C = null;
            }
            long jL = this.f38748P + this.f38793v.l(U() - this.f38767e.m());
            if (!this.f38746N && Math.abs(jL - j10) > 200000) {
                InterfaceC2950y.d dVar = this.f38791t;
                if (dVar != null) {
                    dVar.d(new InterfaceC2950y.e(j10, jL));
                }
                this.f38746N = true;
            }
            if (this.f38746N) {
                if (!R()) {
                    return false;
                }
                long j11 = j10 - jL;
                this.f38748P += j11;
                this.f38746N = false;
                M(j10);
                InterfaceC2950y.d dVar2 = this.f38791t;
                if (dVar2 != null && j11 != 0) {
                    dVar2.i();
                }
            }
            if (this.f38793v.f38810c == 0) {
                this.f38741I += (long) byteBuffer.remaining();
            } else {
                this.f38742J += ((long) this.f38745M) * ((long) i10);
            }
            this.f38750R = byteBuffer;
            this.f38751S = i10;
        }
        i0(j10);
        if (!this.f38750R.hasRemaining()) {
            this.f38750R = null;
            this.f38751S = 0;
            return true;
        }
        if (!this.f38775i.j(V())) {
            return false;
        }
        r.i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    private M(f fVar) {
        Context context = fVar.f38799a;
        this.f38759a = context;
        C1259c c1259c = C1259c.f12084g;
        this.f38734B = c1259c;
        this.f38796y = context != null ? C2931e.e(context, c1259c, null) : fVar.f38800b;
        this.f38761b = fVar.f38801c;
        int i10 = S.f22447a;
        this.f38763c = i10 >= 21 && fVar.f38802d;
        this.f38779k = i10 >= 23 && fVar.f38803e;
        this.f38781l = 0;
        this.f38787p = fVar.f38805g;
        this.f38788q = (d) C1774a.f(fVar.f38806h);
        C1781h c1781h = new C1781h(InterfaceC1778e.f22468a);
        this.f38773h = c1781h;
        c1781h.e();
        this.f38775i = new A(new m());
        B b10 = new B();
        this.f38765d = b10;
        Z z10 = new Z();
        this.f38767e = z10;
        this.f38769f = AbstractC1093y.C(new p004a1.g(), b10, z10);
        this.f38771g = AbstractC1093y.A(new Y());
        this.f38749Q = 1.0f;
        this.f38762b0 = 0;
        this.f38764c0 = new C1262f(0, 0.0f);
        Z0.M m10 = Z0.M.f11940d;
        this.f38736D = new j(m10, 0L, 0L);
        this.f38737E = m10;
        this.f38738F = false;
        this.f38777j = new ArrayDeque<>();
        this.f38785n = new l<>(100L);
        this.f38786o = new l<>(100L);
        this.f38789r = fVar.f38807i;
    }
}
