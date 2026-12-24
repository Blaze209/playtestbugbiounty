package p176l1;

import android.media.AudioTrack;
import java.lang.reflect.Method;
import p037c1.C1774a;
import p037c1.InterfaceC1778e;
import p037c1.S;

/* JADX INFO: compiled from: AudioTrackPositionTracker.java */
/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f38680A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f38681B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f38682C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f38683D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f38684E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f38685F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f38686G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f38687H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f38688I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private InterfaceC1778e f38689J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f38691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f38692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C2951z f38695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f38698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f38699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f38702m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f38703n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38704o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f38705p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38706q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f38707r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f38708s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f38709t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f38710u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f38711v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f38712w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f38713x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f38714y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f38715z;

    /* JADX INFO: compiled from: AudioTrackPositionTracker.java */
    public interface a {
        void a(long j10);

        void b(int i10, long j10);

        void c(long j10);

        void d(long j10, long j11, long j12, long j13);

        void e(long j10, long j11, long j12, long j13);
    }

    public A(a aVar) {
        this.f38690a = (a) C1774a.f(aVar);
        try {
            this.f38703n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f38691b = new long[10];
        this.f38689J = InterfaceC1778e.f22468a;
    }

    private boolean b() {
        return this.f38697h && ((AudioTrack) C1774a.f(this.f38692c)).getPlayState() == 2 && e() == 0;
    }

    private long e() {
        long jB = this.f38689J.b();
        if (this.f38714y != -9223372036854775807L) {
            if (((AudioTrack) C1774a.f(this.f38692c)).getPlayState() == 2) {
                return this.f38680A;
            }
            return Math.min(this.f38681B, this.f38680A + S.I(S.m0(S.c1(jB) - this.f38714y, this.f38699j), this.f38696g));
        }
        if (jB - this.f38708s >= 5) {
            w(jB);
            this.f38708s = jB;
        }
        return this.f38709t + this.f38688I + (this.f38710u << 32);
    }

    private long f() {
        return S.q1(e(), this.f38696g);
    }

    private void l(long j10) {
        C2951z c2951z = (C2951z) C1774a.f(this.f38695f);
        if (c2951z.f(j10)) {
            long jD = c2951z.d();
            long jC = c2951z.c();
            long jF = f();
            if (Math.abs(jD - j10) > 5000000) {
                this.f38690a.e(jC, jD, j10, jF);
                c2951z.g();
            } else if (Math.abs(S.q1(jC, this.f38696g) - jF) <= 5000000) {
                c2951z.a();
            } else {
                this.f38690a.d(jC, jD, j10, jF);
                c2951z.g();
            }
        }
    }

    private void m() {
        long jC = this.f38689J.c() / 1000;
        if (jC - this.f38702m >= 30000) {
            long jF = f();
            if (jF != 0) {
                this.f38691b[this.f38712w] = S.r0(jF, this.f38699j) - jC;
                this.f38712w = (this.f38712w + 1) % 10;
                int i10 = this.f38713x;
                if (i10 < 10) {
                    this.f38713x = i10 + 1;
                }
                this.f38702m = jC;
                this.f38701l = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f38713x;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f38701l += this.f38691b[i11] / ((long) i12);
                    i11++;
                }
            } else {
                return;
            }
        }
        if (this.f38697h) {
            return;
        }
        l(jC);
        n(jC);
    }

    private void n(long j10) {
        Method method;
        if (!this.f38706q || (method = this.f38703n) == null || j10 - this.f38707r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) S.l((Integer) method.invoke(C1774a.f(this.f38692c), new Object[0]))).intValue()) * 1000) - this.f38698i;
            this.f38704o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f38704o = jMax;
            if (jMax > 5000000) {
                this.f38690a.c(jMax);
                this.f38704o = 0L;
            }
        } catch (Exception unused) {
            this.f38703n = null;
        }
        this.f38707r = j10;
    }

    private static boolean o(int i10) {
        return S.f22447a < 23 && (i10 == 5 || i10 == 6);
    }

    private void r() {
        this.f38701l = 0L;
        this.f38713x = 0;
        this.f38712w = 0;
        this.f38702m = 0L;
        this.f38683D = 0L;
        this.f38686G = 0L;
        this.f38700k = false;
    }

    private void w(long j10) {
        AudioTrack audioTrack = (AudioTrack) C1774a.f(this.f38692c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f38697h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f38711v = this.f38709t;
            }
            playbackHeadPosition += this.f38711v;
        }
        if (S.f22447a <= 29) {
            if (playbackHeadPosition == 0 && this.f38709t > 0 && playState == 3) {
                if (this.f38715z == -9223372036854775807L) {
                    this.f38715z = j10;
                    return;
                }
                return;
            }
            this.f38715z = -9223372036854775807L;
        }
        long j11 = this.f38709t;
        if (j11 > playbackHeadPosition) {
            if (this.f38687H) {
                this.f38688I += j11;
                this.f38687H = false;
            } else {
                this.f38710u++;
            }
        }
        this.f38709t = playbackHeadPosition;
    }

    public void a() {
        this.f38687H = true;
        C2951z c2951z = this.f38695f;
        if (c2951z != null) {
            c2951z.b();
        }
    }

    public int c(long j10) {
        return this.f38694e - ((int) (j10 - (e() * ((long) this.f38693d))));
    }

    public long d(boolean z10) {
        long jF;
        if (((AudioTrack) C1774a.f(this.f38692c)).getPlayState() == 3) {
            m();
        }
        long jC = this.f38689J.c() / 1000;
        C2951z c2951z = (C2951z) C1774a.f(this.f38695f);
        boolean zE = c2951z.e();
        if (zE) {
            jF = S.q1(c2951z.c(), this.f38696g) + S.m0(jC - c2951z.d(), this.f38699j);
        } else {
            jF = this.f38713x == 0 ? f() : S.m0(this.f38701l + jC, this.f38699j);
            if (!z10) {
                jF = Math.max(0L, jF - this.f38704o);
            }
        }
        if (this.f38684E != zE) {
            this.f38686G = this.f38683D;
            this.f38685F = this.f38682C;
        }
        long j10 = jC - this.f38686G;
        if (j10 < 1000000) {
            long jM0 = this.f38685F + S.m0(j10, this.f38699j);
            long j11 = (j10 * 1000) / 1000000;
            jF = ((jF * j11) + ((1000 - j11) * jM0)) / 1000;
        }
        if (!this.f38700k) {
            long j12 = this.f38682C;
            if (jF > j12) {
                this.f38700k = true;
                this.f38690a.a(this.f38689J.a() - S.M1(S.r0(S.M1(jF - j12), this.f38699j)));
            }
        }
        this.f38683D = jC;
        this.f38682C = jF;
        this.f38684E = zE;
        return jF;
    }

    public void g(long j10) {
        this.f38680A = e();
        this.f38714y = S.c1(this.f38689J.b());
        this.f38681B = j10;
    }

    public boolean h(long j10) {
        return j10 > S.I(d(false), this.f38696g) || b();
    }

    public boolean i() {
        return ((AudioTrack) C1774a.f(this.f38692c)).getPlayState() == 3;
    }

    public boolean j(long j10) {
        return this.f38715z != -9223372036854775807L && j10 > 0 && this.f38689J.b() - this.f38715z >= 200;
    }

    public boolean k(long j10) {
        int playState = ((AudioTrack) C1774a.f(this.f38692c)).getPlayState();
        if (this.f38697h) {
            if (playState == 2) {
                this.f38705p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z10 = this.f38705p;
        boolean zH = h(j10);
        this.f38705p = zH;
        if (z10 && !zH && playState != 1) {
            this.f38690a.b(this.f38694e, S.M1(this.f38698i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.f38714y == -9223372036854775807L) {
            ((C2951z) C1774a.f(this.f38695f)).h();
            return true;
        }
        this.f38680A = e();
        return false;
    }

    public void q() {
        r();
        this.f38692c = null;
        this.f38695f = null;
    }

    public void s(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f38692c = audioTrack;
        this.f38693d = i11;
        this.f38694e = i12;
        this.f38695f = new C2951z(audioTrack);
        this.f38696g = audioTrack.getSampleRate();
        this.f38697h = z10 && o(i10);
        boolean zP0 = S.P0(i10);
        this.f38706q = zP0;
        this.f38698i = zP0 ? S.q1(i12 / i11, this.f38696g) : -9223372036854775807L;
        this.f38709t = 0L;
        this.f38710u = 0L;
        this.f38687H = false;
        this.f38688I = 0L;
        this.f38711v = 0L;
        this.f38705p = false;
        this.f38714y = -9223372036854775807L;
        this.f38715z = -9223372036854775807L;
        this.f38707r = 0L;
        this.f38704o = 0L;
        this.f38699j = 1.0f;
    }

    public void t(float f10) {
        this.f38699j = f10;
        C2951z c2951z = this.f38695f;
        if (c2951z != null) {
            c2951z.h();
        }
        r();
    }

    public void u(InterfaceC1778e interfaceC1778e) {
        this.f38689J = interfaceC1778e;
    }

    public void v() {
        if (this.f38714y != -9223372036854775807L) {
            this.f38714y = S.c1(this.f38689J.b());
        }
        ((C2951z) C1774a.f(this.f38695f)).h();
    }
}
