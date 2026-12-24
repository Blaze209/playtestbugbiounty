package p249q;

import A.AbstractC0633p;
import A.F;
import A.InterfaceC0652z;
import A.T0;
import A.Z;
import A.Z0;
import A.i1;
import A.r;
import F.d;
import F.n;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import p264r.B;
import p309u.C3196a;
import p339w.g;
import p339w.k;
import p340w0.f;
import p354x.C3236g0;
import p354x.G;
import p354x.InterfaceC3241j;
import p354x.X;
import p384z.InterfaceC3334l;

/* JADX INFO: renamed from: q.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraControlImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class C3123v implements F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f44517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f44518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f44519d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f44520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final F.d f44521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Z0.b f44522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final D1 f44523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r2 f44524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k2 f44525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C3105o1 f44526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    t2 f44527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f44528m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C3074e0 f44529n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o2 f44530o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f44531p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private X.i f44532q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f44533r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f44534s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C3196a f44535t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicLong f44536u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile q<Void> f44537v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f44538w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f44539x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a f44540y;

    /* JADX INFO: renamed from: q.v$a */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class a extends AbstractC0633p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set<AbstractC0633p> f44541a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<AbstractC0633p, Executor> f44542b = new ArrayMap();

        a() {
        }

        @Override // A.AbstractC0633p
        public void a(final int i10) {
            for (final AbstractC0633p abstractC0633p : this.f44541a) {
                try {
                    this.f44542b.get(abstractC0633p).execute(new Runnable() { // from class: q.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC0633p.a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C3236g0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // A.AbstractC0633p
        public void b(final int i10, final InterfaceC0652z interfaceC0652z) {
            for (final AbstractC0633p abstractC0633p : this.f44541a) {
                try {
                    this.f44542b.get(abstractC0633p).execute(new Runnable() { // from class: q.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC0633p.b(i10, interfaceC0652z);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C3236g0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // A.AbstractC0633p
        public void c(final int i10, final r rVar) {
            for (final AbstractC0633p abstractC0633p : this.f44541a) {
                try {
                    this.f44542b.get(abstractC0633p).execute(new Runnable() { // from class: q.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC0633p.c(i10, rVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C3236g0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        void i(Executor executor, AbstractC0633p abstractC0633p) {
            this.f44541a.add(abstractC0633p);
            this.f44542b.put(abstractC0633p, executor);
        }

        void m(AbstractC0633p abstractC0633p) {
            this.f44541a.remove(abstractC0633p);
            this.f44542b.remove(abstractC0633p);
        }
    }

    /* JADX INFO: renamed from: q.v$b */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<c> f44543a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f44544b;

        b(Executor executor) {
            this.f44544b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c cVar : this.f44543a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            this.f44543a.removeAll(hashSet);
        }

        void b(c cVar) {
            this.f44543a.add(cVar);
        }

        void d(c cVar) {
            this.f44543a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f44544b.execute(new Runnable() { // from class: q.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44550q.c(totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: q.v$c */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    C3123v(B b10, ScheduledExecutorService scheduledExecutorService, Executor executor, F.d dVar, T0 t10) {
        Z0.b bVar = new Z0.b();
        this.f44522g = bVar;
        this.f44531p = 0;
        this.f44533r = false;
        this.f44534s = 2;
        this.f44536u = new AtomicLong(0L);
        this.f44537v = n.p(null);
        this.f44538w = 1;
        this.f44539x = 0L;
        a aVar = new a();
        this.f44540y = aVar;
        this.f44520e = b10;
        this.f44521f = dVar;
        this.f44518c = executor;
        this.f44530o = new o2(executor);
        b bVar2 = new b(executor);
        this.f44517b = bVar2;
        bVar.z(this.f44538w);
        bVar.j(X0.f(bVar2));
        bVar.j(aVar);
        this.f44526k = new C3105o1(this, b10, executor);
        this.f44523h = new D1(this, scheduledExecutorService, executor, t10);
        this.f44524i = new r2(this, b10, executor);
        this.f44525j = new k2(this, b10, executor);
        this.f44527l = new x2(b10);
        this.f44535t = new C3196a(t10);
        this.f44528m = new g(this, executor);
        this.f44529n = new C3074e0(this, b10, t10, executor, scheduledExecutorService);
    }

    public static int O(B b10, int i10) {
        int[] iArr = (int[]) b10.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (Y(i10, iArr)) {
            return i10;
        }
        return Y(1, iArr) ? 1 : 0;
    }

    private int Q(int i10) {
        int[] iArr = (int[]) this.f44520e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (Y(i10, iArr)) {
            return i10;
        }
        return Y(1, iArr) ? 1 : 0;
    }

    private boolean W() {
        return S() > 0;
    }

    private static boolean Y(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    static boolean Z(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof i1) && (l10 = (Long) ((i1) tag).d("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(Executor executor, AbstractC0633p abstractC0633p) {
        this.f44540y.i(executor, abstractC0633p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q e0(int i10, int i11, int i12, Void r10) {
        return n.p(this.f44529n.c(i10, i11, i12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(AbstractC0633p abstractC0633p) {
        this.f44540y.m(abstractC0633p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q g0(List list, int i10, int i11, int i12, Void r10) {
        return this.f44529n.i(list, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(androidx.concurrent.futures.c.a aVar) {
        n.C(v0(u0()), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i0(final androidx.concurrent.futures.c.a aVar) {
        this.f44518c.execute(new Runnable() { // from class: q.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f44441q.h0(aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean j0(long j10, androidx.concurrent.futures.c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!Z(totalCaptureResult, j10)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object k0(final long j10, final androidx.concurrent.futures.c.a aVar) {
        z(new c() { // from class: q.q
            @Override // p249q.C3123v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return C3123v.j0(j10, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    private q<Void> v0(final long j10) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.p
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44469a.k0(j10, aVar);
            }
        });
    }

    void A(final Executor executor, final AbstractC0633p abstractC0633p) {
        this.f44518c.execute(new Runnable() { // from class: q.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f44400q.c0(executor, abstractC0633p);
            }
        });
    }

    void B() {
        synchronized (this.f44519d) {
            try {
                int i10 = this.f44531p;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f44531p = i10 - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void C(boolean z10) {
        this.f44533r = z10;
        if (!z10) {
            A.X.a aVar = new A.X.a();
            aVar.v(this.f44538w);
            aVar.w(true);
            p234p.a.C0479a c0479a = new p234p.a.C0479a();
            c0479a.f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(N(1)));
            c0479a.f(CaptureRequest.FLASH_MODE, 0);
            aVar.e(c0479a.a());
            s0(Collections.singletonList(aVar.h()));
        }
        u0();
    }

    Rect D() {
        return this.f44524i.e();
    }

    public C3105o1 E() {
        return this.f44526k;
    }

    public int F() {
        return this.f44534s;
    }

    public D1 G() {
        return this.f44523h;
    }

    int H() {
        Integer num = (Integer) this.f44520e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int I() {
        Integer num = (Integer) this.f44520e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int J() {
        Integer num = (Integer) this.f44520e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public X.i K() {
        return this.f44532q;
    }

    public Z0 L() {
        this.f44522g.z(this.f44538w);
        this.f44522g.v(M());
        this.f44522g.n("CameraControlSessionUpdateId", Long.valueOf(this.f44539x));
        return this.f44522g.o();
    }

    Z M() {
        p234p.a.C0479a c0479a = new p234p.a.C0479a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        Z.c cVar = Z.c.REQUIRED;
        c0479a.g(key, 1, cVar);
        this.f44523h.n(c0479a);
        this.f44524i.c(c0479a);
        int iA = this.f44523h.G() ? 5 : 1;
        if (this.f44533r) {
            c0479a.g(CaptureRequest.FLASH_MODE, 2, cVar);
        } else {
            int i10 = this.f44534s;
            if (i10 == 0) {
                iA = this.f44535t.a(2);
            } else if (i10 == 1) {
                iA = 3;
            } else if (i10 == 2) {
                iA = 1;
            }
        }
        c0479a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(N(iA)), cVar);
        c0479a.g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(Q(1)), cVar);
        this.f44526k.k(c0479a);
        this.f44528m.i(c0479a);
        return c0479a.a();
    }

    int N(int i10) {
        return O(this.f44520e, i10);
    }

    int P(int i10) {
        int[] iArr = (int[]) this.f44520e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (Y(i10, iArr)) {
            return i10;
        }
        if (Y(4, iArr)) {
            return 4;
        }
        return Y(1, iArr) ? 1 : 0;
    }

    public k2 R() {
        return this.f44525j;
    }

    int S() {
        int i10;
        synchronized (this.f44519d) {
            i10 = this.f44531p;
        }
        return i10;
    }

    public r2 T() {
        return this.f44524i;
    }

    public t2 U() {
        return this.f44527l;
    }

    void V() {
        synchronized (this.f44519d) {
            this.f44531p++;
        }
    }

    public boolean X() {
        int iE = this.f44530o.e();
        C3236g0.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iE);
        return iE > 0;
    }

    @Override // A.F
    public void a(Z0.b bVar) {
        this.f44527l.a(bVar);
    }

    boolean a0() {
        return this.f44533r;
    }

    @Override // A.F
    public void b() {
        this.f44530o.c();
    }

    @Override // A.F
    public q<List<Void>> c(final List<A.X> list, final int i10, final int i11) {
        if (W()) {
            final int iF = F();
            return d.a(n.B(this.f44537v)).f(new F.a() { // from class: q.n
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44448a.g0(list, i10, iF, i11, (Void) obj);
                }
            }, this.f44518c);
        }
        C3236g0.l("Camera2CameraControlImp", "Camera is not active.");
        return n.n(new InterfaceC3241j.a("Camera is not active."));
    }

    @Override // p354x.InterfaceC3241j
    public q<Void> d(float f10) {
        return !W() ? n.n(new InterfaceC3241j.a("Camera is not active.")) : n.B(this.f44524i.m(f10));
    }

    @Override // A.F
    public Rect e() {
        Rect rect = (Rect) this.f44520e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) f.g(rect);
    }

    @Override // A.F
    public void f(X.i iVar) {
        this.f44532q = iVar;
    }

    @Override // A.F
    public void g(int i10) {
        if (!W()) {
            C3236g0.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f44534s = i10;
        C3236g0.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f44534s);
        t2 t2Var = this.f44527l;
        boolean z10 = true;
        if (this.f44534s != 1 && this.f44534s != 0) {
            z10 = false;
        }
        t2Var.d(z10);
        this.f44537v = t0();
    }

    @Override // A.F
    public void h(Z z10) {
        this.f44528m.g(k.a.e(z10).d()).d(new Runnable() { // from class: q.j
            @Override // java.lang.Runnable
            public final void run() {
                C3123v.b0();
            }
        }, E.c.b());
    }

    @Override // p354x.InterfaceC3241j
    public q<Void> i(boolean z10) {
        return !W() ? n.n(new InterfaceC3241j.a("Camera is not active.")) : n.B(this.f44525j.d(z10));
    }

    @Override // p354x.InterfaceC3241j
    public q<G> j(p354x.F f10) {
        return !W() ? n.n(new InterfaceC3241j.a("Camera is not active.")) : n.B(this.f44523h.b0(f10));
    }

    @Override // A.F
    public q<InterfaceC3334l> k(final int i10, final int i11) {
        if (W()) {
            final int iF = F();
            return d.a(n.B(this.f44537v)).f(new F.a() { // from class: q.o
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44456a.e0(i10, iF, i11, (Void) obj);
                }
            }, this.f44518c);
        }
        C3236g0.l("Camera2CameraControlImp", "Camera is not active.");
        return n.n(new InterfaceC3241j.a("Camera is not active."));
    }

    @Override // A.F
    public Z l() {
        return this.f44528m.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l0(c cVar) {
        this.f44517b.d(cVar);
    }

    @Override // p354x.InterfaceC3241j
    public q<Integer> m(int i10) {
        return !W() ? n.n(new InterfaceC3241j.a("Camera is not active.")) : this.f44526k.l(i10);
    }

    void m0(final AbstractC0633p abstractC0633p) {
        this.f44518c.execute(new Runnable() { // from class: q.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f44484q.f0(abstractC0633p);
            }
        });
    }

    @Override // A.F
    public void n() {
        this.f44528m.j().d(new Runnable() { // from class: q.l
            @Override // java.lang.Runnable
            public final void run() {
                C3123v.d0();
            }
        }, E.c.b());
    }

    void n0() {
        q0(1);
    }

    @Override // A.F
    public void o() {
        this.f44530o.f();
    }

    void o0(boolean z10) {
        C3236g0.a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.f44523h.X(z10);
        this.f44524i.l(z10);
        this.f44525j.j(z10);
        this.f44526k.j(z10);
        this.f44528m.t(z10);
        if (z10) {
            return;
        }
        this.f44532q = null;
        this.f44530o.h();
    }

    public void p0(Rational rational) {
        this.f44523h.Y(rational);
    }

    void q0(int i10) {
        this.f44538w = i10;
        this.f44523h.Z(i10);
        this.f44529n.h(this.f44538w);
    }

    public void r0(boolean z10) {
        this.f44527l.e(z10);
    }

    void s0(List<A.X> list) {
        this.f44521f.b(list);
    }

    public q<Void> t0() {
        return n.B(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.k
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44424a.i0(aVar);
            }
        }));
    }

    long u0() {
        this.f44539x = this.f44536u.getAndIncrement();
        this.f44521f.a();
        return this.f44539x;
    }

    void z(c cVar) {
        this.f44517b.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d0() {
    }
}
