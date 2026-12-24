package E1;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f1946a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f1947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f1948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f1950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f1952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f1953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f1956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f1957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f1958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f1959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f1960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f1961p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1962q;

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class a {
        public static void a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                p037c1.r.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class c implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final c f1965y = new c();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public volatile long f1966q = -9223372036854775807L;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Handler f1967u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final HandlerThread f1968v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Choreographer f1969w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f1970x;

        private c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f1968v = handlerThread;
            handlerThread.start();
            Handler handlerC = S.C(handlerThread.getLooper(), this);
            this.f1967u = handlerC;
            handlerC.sendEmptyMessage(1);
        }

        private void b() {
            Choreographer choreographer = this.f1969w;
            if (choreographer != null) {
                int i10 = this.f1970x + 1;
                this.f1970x = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.f1969w = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                p037c1.r.j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        public static c d() {
            return f1965y;
        }

        private void f() {
            Choreographer choreographer = this.f1969w;
            if (choreographer != null) {
                int i10 = this.f1970x - 1;
                this.f1970x = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f1966q = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f1967u.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f1966q = j10;
            ((Choreographer) C1774a.f(this.f1969w)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f1967u.sendEmptyMessage(3);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                c();
                return true;
            }
            if (i10 == 2) {
                b();
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            f();
            return true;
        }
    }

    public p(Context context) {
        b bVarF = f(context);
        this.f1947b = bVarF;
        this.f1948c = bVarF != null ? c.d() : null;
        this.f1956k = -9223372036854775807L;
        this.f1957l = -9223372036854775807L;
        this.f1951f = -1.0f;
        this.f1954i = 1.0f;
        this.f1955j = 0;
    }

    private static boolean c(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (S.f22447a < 30 || (surface = this.f1950e) == null || this.f1955j == Integer.MIN_VALUE || this.f1953h == 0.0f) {
            return;
        }
        this.f1953h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j10, long j11, long j12) {
        long j13;
        long j14 = j11 + (((j10 - j11) / j12) * j12);
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            j14 = j12 + j14;
            j13 = j14;
        }
        return j14 - j10 < j10 - j13 ? j14 : j13;
    }

    private b f(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    private void n() {
        this.f1958m = 0L;
        this.f1961p = -1L;
        this.f1959n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f1956k = refreshRate;
            this.f1957l = (refreshRate * 80) / 100;
        } else {
            p037c1.r.i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f1956k = -9223372036854775807L;
            this.f1957l = -9223372036854775807L;
        }
    }

    private void q() {
        if (S.f22447a < 30 || this.f1950e == null) {
            return;
        }
        float fB = this.f1946a.e() ? this.f1946a.b() : this.f1951f;
        float f10 = this.f1952g;
        if (fB == f10) {
            return;
        }
        if (fB != -1.0f && f10 != -1.0f) {
            if (Math.abs(fB - this.f1952g) < ((!this.f1946a.e() || this.f1946a.d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fB == -1.0f && this.f1946a.c() < 30) {
            return;
        }
        this.f1952g = fB;
        r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    private void r(boolean z10) {
        Surface surface;
        float f10;
        if (S.f22447a < 30 || (surface = this.f1950e) == null || this.f1955j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f1949d) {
            float f11 = this.f1952g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f1954i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f1953h != f10) {
            this.f1953h = f10;
            a.a(surface, f10);
        }
    }

    public long b(long j10) {
        long j11;
        if (this.f1961p == -1 || !this.f1946a.e()) {
            j11 = j10;
        } else {
            long jA = this.f1962q + ((long) ((this.f1946a.a() * (this.f1958m - this.f1961p)) / this.f1954i));
            if (c(j10, jA)) {
                j11 = jA;
            } else {
                n();
                j11 = j10;
            }
        }
        this.f1959n = this.f1958m;
        this.f1960o = j11;
        c cVar = this.f1948c;
        if (cVar == null || this.f1956k == -9223372036854775807L) {
            return j11;
        }
        long j12 = cVar.f1966q;
        return j12 == -9223372036854775807L ? j11 : e(j11, j12, this.f1956k) - this.f1957l;
    }

    public void g(float f10) {
        this.f1951f = f10;
        this.f1946a.g();
        q();
    }

    public void h(long j10) {
        long j11 = this.f1959n;
        if (j11 != -1) {
            this.f1961p = j11;
            this.f1962q = this.f1960o;
        }
        this.f1958m++;
        this.f1946a.f(j10 * 1000);
        q();
    }

    public void i(float f10) {
        this.f1954i = f10;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.f1949d = true;
        n();
        if (this.f1947b != null) {
            ((c) C1774a.f(this.f1948c)).a();
            this.f1947b.b();
        }
        r(false);
    }

    public void l() {
        this.f1949d = false;
        b bVar = this.f1947b;
        if (bVar != null) {
            bVar.c();
            ((c) C1774a.f(this.f1948c)).e();
        }
        d();
    }

    public void m(Surface surface) {
        if (surface instanceof l) {
            surface = null;
        }
        if (this.f1950e == surface) {
            return;
        }
        d();
        this.f1950e = surface;
        r(true);
    }

    public void o(int i10) {
        if (this.f1955j == i10) {
            return;
        }
        this.f1955j = i10;
        r(true);
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private final class b implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f1963a;

        public b(DisplayManager displayManager) {
            this.f1963a = displayManager;
        }

        private Display a() {
            return this.f1963a.getDisplay(0);
        }

        public void b() {
            this.f1963a.registerDisplayListener(this, S.D());
            p.this.p(a());
        }

        public void c() {
            this.f1963a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                p.this.p(a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
