package androidx.media3.exoplayer;

import T8.AbstractC1093y;
import Z0.AbstractC1263g;
import Z0.C1259c;
import Z0.C1270n;
import Z0.C1276u;
import Z0.C1280y;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p037c1.C1774a;
import p037c1.C1781h;
import p037c1.C1790q;
import p037c1.InterfaceC1778e;
import p037c1.InterfaceC1787n;
import p161k1.B1;
import p161k1.InterfaceC2855a;
import p161k1.InterfaceC2858b;
import p161k1.z1;
import p176l1.InterfaceC2949x;
import p176l1.InterfaceC2950y;

/* JADX INFO: compiled from: ExoPlayerImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class I extends AbstractC1263g implements ExoPlayer {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C1450a f17332A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1452c f17333B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final w0 f17334C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final y0 f17335D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final z0 f17336E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f17337F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private AudioManager f17338G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f17339H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f17340I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f17341J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f17342K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f17343L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f17344M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p146j1.w f17345N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private p356x1.d0 f17346O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ExoPlayer.c f17347P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f17348Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Z0.N.b f17349R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Z0.G f17350S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Z0.G f17351T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private C1276u f17352U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private C1276u f17353V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private AudioTrack f17354W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Object f17355X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Surface f17356Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private SurfaceHolder f17357Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private F1.l f17358a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final B1.G f17359b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f17360b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Z0.N.b f17361c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private TextureView f17362c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1781h f17363d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f17364d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f17365e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f17366e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Z0.N f17367f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private p037c1.E f17368f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u0[] f17369g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private p146j1.b f17370g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B1.F f17371h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private p146j1.b f17372h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC1787n f17373i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f17374i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final V.f f17375j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private C1259c f17376j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final V f17377k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f17378k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C1790q<Z0.N.d> f17379l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f17380l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArraySet<ExoPlayer.a> f17381m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private p021b1.d f17382m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Z0.Y.b f17383n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f17384n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<f> f17385o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f17386o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f17387p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f17388p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x1.D.a f17389q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Z0.P f17390q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC2855a f17391r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f17392r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Looper f17393s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f17394s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1.d f17395t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private C1270n f17396t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f17397u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Z0.l0 f17398u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f17399v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private Z0.G f17400v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f17401w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private r0 f17402w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final InterfaceC1778e f17403x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f17404x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d f17405y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f17406y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f17407z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private long f17408z0;

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class b {
        public static boolean a(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!p037c1.S.U0(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i10 = p037c1.S.f22447a;
                if (i10 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i10 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i10 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i10 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        public static void b(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class c {
        public static B1 a(Context context, I i10, boolean z10, String str) {
            z1 z1VarB0 = z1.B0(context);
            if (z1VarB0 == null) {
                p037c1.r.i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new B1(LogSessionId.LOG_SESSION_ID_NONE, str);
            }
            if (z10) {
                i10.g(z1VarB0);
            }
            return new B1(z1VarB0.I0(), str);
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class e implements E1.m, F1.a, s0.b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private E1.m f17410q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private F1.a f17411u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private E1.m f17412v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private F1.a f17413w;

        private e() {
        }

        @Override // androidx.media3.exoplayer.s0.b
        public void G(int i10, Object obj) {
            if (i10 == 7) {
                this.f17410q = (E1.m) obj;
                return;
            }
            if (i10 == 8) {
                this.f17411u = (F1.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            F1.l lVar = (F1.l) obj;
            if (lVar == null) {
                this.f17412v = null;
                this.f17413w = null;
            } else {
                this.f17412v = lVar.getVideoFrameMetadataListener();
                this.f17413w = lVar.getCameraMotionListener();
            }
        }

        @Override // F1.a
        public void b(long j10, float[] fArr) {
            F1.a aVar = this.f17413w;
            if (aVar != null) {
                aVar.b(j10, fArr);
            }
            F1.a aVar2 = this.f17411u;
            if (aVar2 != null) {
                aVar2.b(j10, fArr);
            }
        }

        @Override // F1.a
        public void c() {
            F1.a aVar = this.f17413w;
            if (aVar != null) {
                aVar.c();
            }
            F1.a aVar2 = this.f17411u;
            if (aVar2 != null) {
                aVar2.c();
            }
        }

        @Override // E1.m
        public void d(long j10, long j11, C1276u c1276u, MediaFormat mediaFormat) {
            E1.m mVar = this.f17412v;
            if (mVar != null) {
                mVar.d(j10, j11, c1276u, mediaFormat);
            }
            E1.m mVar2 = this.f17410q;
            if (mVar2 != null) {
                mVar2.d(j10, j11, c1276u, mediaFormat);
            }
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class f implements c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f17414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p356x1.D f17415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Z0.Y f17416c;

        public f(Object obj, p356x1.A a10) {
            this.f17414a = obj;
            this.f17415b = a10;
            this.f17416c = a10.a0();
        }

        @Override // androidx.media3.exoplayer.c0
        public Object a() {
            return this.f17414a;
        }

        @Override // androidx.media3.exoplayer.c0
        public Z0.Y b() {
            return this.f17416c;
        }

        public void d(Z0.Y y10) {
            this.f17416c = y10;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private final class g extends AudioDeviceCallback {
        private g() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (I.this.P2() && I.this.f17402w0.f18095n == 3) {
                I i10 = I.this;
                i10.O3(i10.f17402w0.f18093l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (I.this.P2()) {
                return;
            }
            I i10 = I.this;
            i10.O3(i10.f17402w0.f18093l, 1, 3);
        }
    }

    static {
        Z0.F.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"HandlerLeak"})
    public I(ExoPlayer.b bVar, Z0.N n10) {
        boolean z10;
        w0 w0Var;
        C1781h c1781h = new C1781h();
        this.f17363d = c1781h;
        try {
            p037c1.r.g("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p037c1.S.f22451e + "]");
            Context applicationContext = bVar.f17301a.getApplicationContext();
            this.f17365e = applicationContext;
            InterfaceC2855a interfaceC2855aApply = bVar.f17309i.apply(bVar.f17302b);
            this.f17391r = interfaceC2855aApply;
            this.f17388p0 = bVar.f17311k;
            this.f17390q0 = bVar.f17312l;
            this.f17376j0 = bVar.f17313m;
            this.f17364d0 = bVar.f17319s;
            this.f17366e0 = bVar.f17320t;
            this.f17380l0 = bVar.f17317q;
            this.f17337F = bVar.f17293B;
            d dVar = new d();
            this.f17405y = dVar;
            e eVar = new e();
            this.f17407z = eVar;
            Handler handler = new Handler(bVar.f17310j);
            u0[] u0VarArrA = bVar.f17304d.get().a(handler, dVar, dVar, dVar, dVar);
            this.f17369g = u0VarArrA;
            C1774a.h(u0VarArrA.length > 0);
            B1.F f10 = bVar.f17306f.get();
            this.f17371h = f10;
            this.f17389q = bVar.f17305e.get();
            C1.d dVar2 = bVar.f17308h.get();
            this.f17395t = dVar2;
            this.f17387p = bVar.f17321u;
            this.f17345N = bVar.f17322v;
            this.f17397u = bVar.f17323w;
            this.f17399v = bVar.f17324x;
            this.f17401w = bVar.f17325y;
            this.f17348Q = bVar.f17294C;
            Looper looper = bVar.f17310j;
            this.f17393s = looper;
            InterfaceC1778e interfaceC1778e = bVar.f17302b;
            this.f17403x = interfaceC1778e;
            Z0.N n11 = n10 == null ? this : n10;
            this.f17367f = n11;
            boolean z11 = bVar.f17298G;
            this.f17339H = z11;
            this.f17379l = new C1790q<>(looper, interfaceC1778e, new C1790q.b() { // from class: androidx.media3.exoplayer.u
                @Override // p037c1.C1790q.b
                public final void a(Object obj, Z0.r rVar) {
                    this.f18187a.T2((Z0.N.d) obj, rVar);
                }
            });
            this.f17381m = new CopyOnWriteArraySet<>();
            this.f17385o = new ArrayList();
            this.f17346O = new x1.d0.a(0);
            this.f17347P = ExoPlayer.c.f17327b;
            B1.G g10 = new B1.G(new p146j1.u[u0VarArrA.length], new B1.z[u0VarArrA.length], Z0.h0.f12204b, null);
            this.f17359b = g10;
            this.f17383n = new Z0.Y.b();
            Z0.N.b bVarF = new Z0.N.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).e(29, f10.h()).e(23, bVar.f17318r).e(25, bVar.f17318r).e(33, bVar.f17318r).e(26, bVar.f17318r).e(34, bVar.f17318r).f();
            this.f17361c = bVarF;
            this.f17349R = new Z0.N.b.a().b(bVarF).a(4).a(10).f();
            this.f17373i = interfaceC1778e.e(looper, null);
            V.f fVar = new V.f() { // from class: androidx.media3.exoplayer.v
                @Override // androidx.media3.exoplayer.V.f
                public final void a(V.e eVar2) {
                    this.f18188a.V2(eVar2);
                }
            };
            this.f17375j = fVar;
            this.f17402w0 = r0.k(g10);
            interfaceC2855aApply.c0(n11, looper);
            int i10 = p037c1.S.f22447a;
            V v10 = new V(u0VarArrA, f10, g10, bVar.f17307g.get(), dVar2, this.f17340I, this.f17341J, interfaceC2855aApply, this.f17345N, bVar.f17326z, bVar.f17292A, this.f17348Q, bVar.f17300I, looper, interfaceC1778e, fVar, i10 < 31 ? new B1(bVar.f17299H) : c.a(applicationContext, this, bVar.f17295D, bVar.f17299H), bVar.f17296E, this.f17347P);
            this.f17377k = v10;
            this.f17378k0 = 1.0f;
            this.f17340I = 0;
            Z0.G g11 = Z0.G.f11814J;
            this.f17350S = g11;
            this.f17351T = g11;
            this.f17400v0 = g11;
            this.f17404x0 = -1;
            if (i10 < 21) {
                z10 = false;
                this.f17374i0 = Q2(0);
            } else {
                z10 = false;
                this.f17374i0 = p037c1.S.N(applicationContext);
            }
            this.f17382m0 = p021b1.d.f21780c;
            this.f17384n0 = true;
            F(interfaceC2855aApply);
            dVar2.c(new Handler(looper), interfaceC2855aApply);
            s2(dVar);
            long j10 = bVar.f17303c;
            if (j10 > 0) {
                v10.C(j10);
            }
            C1450a c1450a = new C1450a(bVar.f17301a, handler, dVar);
            this.f17332A = c1450a;
            c1450a.b(bVar.f17316p);
            C1452c c1452c = new C1452c(bVar.f17301a, handler, dVar);
            this.f17333B = c1452c;
            c1452c.m(bVar.f17314n ? this.f17376j0 : null);
            if (!z11 || i10 < 23) {
                w0Var = null;
            } else {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f17338G = audioManager;
                w0Var = null;
                b.b(audioManager, new g(), new Handler(looper));
            }
            if (bVar.f17318r) {
                w0 w0Var2 = new w0(bVar.f17301a, handler, dVar);
                this.f17334C = w0Var2;
                w0Var2.m(p037c1.S.u0(this.f17376j0.f12092c));
            } else {
                this.f17334C = w0Var;
            }
            y0 y0Var = new y0(bVar.f17301a);
            this.f17335D = y0Var;
            y0Var.a(bVar.f17315o != 0 ? true : z10);
            z0 z0Var = new z0(bVar.f17301a);
            this.f17336E = z0Var;
            z0Var.a(bVar.f17315o == 2 ? true : z10);
            this.f17396t0 = B2(this.f17334C);
            this.f17398u0 = Z0.l0.f12243e;
            this.f17368f0 = p037c1.E.f22422c;
            f10.l(this.f17376j0);
            z3(1, 10, Integer.valueOf(this.f17374i0));
            z3(2, 10, Integer.valueOf(this.f17374i0));
            z3(1, 3, this.f17376j0);
            z3(2, 4, Integer.valueOf(this.f17364d0));
            z3(2, 5, Integer.valueOf(this.f17366e0));
            z3(1, 9, Boolean.valueOf(this.f17380l0));
            z3(2, 7, eVar);
            z3(6, 8, eVar);
            A3(16, Integer.valueOf(this.f17388p0));
            c1781h.e();
        } catch (Throwable th) {
            this.f17363d.e();
            throw th;
        }
    }

    private int A2(boolean z10, int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (!this.f17339H) {
            return 0;
        }
        if (!z10 || P2()) {
            return (z10 || this.f17402w0.f18095n != 3) ? 0 : 3;
        }
        return 3;
    }

    private void A3(int i10, Object obj) {
        z3(-1, i10, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C1270n B2(w0 w0Var) {
        return new C1270n.b(0).g(w0Var != null ? w0Var.e() : 0).f(w0Var != null ? w0Var.d() : 0).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B3() {
        z3(1, 2, Float.valueOf(this.f17378k0 * this.f17333B.g()));
    }

    private Z0.Y C2() {
        return new t0(this.f17385o, this.f17346O);
    }

    private List<p356x1.D> D2(List<Z0.A> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f17389q.d(list.get(i10)));
        }
        return arrayList;
    }

    private s0 E2(s0.b bVar) {
        int iI2 = I2(this.f17402w0);
        V v10 = this.f17377k;
        Z0.Y y10 = this.f17402w0.f18082a;
        if (iI2 == -1) {
            iI2 = 0;
        }
        return new s0(v10, bVar, y10, iI2, this.f17403x, v10.J());
    }

    private void E3(List<p356x1.D> list, int i10, long j10, boolean z10) {
        int iE;
        long j11;
        int iI2 = I2(this.f17402w0);
        long jI0 = I0();
        this.f17342K++;
        if (!this.f17385o.isEmpty()) {
            x3(0, this.f17385o.size());
        }
        List<q0.c> listT2 = t2(0, list);
        Z0.Y yC2 = C2();
        if (!yC2.u() && i10 >= yC2.t()) {
            throw new C1280y(yC2, i10, j10);
        }
        if (z10) {
            j11 = -9223372036854775807L;
            iE = yC2.e(this.f17341J);
        } else if (i10 == -1) {
            iE = iI2;
            j11 = jI0;
        } else {
            iE = i10;
            j11 = j10;
        }
        r0 r0VarS3 = s3(this.f17402w0, yC2, t3(yC2, iE, j11));
        int i11 = r0VarS3.f18086e;
        if (iE != -1 && i11 != 1) {
            i11 = (yC2.u() || iE >= yC2.t()) ? 4 : 2;
        }
        r0 r0VarH = r0VarS3.h(i11);
        this.f17377k.a1(listT2, iE, p037c1.S.c1(j11), this.f17346O);
        N3(r0VarH, 0, (this.f17402w0.f18083b.f48796a.equals(r0VarH.f18083b.f48796a) || this.f17402w0.f18082a.u()) ? false : true, 4, H2(r0VarH), -1, false);
    }

    private Pair<Boolean, Integer> F2(r0 r0Var, r0 r0Var2, boolean z10, int i10, boolean z11, boolean z12) {
        Z0.Y y10 = r0Var2.f18082a;
        Z0.Y y11 = r0Var.f18082a;
        if (y11.u() && y10.u()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (y11.u() != y10.u()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (y10.r(y10.l(r0Var2.f18083b.f48796a, this.f17383n).f12002c, this.f12203a).f12027a.equals(y11.r(y11.l(r0Var.f18083b.f48796a, this.f17383n).f12002c, this.f12203a).f12027a)) {
            if (z10 && i10 == 0 && r0Var2.f18083b.f48799d < r0Var.f18083b.f48799d) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            return (z10 && i10 == 1 && z12) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i11));
    }

    private void F3(SurfaceHolder surfaceHolder) {
        this.f17360b0 = false;
        this.f17357Z = surfaceHolder;
        surfaceHolder.addCallback(this.f17405y);
        Surface surface = this.f17357Z.getSurface();
        if (surface == null || !surface.isValid()) {
            u3(0, 0);
        } else {
            Rect surfaceFrame = this.f17357Z.getSurfaceFrame();
            u3(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    private long G2(r0 r0Var) {
        if (!r0Var.f18083b.b()) {
            return p037c1.S.M1(H2(r0Var));
        }
        r0Var.f18082a.l(r0Var.f18083b.f48796a, this.f17383n);
        return r0Var.f18084c == -9223372036854775807L ? r0Var.f18082a.r(I2(r0Var), this.f12203a).c() : this.f17383n.p() + p037c1.S.M1(r0Var.f18084c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G3(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        H3(surface);
        this.f17356Y = surface;
    }

    private long H2(r0 r0Var) {
        if (r0Var.f18082a.u()) {
            return p037c1.S.c1(this.f17408z0);
        }
        long jM = r0Var.f18097p ? r0Var.m() : r0Var.f18100s;
        return r0Var.f18083b.b() ? jM : v3(r0Var.f18082a, r0Var.f18083b, jM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H3(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (u0 u0Var : this.f17369g) {
            if (u0Var.a() == 2) {
                arrayList.add(E2(u0Var).n(1).m(obj).l());
            }
        }
        Object obj2 = this.f17355X;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).a(this.f17337F);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z10 = true;
            }
            Object obj3 = this.f17355X;
            Surface surface = this.f17356Y;
            if (obj3 == surface) {
                surface.release();
                this.f17356Y = null;
            }
        }
        this.f17355X = obj;
        if (z10) {
            J3(C1457h.m(new p146j1.q(3), 1003));
        }
    }

    private int I2(r0 r0Var) {
        return r0Var.f18082a.u() ? this.f17404x0 : r0Var.f18082a.l(r0Var.f18083b.f48796a, this.f17383n).f12002c;
    }

    private Pair<Object, Long> J2(Z0.Y y10, Z0.Y y11, int i10, long j10) {
        if (y10.u() || y11.u()) {
            boolean z10 = !y10.u() && y11.u();
            return t3(y11, z10 ? -1 : i10, z10 ? -9223372036854775807L : j10);
        }
        Pair<Object, Long> pairN = y10.n(this.f12203a, this.f17383n, i10, p037c1.S.c1(j10));
        Object obj = ((Pair) p037c1.S.l(pairN)).first;
        if (y11.f(obj) != -1) {
            return pairN;
        }
        int iL0 = V.L0(this.f12203a, this.f17383n, this.f17340I, this.f17341J, obj, y10, y11);
        return iL0 != -1 ? t3(y11, iL0, y11.r(iL0, this.f12203a).c()) : t3(y11, -1, -9223372036854775807L);
    }

    private void J3(C1457h c1457h) {
        r0 r0Var = this.f17402w0;
        r0 r0VarC = r0Var.c(r0Var.f18083b);
        r0VarC.f18098q = r0VarC.f18100s;
        r0VarC.f18099r = 0L;
        r0 r0VarH = r0VarC.h(1);
        if (c1457h != null) {
            r0VarH = r0VarH.f(c1457h);
        }
        this.f17342K++;
        this.f17377k.v1();
        N3(r0VarH, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int K2(int i10) {
        return i10 == -1 ? 2 : 1;
    }

    private void K3() {
        Z0.N.b bVar = this.f17349R;
        Z0.N.b bVarT = p037c1.S.T(this.f17367f, this.f17361c);
        this.f17349R = bVarT;
        if (bVarT.equals(bVar)) {
            return;
        }
        this.f17379l.i(13, new C1790q.a() { // from class: androidx.media3.exoplayer.z
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                this.f18207a.d3((Z0.N.d) obj);
            }
        });
    }

    private Z0.N.e L2(long j10) {
        Z0.A a10;
        Object obj;
        int iF;
        Object obj2;
        int iN0 = n0();
        if (this.f17402w0.f18082a.u()) {
            a10 = null;
            obj = null;
            iF = -1;
            obj2 = null;
        } else {
            r0 r0Var = this.f17402w0;
            Object obj3 = r0Var.f18083b.f48796a;
            r0Var.f18082a.l(obj3, this.f17383n);
            iF = this.f17402w0.f18082a.f(obj3);
            obj = obj3;
            obj2 = this.f17402w0.f18082a.r(iN0, this.f12203a).f12027a;
            a10 = this.f12203a.f12029c;
        }
        long jM1 = p037c1.S.M1(j10);
        long jM2 = this.f17402w0.f18083b.b() ? p037c1.S.M1(N2(this.f17402w0)) : jM1;
        x1.D.b bVar = this.f17402w0.f18083b;
        return new Z0.N.e(obj2, iN0, a10, obj, iF, jM1, jM2, bVar.f48797b, bVar.f48798c);
    }

    private void L3(int i10, int i11, List<Z0.A> list) {
        this.f17342K++;
        this.f17377k.A1(i10, i11, list);
        for (int i12 = i10; i12 < i11; i12++) {
            f fVar = this.f17385o.get(i12);
            fVar.d(new p356x1.j0(fVar.b(), list.get(i12 - i10)));
        }
        N3(this.f17402w0.j(C2()), 0, false, 4, -9223372036854775807L, -1, false);
    }

    private Z0.N.e M2(int i10, r0 r0Var, int i11) {
        int i12;
        Object obj;
        Z0.A a10;
        Object obj2;
        int i13;
        long jN2;
        long jN3;
        Z0.Y.b bVar = new Z0.Y.b();
        if (r0Var.f18082a.u()) {
            i12 = i11;
            obj = null;
            a10 = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = r0Var.f18083b.f48796a;
            r0Var.f18082a.l(obj3, bVar);
            int i14 = bVar.f12002c;
            int iF = r0Var.f18082a.f(obj3);
            Object obj4 = r0Var.f18082a.r(i14, this.f12203a).f12027a;
            a10 = this.f12203a.f12029c;
            obj2 = obj3;
            i13 = iF;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (r0Var.f18083b.b()) {
                x1.D.b bVar2 = r0Var.f18083b;
                jN2 = bVar.d(bVar2.f48797b, bVar2.f48798c);
                jN3 = N2(r0Var);
            } else {
                jN2 = r0Var.f18083b.f48800e != -1 ? N2(this.f17402w0) : bVar.f12004e + bVar.f12003d;
                jN3 = jN2;
            }
        } else if (r0Var.f18083b.b()) {
            jN2 = r0Var.f18100s;
            jN3 = N2(r0Var);
        } else {
            jN2 = bVar.f12004e + r0Var.f18100s;
            jN3 = jN2;
        }
        long jM1 = p037c1.S.M1(jN2);
        long jM2 = p037c1.S.M1(jN3);
        x1.D.b bVar3 = r0Var.f18083b;
        return new Z0.N.e(obj, i12, a10, obj2, i13, jM1, jM2, bVar3.f48797b, bVar3.f48798c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M3(boolean z10, int i10, int i11) {
        boolean z11 = z10 && i10 != -1;
        int iA2 = A2(z11, i10);
        r0 r0Var = this.f17402w0;
        if (r0Var.f18093l == z11 && r0Var.f18095n == iA2 && r0Var.f18094m == i11) {
            return;
        }
        O3(z11, i11, iA2);
    }

    private static long N2(r0 r0Var) {
        Z0.Y.d dVar = new Z0.Y.d();
        Z0.Y.b bVar = new Z0.Y.b();
        r0Var.f18082a.l(r0Var.f18083b.f48796a, bVar);
        return r0Var.f18084c == -9223372036854775807L ? r0Var.f18082a.r(bVar.f12002c, dVar).d() : bVar.q() + r0Var.f18084c;
    }

    private void N3(final r0 r0Var, final int i10, boolean z10, final int i11, long j10, int i12, boolean z11) {
        r0 r0Var2 = this.f17402w0;
        this.f17402w0 = r0Var;
        boolean zEquals = r0Var2.f18082a.equals(r0Var.f18082a);
        Pair<Boolean, Integer> pairF2 = F2(r0Var, r0Var2, z10, i11, !zEquals, z11);
        boolean zBooleanValue = ((Boolean) pairF2.first).booleanValue();
        final int iIntValue = ((Integer) pairF2.second).intValue();
        final Z0.A a10 = null;
        if (zBooleanValue) {
            if (!r0Var.f18082a.u()) {
                a10 = r0Var.f18082a.r(r0Var.f18082a.l(r0Var.f18083b.f48796a, this.f17383n).f12002c, this.f12203a).f12029c;
            }
            this.f17400v0 = Z0.G.f11814J;
        }
        if (zBooleanValue || !r0Var2.f18091j.equals(r0Var.f18091j)) {
            this.f17400v0 = this.f17400v0.a().M(r0Var.f18091j).I();
        }
        Z0.G gW2 = w2();
        boolean zEquals2 = gW2.equals(this.f17350S);
        this.f17350S = gW2;
        boolean z12 = r0Var2.f18093l != r0Var.f18093l;
        boolean z13 = r0Var2.f18086e != r0Var.f18086e;
        if (z13 || z12) {
            Q3();
        }
        boolean z14 = r0Var2.f18088g;
        boolean z15 = r0Var.f18088g;
        boolean z16 = z14 != z15;
        if (z16) {
            P3(z15);
        }
        if (!zEquals) {
            this.f17379l.i(0, new C1790q.a() { // from class: androidx.media3.exoplayer.i
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.e3(r0Var, i10, (Z0.N.d) obj);
                }
            });
        }
        if (z10) {
            final Z0.N.e eVarM2 = M2(i11, r0Var2, i12);
            final Z0.N.e eVarL2 = L2(j10);
            this.f17379l.i(11, new C1790q.a() { // from class: androidx.media3.exoplayer.D
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.f3(i11, eVarM2, eVarL2, (Z0.N.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f17379l.i(1, new C1790q.a() { // from class: androidx.media3.exoplayer.E
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).P(a10, iIntValue);
                }
            });
        }
        if (r0Var2.f18087f != r0Var.f18087f) {
            this.f17379l.i(10, new C1790q.a() { // from class: androidx.media3.exoplayer.F
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.h3(r0Var, (Z0.N.d) obj);
                }
            });
            if (r0Var.f18087f != null) {
                this.f17379l.i(10, new C1790q.a() { // from class: androidx.media3.exoplayer.G
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        I.i3(r0Var, (Z0.N.d) obj);
                    }
                });
            }
        }
        B1.G g10 = r0Var2.f18090i;
        B1.G g11 = r0Var.f18090i;
        if (g10 != g11) {
            this.f17371h.i(g11.f734e);
            this.f17379l.i(2, new C1790q.a() { // from class: androidx.media3.exoplayer.H
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.j3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (!zEquals2) {
            final Z0.G g12 = this.f17350S;
            this.f17379l.i(14, new C1790q.a() { // from class: androidx.media3.exoplayer.j
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).q0(g12);
                }
            });
        }
        if (z16) {
            this.f17379l.i(3, new C1790q.a() { // from class: androidx.media3.exoplayer.k
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.l3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f17379l.i(-1, new C1790q.a() { // from class: androidx.media3.exoplayer.l
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.m3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (z13) {
            this.f17379l.i(4, new C1790q.a() { // from class: androidx.media3.exoplayer.m
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.n3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (z12 || r0Var2.f18094m != r0Var.f18094m) {
            this.f17379l.i(5, new C1790q.a() { // from class: androidx.media3.exoplayer.t
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.o3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (r0Var2.f18095n != r0Var.f18095n) {
            this.f17379l.i(6, new C1790q.a() { // from class: androidx.media3.exoplayer.A
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.p3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (r0Var2.n() != r0Var.n()) {
            this.f17379l.i(7, new C1790q.a() { // from class: androidx.media3.exoplayer.B
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.q3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        if (!r0Var2.f18096o.equals(r0Var.f18096o)) {
            this.f17379l.i(12, new C1790q.a() { // from class: androidx.media3.exoplayer.C
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.r3(r0Var, (Z0.N.d) obj);
                }
            });
        }
        K3();
        this.f17379l.f();
        if (r0Var2.f18097p != r0Var.f18097p) {
            Iterator<ExoPlayer.a> it = this.f17381m.iterator();
            while (it.hasNext()) {
                it.next().H(r0Var.f18097p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O2, reason: merged with bridge method [inline-methods] */
    public void U2(V.e eVar) {
        long jV3;
        int i10 = this.f17342K - eVar.f17496c;
        this.f17342K = i10;
        boolean z10 = true;
        if (eVar.f17497d) {
            this.f17343L = eVar.f17498e;
            this.f17344M = true;
        }
        if (i10 == 0) {
            Z0.Y y10 = eVar.f17495b.f18082a;
            if (!this.f17402w0.f18082a.u() && y10.u()) {
                this.f17404x0 = -1;
                this.f17408z0 = 0L;
                this.f17406y0 = 0;
            }
            if (!y10.u()) {
                List<Z0.Y> listK = ((t0) y10).K();
                C1774a.h(listK.size() == this.f17385o.size());
                for (int i11 = 0; i11 < listK.size(); i11++) {
                    this.f17385o.get(i11).d(listK.get(i11));
                }
            }
            long j10 = -9223372036854775807L;
            if (this.f17344M) {
                if (eVar.f17495b.f18083b.equals(this.f17402w0.f18083b) && eVar.f17495b.f18085d == this.f17402w0.f18100s) {
                    z10 = false;
                }
                if (z10) {
                    if (y10.u() || eVar.f17495b.f18083b.b()) {
                        jV3 = eVar.f17495b.f18085d;
                    } else {
                        r0 r0Var = eVar.f17495b;
                        jV3 = v3(y10, r0Var.f18083b, r0Var.f18085d);
                    }
                    j10 = jV3;
                }
            } else {
                z10 = false;
            }
            this.f17344M = false;
            N3(eVar.f17495b, 1, z10, this.f17343L, j10, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O3(boolean z10, int i10, int i11) {
        this.f17342K++;
        r0 r0VarA = this.f17402w0;
        if (r0VarA.f18097p) {
            r0VarA = r0VarA.a();
        }
        r0 r0VarE = r0VarA.e(z10, i10, i11);
        this.f17377k.d1(z10, i10, i11);
        N3(r0VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P2() {
        AudioManager audioManager = this.f17338G;
        if (audioManager == null || p037c1.S.f22447a < 23) {
            return true;
        }
        return b.a(this.f17365e, audioManager.getDevices(2));
    }

    private void P3(boolean z10) {
        Z0.P p10 = this.f17390q0;
        if (p10 != null) {
            if (z10 && !this.f17392r0) {
                p10.a(this.f17388p0);
                this.f17392r0 = true;
            } else {
                if (z10 || !this.f17392r0) {
                    return;
                }
                p10.c(this.f17388p0);
                this.f17392r0 = false;
            }
        }
    }

    private int Q2(int i10) {
        AudioTrack audioTrack = this.f17354W;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i10) {
            this.f17354W.release();
            this.f17354W = null;
        }
        if (this.f17354W == null) {
            this.f17354W = new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
        }
        return this.f17354W.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q3() {
        int iB = b();
        if (iB != 1) {
            if (iB == 2 || iB == 3) {
                this.f17335D.b(w() && !R2());
                this.f17336E.b(w());
                return;
            } else if (iB != 4) {
                throw new IllegalStateException();
            }
        }
        this.f17335D.b(false);
        this.f17336E.b(false);
    }

    private void R3() {
        this.f17363d.b();
        if (Thread.currentThread() != V0().getThread()) {
            String strK = p037c1.S.K("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), V0().getThread().getName());
            if (this.f17384n0) {
                throw new IllegalStateException(strK);
            }
            p037c1.r.j("ExoPlayerImpl", strK, this.f17386o0 ? null : new IllegalStateException());
            this.f17386o0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2(Z0.N.d dVar, Z0.r rVar) {
        dVar.e0(this.f17367f, new Z0.N.c(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(final V.e eVar) {
        this.f17373i.c(new Runnable() { // from class: androidx.media3.exoplayer.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f18201q.U2(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W2(Z0.N.d dVar) {
        dVar.L(C1457h.m(new p146j1.q(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(Z0.N.d dVar) {
        dVar.N(this.f17351T);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3(Z0.N.d dVar) {
        dVar.l0(this.f17349R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e3(r0 r0Var, int i10, Z0.N.d dVar) {
        dVar.j0(r0Var.f18082a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f3(int i10, Z0.N.e eVar, Z0.N.e eVar2, Z0.N.d dVar) {
        dVar.F(i10);
        dVar.G(eVar, eVar2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h3(r0 r0Var, Z0.N.d dVar) {
        dVar.u0(r0Var.f18087f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i3(r0 r0Var, Z0.N.d dVar) {
        dVar.L(r0Var.f18087f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j3(r0 r0Var, Z0.N.d dVar) {
        dVar.h0(r0Var.f18090i.f733d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l3(r0 r0Var, Z0.N.d dVar) {
        dVar.E(r0Var.f18088g);
        dVar.K(r0Var.f18088g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m3(r0 r0Var, Z0.N.d dVar) {
        dVar.Y(r0Var.f18093l, r0Var.f18086e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n3(r0 r0Var, Z0.N.d dVar) {
        dVar.O(r0Var.f18086e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o3(r0 r0Var, Z0.N.d dVar) {
        dVar.n0(r0Var.f18093l, r0Var.f18094m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p3(r0 r0Var, Z0.N.d dVar) {
        dVar.C(r0Var.f18095n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q3(r0 r0Var, Z0.N.d dVar) {
        dVar.w0(r0Var.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r3(r0 r0Var, Z0.N.d dVar) {
        dVar.r(r0Var.f18096o);
    }

    private r0 s3(r0 r0Var, Z0.Y y10, Pair<Object, Long> pair) {
        C1774a.a(y10.u() || pair != null);
        Z0.Y y11 = r0Var.f18082a;
        long jG2 = G2(r0Var);
        r0 r0VarJ = r0Var.j(y10);
        if (y10.u()) {
            x1.D.b bVarL = r0.l();
            long jC1 = p037c1.S.c1(this.f17408z0);
            r0 r0VarC = r0VarJ.d(bVarL, jC1, jC1, jC1, 0L, p356x1.m0.f49113d, this.f17359b, AbstractC1093y.z()).c(bVarL);
            r0VarC.f18098q = r0VarC.f18100s;
            return r0VarC;
        }
        Object obj = r0VarJ.f18083b.f48796a;
        boolean zEquals = obj.equals(((Pair) p037c1.S.l(pair)).first);
        x1.D.b bVar = !zEquals ? new x1.D.b(pair.first) : r0VarJ.f18083b;
        long jLongValue = ((Long) pair.second).longValue();
        long jC2 = p037c1.S.c1(jG2);
        if (!y11.u()) {
            jC2 -= y11.l(obj, this.f17383n).q();
        }
        if (!zEquals || jLongValue < jC2) {
            C1774a.h(!bVar.b());
            r0 r0VarC2 = r0VarJ.d(bVar, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? p356x1.m0.f49113d : r0VarJ.f18089h, !zEquals ? this.f17359b : r0VarJ.f18090i, !zEquals ? AbstractC1093y.z() : r0VarJ.f18091j).c(bVar);
            r0VarC2.f18098q = jLongValue;
            return r0VarC2;
        }
        if (jLongValue == jC2) {
            int iF = y10.f(r0VarJ.f18092k.f48796a);
            if (iF == -1 || y10.j(iF, this.f17383n).f12002c != y10.l(bVar.f48796a, this.f17383n).f12002c) {
                y10.l(bVar.f48796a, this.f17383n);
                long jD = bVar.b() ? this.f17383n.d(bVar.f48797b, bVar.f48798c) : this.f17383n.f12003d;
                r0VarJ = r0VarJ.d(bVar, r0VarJ.f18100s, r0VarJ.f18100s, r0VarJ.f18085d, jD - r0VarJ.f18100s, r0VarJ.f18089h, r0VarJ.f18090i, r0VarJ.f18091j).c(bVar);
                r0VarJ.f18098q = jD;
            }
        } else {
            C1774a.h(!bVar.b());
            long jMax = Math.max(0L, r0VarJ.f18099r - (jLongValue - jC2));
            long j10 = r0VarJ.f18098q;
            if (r0VarJ.f18092k.equals(r0VarJ.f18083b)) {
                j10 = jLongValue + jMax;
            }
            r0VarJ = r0VarJ.d(bVar, jLongValue, jLongValue, jLongValue, jMax, r0VarJ.f18089h, r0VarJ.f18090i, r0VarJ.f18091j);
            r0VarJ.f18098q = j10;
        }
        return r0VarJ;
    }

    private List<q0.c> t2(int i10, List<p356x1.D> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            q0.c cVar = new q0.c(list.get(i11), this.f17387p);
            arrayList.add(cVar);
            this.f17385o.add(i11 + i10, new f(cVar.f18076b, cVar.f18075a));
        }
        this.f17346O = this.f17346O.e(i10, arrayList.size());
        return arrayList;
    }

    private Pair<Object, Long> t3(Z0.Y y10, int i10, long j10) {
        if (y10.u()) {
            this.f17404x0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f17408z0 = j10;
            this.f17406y0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= y10.t()) {
            i10 = y10.e(this.f17341J);
            j10 = y10.r(i10, this.f12203a).c();
        }
        return y10.n(this.f12203a, this.f17383n, i10, p037c1.S.c1(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u3(final int i10, final int i11) {
        if (i10 == this.f17368f0.b() && i11 == this.f17368f0.a()) {
            return;
        }
        this.f17368f0 = new p037c1.E(i10, i11);
        this.f17379l.l(24, new C1790q.a() { // from class: androidx.media3.exoplayer.o
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((Z0.N.d) obj).t0(i10, i11);
            }
        });
        z3(2, 14, new p037c1.E(i10, i11));
    }

    private r0 v2(r0 r0Var, int i10, List<p356x1.D> list) {
        Z0.Y y10 = r0Var.f18082a;
        this.f17342K++;
        List<q0.c> listT2 = t2(i10, list);
        Z0.Y yC2 = C2();
        r0 r0VarS3 = s3(r0Var, yC2, J2(y10, yC2, I2(r0Var), G2(r0Var)));
        this.f17377k.q(i10, listT2, this.f17346O);
        return r0VarS3;
    }

    private long v3(Z0.Y y10, x1.D.b bVar, long j10) {
        y10.l(bVar.f48796a, this.f17383n);
        return j10 + this.f17383n.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Z0.G w2() {
        Z0.Y yW0 = w0();
        if (yW0.u()) {
            return this.f17400v0;
        }
        return this.f17400v0.a().K(yW0.r(n0(), this.f12203a).f12029c.f11676e).I();
    }

    private r0 w3(r0 r0Var, int i10, int i11) {
        int iI2 = I2(r0Var);
        long jG2 = G2(r0Var);
        Z0.Y y10 = r0Var.f18082a;
        int size = this.f17385o.size();
        this.f17342K++;
        x3(i10, i11);
        Z0.Y yC2 = C2();
        r0 r0VarS3 = s3(r0Var, yC2, J2(y10, yC2, iI2, jG2));
        int i12 = r0VarS3.f18086e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iI2 >= r0VarS3.f18082a.t()) {
            r0VarS3 = r0VarS3.h(4);
        }
        this.f17377k.z0(i10, i11, this.f17346O);
        return r0VarS3;
    }

    private boolean x2(int i10, int i11, List<Z0.A> list) {
        if (i11 - i10 != list.size()) {
            return false;
        }
        for (int i12 = i10; i12 < i11; i12++) {
            if (!this.f17385o.get(i12).f17415b.c(list.get(i12 - i10))) {
                return false;
            }
        }
        return true;
    }

    private void x3(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f17385o.remove(i12);
        }
        this.f17346O = this.f17346O.a(i10, i11);
    }

    private void y3() {
        if (this.f17358a0 != null) {
            E2(this.f17407z).n(10000).m(null).l();
            this.f17358a0.i(this.f17405y);
            this.f17358a0 = null;
        }
        TextureView textureView = this.f17362c0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f17405y) {
                p037c1.r.i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f17362c0.setSurfaceTextureListener(null);
            }
            this.f17362c0 = null;
        }
        SurfaceHolder surfaceHolder = this.f17357Z;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f17405y);
            this.f17357Z = null;
        }
    }

    private void z3(int i10, int i11, Object obj) {
        for (u0 u0Var : this.f17369g) {
            if (i10 == -1 || u0Var.a() == i10) {
                E2(u0Var).n(i11).m(obj).l();
            }
        }
    }

    @Override // Z0.N
    public Z0.d0 A0() {
        R3();
        return this.f17371h.c();
    }

    @Override // Z0.N
    public long B() {
        R3();
        return this.f17401w;
    }

    @Override // Z0.N
    public long B0() {
        R3();
        if (this.f17402w0.f18082a.u()) {
            return this.f17408z0;
        }
        r0 r0Var = this.f17402w0;
        if (r0Var.f18092k.f48799d != r0Var.f18083b.f48799d) {
            return r0Var.f18082a.r(n0(), this.f12203a).e();
        }
        long j10 = r0Var.f18098q;
        if (this.f17402w0.f18092k.b()) {
            r0 r0Var2 = this.f17402w0;
            Z0.Y.b bVarL = r0Var2.f18082a.l(r0Var2.f18092k.f48796a, this.f17383n);
            long jH = bVarL.h(this.f17402w0.f18092k.f48797b);
            j10 = jH == Long.MIN_VALUE ? bVarL.f12003d : jH;
        }
        r0 r0Var3 = this.f17402w0;
        return p037c1.S.M1(v3(r0Var3.f18082a, r0Var3.f18092k, j10));
    }

    @Override // Z0.N
    @Deprecated
    public void C0(int i10) {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.n(i10, 1);
        }
    }

    public void C3(List<p356x1.D> list, int i10, long j10) {
        R3();
        E3(list, i10, j10, false);
    }

    @Override // Z0.N
    public int D() {
        R3();
        if (this.f17402w0.f18082a.u()) {
            return this.f17406y0;
        }
        r0 r0Var = this.f17402w0;
        return r0Var.f18082a.f(r0Var.f18083b.f48796a);
    }

    public void D3(List<p356x1.D> list, boolean z10) {
        R3();
        E3(list, -1, -9223372036854775807L, z10);
    }

    @Override // Z0.N
    public Z0.l0 E() {
        R3();
        return this.f17398u0;
    }

    @Override // Z0.N
    public void F(Z0.N.d dVar) {
        this.f17379l.c((Z0.N.d) C1774a.f(dVar));
    }

    @Override // Z0.N
    public void G(Z0.G g10) {
        R3();
        C1774a.f(g10);
        if (g10.equals(this.f17351T)) {
            return;
        }
        this.f17351T = g10;
        this.f17379l.l(15, new C1790q.a() { // from class: androidx.media3.exoplayer.r
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                this.f18080a.Y2((Z0.N.d) obj);
            }
        });
    }

    @Override // Z0.N
    public Z0.G G0() {
        R3();
        return this.f17350S;
    }

    @Override // Z0.N
    public float I() {
        R3();
        return this.f17378k0;
    }

    @Override // Z0.N
    public long I0() {
        R3();
        return p037c1.S.M1(H2(this.f17402w0));
    }

    public void I3(SurfaceHolder surfaceHolder) {
        R3();
        if (surfaceHolder == null) {
            y2();
            return;
        }
        y3();
        this.f17360b0 = true;
        this.f17357Z = surfaceHolder;
        surfaceHolder.addCallback(this.f17405y);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            H3(null);
            u3(0, 0);
        } else {
            H3(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            u3(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // Z0.N
    public long J0() {
        R3();
        return this.f17397u;
    }

    @Override // Z0.N
    public C1259c K() {
        R3();
        return this.f17376j0;
    }

    @Override // Z0.N
    public void L(List<Z0.A> list, boolean z10) {
        R3();
        D3(D2(list), z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int L0() {
        R3();
        return this.f17369g.length;
    }

    @Override // Z0.N
    public C1270n M() {
        R3();
        return this.f17396t0;
    }

    @Override // Z0.N
    public void M0(TextureView textureView) {
        R3();
        if (textureView == null || textureView != this.f17362c0) {
            return;
        }
        y2();
    }

    @Override // Z0.N
    @Deprecated
    public void N() {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.c(1);
        }
    }

    @Override // Z0.N
    public void N0(SurfaceView surfaceView) {
        R3();
        if (!(surfaceView instanceof F1.l)) {
            I3(surfaceView == null ? null : surfaceView.getHolder());
            return;
        }
        y3();
        this.f17358a0 = (F1.l) surfaceView;
        E2(this.f17407z).n(10000).m(this.f17358a0).l();
        this.f17358a0.d(this.f17405y);
        H3(this.f17358a0.getVideoSurface());
        F3(surfaceView.getHolder());
    }

    @Override // Z0.N
    public void O(int i10, int i11) {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.n(i10, i11);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void O0(InterfaceC2858b interfaceC2858b) {
        R3();
        this.f17391r.v0((InterfaceC2858b) C1774a.f(interfaceC2858b));
    }

    @Override // Z0.N
    public void Q(int i10) {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.i(i10);
        }
    }

    @Override // Z0.N
    public int R() {
        R3();
        if (q()) {
            return this.f17402w0.f18083b.f48798c;
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public C1276u R0() {
        R3();
        return this.f17352U;
    }

    public boolean R2() {
        R3();
        return this.f17402w0.f18097p;
    }

    @Override // Z0.N
    public void S(int i10, int i11, List<Z0.A> list) {
        R3();
        C1774a.a(i10 >= 0 && i11 >= i10);
        int size = this.f17385o.size();
        if (i10 > size) {
            return;
        }
        int iMin = Math.min(i11, size);
        if (x2(i10, iMin, list)) {
            L3(i10, iMin, list);
            return;
        }
        List<p356x1.D> listD2 = D2(list);
        if (this.f17385o.isEmpty()) {
            D3(listD2, this.f17404x0 == -1);
        } else {
            r0 r0VarW3 = w3(v2(this.f17402w0, iMin, listD2), i10, iMin);
            N3(r0VarW3, 0, !r0VarW3.f18083b.f48796a.equals(this.f17402w0.f18083b.f48796a), 4, H2(r0VarW3), -1, false);
        }
    }

    @Override // Z0.N
    public void T0(SurfaceView surfaceView) {
        R3();
        z2(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // Z0.N
    public void U(int i10, int i11) {
        R3();
        C1774a.a(i10 >= 0 && i11 >= i10);
        int size = this.f17385o.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        r0 r0VarW3 = w3(this.f17402w0, i10, iMin);
        N3(r0VarW3, 0, !r0VarW3.f18083b.f48796a.equals(this.f17402w0.f18083b.f48796a), 4, H2(r0VarW3), -1, false);
    }

    @Override // Z0.N
    public Looper V0() {
        return this.f17393s;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void W0(p356x1.D d10, long j10) {
        R3();
        C3(Collections.singletonList(d10), 0, j10);
    }

    @Override // Z0.N
    public void X(List<Z0.A> list, int i10, long j10) {
        R3();
        C3(D2(list), i10, j10);
    }

    @Override // Z0.N
    public void X0(TextureView textureView) {
        R3();
        if (textureView == null) {
            y2();
            return;
        }
        y3();
        this.f17362c0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            p037c1.r.i("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f17405y);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            H3(null);
            u3(0, 0);
        } else {
            G3(surfaceTexture);
            u3(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // Z0.N
    public void Y(boolean z10) {
        R3();
        int iP = this.f17333B.p(z10, b());
        M3(z10, iP, K2(iP));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public B1.D Y0() {
        R3();
        return new B1.D(this.f17402w0.f18090i.f732c);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int Z0(int i10) {
        R3();
        return this.f17369g[i10].a();
    }

    @Override // Z0.N
    public long a0() {
        R3();
        return this.f17399v;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void a1(p356x1.D d10, boolean z10) {
        R3();
        D3(Collections.singletonList(d10), z10);
    }

    @Override // Z0.N
    public int b() {
        R3();
        return this.f17402w0.f18086e;
    }

    @Override // Z0.N
    public void c() {
        R3();
        boolean zW = w();
        int iP = this.f17333B.p(zW, 2);
        M3(zW, iP, K2(iP));
        r0 r0Var = this.f17402w0;
        if (r0Var.f18086e != 1) {
            return;
        }
        r0 r0VarF = r0Var.f(null);
        r0 r0VarH = r0VarF.h(r0VarF.f18082a.u() ? 4 : 2);
        this.f17342K++;
        this.f17377k.t0();
        N3(r0VarH, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // Z0.N
    public long c0() {
        R3();
        return G2(this.f17402w0);
    }

    @Override // Z0.N
    public void d0(int i10, List<Z0.A> list) {
        R3();
        u2(i10, D2(list));
    }

    @Override // Z0.N
    public long e0() {
        R3();
        if (!q()) {
            return B0();
        }
        r0 r0Var = this.f17402w0;
        return r0Var.f18092k.equals(r0Var.f18083b) ? p037c1.S.M1(this.f17402w0.f18098q) : v0();
    }

    @Override // Z0.N
    public void f(final int i10) {
        R3();
        if (this.f17340I != i10) {
            this.f17340I = i10;
            this.f17377k.i1(i10);
            this.f17379l.i(8, new C1790q.a() { // from class: androidx.media3.exoplayer.q
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).p(i10);
                }
            });
            K3();
            this.f17379l.f();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void g(InterfaceC2858b interfaceC2858b) {
        this.f17391r.p0((InterfaceC2858b) C1774a.f(interfaceC2858b));
    }

    @Override // Z0.N
    public void g0(int i10) {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.c(i10);
        }
    }

    @Override // Z0.N
    public int h() {
        R3();
        return this.f17340I;
    }

    @Override // Z0.N
    public Z0.h0 h0() {
        R3();
        return this.f17402w0.f18090i.f733d;
    }

    @Override // Z0.AbstractC1263g
    public void h1(int i10, long j10, int i11, boolean z10) {
        R3();
        if (i10 == -1) {
            return;
        }
        C1774a.a(i10 >= 0);
        Z0.Y y10 = this.f17402w0.f18082a;
        if (y10.u() || i10 < y10.t()) {
            this.f17391r.S();
            this.f17342K++;
            if (q()) {
                p037c1.r.i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                V.e eVar = new V.e(this.f17402w0);
                eVar.b(1);
                this.f17375j.a(eVar);
                return;
            }
            r0 r0VarH = this.f17402w0;
            int i12 = r0VarH.f18086e;
            if (i12 == 3 || (i12 == 4 && !y10.u())) {
                r0VarH = this.f17402w0.h(2);
            }
            int iN0 = n0();
            r0 r0VarS3 = s3(r0VarH, y10, t3(y10, i10, j10));
            this.f17377k.N0(y10, i10, p037c1.S.c1(j10));
            N3(r0VarS3, 0, true, 1, H2(r0VarS3), iN0, z10);
        }
    }

    @Override // Z0.N
    public void i(Z0.M m10) {
        R3();
        if (m10 == null) {
            m10 = Z0.M.f11940d;
        }
        if (this.f17402w0.f18096o.equals(m10)) {
            return;
        }
        r0 r0VarG = this.f17402w0.g(m10);
        this.f17342K++;
        this.f17377k.f1(m10);
        N3(r0VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // Z0.N
    public Z0.G j0() {
        R3();
        return this.f17351T;
    }

    @Override // Z0.N
    public boolean l() {
        R3();
        return this.f17402w0.f18088g;
    }

    @Override // Z0.N
    public p021b1.d l0() {
        R3();
        return this.f17382m0;
    }

    @Override // Z0.N
    public Z0.M m() {
        R3();
        return this.f17402w0.f18096o;
    }

    @Override // Z0.N
    public int m0() {
        R3();
        if (q()) {
            return this.f17402w0.f18083b.f48797b;
        }
        return -1;
    }

    @Override // Z0.N
    public void n(float f10) {
        R3();
        final float fR = p037c1.S.r(f10, 0.0f, 1.0f);
        if (this.f17378k0 == fR) {
            return;
        }
        this.f17378k0 = fR;
        B3();
        this.f17379l.l(22, new C1790q.a() { // from class: androidx.media3.exoplayer.n
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((Z0.N.d) obj).M(fR);
            }
        });
    }

    @Override // Z0.N
    public int n0() {
        R3();
        int iI2 = I2(this.f17402w0);
        if (iI2 == -1) {
            return 0;
        }
        return iI2;
    }

    @Override // Z0.N
    public int o() {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            return w0Var.g();
        }
        return 0;
    }

    @Override // Z0.N
    public void o0(final Z0.d0 d0Var) {
        R3();
        if (!this.f17371h.h() || d0Var.equals(this.f17371h.c())) {
            return;
        }
        this.f17371h.m(d0Var);
        this.f17379l.l(19, new C1790q.a() { // from class: androidx.media3.exoplayer.x
            @Override // p037c1.C1790q.a
            public final void invoke(Object obj) {
                ((Z0.N.d) obj).D(d0Var);
            }
        });
    }

    @Override // Z0.N
    public void p(Surface surface) {
        R3();
        y3();
        H3(surface);
        int i10 = surface == null ? 0 : -1;
        u3(i10, i10);
    }

    @Override // Z0.N
    @Deprecated
    public void p0(boolean z10) {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.l(z10, 1);
        }
    }

    @Override // Z0.N
    public boolean q() {
        R3();
        return this.f17402w0.f18083b.b();
    }

    @Override // Z0.N
    public void r0(int i10, int i11, int i12) {
        R3();
        C1774a.a(i10 >= 0 && i10 <= i11 && i12 >= 0);
        int size = this.f17385o.size();
        int iMin = Math.min(i11, size);
        int iMin2 = Math.min(i12, size - (iMin - i10));
        if (i10 >= size || i10 == iMin || i10 == iMin2) {
            return;
        }
        Z0.Y yW0 = w0();
        this.f17342K++;
        p037c1.S.b1(this.f17385o, i10, iMin, iMin2);
        Z0.Y yC2 = C2();
        r0 r0Var = this.f17402w0;
        r0 r0VarS3 = s3(r0Var, yC2, J2(yW0, yC2, I2(r0Var), G2(this.f17402w0)));
        this.f17377k.o0(i10, iMin, iMin2, this.f17346O);
        N3(r0VarS3, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void release() {
        AudioTrack audioTrack;
        p037c1.r.g("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + p037c1.S.f22451e + "] [" + Z0.F.b() + "]");
        R3();
        if (p037c1.S.f22447a < 21 && (audioTrack = this.f17354W) != null) {
            audioTrack.release();
            this.f17354W = null;
        }
        this.f17332A.b(false);
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.k();
        }
        this.f17335D.b(false);
        this.f17336E.b(false);
        this.f17333B.i();
        if (!this.f17377k.v0()) {
            this.f17379l.l(10, new C1790q.a() { // from class: androidx.media3.exoplayer.p
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    I.W2((Z0.N.d) obj);
                }
            });
        }
        this.f17379l.j();
        this.f17373i.k(null);
        this.f17395t.a(this.f17391r);
        r0 r0Var = this.f17402w0;
        if (r0Var.f18097p) {
            this.f17402w0 = r0Var.a();
        }
        r0 r0VarH = this.f17402w0.h(1);
        this.f17402w0 = r0VarH;
        r0 r0VarC = r0VarH.c(r0VarH.f18083b);
        this.f17402w0 = r0VarC;
        r0VarC.f18098q = r0VarC.f18100s;
        this.f17402w0.f18099r = 0L;
        this.f17391r.release();
        this.f17371h.j();
        y3();
        Surface surface = this.f17356Y;
        if (surface != null) {
            surface.release();
            this.f17356Y = null;
        }
        if (this.f17392r0) {
            ((Z0.P) C1774a.f(this.f17390q0)).c(this.f17388p0);
            this.f17392r0 = false;
        }
        this.f17382m0 = p021b1.d.f21780c;
        this.f17394s0 = true;
    }

    @Override // Z0.N
    public long s() {
        R3();
        return p037c1.S.M1(this.f17402w0.f18099r);
    }

    @Override // Z0.N
    public void s0(Z0.N.d dVar) {
        R3();
        this.f17379l.k((Z0.N.d) C1774a.f(dVar));
    }

    public void s2(ExoPlayer.a aVar) {
        this.f17381m.add(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        R3();
        z3(4, 15, imageOutput);
    }

    @Override // Z0.N
    public void stop() {
        R3();
        this.f17333B.p(w(), 1);
        J3(null);
        this.f17382m0 = new p021b1.d(AbstractC1093y.z(), this.f17402w0.f18100s);
    }

    @Override // Z0.N
    public int t0() {
        R3();
        return this.f17402w0.f18095n;
    }

    @Override // Z0.N
    public Z0.N.b u() {
        R3();
        return this.f17349R;
    }

    public void u2(int i10, List<p356x1.D> list) {
        R3();
        C1774a.a(i10 >= 0);
        int iMin = Math.min(i10, this.f17385o.size());
        if (this.f17385o.isEmpty()) {
            D3(list, this.f17404x0 == -1);
        } else {
            N3(v2(this.f17402w0, iMin, list), 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    @Override // Z0.N
    public void v(boolean z10, int i10) {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.l(z10, i10);
        }
    }

    @Override // Z0.N
    public long v0() {
        R3();
        if (!q()) {
            return C();
        }
        r0 r0Var = this.f17402w0;
        x1.D.b bVar = r0Var.f18083b;
        r0Var.f18082a.l(bVar.f48796a, this.f17383n);
        return p037c1.S.M1(this.f17383n.d(bVar.f48797b, bVar.f48798c));
    }

    @Override // Z0.N
    public boolean w() {
        R3();
        return this.f17402w0.f18093l;
    }

    @Override // Z0.N
    public Z0.Y w0() {
        R3();
        return this.f17402w0.f18082a;
    }

    @Override // Z0.N
    public boolean x0() {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            return w0Var.j();
        }
        return false;
    }

    @Override // Z0.N
    public void y(final boolean z10) {
        R3();
        if (this.f17341J != z10) {
            this.f17341J = z10;
            this.f17377k.l1(z10);
            this.f17379l.i(9, new C1790q.a() { // from class: androidx.media3.exoplayer.s
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).T(z10);
                }
            });
            K3();
            this.f17379l.f();
        }
    }

    @Override // Z0.N
    @Deprecated
    public void y0() {
        R3();
        w0 w0Var = this.f17334C;
        if (w0Var != null) {
            w0Var.i(1);
        }
    }

    public void y2() {
        R3();
        y3();
        H3(null);
        u3(0, 0);
    }

    @Override // Z0.N
    public void z(final C1259c c1259c, boolean z10) {
        R3();
        if (this.f17394s0) {
            return;
        }
        if (!p037c1.S.f(this.f17376j0, c1259c)) {
            this.f17376j0 = c1259c;
            z3(1, 3, c1259c);
            w0 w0Var = this.f17334C;
            if (w0Var != null) {
                w0Var.m(p037c1.S.u0(c1259c.f12092c));
            }
            this.f17379l.i(20, new C1790q.a() { // from class: androidx.media3.exoplayer.w
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).J(c1259c);
                }
            });
        }
        this.f17333B.m(z10 ? c1259c : null);
        this.f17371h.l(c1259c);
        boolean zW = w();
        int iP = this.f17333B.p(zW, b());
        M3(zW, iP, K2(iP));
        this.f17379l.f();
    }

    @Override // Z0.N
    public boolean z0() {
        R3();
        return this.f17341J;
    }

    public void z2(SurfaceHolder surfaceHolder) {
        R3();
        if (surfaceHolder == null || surfaceHolder != this.f17357Z) {
            return;
        }
        y2();
    }

    @Override // Z0.N
    public C1457h k() {
        R3();
        return this.f17402w0.f18087f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    final class d implements E1.B, InterfaceC2949x, A1.h, p296t1.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, F1.l.b, C1452c.b, C1450a.b, w0.b, ExoPlayer.a {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void S(Z0.N.d dVar) {
            dVar.q0(I.this.f17350S);
        }

        @Override // p296t1.b
        public void A(final Z0.H h10) {
            I i10 = I.this;
            i10.f17400v0 = i10.f17400v0.a().L(h10).I();
            Z0.G gW2 = I.this.w2();
            if (!gW2.equals(I.this.f17350S)) {
                I.this.f17350S = gW2;
                I.this.f17379l.i(14, new C1790q.a() { // from class: androidx.media3.exoplayer.K
                    @Override // p037c1.C1790q.a
                    public final void invoke(Object obj) {
                        this.f17419a.S((Z0.N.d) obj);
                    }
                });
            }
            I.this.f17379l.i(28, new C1790q.a() { // from class: androidx.media3.exoplayer.L
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).A(h10);
                }
            });
            I.this.f17379l.f();
        }

        @Override // E1.B
        public void B(long j10, int i10) {
            I.this.f17391r.B(j10, i10);
        }

        @Override // androidx.media3.exoplayer.C1452c.b
        public void C(int i10) {
            I.this.M3(I.this.w(), i10, I.K2(i10));
        }

        @Override // F1.l.b
        public void D(Surface surface) {
            I.this.H3(null);
        }

        @Override // F1.l.b
        public void F(Surface surface) {
            I.this.H3(surface);
        }

        @Override // androidx.media3.exoplayer.w0.b
        public void G(final int i10, final boolean z10) {
            I.this.f17379l.l(30, new C1790q.a() { // from class: androidx.media3.exoplayer.O
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).V(i10, z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void H(boolean z10) {
            I.this.Q3();
        }

        @Override // E1.B
        public void a(final Z0.l0 l0Var) {
            I.this.f17398u0 = l0Var;
            I.this.f17379l.l(25, new C1790q.a() { // from class: androidx.media3.exoplayer.P
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).a(l0Var);
                }
            });
        }

        @Override // p176l1.InterfaceC2949x
        public void b(InterfaceC2950y.a aVar) {
            I.this.f17391r.b(aVar);
        }

        @Override // p176l1.InterfaceC2949x
        public void c(InterfaceC2950y.a aVar) {
            I.this.f17391r.c(aVar);
        }

        @Override // p176l1.InterfaceC2949x
        public void d(Exception exc) {
            I.this.f17391r.d(exc);
        }

        @Override // E1.B
        public void e(String str) {
            I.this.f17391r.e(str);
        }

        @Override // E1.B
        public void f(String str, long j10, long j11) {
            I.this.f17391r.f(str, j10, j11);
        }

        @Override // A1.h
        public void g(final p021b1.d dVar) {
            I.this.f17382m0 = dVar;
            I.this.f17379l.l(27, new C1790q.a() { // from class: androidx.media3.exoplayer.J
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).g(dVar);
                }
            });
        }

        @Override // E1.B
        public void h(C1276u c1276u, p146j1.c cVar) {
            I.this.f17352U = c1276u;
            I.this.f17391r.h(c1276u, cVar);
        }

        @Override // E1.B
        public void i(p146j1.b bVar) {
            I.this.f17391r.i(bVar);
            I.this.f17352U = null;
            I.this.f17370g0 = null;
        }

        @Override // p176l1.InterfaceC2949x
        public void j(C1276u c1276u, p146j1.c cVar) {
            I.this.f17353V = c1276u;
            I.this.f17391r.j(c1276u, cVar);
        }

        @Override // E1.B
        public void k(p146j1.b bVar) {
            I.this.f17370g0 = bVar;
            I.this.f17391r.k(bVar);
        }

        @Override // p176l1.InterfaceC2949x
        public void l(String str) {
            I.this.f17391r.l(str);
        }

        @Override // p176l1.InterfaceC2949x
        public void m(String str, long j10, long j11) {
            I.this.f17391r.m(str, j10, j11);
        }

        @Override // p176l1.InterfaceC2949x
        public void n(p146j1.b bVar) {
            I.this.f17372h0 = bVar;
            I.this.f17391r.n(bVar);
        }

        @Override // E1.B
        public void o(int i10, long j10) {
            I.this.f17391r.o(i10, j10);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            I.this.G3(surfaceTexture);
            I.this.u3(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            I.this.H3(null);
            I.this.u3(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            I.this.u3(i10, i11);
        }

        @Override // androidx.media3.exoplayer.w0.b
        public void p(int i10) {
            final C1270n c1270nB2 = I.B2(I.this.f17334C);
            if (c1270nB2.equals(I.this.f17396t0)) {
                return;
            }
            I.this.f17396t0 = c1270nB2;
            I.this.f17379l.l(29, new C1790q.a() { // from class: androidx.media3.exoplayer.N
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).U(c1270nB2);
                }
            });
        }

        @Override // p176l1.InterfaceC2949x
        public void q(final boolean z10) {
            if (I.this.f17380l0 == z10) {
                return;
            }
            I.this.f17380l0 = z10;
            I.this.f17379l.l(23, new C1790q.a() { // from class: androidx.media3.exoplayer.Q
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).q(z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.C1452c.b
        public void r(float f10) {
            I.this.B3();
        }

        @Override // androidx.media3.exoplayer.C1450a.b
        public void s() {
            I.this.M3(false, -1, 3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            I.this.u3(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (I.this.f17360b0) {
                I.this.H3(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (I.this.f17360b0) {
                I.this.H3(null);
            }
            I.this.u3(0, 0);
        }

        @Override // E1.B
        public void t(Object obj, long j10) {
            I.this.f17391r.t(obj, j10);
            if (I.this.f17355X == obj) {
                I.this.f17379l.l(26, new p146j1.p());
            }
        }

        @Override // A1.h
        public void u(final List<p021b1.a> list) {
            I.this.f17379l.l(27, new C1790q.a() { // from class: androidx.media3.exoplayer.M
                @Override // p037c1.C1790q.a
                public final void invoke(Object obj) {
                    ((Z0.N.d) obj).u(list);
                }
            });
        }

        @Override // p176l1.InterfaceC2949x
        public void v(long j10) {
            I.this.f17391r.v(j10);
        }

        @Override // p176l1.InterfaceC2949x
        public void w(Exception exc) {
            I.this.f17391r.w(exc);
        }

        @Override // E1.B
        public void x(Exception exc) {
            I.this.f17391r.x(exc);
        }

        @Override // p176l1.InterfaceC2949x
        public void y(p146j1.b bVar) {
            I.this.f17391r.y(bVar);
            I.this.f17353V = null;
            I.this.f17372h0 = null;
        }

        @Override // p176l1.InterfaceC2949x
        public void z(int i10, long j10, long j11) {
            I.this.f17391r.z(i10, j10, j11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
