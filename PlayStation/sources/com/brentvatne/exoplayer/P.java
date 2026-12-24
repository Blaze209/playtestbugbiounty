package com.brentvatne.exoplayer;

import B1.C0685a;
import Z0.C1259c;
import Z0.C1276u;
import Z0.Y;
import Z0.a0;
import Z0.b0;
import Z0.h0;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.C1455f;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.D0;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p085f1.InterfaceC2176g;
import p221o1.C3047h;
import p221o1.C3051l;
import p356x1.C3266f;
import p356x1.m0;

/* JADX INFO: compiled from: ReactExoplayerView.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class P extends FrameLayout implements LifecycleEventListener, Z0.N.d, C1.d.a, S3.b, p221o1.t {

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private static final CookieManager f23031S0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private DialogC1855k f23032A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private float f23033A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private InterfaceC2176g.a f23034B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    protected boolean f23035B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ExoPlayer f23036C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f23037C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private B1.n f23038D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f23039D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f23040E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f23041E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f23042F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final D0 f23043F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ServiceConnection f23044G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final AudioManager f23045G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private PlaybackServiceBinder f23046H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private final S3.a f23047H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private D1.a f23048I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private final S3.c f23049I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f23050J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f23051J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f23052K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private long f23053K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f23054L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private long f23055L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f23056M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private long f23057M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f23058N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f23059N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f23060O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f23061O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f23062P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private final String f23063P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f23064Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private C1.e.a f23065Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f23066R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private final Handler f23067R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f23068S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private PictureInPictureParams.Builder f23069T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f23070U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f23071V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private EnumC1846b f23072W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f23073a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f23074b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f23075c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f23076d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f23077e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Handler f23078f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Runnable f23079g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Runnable f23080h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f23081i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private O3.e f23082j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ArrayList<Integer> f23083k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f23084l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f23085m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private O3.i f23086n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f23087o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f23088p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final P3.W f23089q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private String f23090q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private String f23091r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private String f23092s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private String f23093t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC1862s f23094u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private String f23095u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1.i f23096v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f23097v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private androidx.media3.ui.c f23098w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f23099w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f23100x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private O3.c.a f23101x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Z0.N.d f23102y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f23103y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C1854j f23104z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f23105z0;

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                P.this.H2();
                sendMessageDelayed(obtainMessage(1), Math.round(P.this.f23033A0));
            }
        }
    }

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    class b implements androidx.media3.ui.c.e {
        b() {
        }

        @Override // androidx.media3.ui.c.e
        public void a(int i10) {
            P.this.f23089q.onControlsVisibilityChange.invoke(Boolean.valueOf(i10 == 0));
        }
    }

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    class c implements Z0.N.d {
        c() {
        }

        @Override // Z0.N.d
        public void O(int i10) {
            View viewFindViewById = P.this.f23098w.findViewById(R3.a.f7686h);
            View viewFindViewById2 = P.this.f23098w.findViewById(R3.a.f7685g);
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 8) {
                viewFindViewById.setVisibility(4);
            }
            if (viewFindViewById2 != null && viewFindViewById2.getVisibility() == 8) {
                viewFindViewById2.setVisibility(4);
            }
            P p10 = P.this;
            p10.m2(p10.f23100x);
            P.this.f23036C.s0(P.this.f23102y);
        }

        @Override // Z0.N.d
        public void n0(boolean z10, int i10) {
            P p10 = P.this;
            p10.m2(p10.f23100x);
            P.this.f23036C.s0(P.this.f23102y);
        }
    }

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    class d implements ServiceConnection {
        d() {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            Q3.a.b("ReactExoplayerView", "Could not register ExoPlayer");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            P.this.f23046H = (PlaybackServiceBinder) iBinder;
            try {
                Activity currentActivity = P.this.f23043F0.getCurrentActivity();
                if (currentActivity != null) {
                    P.this.f23046H.getService().D(P.this.f23036C, currentActivity.getClass());
                } else {
                    Q3.a.g("ReactExoplayerView", "Could not register ExoPlayer: currentActivity is null");
                }
            } catch (Exception e10) {
                Q3.a.b("ReactExoplayerView", "Could not register ExoPlayer: " + e10.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            try {
                if (P.this.f23046H != null) {
                    P.this.f23046H.getService().E(P.this.f23036C);
                }
            } catch (Exception unused) {
            }
            P.this.f23046H = null;
        }
    }

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    class e implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InterfaceC2176g f23110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Uri f23111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f23112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC2176g f23113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Uri f23114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f23115f;

        e(InterfaceC2176g interfaceC2176g, Uri uri, long j10) {
            this.f23113d = interfaceC2176g;
            this.f23114e = uri;
            this.f23115f = j10;
            this.f23110a = interfaceC2176g;
            this.f23111b = uri;
            this.f23112c = j10 * 1000;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<O3.m> call() {
            int i10;
            ArrayList<O3.m> arrayList = new ArrayList<>();
            try {
                p206n1.c cVarB = p191m1.g.b(this.f23110a, this.f23111b);
                int iE = cVarB.e();
                int i11 = 0;
                while (i11 < iE) {
                    p206n1.g gVarD = cVarB.d(i11);
                    int i12 = 0;
                    while (i12 < gVarD.f40551c.size()) {
                        p206n1.a aVar = gVarD.f40551c.get(i12);
                        if (aVar.f40505b != 2) {
                            i10 = i11;
                        } else {
                            int i13 = 0;
                            boolean z10 = false;
                            while (true) {
                                if (i13 >= aVar.f40506c.size()) {
                                    i10 = i11;
                                    break;
                                }
                                p206n1.j jVar = aVar.f40506c.get(i13);
                                C1276u c1276u = jVar.f40564b;
                                if (P.this.L1(c1276u)) {
                                    i10 = i11;
                                    if (jVar.f40566d <= this.f23112c) {
                                        break;
                                    }
                                    arrayList.add(P.this.x1(c1276u, i13));
                                    z10 = true;
                                } else {
                                    i10 = i11;
                                }
                                i13++;
                                i11 = i10;
                            }
                            if (z10) {
                                return arrayList;
                            }
                        }
                        i12++;
                        i11 = i10;
                    }
                    i11++;
                }
                return null;
            } catch (Exception e10) {
                Q3.a.g("ReactExoplayerView", "error in getVideoTrackInfoFromManifest:" + e10.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    class f extends p002a.F {
        f(boolean z10) {
            super(z10);
        }

        @Override // p002a.F
        public void d() {
            P.this.setFullscreen(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReactExoplayerView.java */
    static class g implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final P f23118q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final D0 f23119u;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            this.f23118q.f23036C.n(this.f23118q.f23073a0 * 0.8f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            this.f23118q.f23036C.n(this.f23118q.f23073a0 * 1.0f);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            Activity currentActivity = this.f23119u.getCurrentActivity();
            if (i10 == -2) {
                this.f23118q.f23089q.onAudioFocusChanged.invoke(Boolean.FALSE);
            } else if (i10 == -1) {
                this.f23118q.f23070U = false;
                this.f23118q.f23089q.onAudioFocusChanged.invoke(Boolean.FALSE);
                if (currentActivity != null) {
                    final P p10 = this.f23118q;
                    Objects.requireNonNull(p10);
                    currentActivity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.Q
                        @Override // java.lang.Runnable
                        public final void run() {
                            p10.l2();
                        }
                    });
                }
                this.f23118q.f23045G0.abandonAudioFocus(this);
            } else if (i10 == 1) {
                this.f23118q.f23070U = true;
                this.f23118q.f23089q.onAudioFocusChanged.invoke(Boolean.TRUE);
            }
            if (this.f23118q.f23036C == null || currentActivity == null) {
                return;
            }
            if (i10 == -3) {
                if (this.f23118q.f23066R) {
                    return;
                }
                currentActivity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23125q.d();
                    }
                });
            } else {
                if (i10 != 1 || this.f23118q.f23066R) {
                    return;
                }
                currentActivity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23126q.e();
                    }
                });
            }
        }

        private g(P p10, D0 d10) {
            this.f23118q = p10;
            this.f23119u = d10;
        }
    }

    /* JADX INFO: compiled from: ReactExoplayerView.java */
    private class h extends C1455f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f23120m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Runtime f23121n;

        /* JADX WARN: Illegal instructions before constructor call */
        public h(C1.g gVar, O3.b bVar) {
            int minBufferMs = bVar.getMinBufferMs();
            O3.b.Companion companion = O3.b.INSTANCE;
            super(gVar, minBufferMs != companion.b() ? bVar.getMinBufferMs() : 50000, bVar.getMaxBufferMs() != companion.b() ? bVar.getMaxBufferMs() : 50000, bVar.getBufferForPlaybackMs() != companion.b() ? bVar.getBufferForPlaybackMs() : 2500, bVar.getBufferForPlaybackAfterRebufferMs() != companion.b() ? bVar.getBufferForPlaybackAfterRebufferMs() : 5000, -1, true, bVar.getBackBufferDurationMs() != companion.b() ? bVar.getBackBufferDurationMs() : 0, false);
            this.f23121n = Runtime.getRuntime();
            this.f23120m = (int) Math.floor(((double) ((ActivityManager) P.this.f23043F0.getSystemService("activity")).getMemoryClass()) * (bVar.getMaxHeapAllocationPercent() != companion.a() ? bVar.getMaxHeapAllocationPercent() : 1.0d) * 1024.0d * 1024.0d);
        }

        @Override // androidx.media3.exoplayer.W
        public boolean t(long j10, long j11, float f10) {
            if (P.this.f23101x0 == O3.c.a.DisableBuffering) {
                return false;
            }
            if (P.this.f23101x0 == O3.c.a.DependingOnMemory) {
                int iD = u().d();
                int i10 = this.f23120m;
                if (i10 > 0 && iD >= i10) {
                    return false;
                }
                long j12 = j11 / 1000;
                if (((long) (P.this.f23086n0.getBufferConfig().getMinBufferMemoryReservePercent() != O3.b.INSTANCE.a() ? P.this.f23086n0.getBufferConfig().getMinBufferMemoryReservePercent() : 0.0d)) * this.f23121n.maxMemory() > this.f23121n.maxMemory() - (this.f23121n.totalMemory() - this.f23121n.freeMemory()) && j12 > 2000) {
                    return false;
                }
                if (this.f23121n.freeMemory() == 0) {
                    Q3.a.g("ReactExoplayerView", "Free memory reached 0, forcing garbage collection");
                    this.f23121n.gc();
                    return false;
                }
            }
            return super.t(j10, j11, f10);
        }
    }

    static {
        CookieManager cookieManager = new CookieManager();
        f23031S0 = cookieManager;
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
    }

    public P(D0 d10, InterfaceC1862s interfaceC1862s) {
        super(d10);
        this.f23048I = null;
        this.f23050J = false;
        this.f23066R = false;
        this.f23068S = false;
        this.f23070U = false;
        this.f23071V = 1.0f;
        this.f23072W = EnumC1846b.SPEAKER;
        this.f23073a0 = 1.0f;
        this.f23074b0 = 0;
        this.f23075c0 = false;
        this.f23076d0 = false;
        this.f23077e0 = false;
        this.f23081i0 = false;
        this.f23082j0 = new O3.e();
        this.f23083k0 = new ArrayList<>();
        this.f23084l0 = false;
        this.f23085m0 = -1L;
        this.f23086n0 = new O3.i();
        this.f23093t0 = "disabled";
        this.f23099w0 = true;
        this.f23105z0 = true;
        this.f23033A0 = 250.0f;
        this.f23035B0 = false;
        this.f23037C0 = false;
        this.f23041E0 = false;
        this.f23053K0 = -1L;
        this.f23055L0 = -1L;
        this.f23057M0 = -1L;
        this.f23059N0 = false;
        this.f23061O0 = 1;
        this.f23063P0 = String.valueOf(UUID.randomUUID());
        this.f23067R0 = new a(Looper.getMainLooper());
        this.f23043F0 = d10;
        this.f23089q = new P3.W();
        this.f23094u = interfaceC1862s;
        this.f23096v = interfaceC1862s.getBandWidthMeter();
        if (this.f23069T == null) {
            this.f23069T = new PictureInPictureParams.Builder();
        }
        this.f23078f0 = new Handler();
        s1();
        this.f23045G0 = (AudioManager) d10.getSystemService("audio");
        d10.addLifecycleEventListener(this);
        this.f23047H0 = new S3.a(d10);
        this.f23051J0 = new g(d10);
        this.f23049I0 = new S3.c(this, d10);
    }

    private int A1(m0 m0Var) {
        if (m0Var.f49115a == 0) {
            return -1;
        }
        String language = Locale.getDefault().getLanguage();
        String iSO3Language = Locale.getDefault().getISO3Language();
        for (int i10 = 0; i10 < m0Var.f49115a; i10++) {
            String str = m0Var.b(i10).c(0).f12327d;
            if (str != null && (str.equals(language) || str.equals(iSO3Language))) {
                return i10;
            }
        }
        return 0;
    }

    private void A2() {
        this.f23067R0.sendEmptyMessage(1);
    }

    private void B2() {
        j2();
        q2();
    }

    private void C2() {
        if (this.f23036C == null) {
            return;
        }
        n2();
        if (this.f23098w.D()) {
            this.f23098w.A();
        } else {
            this.f23098w.I();
        }
    }

    private ArrayList<O3.m> D1(int i10) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        try {
            ArrayList<O3.m> arrayList = (ArrayList) executorServiceNewSingleThreadExecutor.submit(new e(this.f23034B.a(), this.f23086n0.getUri(), (this.f23086n0.getContentStartTime() * 1000) - 100)).get(3000L, TimeUnit.MILLISECONDS);
            if (arrayList == null && i10 < 1) {
                return D1(i10 + 1);
            }
            executorServiceNewSingleThreadExecutor.shutdown();
            return arrayList;
        } catch (Exception e10) {
            Q3.a.g("ReactExoplayerView", "error in getVideoTrackInfoFromManifest handling request:" + e10.getMessage());
            return null;
        }
    }

    private void D2(boolean z10, int i10) {
        ImageButton imageButton = (ImageButton) this.f23098w.findViewById(i10);
        if (z10) {
            imageButton.setImageAlpha(0);
            imageButton.setClickable(false);
        } else {
            imageButton.setImageAlpha(255);
            imageButton.setClickable(true);
        }
    }

    private p371y1.b E1(p356x1.D d10, O3.i iVar) {
        iVar.b();
        iVar.getUri();
        this.f23104z.g();
        return null;
    }

    private void E2() {
        DialogC1855k dialogC1855k;
        androidx.media3.ui.c cVar = this.f23098w;
        if (cVar != null) {
            ImageButton imageButton = (ImageButton) cVar.findViewById(R3.a.f7681c);
            if (!this.f23058N || (dialogC1855k = this.f23032A) == null || dialogC1855k.isShowing()) {
                imageButton.setVisibility(0);
            } else {
                imageButton.setVisibility(8);
            }
        }
    }

    private void F1() {
        final Activity currentActivity = this.f23043F0.getCurrentActivity();
        final O3.i iVar = this.f23086n0;
        Runnable runnable = new Runnable() { // from class: com.brentvatne.exoplayer.F
            @Override // java.lang.Runnable
            public final void run() {
                this.f23013q.U1(iVar, this, currentActivity);
            }
        };
        this.f23079g0 = runnable;
        this.f23078f0.postDelayed(runnable, 1L);
    }

    private void F2() {
        boolean zG;
        LinearLayout linearLayout = (LinearLayout) this.f23098w.findViewById(R3.a.f7682d);
        TextView textView = (TextView) this.f23098w.findViewById(R3.a.f7683e);
        Y yW0 = this.f23036C.w0();
        if (yW0.u()) {
            zG = false;
        } else {
            Y.d dVar = new Y.d();
            yW0.r(this.f23036C.n0(), dVar);
            zG = dVar.g();
        }
        if (!zG || this.f23082j0.getLiveLabel() == null) {
            linearLayout.setVisibility(8);
        } else {
            textView.setText(this.f23082j0.getLiveLabel());
            linearLayout.setVisibility(0);
        }
    }

    private void G1() {
        if (this.f23098w == null) {
            androidx.media3.ui.c cVar = new androidx.media3.ui.c(getContext());
            this.f23098w = cVar;
            cVar.w(new b());
        }
        this.f23098w.setPlayer(this.f23036C);
        this.f23100x = this.f23098w.findViewById(R3.a.f7687i);
        this.f23104z.setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23208q.V1(view);
            }
        });
        ((ImageButton) this.f23098w.findViewById(R3.a.f7686h)).setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23209q.W1(view);
            }
        });
        ImageButton imageButton = (ImageButton) this.f23098w.findViewById(R3.a.f7691m);
        ImageButton imageButton2 = (ImageButton) this.f23098w.findViewById(R3.a.f7680b);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23210q.X1(view);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23211q.Y1(view);
            }
        });
        ((ImageButton) this.f23098w.findViewById(R3.a.f7685g)).setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23001q.Z1(view);
            }
        });
        ((ImageButton) this.f23098w.findViewById(R3.a.f7692n)).setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23002q.a2(view);
            }
        });
        ((ImageButton) this.f23098w.findViewById(R3.a.f7681c)).setOnClickListener(new View.OnClickListener() { // from class: com.brentvatne.exoplayer.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23003q.b2(view);
            }
        });
        E2();
        o2();
        c cVar2 = new c();
        this.f23102y = cVar2;
        this.f23036C.F(cVar2);
    }

    private void G2() {
        ImageButton imageButton = (ImageButton) this.f23098w.findViewById(R3.a.f7686h);
        ImageButton imageButton2 = (ImageButton) this.f23098w.findViewById(R3.a.f7685g);
        if (this.f23082j0.getHidePlayPause()) {
            this.f23100x.setAlpha(0.0f);
            imageButton.setClickable(false);
            imageButton2.setClickable(false);
        } else {
            this.f23100x.setAlpha(1.0f);
            imageButton.setClickable(true);
            imageButton2.setClickable(true);
        }
    }

    private void H1(P p10) {
        B1.n nVar = new B1.n(getContext(), new C0685a.b());
        p10.f23038D = nVar;
        B1.n.e.a aVarG = this.f23038D.G();
        int i10 = this.f23074b0;
        if (i10 == 0) {
            i10 = Integer.MAX_VALUE;
        }
        nVar.j0(aVarG.p0(i10));
        h hVar = new h(new C1.g(true, 65536), this.f23086n0.getBufferConfig());
        p146j1.d dVarJ = new p146j1.d(getContext()).m(0).l(true).j();
        p356x1.r rVar = new p356x1.r(this.f23034B);
        if (this.f23081i0) {
            rVar.q(r.f23204a.a(j1(true)));
        }
        rVar.t(new p371y1.a.InterfaceC0589a() { // from class: com.brentvatne.exoplayer.M
            @Override // p371y1.a.InterfaceC0589a
            public final p371y1.a a(Z0.A.b bVar) {
                P.I(this.f23028a, bVar);
                return null;
            }
        }, this.f23104z);
        this.f23036C = new ExoPlayer.b(getContext(), dVarJ).u(p10.f23038D).r(this.f23096v).s(hVar).t(rVar).i();
        R3.d.INSTANCE.a().b(this.f23063P0, this.f23036C);
        p2();
        this.f23036C.F(p10);
        this.f23036C.n(this.f23066R ? 0.0f : this.f23073a0 * 1.0f);
        this.f23104z.setPlayer(this.f23036C);
        this.f23047H0.b(p10);
        this.f23049I0.c();
        this.f23096v.c(new Handler(), p10);
        setPlayWhenReady(!this.f23062P);
        this.f23040E = true;
        this.f23036C.i(new Z0.M(this.f23071V, 1.0f));
        m1(this.f23072W);
        if (this.f23041E0) {
            y2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H2() {
        if (this.f23036C != null) {
            if (this.f23098w != null && M1() && this.f23039D0) {
                this.f23098w.A();
            }
            long jA = (((long) this.f23036C.A()) * this.f23036C.v0()) / 100;
            long jV0 = this.f23036C.v0();
            long jI0 = this.f23036C.I0();
            if (jI0 > jV0) {
                jI0 = jV0;
            }
            if (this.f23053K0 == jI0 && this.f23055L0 == jA && this.f23057M0 == jV0) {
                return;
            }
            this.f23053K0 = jI0;
            this.f23055L0 = jA;
            this.f23057M0 = jV0;
            this.f23089q.onVideoProgress.k(Long.valueOf(jI0), Long.valueOf(jA), Long.valueOf(this.f23036C.v0()), Double.valueOf(B1(jI0)));
        }
    }

    public static /* synthetic */ p371y1.a I(P p10, Z0.A.b bVar) {
        p10.c2(bVar);
        return null;
    }

    private p221o1.u I1() {
        UUID uuidF0;
        int i10;
        O3.f drmProps = this.f23086n0.getDrmProps();
        if (drmProps != null && drmProps.getDrmType() != null && (uuidF0 = p037c1.S.f0(drmProps.getDrmType())) != null) {
            try {
                Q3.a.g("ReactExoplayerView", "drm buildDrmSessionManager");
                return h1(uuidF0, drmProps);
            } catch (p221o1.N e10) {
                if (p037c1.S.f22447a < 18) {
                    i10 = R3.b.f7693a;
                } else {
                    i10 = e10.f41530q == 1 ? R3.b.f7695c : R3.b.f7694b;
                }
                this.f23089q.onVideoError.j(getResources().getString(i10), e10, "3003");
            }
        }
        return null;
    }

    private void I2() {
        this.f23052K = this.f23036C.n0();
        this.f23054L = this.f23036C.Q0() ? Math.max(0L, this.f23036C.I0()) : -9223372036854775807L;
    }

    private void J1(O3.i iVar) {
        ExoPlayer exoPlayer;
        if (iVar.getUri() == null) {
            return;
        }
        p221o1.u uVarI1 = I1();
        if (uVarI1 == null && iVar.getDrmProps() != null && iVar.getDrmProps().getDrmType() != null) {
            Q3.a.b("ReactExoplayerView", "Failed to initialize DRM Session Manager Framework!");
            return;
        }
        p356x1.D dK1 = k1(iVar.getUri(), iVar.getExtension(), uVarI1, iVar.getCropStartMs(), iVar.getCropEndMs());
        p356x1.D o10 = (p356x1.D) C1864u.a(E1(dK1, iVar), dK1);
        p356x1.D dL1 = l1();
        if (dL1 != null) {
            o10 = new p356x1.O(o10, dL1);
        }
        while (true) {
            exoPlayer = this.f23036C;
            if (exoPlayer != null) {
                break;
            }
            try {
                wait();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                Q3.a.b("ReactExoplayerView", e10.toString());
            }
        }
        int i10 = this.f23052K;
        if (i10 != -1) {
            exoPlayer.t(i10, this.f23054L);
            this.f23036C.a1(o10, false);
        } else if (iVar.getStartPositionMs() > 0) {
            this.f23036C.W0(o10, iVar.getStartPositionMs());
        } else {
            this.f23036C.a1(o10, true);
        }
        this.f23036C.c();
        this.f23040E = false;
        n2();
        this.f23089q.onVideoLoadStart.invoke();
        this.f23056M = true;
        y1();
    }

    private void J2(View view, boolean z10, int i10) {
        if (z10) {
            view.setVisibility(i10);
        } else if (view.getVisibility() == i10) {
            view.setVisibility(0);
        }
    }

    private static boolean K1(Z0.L l10) {
        return l10.f11937q == 1002;
    }

    private void K2() {
        final int i10;
        int i11;
        if (this.f23036C.q() || !this.f23056M) {
            return;
        }
        int i12 = 0;
        this.f23056M = false;
        String str = this.f23088p0;
        if (str != null) {
            u2(str, this.f23090q0);
        }
        String str2 = this.f23091r0;
        if (str2 != null) {
            x2(str2, this.f23092s0);
        }
        String str3 = this.f23093t0;
        if (str3 != null) {
            v2(str3, this.f23095u0);
        }
        C1276u c1276uR0 = this.f23036C.R0();
        boolean z10 = c1276uR0 != null && ((i11 = c1276uR0.f12346w) == 90 || i11 == 270);
        if (c1276uR0 != null) {
            i10 = z10 ? c1276uR0.f12344u : c1276uR0.f12343t;
        } else {
            i10 = 0;
        }
        if (c1276uR0 != null) {
            i12 = z10 ? c1276uR0.f12343t : c1276uR0.f12344u;
        }
        final int i13 = i12;
        String str4 = c1276uR0 != null ? c1276uR0.f12324a : null;
        final long jV0 = this.f23036C.v0();
        final long jI0 = this.f23036C.I0();
        final ArrayList<O3.l> audioTrackInfo = getAudioTrackInfo();
        final ArrayList<O3.l> textTrackInfo = getTextTrackInfo();
        if (this.f23086n0.getContentStartTime() != -1) {
            final String str5 = str4;
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.brentvatne.exoplayer.D
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23005q.h2(jV0, jI0, i10, i13, audioTrackInfo, textTrackInfo, str5);
                }
            });
        } else {
            this.f23089q.onVideoLoad.l(Long.valueOf(jV0), Long.valueOf(jI0), Integer.valueOf(i10), Integer.valueOf(i13), audioTrackInfo, textTrackInfo, getVideoTrackInfo(), str4);
            o2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L1(C1276u c1276u) {
        int i10 = c1276u.f12343t;
        if (i10 == -1) {
            i10 = 0;
        }
        int i11 = c1276u.f12344u;
        if (i11 == -1) {
            i11 = 0;
        }
        float f10 = c1276u.f12345v;
        if (f10 == -1.0f) {
            f10 = 0.0f;
        }
        String str = c1276u.f12337n;
        if (str == null) {
            return true;
        }
        try {
            return p281s1.F.s(str, false, false).u(i10, i11, f10);
        } catch (Exception unused) {
            return true;
        }
    }

    private boolean M1() {
        ExoPlayer exoPlayer = this.f23036C;
        return exoPlayer != null && exoPlayer.q();
    }

    private static boolean N1(B1.C c10, a0 a0Var, int i10) {
        return (c10 == null || c10.e() != a0Var || c10.t(i10) == -1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R1(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        C1860p.j(this.f23043F0, this.f23069T, this.f23104z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(O3.i iVar, P p10) {
        if (this.f23059N0 && iVar == this.f23086n0) {
            return;
        }
        try {
            J1(iVar);
        } catch (Exception e10) {
            p10.f23040E = true;
            Q3.a.b("ReactExoplayerView", "Failed to initialize Player! 1");
            Q3.a.b("ReactExoplayerView", e10.toString());
            e10.printStackTrace();
            this.f23089q.onVideoError.j(e10.toString(), e10, "1001");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T1(final O3.i iVar, Activity activity, final P p10) {
        if (this.f23059N0 && iVar == this.f23086n0) {
            return;
        }
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.L
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23025q.S1(iVar, p10);
                }
            });
        } else {
            Q3.a.b("ReactExoplayerView", "Failed to initialize Player!, null activity");
            this.f23089q.onVideoError.j("Failed to initialize Player!", new Exception("Current Activity is null!"), "1001");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(final O3.i iVar, final P p10, final Activity activity) {
        if (this.f23059N0 && iVar == this.f23086n0) {
            return;
        }
        try {
            if (iVar.getUri() == null) {
                return;
            }
            if (this.f23036C == null) {
                H1(p10);
                this.f23080h0 = C1860p.d(this.f23043F0, this);
                C1860p.h(this.f23043F0, this.f23069T, this.f23068S);
            }
            if (this.f23086n0.getIsLocalAssetFile() || this.f23086n0.getIsAsset() || this.f23086n0.getBufferConfig().getCacheSize() <= 0) {
                this.f23081i0 = false;
            } else {
                r.f23204a.b(getContext(), this.f23086n0.getBufferConfig().getCacheSize());
                this.f23081i0 = true;
            }
            if (this.f23040E) {
                this.f23104z.m();
                this.f23104z.h();
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.brentvatne.exoplayer.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23021q.T1(iVar, activity, p10);
                    }
                });
            } else if (iVar == this.f23086n0) {
                J1(iVar);
            }
        } catch (Exception e10) {
            p10.f23040E = true;
            Q3.a.b("ReactExoplayerView", "Failed to initialize Player! 2");
            Q3.a.b("ReactExoplayerView", e10.toString());
            e10.printStackTrace();
            this.f23089q.onVideoError.j(e10.toString(), e10, "1001");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (M1()) {
            return;
        }
        C2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null && exoPlayer.b() == 4) {
            this.f23036C.j(0L);
        }
        setPausedModifier(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        t2(this.f23036C.I0() - ((long) this.f23082j0.getSeekIncrementMS()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        t2(this.f23036C.I0() + ((long) this.f23082j0.getSeekIncrementMS()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        setPausedModifier(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        k2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b2(View view) {
        setFullscreen(!this.f23058N);
    }

    private /* synthetic */ p371y1.a c2(Z0.A.b bVar) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(DialogInterface dialogInterface, int i10) {
        if (i10 == 0) {
            z2();
        }
    }

    private void e1() {
        if (this.f23098w == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f23098w.setLayoutParams(layoutParams);
        int iIndexOfChild = indexOfChild(this.f23098w);
        if (iIndexOfChild != -1) {
            removeViewAt(iIndexOfChild);
        }
        addView(this.f23098w, 1, layoutParams);
        m2(this.f23098w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2() {
        this.f23089q.onVideoFullscreenPlayerDidPresent.invoke();
    }

    private void f1() {
        setRepeatModifier(this.f23087o0);
        setMutedModifier(this.f23066R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2() {
        this.f23089q.onVideoFullscreenPlayerDidDismiss.invoke();
    }

    private InterfaceC2176g.a g1(boolean z10) {
        return C1851g.f(this.f23043F0, z10 ? this.f23096v : null, this.f23086n0.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g2(DialogInterface dialogInterface, int i10) {
        float f10;
        this.f23061O0 = i10;
        if (i10 == 0) {
            f10 = 0.5f;
        } else if (i10 != 2) {
            f10 = i10 != 3 ? 1.0f : 2.0f;
        } else {
            f10 = 1.5f;
        }
        setRateModifier(f10);
    }

    private ArrayList<O3.l> getAudioTrackInfo() {
        ArrayList<O3.l> arrayList = new ArrayList<>();
        B1.n nVar = this.f23038D;
        if (nVar == null) {
            return arrayList;
        }
        B1.B.a aVarO = nVar.o();
        int iC1 = C1(1);
        if (aVarO != null && iC1 != -1) {
            m0 m0VarF = aVarO.f(iC1);
            B1.C cA = this.f23036C.Y0().a(1);
            for (int i10 = 0; i10 < m0VarF.f49115a; i10++) {
                a0 a0VarB = m0VarF.b(i10);
                C1276u c1276uC = a0VarB.c(0);
                O3.l lVarW1 = w1(c1276uC, i10, cA, a0VarB);
                int i11 = c1276uC.f12332i;
                if (i11 == -1) {
                    i11 = 0;
                }
                lVarW1.f(i11);
                arrayList.add(lVarW1);
            }
        }
        return arrayList;
    }

    private ArrayList<O3.l> getTextTrackInfo() {
        ArrayList<O3.l> arrayList = new ArrayList<>();
        B1.n nVar = this.f23038D;
        if (nVar == null) {
            return arrayList;
        }
        B1.B.a aVarO = nVar.o();
        int iC1 = C1(3);
        if (aVarO != null && iC1 != -1) {
            B1.C cA = this.f23036C.Y0().a(2);
            m0 m0VarF = aVarO.f(iC1);
            for (int i10 = 0; i10 < m0VarF.f49115a; i10++) {
                a0 a0VarB = m0VarF.b(i10);
                arrayList.add(w1(a0VarB.c(0), i10, cA, a0VarB));
            }
        }
        return arrayList;
    }

    private ArrayList<O3.m> getVideoTrackInfo() {
        ArrayList<O3.m> arrayList = new ArrayList<>();
        B1.n nVar = this.f23038D;
        if (nVar == null) {
            return arrayList;
        }
        B1.B.a aVarO = nVar.o();
        int iC1 = C1(2);
        if (aVarO != null && iC1 != -1) {
            m0 m0VarF = aVarO.f(iC1);
            for (int i10 = 0; i10 < m0VarF.f49115a; i10++) {
                a0 a0VarB = m0VarF.b(i10);
                for (int i11 = 0; i11 < a0VarB.f12075a; i11++) {
                    C1276u c1276uC = a0VarB.c(i11);
                    if (L1(c1276uC)) {
                        arrayList.add(x1(c1276uC, i11));
                    }
                }
            }
        }
        return arrayList;
    }

    private ArrayList<O3.m> getVideoTrackInfoFromManifest() {
        return D1(0);
    }

    private p221o1.u h1(UUID uuid, O3.f fVar) {
        return i1(uuid, fVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h2(long j10, long j11, int i10, int i11, ArrayList arrayList, ArrayList arrayList2, String str) {
        ArrayList<O3.m> videoTrackInfoFromManifest = getVideoTrackInfoFromManifest();
        if (videoTrackInfoFromManifest != null) {
            this.f23076d0 = true;
        }
        this.f23089q.onVideoLoad.l(Long.valueOf(j10), Long.valueOf(j11), Integer.valueOf(i10), Integer.valueOf(i11), arrayList, arrayList2, videoTrackInfoFromManifest, str);
    }

    private p221o1.u i1(UUID uuid, O3.f fVar, int i10) throws p221o1.N {
        if (p037c1.S.f22447a < 18) {
            return null;
        }
        try {
            p221o1.J j10 = new p221o1.J(fVar.getDrmLicenseServer(), j1(false));
            String[] drmLicenseHeader = fVar.getDrmLicenseHeader();
            for (int i11 = 0; i11 < drmLicenseHeader.length - 1; i11 += 2) {
                j10.e(drmLicenseHeader[i11], drmLicenseHeader[i11 + 1]);
            }
            final p221o1.I iD = p221o1.I.D(uuid);
            if (this.f23075c0) {
                iD.E("securityLevel", "L3");
            }
            return new C3047h.b().g(uuid, new o1.A.c() { // from class: com.brentvatne.exoplayer.v
                @Override // o1.A.c
                public final p221o1.A a(UUID uuid2) {
                    return P.P1(iD, uuid2);
                }
            }).b(null).d(fVar.getMultiDrm()).a(j10);
        } catch (p221o1.N e10) {
            throw e10;
        } catch (Exception e11) {
            if (i10 < 3) {
                return i1(uuid, fVar, i10 + 1);
            }
            this.f23089q.onVideoError.j(e11.toString(), e11, "3006");
            return null;
        }
    }

    private void i2(boolean z10) {
        if (this.f23064Q == z10) {
            return;
        }
        if (this.f23062P && this.f23084l0 && !z10) {
            this.f23089q.onVideoSeek.invoke(Long.valueOf(this.f23036C.I0()), Long.valueOf(this.f23085m0));
            this.f23084l0 = false;
        }
        this.f23064Q = z10;
        this.f23089q.onVideoBuffer.invoke(Boolean.valueOf(z10));
    }

    private p085f1.v j1(boolean z10) {
        return C1851g.g(this.f23043F0, z10 ? this.f23096v : null, this.f23086n0.j());
    }

    private void j2() {
        this.f23045G0.abandonAudioFocus(this.f23051J0);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0196  */
    /* JADX WARN: Code duplicated, block: B:65:0x019a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a6 A[RETURN] */
    private p356x1.D k1(Uri uri, String str, final p221o1.u uVar, long j10, long j11) {
        String lastPathSegment;
        int iH0;
        x1.D.a factory;
        x1.D.a aVarC;
        final C1.e.a aVar;
        p356x1.D d10;
        if (uri == null) {
            throw new IllegalStateException("Invalid video uri");
        }
        if ("rtsp".equals(str)) {
            iH0 = 3;
        } else {
            if (TextUtils.isEmpty(str)) {
                lastPathSegment = uri.getLastPathSegment();
            } else {
                lastPathSegment = "." + str;
            }
            iH0 = p037c1.S.H0(lastPathSegment);
        }
        this.f23094u.a(this.f23103y0);
        Z0.A.c cVarI = new Z0.A.c().i(uri);
        Z0.G gA = C1849e.a(this.f23086n0.getMetadata());
        if (gA != null) {
            cVarI.d(gA);
        }
        this.f23086n0.b();
        cVarI.b(C1849e.b(this.f23086n0.getBufferConfig()).f());
        ArrayList arrayList = new ArrayList();
        p221o1.w c3051l = uVar != null ? new p221o1.w() { // from class: com.brentvatne.exoplayer.N
            @Override // p221o1.w
            public final p221o1.u a(Z0.A a10) {
                return P.Q1(uVar, a10);
            }
        } : new C3051l();
        if (iH0 != 0) {
            if (iH0 == 1) {
                factory = new SsMediaSource.Factory(new androidx.media3.exoplayer.smoothstreaming.a.C0234a(this.f23034B), g1(false));
            } else if (iH0 == 2) {
                InterfaceC2176g.a aVarA = this.f23034B;
                if (this.f23081i0) {
                    aVarA = r.f23204a.a(j1(true));
                }
                aVarC = new HlsMediaSource.Factory(aVarA).i(this.f23086n0.getTextTracksAllowChunklessPreparation());
            } else {
                if (iH0 == 3) {
                    Q3.a.b("Exo Player Exception", "RTSP is not enabled!");
                    throw new IllegalStateException("RTSP is not enabled!");
                }
                if (iH0 != 4) {
                    throw new IllegalStateException("Unsupported type: " + iH0);
                }
                if ("asset".equals(uri.getScheme())) {
                    try {
                        aVarC = new x1.W.b(C1851g.b(this.f23043F0, uri));
                    } catch (Exception unused) {
                        throw new IllegalStateException("cannot open input file:" + uri);
                    }
                } else {
                    aVarC = ("file".equals(uri.getScheme()) || !this.f23081i0) ? new x1.W.b(this.f23034B) : new x1.W.b(r.f23204a.a(j1(true)));
                }
            }
            aVar = this.f23065Q0;
            if (aVar != null) {
                Objects.requireNonNull(aVar);
                aVarC = aVarC.c(new C1.e.a() { // from class: com.brentvatne.exoplayer.O
                    @Override // C1.e.a
                    public final C1.e a(Z0.A a10) {
                        return aVar.a(a10);
                    }
                });
            }
            d10 = aVarC.e(c3051l).f(this.f23094u.b(this.f23086n0.getMinLoadRetryCount())).d(cVarI.f(arrayList).a());
            if (j10 < 0 && j11 >= 0) {
                return new C3266f(d10, j10 * 1000, j11 * 1000);
            }
            if (j10 >= 0) {
                return new C3266f(d10, 1000 * j10, Long.MIN_VALUE);
            }
            if (j11 >= 0) {
                return new C3266f(d10, 0L, j11 * 1000);
            }
            return d10;
        }
        factory = new DashMediaSource.Factory(new androidx.media3.exoplayer.dash.d.a(this.f23034B), g1(false));
        aVarC = factory;
        aVar = this.f23065Q0;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
            aVarC = aVarC.c(new C1.e.a() { // from class: com.brentvatne.exoplayer.O
                @Override // C1.e.a
                public final C1.e a(Z0.A a10) {
                    return aVar.a(a10);
                }
            });
        }
        d10 = aVarC.e(c3051l).f(this.f23094u.b(this.f23086n0.getMinLoadRetryCount())).d(cVarI.f(arrayList).a());
        if (j10 < 0) {
        }
        if (j10 >= 0) {
            return new C3266f(d10, 1000 * j10, Long.MIN_VALUE);
        }
        if (j11 >= 0) {
            return new C3266f(d10, 0L, j11 * 1000);
        }
        return d10;
    }

    private void k2() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f23043F0);
        builder.setTitle(R3.b.f7698f);
        builder.setItems(new String[]{this.f23043F0.getString(R3.b.f7696d)}, new DialogInterface.OnClickListener() { // from class: com.brentvatne.exoplayer.E
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f23012q.d2(dialogInterface, i10);
            }
        });
        builder.show();
    }

    private p356x1.D l1() {
        if (this.f23086n0.getSideLoadedTextTracks() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (O3.g gVar : this.f23086n0.getSideLoadedTextTracks().a()) {
            arrayList.add(new Z0.A.k.a(gVar.getUri()).n(gVar.getType()).m(gVar.getLanguage()).p(1).o(128).l(gVar.getTitle()).i());
        }
        return new p356x1.r(this.f23034B).d(new Z0.A.c().i(this.f23086n0.getUri()).g(arrayList).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l2() {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null && exoPlayer.w()) {
            setPlayWhenReady(false);
        }
        setKeepScreenOn(false);
    }

    private void m1(EnumC1846b enumC1846b) {
        if (this.f23036C != null) {
            int streamType = enumC1846b.getStreamType();
            this.f23036C.z(new C1259c.e().f(p037c1.S.S(streamType)).c(p037c1.S.P(streamType)).a(), false);
            AudioManager audioManager = (AudioManager) this.f23043F0.getSystemService("audio");
            boolean z10 = enumC1846b == EnumC1846b.SPEAKER;
            audioManager.setMode(z10 ? 0 : 3);
            audioManager.setSpeakerphoneOn(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m2(View view) {
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private void n2() {
        m2(this.f23104z);
        m2(this.f23098w);
    }

    private void o1() {
        PlaybackServiceBinder playbackServiceBinder;
        try {
            if (this.f23036C != null && (playbackServiceBinder = this.f23046H) != null) {
                playbackServiceBinder.getService().E(this.f23036C);
            }
            this.f23046H = null;
            ServiceConnection serviceConnection = this.f23044G;
            if (serviceConnection != null) {
                this.f23043F0.unbindService(serviceConnection);
            }
        } catch (Exception unused) {
            Q3.a.g("ReactExoplayerView", "Cloud not cleanup playback service");
        }
    }

    private void o2() {
        if (this.f23098w == null || this.f23036C == null || !this.f23039D0) {
            return;
        }
        F2();
        G2();
        D2(this.f23082j0.getHideForward(), R3.a.f7680b);
        D2(this.f23082j0.getHideRewind(), R3.a.f7691m);
        D2(this.f23082j0.getHideNext(), R3.a.f7684f);
        D2(this.f23082j0.getHidePrevious(), R3.a.f7689k);
        J2(this.f23098w.findViewById(R3.a.f7681c), this.f23082j0.getHideFullscreen(), 8);
        J2(this.f23098w.findViewById(R3.a.f7688j), this.f23082j0.getHidePosition(), 8);
        J2(this.f23098w.findViewById(R3.a.f7690l), this.f23082j0.getHideSeekBar(), 4);
        J2(this.f23098w.findViewById(R3.a.f7679a), this.f23082j0.getHideDuration(), 8);
        J2(this.f23098w.findViewById(R3.a.f7692n), this.f23082j0.getHideSettingButton(), 8);
    }

    private void p1() {
        this.f23067R0.removeMessages(1);
    }

    private void p2() {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer == null) {
            return;
        }
        if (this.f23050J) {
            D1.a aVar = new D1.a("RNVExoplayer");
            this.f23048I = aVar;
            this.f23036C.g(aVar);
        } else {
            D1.a aVar2 = this.f23048I;
            if (aVar2 != null) {
                exoPlayer.O0(aVar2);
                this.f23048I = null;
            }
        }
    }

    private void q1() {
        this.f23052K = -1;
        this.f23054L = -9223372036854775807L;
    }

    private void q2() {
        Runnable runnable;
        if (this.f23036C != null) {
            PlaybackServiceBinder playbackServiceBinder = this.f23046H;
            if (playbackServiceBinder != null) {
                playbackServiceBinder.getService().E(this.f23036C);
                this.f23043F0.unbindService(this.f23044G);
            }
            I2();
            this.f23036C.release();
            this.f23036C.s0(this);
            C1860p.h(this.f23043F0, this.f23069T, false);
            Runnable runnable2 = this.f23080h0;
            if (runnable2 != null) {
                runnable2.run();
            }
            this.f23038D = null;
            R3.d.INSTANCE.a().a(this.f23063P0, this.f23036C);
            this.f23036C = null;
        }
        this.f23067R0.removeMessages(1);
        this.f23047H0.a();
        this.f23049I0.b();
        this.f23096v.a(this);
        Handler handler = this.f23078f0;
        if (handler == null || (runnable = this.f23079g0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f23079g0 = null;
    }

    private boolean r2() {
        return this.f23097v0 || this.f23086n0.getUri() == null || this.f23070U || this.f23045G0.requestAudioFocus(this.f23051J0, 3, 1) == 1;
    }

    private void s1() {
        CookieHandler cookieHandler = CookieHandler.getDefault();
        CookieManager cookieManager = f23031S0;
        if (cookieHandler != cookieManager) {
            CookieHandler.setDefault(cookieManager);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        C1854j c1854j = new C1854j(getContext());
        this.f23104z = c1854j;
        c1854j.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.brentvatne.exoplayer.J
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                this.f23020q.R1(view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        this.f23104z.setLayoutParams(layoutParams);
        addView(this.f23104z, 0, layoutParams);
        this.f23104z.setFocusable(this.f23099w0);
    }

    private void s2() {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            if (!exoPlayer.w()) {
                setPlayWhenReady(true);
            }
            setKeepScreenOn(this.f23105z0);
        }
    }

    private void setPlayWhenReady(boolean z10) {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer == null) {
            return;
        }
        if (!z10) {
            exoPlayer.Y(false);
            return;
        }
        if (this.f23066R) {
            exoPlayer.Y(true);
            return;
        }
        boolean zR2 = r2();
        this.f23070U = zR2;
        if (zR2) {
            this.f23036C.Y(true);
        }
    }

    private O3.l w1(C1276u c1276u, int i10, B1.C c10, a0 a0Var) {
        O3.l lVar = new O3.l();
        lVar.g(i10);
        String str = c1276u.f12337n;
        if (str != null) {
            lVar.i(str);
        }
        String str2 = c1276u.f12327d;
        if (str2 != null) {
            lVar.h(str2);
        }
        String str3 = c1276u.f12325b;
        if (str3 != null) {
            lVar.k(str3);
        }
        lVar.j(N1(c10, a0Var, i10));
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public O3.m x1(C1276u c1276u, int i10) {
        O3.m mVar = new O3.m();
        int i11 = c1276u.f12343t;
        if (i11 == -1) {
            i11 = 0;
        }
        mVar.o(i11);
        int i12 = c1276u.f12344u;
        if (i12 == -1) {
            i12 = 0;
        }
        mVar.k(i12);
        int i13 = c1276u.f12332i;
        mVar.i(i13 != -1 ? i13 : 0);
        mVar.m(c1276u.f12346w);
        String str = c1276u.f12333j;
        if (str != null) {
            mVar.j(str);
        }
        String strValueOf = c1276u.f12324a;
        if (strValueOf == null) {
            strValueOf = String.valueOf(i10);
        }
        mVar.n(strValueOf);
        mVar.l(i10);
        return mVar;
    }

    private void y1() {
        G1();
        setControls(this.f23039D0);
        f1();
    }

    private void y2() {
        if (!this.f23041E0 || this.f23036C == null) {
            return;
        }
        this.f23044G = new d();
        Intent intent = new Intent(this.f23043F0, (Class<?>) W.class);
        intent.setAction("androidx.media3.session.MediaSessionService");
        int i10 = Build.VERSION.SDK_INT;
        this.f23043F0.startForegroundService(intent);
        this.f23043F0.bindService(intent, this.f23044G, i10 >= 29 ? 4097 : 1);
    }

    private void z2() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f23043F0);
        builder.setTitle(R3.b.f7697e);
        builder.setSingleChoiceItems(new String[]{"0.5x", "1.0x", "1.5x", "2.0x"}, this.f23061O0, new DialogInterface.OnClickListener() { // from class: com.brentvatne.exoplayer.G
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f23017q.g2(dialogInterface, i10);
            }
        });
        builder.show();
    }

    @Override // Z0.N.d
    public void A(Z0.H h10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < h10.i(); i10++) {
            Z0.H.b bVarG = h10.g(i10);
            if (bVarG instanceof U1.i) {
                U1.i iVar = (U1.i) h10.g(i10);
                arrayList.add(new O3.k(iVar.f9386q, iVar instanceof U1.n ? ((U1.n) iVar).f9399v : ""));
            } else if (bVarG instanceof R1.a) {
                R1.a aVar = (R1.a) bVarG;
                arrayList.add(new O3.k(aVar.f7654q, aVar.f7655u));
            } else {
                Q3.a.a("ReactExoplayerView", "unhandled metadata " + bVarG);
            }
        }
        this.f23089q.onTimedMetadata.invoke(arrayList);
    }

    public double B1(long j10) {
        Y.d dVar = new Y.d();
        if (!this.f23036C.w0().u()) {
            this.f23036C.w0().r(this.f23036C.n0(), dVar);
        }
        return dVar.f12032f + j10;
    }

    public int C1(int i10) {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer == null) {
            return -1;
        }
        int iL0 = exoPlayer.L0();
        for (int i11 = 0; i11 < iL0; i11++) {
            if (this.f23036C.Z0(i11) == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // Z0.N.d
    public void G(Z0.N.e eVar, Z0.N.e eVar2, int i10) {
        if (i10 == 1) {
            this.f23084l0 = true;
            this.f23085m0 = eVar2.f11965g;
            if (this.f23076d0) {
                w2(2, this.f23091r0, this.f23092s0);
            }
        }
        if (this.f23040E) {
            I2();
        }
        if (this.f23076d0) {
            w2(2, this.f23091r0, this.f23092s0);
            this.f23077e0 = true;
        }
        if (i10 == 0 && this.f23036C.h() == 1) {
            H2();
            this.f23089q.onVideoEnd.invoke();
        }
    }

    @Override // Z0.N.d
    public void L(Z0.L l10) {
        String str = "ExoPlaybackException: " + Z0.L.g(l10.f11937q);
        String str2 = "2" + l10.f11937q;
        int i10 = l10.f11937q;
        if ((i10 == 6000 || i10 == 6002 || i10 == 6004 || i10 == 6006 || i10 == 6007) && !this.f23075c0) {
            this.f23075c0 = true;
            this.f23040E = true;
            I2();
            F1();
            setPlayWhenReady(true);
            return;
        }
        this.f23089q.onVideoError.j(str, l10, str2);
        this.f23040E = true;
        if (!K1(l10)) {
            I2();
            return;
        }
        q1();
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            exoPlayer.J();
            this.f23036C.c();
        }
    }

    @Override // Z0.N.d
    public void M(float f10) {
        this.f23089q.onVolumeChange.invoke(Float.valueOf(f10));
    }

    public boolean O1() {
        String str = this.f23091r0;
        return str == null || "auto".equals(str);
    }

    @Override // C1.d.a
    public void Q(int i10, long j10, long j11) {
        int i11;
        int i12;
        if (this.f23037C0) {
            ExoPlayer exoPlayer = this.f23036C;
            int i13 = 0;
            if (exoPlayer == null) {
                this.f23089q.onVideoBandwidthUpdate.k(Long.valueOf(j11), 0, 0, null);
                return;
            }
            C1276u c1276uR0 = exoPlayer.R0();
            boolean z10 = c1276uR0 != null && ((i12 = c1276uR0.f12346w) == 90 || i12 == 270);
            if (c1276uR0 != null) {
                i11 = z10 ? c1276uR0.f12344u : c1276uR0.f12343t;
            } else {
                i11 = 0;
            }
            if (c1276uR0 != null) {
                i13 = z10 ? c1276uR0.f12343t : c1276uR0.f12344u;
            }
            this.f23089q.onVideoBandwidthUpdate.k(Long.valueOf(j11), Integer.valueOf(i13), Integer.valueOf(i11), c1276uR0 != null ? c1276uR0.f12324a : null);
        }
    }

    @Override // p221o1.t
    public void a0(int i10, x1.D.b bVar) {
        Q3.a.a("DRM Info", "onDrmKeysRemoved");
    }

    @Override // p221o1.t
    public void d0(int i10, x1.D.b bVar, int i11) {
        Q3.a.a("DRM Info", "onDrmSessionAcquired");
    }

    @Override // Z0.N.d
    public void e0(Z0.N n10, Z0.N.c cVar) {
        String str;
        String str2;
        if (cVar.a(4) || cVar.a(5)) {
            int iB = n10.b();
            boolean zW = n10.w();
            String str3 = "onStateChanged: playWhenReady=" + zW + ", playbackState=";
            this.f23089q.onPlaybackRateChange.invoke(Float.valueOf((zW && iB == 3) ? 1.0f : 0.0f));
            if (iB != 1) {
                if (iB == 2) {
                    str2 = str3 + "buffering";
                    i2(true);
                    p1();
                    setKeepScreenOn(this.f23105z0);
                } else if (iB == 3) {
                    str = str3 + "ready";
                    this.f23089q.onReadyForDisplay.invoke();
                    i2(false);
                    p1();
                    A2();
                    K2();
                    if (this.f23077e0 && this.f23076d0) {
                        this.f23077e0 = false;
                        w2(2, this.f23091r0, this.f23092s0);
                    }
                    androidx.media3.ui.c cVar2 = this.f23098w;
                    if (cVar2 != null) {
                        cVar2.I();
                    }
                    setKeepScreenOn(this.f23105z0);
                } else if (iB != 4) {
                    str2 = str3 + "unknown";
                } else {
                    str2 = str3 + "ended";
                    H2();
                    this.f23089q.onVideoEnd.invoke();
                    j2();
                    setKeepScreenOn(false);
                }
                Q3.a.a("ReactExoplayerView", str2);
            }
            str = str3 + "idle";
            this.f23089q.onVideoIdle.invoke();
            p1();
            if (!n10.w()) {
                setKeepScreenOn(false);
            }
            str2 = str;
            Q3.a.a("ReactExoplayerView", str2);
        }
    }

    @Override // Z0.N.d
    public void g(p021b1.d dVar) {
        if (dVar.f21783a.isEmpty() || dVar.f21783a.get(0).f21746a == null) {
            return;
        }
        this.f23089q.onTextTrackDataChanged.invoke(dVar.f21783a.get(0).f21746a.toString());
    }

    public boolean getPreventsDisplaySleepDuringVideoPlayback() {
        return this.f23105z0;
    }

    @Override // Z0.N.d
    public void h0(h0 h0Var) {
        this.f23089q.onTextTracks.invoke(getTextTrackInfo());
        this.f23089q.onAudioTracks.invoke(getAudioTrackInfo());
        this.f23089q.onVideoTracks.invoke(getVideoTrackInfo());
    }

    @Override // p221o1.t
    public void i0(int i10, x1.D.b bVar) {
        Q3.a.a("DRM Info", "onDrmKeysLoaded");
    }

    @Override // p221o1.t
    public void k0(int i10, x1.D.b bVar, Exception exc) {
        Q3.a.a("DRM Info", "onDrmSessionManagerError");
        this.f23089q.onVideoError.j("onDrmSessionManagerError", exc, "3002");
    }

    public void n1() {
        B2();
        this.f23043F0.removeLifecycleEventListener(this);
        q2();
        this.f23059N0 = true;
    }

    @Override // p221o1.t
    public void o0(int i10, x1.D.b bVar) {
        Q3.a.a("DRM Info", "onDrmKeysRestored");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        o1();
        super.onDetachedFromWindow();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        n1();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.f23060O = true;
        Activity currentActivity = this.f23043F0.getCurrentActivity();
        int i10 = p037c1.S.f22447a;
        boolean z10 = i10 >= 24 && currentActivity != null && currentActivity.isInPictureInPictureMode();
        boolean z11 = i10 >= 24 && currentActivity != null && currentActivity.isInMultiWindowMode();
        if (this.f23035B0 || z10 || z11) {
            return;
        }
        if (this.f23036C.k0()) {
            this.f23042F = true;
        }
        setPlayWhenReady(false);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        if (!this.f23035B0 || !this.f23060O) {
            setPlayWhenReady(!this.f23062P || this.f23042F);
        }
        this.f23060O = false;
        this.f23042F = false;
    }

    @Override // Z0.N.d
    public void r(Z0.M m10) {
        this.f23089q.onPlaybackRateChange.invoke(Float.valueOf(m10.f11943a));
    }

    public void r1() {
        ExoPlayer exoPlayer;
        if (this.f23086n0.getUri() != null && (exoPlayer = this.f23036C) != null) {
            exoPlayer.stop();
            this.f23036C.x();
        }
        this.f23104z.g();
        this.f23086n0 = new O3.i();
        this.f23034B = null;
        q1();
    }

    @Override // S3.b
    public void s() {
        this.f23089q.onVideoAudioBecomingNoisy.invoke();
    }

    @Override // p221o1.t
    public void s0(int i10, x1.D.b bVar) {
        Q3.a.a("DRM Info", "onDrmSessionReleased");
    }

    public void setAudioOutput(EnumC1846b enumC1846b) {
        if (this.f23072W != enumC1846b) {
            this.f23072W = enumC1846b;
            m1(enumC1846b);
        }
    }

    public void setBufferingStrategy(O3.c.a aVar) {
        this.f23101x0 = aVar;
    }

    public void setCmcdConfigurationFactory(C1.e.a aVar) {
        this.f23065Q0 = aVar;
    }

    public void setControls(boolean z10) {
        this.f23039D0 = z10;
        if (z10) {
            e1();
            E2();
        } else {
            int iIndexOfChild = indexOfChild(this.f23098w);
            if (iIndexOfChild != -1) {
                removeViewAt(iIndexOfChild);
            }
        }
        o2();
    }

    public void setControlsStyles(O3.e eVar) {
        this.f23082j0 = eVar;
        o2();
    }

    public void setDebug(boolean z10) {
        this.f23050J = z10;
        p2();
    }

    public void setDisableDisconnectError(boolean z10) {
        this.f23103y0 = z10;
    }

    public void setDisableFocus(boolean z10) {
        this.f23097v0 = z10;
    }

    public void setEnterPictureInPictureOnLeave(boolean z10) {
        this.f23068S = z10;
        if (this.f23036C != null) {
            C1860p.h(this.f23043F0, this.f23069T, z10);
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean z10) {
        this.f23099w0 = z10;
        this.f23104z.setFocusable(z10);
    }

    public void setFullscreen(boolean z10) {
        if (z10 == this.f23058N) {
            return;
        }
        this.f23058N = z10;
        if (this.f23043F0.getCurrentActivity() == null) {
            return;
        }
        if (this.f23058N) {
            this.f23032A = new DialogC1855k(getContext(), this.f23104z, this, this.f23098w, new f(true), this.f23082j0);
            this.f23089q.onVideoFullscreenPlayerWillPresent.invoke();
            DialogC1855k dialogC1855k = this.f23032A;
            if (dialogC1855k != null) {
                dialogC1855k.show();
            }
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.H
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23018q.e2();
                }
            });
        } else {
            this.f23089q.onVideoFullscreenPlayerWillDismiss.invoke();
            DialogC1855k dialogC1855k2 = this.f23032A;
            if (dialogC1855k2 != null) {
                dialogC1855k2.dismiss();
                n2();
                setControls(this.f23039D0);
            }
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23019q.f2();
                }
            });
        }
        E2();
    }

    public void setHideShutterView(boolean z10) {
        this.f23104z.setHideShutterView(z10);
    }

    protected void setIsInPictureInPicture(boolean z10) {
        this.f23089q.onPictureInPictureStatusChanged.invoke(Boolean.valueOf(z10));
        DialogC1855k dialogC1855k = this.f23032A;
        if (dialogC1855k != null && dialogC1855k.isShowing()) {
            if (z10) {
                this.f23032A.e();
                return;
            }
            return;
        }
        Activity currentActivity = this.f23043F0.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView().findViewById(R.id.content);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (!z10) {
            viewGroup.removeView(this.f23104z);
            if (this.f23083k0.isEmpty()) {
                return;
            }
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                viewGroup.getChildAt(i10).setVisibility(this.f23083k0.get(i10).intValue());
            }
            addView(this.f23104z, 0, layoutParams);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f23104z.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f23104z);
        }
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            if (viewGroup.getChildAt(i11) != this.f23104z) {
                this.f23083k0.add(Integer.valueOf(viewGroup.getChildAt(i11).getVisibility()));
                viewGroup.getChildAt(i11).setVisibility(8);
            }
        }
        viewGroup.addView(this.f23104z, layoutParams);
    }

    public void setMaxBitRateModifier(int i10) {
        this.f23074b0 = i10;
        if (this.f23036C == null || !O1()) {
            return;
        }
        B1.n nVar = this.f23038D;
        B1.n.e.a aVarG = nVar.G();
        int i11 = this.f23074b0;
        if (i11 == 0) {
            i11 = Integer.MAX_VALUE;
        }
        nVar.j0(aVarG.p0(i11));
    }

    public void setMutedModifier(boolean z10) {
        this.f23066R = z10;
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            exoPlayer.n(z10 ? 0.0f : this.f23073a0);
        }
        if (z10) {
            return;
        }
        r2();
    }

    public void setPausedModifier(boolean z10) {
        this.f23062P = z10;
        if (this.f23036C != null) {
            if (z10) {
                l2();
            } else {
                s2();
            }
        }
    }

    public void setPlayInBackground(boolean z10) {
        this.f23035B0 = z10;
    }

    public void setPreventsDisplaySleepDuringVideoPlayback(boolean z10) {
        this.f23105z0 = z10;
    }

    public void setProgressUpdateInterval(float f10) {
        this.f23033A0 = f10;
    }

    public void setRateModifier(float f10) {
        if (f10 <= 0.0f) {
            Q3.a.g("ReactExoplayerView", "cannot set rate <= 0");
            return;
        }
        this.f23071V = f10;
        if (this.f23036C != null) {
            this.f23036C.i(new Z0.M(this.f23071V, 1.0f));
        }
    }

    public void setRepeatModifier(boolean z10) {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            if (z10) {
                exoPlayer.f(1);
            } else {
                exoPlayer.f(0);
            }
        }
        this.f23087o0 = z10;
    }

    public void setReportBandwidth(boolean z10) {
        this.f23037C0 = z10;
    }

    public void setResizeModeModifier(int i10) {
        C1854j c1854j = this.f23104z;
        if (c1854j != null) {
            c1854j.setResizeMode(i10);
        }
    }

    public void setShowNotificationControls(boolean z10) {
        this.f23041E0 = z10;
        ServiceConnection serviceConnection = this.f23044G;
        if (serviceConnection == null && z10) {
            y2();
        } else {
            if (z10 || serviceConnection == null) {
                return;
            }
            o1();
        }
    }

    public void setShutterColor(Integer num) {
        this.f23104z.setShutterColor(num.intValue());
    }

    public void setSrc(O3.i iVar) {
        if (iVar.getUri() == null) {
            r1();
            return;
        }
        q1();
        boolean zR = iVar.r(this.f23086n0);
        this.f23075c0 = false;
        this.f23086n0 = iVar;
        this.f23034B = C1851g.f(this.f23043F0, this.f23096v, iVar.j());
        if (iVar.getCmcdProps() != null) {
            setCmcdConfigurationFactory(new C1848d(iVar.getCmcdProps()).h());
        } else {
            setCmcdConfigurationFactory(null);
        }
        if (zR) {
            return;
        }
        this.f23040E = true;
        F1();
    }

    public void setSubtitleStyle(O3.j jVar) {
        this.f23104z.setSubtitleStyle(jVar);
    }

    public void setViewType(int i10) {
        this.f23104z.n(i10);
    }

    public void setVolumeModifier(float f10) {
        this.f23073a0 = f10;
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            exoPlayer.n(f10);
        }
    }

    public void t1(int i10) {
        this.f23038D.m(this.f23038D.c().F().r0(i10, true).D());
    }

    public void t2(long j10) {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            exoPlayer.j(j10);
        }
    }

    public void u1() {
        this.f23069T.setActions(C1860p.q(this.f23043F0, this.f23062P, this.f23049I0));
        C1860p.p(this.f23043F0, this.f23069T.setAspectRatio(C1860p.k(this.f23036C)).build());
    }

    public void u2(String str, String str2) {
        this.f23088p0 = str;
        this.f23090q0 = str2;
        w2(1, str, str2);
    }

    public void v1() {
        Activity currentActivity = this.f23043F0.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView().findViewById(R.id.content);
        if (!this.f23083k0.isEmpty()) {
            if (this.f23104z.getParent().equals(viewGroup)) {
                viewGroup.removeView(this.f23104z);
            }
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                viewGroup.getChildAt(i10).setVisibility(this.f23083k0.get(i10).intValue());
            }
            this.f23083k0.clear();
        }
        if (currentActivity.isInPictureInPictureMode()) {
            currentActivity.moveTaskToBack(false);
        }
    }

    public void v2(String str, String str2) {
        this.f23093t0 = str;
        this.f23095u0 = str2;
        w2(3, str, str2);
    }

    @Override // Z0.N.d
    public void w0(boolean z10) {
        if (z10 && this.f23084l0) {
            this.f23089q.onVideoSeek.invoke(Long.valueOf(this.f23036C.I0()), Long.valueOf(this.f23085m0));
        }
        C1860p.i(this.f23043F0, this.f23069T, this.f23049I0, !z10);
        this.f23089q.onVideoPlaybackStateChanged.invoke(Boolean.valueOf(z10), Boolean.valueOf(this.f23084l0));
        if (z10) {
            this.f23084l0 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0148  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069 A[EDGE_INSN: B:30:0x0069->B:31:0x006a BREAK  A[LOOP:0: B:22:0x004f->B:29:0x0066]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    public void w2(int i10, String str, String str2) {
        B1.B.a aVarO;
        int i11;
        int iA1;
        C1276u c1276u;
        if (this.f23036C == null) {
            return;
        }
        int iC1 = C1(i10);
        int i12 = -1;
        if (iC1 == -1 || (aVarO = this.f23038D.o()) == null) {
            return;
        }
        m0 m0VarF = aVarO.f(iC1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        String str3 = TextUtils.isEmpty(str) ? "default" : str;
        if ("disabled".equals(str3)) {
            t1(iC1);
            return;
        }
        boolean z10 = true;
        if ("language".equals(str3)) {
            iA1 = 0;
            while (true) {
                if (iA1 >= m0VarF.f49115a) {
                    iA1 = -1;
                    break;
                }
                String str4 = m0VarF.b(iA1).c(0).f12327d;
                if (str4 != null && str4.equals(str2)) {
                    break;
                } else {
                    iA1++;
                }
            }
            i11 = -1;
        } else if ("title".equals(str3)) {
            iA1 = 0;
            while (true) {
                if (iA1 >= m0VarF.f49115a) {
                    iA1 = -1;
                    break;
                }
                String str5 = m0VarF.b(iA1).c(0).f12325b;
                if (str5 != null && str5.equals(str2)) {
                    break;
                } else {
                    iA1++;
                }
            }
            i11 = -1;
        } else if ("index".equals(str3)) {
            int i13 = Q3.b.i(str2, -1);
            if (i13 == -1) {
                iA1 = -1;
                break;
            }
            if (i10 == 2 && m0VarF.f49115a == 1) {
                if (i13 < m0VarF.b(0).f12075a) {
                    arrayList.set(0, Integer.valueOf(i13));
                }
                iA1 = 0;
            } else {
                if (i13 >= m0VarF.f49115a) {
                    iA1 = -1;
                    break;
                }
                iA1 = i13;
            }
            i11 = -1;
        } else if ("resolution".equals(str3)) {
            int i14 = Q3.b.i(str2, -1);
            if (i14 != -1) {
                int i15 = -1;
                int i16 = 0;
                while (i16 < m0VarF.f49115a) {
                    a0 a0VarB = m0VarF.b(i16);
                    int i17 = i12;
                    int i18 = 0;
                    C1276u c1276u2 = null;
                    while (true) {
                        if (i18 >= a0VarB.f12075a) {
                            z10 = false;
                            c1276u = c1276u2;
                            i12 = i17;
                            break;
                        }
                        C1276u c1276uC = a0VarB.c(i18);
                        int i19 = c1276uC.f12344u;
                        if (i19 == i14) {
                            arrayList.set(0, Integer.valueOf(i18));
                            i15 = i16;
                            c1276u = null;
                            break;
                        }
                        if (this.f23076d0) {
                            if (c1276u2 != null) {
                                if ((c1276uC.f12332i > c1276u2.f12332i || i19 > c1276u2.f12344u) && i19 < i14) {
                                    c1276u2 = c1276uC;
                                    i17 = i18;
                                }
                            } else if (i19 < i14) {
                                c1276u2 = c1276uC;
                                i17 = i18;
                            }
                        }
                        i18++;
                        i12 = -1;
                        z10 = true;
                    }
                    if (c1276u == null && this.f23076d0 && !z10) {
                        int i20 = Integer.MAX_VALUE;
                        for (int i21 = 0; i21 < a0VarB.f12075a; i21++) {
                            int i22 = a0VarB.c(i21).f12344u;
                            if (i22 < i20) {
                                arrayList.set(0, Integer.valueOf(i21));
                                i15 = i16;
                                i20 = i22;
                            }
                        }
                    }
                    if (c1276u != null && i12 != -1) {
                        arrayList.set(0, Integer.valueOf(i12));
                        i15 = i16;
                    }
                    i16++;
                    i12 = -1;
                    z10 = true;
                }
                iA1 = i15;
            } else {
                iA1 = -1;
            }
            i11 = -1;
        } else {
            if (i10 == 3 && p037c1.S.f22447a > 18) {
                CaptioningManager captioningManager = (CaptioningManager) this.f23043F0.getSystemService("captioning");
                if (captioningManager == null || !captioningManager.isEnabled()) {
                    iA1 = -1;
                } else {
                    iA1 = A1(m0VarF);
                }
            } else if (iC1 == 1) {
                iA1 = A1(m0VarF);
            } else {
                i11 = -1;
                iA1 = -1;
            }
            i11 = -1;
        }
        if (iA1 == i11 && i10 == 2 && m0VarF.f49115a != 0) {
            a0 a0VarB2 = m0VarF.b(0);
            arrayList = new ArrayList(a0VarB2.f12075a);
            for (int i23 = 0; i23 < a0VarB2.f12075a; i23++) {
                arrayList.add(Integer.valueOf(i23));
            }
            int i24 = 0;
            for (int i25 = 0; i25 < arrayList.size(); i25++) {
                if (L1(a0VarB2.c(i25))) {
                    i24++;
                }
            }
            if (arrayList.size() != 1) {
                ArrayList arrayList2 = new ArrayList(i24 + 1);
                for (int i26 = 0; i26 < arrayList.size(); i26++) {
                    if (L1(a0VarB2.c(i26))) {
                        arrayList2.add((Integer) arrayList.get(i26));
                    }
                }
                arrayList = arrayList2;
            }
            iA1 = 0;
        }
        if (iA1 == -1) {
            t1(iC1);
            return;
        }
        b0 b0Var = new b0(m0VarF.b(iA1), arrayList);
        B1.n.e.a aVarI0 = this.f23038D.c().F().m0(true).n0(true).o0(true).r0(iC1, false).i0(b0Var.b());
        if (i10 == 2 && O1()) {
            int i27 = this.f23074b0;
            aVarI0.p0(i27 == 0 ? Integer.MAX_VALUE : i27);
        } else {
            aVarI0.C(b0Var);
        }
        this.f23038D.m(aVarI0.D());
    }

    public void x2(String str, String str2) {
        this.f23091r0 = str;
        this.f23092s0 = str2;
        if (this.f23056M) {
            return;
        }
        w2(2, str, str2);
    }

    public void z1(Promise promise) {
        ExoPlayer exoPlayer = this.f23036C;
        if (exoPlayer != null) {
            promise.resolve(Float.valueOf(exoPlayer.I0() / 1000.0f));
        } else {
            promise.reject("PLAYER_NOT_AVAILABLE", "Player is not initialized.");
        }
    }

    @Override // Z0.N.d
    public void K(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p221o1.A P1(p221o1.I i10, UUID uuid) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p221o1.u Q1(p221o1.u uVar, Z0.A a10) {
        return uVar;
    }

    @Override // Z0.N.d
    public void j0(Y y10, int i10) {
    }
}
