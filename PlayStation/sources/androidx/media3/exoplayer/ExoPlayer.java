package androidx.media3.exoplayer;

import C1.i;
import G1.C0711l;
import Z0.C1259c;
import Z0.C1276u;
import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.C1455f;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import p037c1.C1774a;
import p037c1.InterfaceC1778e;
import p161k1.C2899v0;
import p161k1.InterfaceC2855a;
import p161k1.InterfaceC2858b;

/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends Z0.N {

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f17327b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f17328a;

        public c(long j10) {
            this.f17328a = j10;
        }
    }

    int L0();

    void O0(InterfaceC2858b interfaceC2858b);

    C1276u R0();

    void W0(p356x1.D d10, long j10);

    @Deprecated
    B1.D Y0();

    int Z0(int i10);

    void a1(p356x1.D d10, boolean z10);

    void g(InterfaceC2858b interfaceC2858b);

    @Override // Z0.N
    C1457h k();

    void release();

    void setImageOutput(ImageOutput imageOutput);

    public static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        long f17292A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        long f17293B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f17294C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        boolean f17295D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Looper f17296E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f17297F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        boolean f17298G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        String f17299H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        boolean f17300I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f17301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InterfaceC1778e f17302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f17303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        S8.s<p146j1.v> f17304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        S8.s<x1.D.a> f17305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        S8.s<B1.F> f17306f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        S8.s<W> f17307g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        S8.s<C1.d> f17308h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        S8.f<InterfaceC1778e, InterfaceC2855a> f17309i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f17310j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f17311k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Z0.P f17312l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        C1259c f17313m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f17314n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17315o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f17316p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f17317q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f17318r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f17319s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17320t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f17321u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        p146j1.w f17322v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f17323w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f17324x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f17325y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        p146j1.s f17326z;

        public b(final Context context, final p146j1.v vVar) {
            this(context, new S8.s() { // from class: j1.i
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.l(vVar);
                }
            }, new S8.s() { // from class: j1.j
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.m(context);
                }
            });
            C1774a.f(vVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ B1.F j(Context context) {
            return new B1.n(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ x1.D.a m(Context context) {
            return new p356x1.r(context, new C0711l());
        }

        public ExoPlayer i() {
            C1774a.h(!this.f17297F);
            this.f17297F = true;
            return new I(this, null);
        }

        public b r(final C1.d dVar) {
            C1774a.h(!this.f17297F);
            C1774a.f(dVar);
            this.f17308h = new S8.s() { // from class: j1.f
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.n(dVar);
                }
            };
            return this;
        }

        public b s(final W w10) {
            C1774a.h(!this.f17297F);
            C1774a.f(w10);
            this.f17307g = new S8.s() { // from class: j1.e
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.o(w10);
                }
            };
            return this;
        }

        public b t(final x1.D.a aVar) {
            C1774a.h(!this.f17297F);
            C1774a.f(aVar);
            this.f17305e = new S8.s() { // from class: j1.h
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.p(aVar);
                }
            };
            return this;
        }

        public b u(final B1.F f10) {
            C1774a.h(!this.f17297F);
            C1774a.f(f10);
            this.f17306f = new S8.s() { // from class: j1.g
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.q(f10);
                }
            };
            return this;
        }

        private b(final Context context, S8.s<p146j1.v> sVar, S8.s<x1.D.a> sVar2) {
            this(context, sVar, sVar2, new S8.s() { // from class: j1.k
                @Override // S8.s
                public final Object get() {
                    return ExoPlayer.b.j(context);
                }
            }, new S8.s() { // from class: j1.l
                @Override // S8.s
                public final Object get() {
                    return new C1455f();
                }
            }, new S8.s() { // from class: j1.m
                @Override // S8.s
                public final Object get() {
                    return i.n(context);
                }
            }, new S8.f() { // from class: j1.n
                @Override // S8.f
                public final Object apply(Object obj) {
                    return new C2899v0((InterfaceC1778e) obj);
                }
            });
        }

        private b(Context context, S8.s<p146j1.v> sVar, S8.s<x1.D.a> sVar2, S8.s<B1.F> sVar3, S8.s<W> sVar4, S8.s<C1.d> sVar5, S8.f<InterfaceC1778e, InterfaceC2855a> fVar) {
            this.f17301a = (Context) C1774a.f(context);
            this.f17304d = sVar;
            this.f17305e = sVar2;
            this.f17306f = sVar3;
            this.f17307g = sVar4;
            this.f17308h = sVar5;
            this.f17309i = fVar;
            this.f17310j = p037c1.S.b0();
            this.f17313m = C1259c.f12084g;
            this.f17315o = 0;
            this.f17319s = 1;
            this.f17320t = 0;
            this.f17321u = true;
            this.f17322v = p146j1.w.f37520g;
            this.f17323w = 5000L;
            this.f17324x = 15000L;
            this.f17325y = 3000L;
            this.f17326z = new C1454e.b().a();
            this.f17302b = InterfaceC1778e.f22468a;
            this.f17292A = 500L;
            this.f17293B = 2000L;
            this.f17295D = true;
            this.f17299H = "";
            this.f17311k = -1000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ p146j1.v l(p146j1.v vVar) {
            return vVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ C1.d n(C1.d dVar) {
            return dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ W o(W w10) {
            return w10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ x1.D.a p(x1.D.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ B1.F q(B1.F f10) {
            return f10;
        }
    }

    public interface a {
        default void E(boolean z10) {
        }

        default void H(boolean z10) {
        }
    }
}
