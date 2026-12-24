package p249q;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.C0622j0;
import A.InterfaceC0652z;
import A.M0;
import A.N0;
import A.X;
import A.Z;
import A.Z0;
import A.b1;
import A.c1;
import A.r;
import F.n;
import P.h;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p279s.g;
import p339w.k;
import p340w0.f;
import p354x.C3236g0;
import p354x.r0;

/* JADX INFO: compiled from: ProcessingCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
final class P1 implements InterfaceC3075e1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static List<AbstractC0616g0> f44067p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f44068q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b1 f44069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y f44070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f44071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f44072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C3072d1 f44073e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Z0 f44075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private M0 f44076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Z0 f44077i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f44083o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<AbstractC0616g0> f44074f = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile List<X> f44079k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f44081m = new k.a().d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f44082n = new k.a().d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f44078j = c.UNINITIALIZED;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f44080l = new d();

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class b implements b1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<AbstractC0633p> f44085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC0652z f44087c;

        /* synthetic */ b(int i10, List list, a aVar) {
            this(i10, list);
        }

        @Override // A.b1.a
        public void b(int i10) {
            InterfaceC0652z aVar = this.f44087c;
            if (aVar == null) {
                aVar = new InterfaceC0652z.a();
            }
            Iterator<AbstractC0633p> it = this.f44085a.iterator();
            while (it.hasNext()) {
                it.next().b(this.f44086b, aVar);
            }
        }

        @Override // A.b1.a
        public void c(int i10) {
            Iterator<AbstractC0633p> it = this.f44085a.iterator();
            while (it.hasNext()) {
                it.next().c(this.f44086b, new r(r.a.ERROR));
            }
        }

        @Override // A.b1.a
        public void d(int i10, long j10) {
            Iterator<AbstractC0633p> it = this.f44085a.iterator();
            while (it.hasNext()) {
                it.next().e(this.f44086b);
            }
        }

        @Override // A.b1.a
        public void e(long j10, int i10, InterfaceC0652z interfaceC0652z) {
            this.f44087c = interfaceC0652z;
        }

        @Override // A.b1.a
        public void onCaptureProcessProgressed(int i10) {
            Iterator<AbstractC0633p> it = this.f44085a.iterator();
            while (it.hasNext()) {
                it.next().d(this.f44086b, i10);
            }
        }

        private b(int i10, List<AbstractC0633p> list) {
            this.f44087c = null;
            this.f44086b = i10;
            this.f44085a = list;
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    P1(b1 b1Var, Y y10, g gVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f44083o = 0;
        this.f44073e = new C3072d1(gVar);
        this.f44069a = b1Var;
        this.f44070b = y10;
        this.f44071c = executor;
        this.f44072d = scheduledExecutorService;
        int i10 = f44068q;
        f44068q = i10 + 1;
        this.f44083o = i10;
        C3236g0.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f44083o + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void A(Void r10) {
        C(this.f44073e);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        C3236g0.a("ProcessingCaptureSession", "== deInitSession (id=" + this.f44083o + ")");
        this.f44069a.g();
    }

    private void D(k kVar, k kVar2) {
        p234p.a.C0479a c0479a = new p234p.a.C0479a();
        c0479a.d(kVar);
        c0479a.d(kVar2);
        this.f44069a.d(c0479a.a());
    }

    private static void o(List<X> list) {
        for (X x10 : list) {
            Iterator<AbstractC0633p> it = x10.c().iterator();
            while (it.hasNext()) {
                it.next().a(x10.f());
            }
        }
    }

    private static List<c1> p(List<AbstractC0616g0> list) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC0616g0 abstractC0616g0 : list) {
            f.b(abstractC0616g0 instanceof c1, "Surface must be SessionProcessorSurface");
            arrayList.add((c1) abstractC0616g0);
        }
        return arrayList;
    }

    private static boolean q(X x10) {
        for (AbstractC0616g0 abstractC0616g0 : x10.i()) {
            if (t(abstractC0616g0) || u(abstractC0616g0)) {
                return true;
            }
        }
        return false;
    }

    private static boolean r(AbstractC0616g0 abstractC0616g0) {
        return Objects.equals(abstractC0616g0.g(), androidx.camera.core.f.class);
    }

    private static boolean s(AbstractC0616g0 abstractC0616g0) {
        return Objects.equals(abstractC0616g0.g(), p354x.X.class);
    }

    private static boolean t(AbstractC0616g0 abstractC0616g0) {
        return Objects.equals(abstractC0616g0.g(), r0.class);
    }

    private static boolean u(AbstractC0616g0 abstractC0616g0) {
        return Objects.equals(abstractC0616g0.g(), h.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(AbstractC0616g0 abstractC0616g0) {
        C0622j0.c(this.f44074f);
        if (abstractC0616g0 != null) {
            abstractC0616g0.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(AbstractC0616g0 abstractC0616g0) {
        f44067p.remove(abstractC0616g0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q z(Z0 z10, CameraDevice cameraDevice, U1.a aVar, List list) {
        M0 m0A;
        C3236g0.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + this.f44083o + ")");
        if (this.f44078j == c.DE_INITIALIZED) {
            return n.n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final AbstractC0616g0 abstractC0616g0F = null;
        if (list.contains(null)) {
            return n.n(new AbstractC0616g0.a("Surface closed", z10.o().get(list.indexOf(null))));
        }
        M0 m0A2 = null;
        M0 m0A3 = null;
        M0 m0A4 = null;
        for (int i10 = 0; i10 < z10.o().size(); i10++) {
            AbstractC0616g0 abstractC0616g0 = z10.o().get(i10);
            if (t(abstractC0616g0) || u(abstractC0616g0)) {
                m0A2 = M0.a(abstractC0616g0.j().get(), abstractC0616g0.h(), abstractC0616g0.i());
            } else if (s(abstractC0616g0)) {
                m0A3 = M0.a(abstractC0616g0.j().get(), abstractC0616g0.h(), abstractC0616g0.i());
            } else if (r(abstractC0616g0)) {
                m0A4 = M0.a(abstractC0616g0.j().get(), abstractC0616g0.h(), abstractC0616g0.i());
            }
        }
        if (z10.i() != null) {
            abstractC0616g0F = z10.i().f();
            m0A = M0.a(abstractC0616g0F.j().get(), abstractC0616g0F.h(), abstractC0616g0F.i());
        } else {
            m0A = null;
        }
        this.f44078j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(this.f44074f);
            if (abstractC0616g0F != null) {
                arrayList.add(abstractC0616g0F);
            }
            C0622j0.d(arrayList);
            C3236g0.l("ProcessingCaptureSession", "== initSession (id=" + this.f44083o + ")");
            try {
                Z0 z0E = this.f44069a.e(this.f44070b, N0.a(m0A2, m0A3, m0A4, m0A));
                this.f44077i = z0E;
                z0E.o().get(0).k().d(new Runnable() { // from class: q.N1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f44053q.x(abstractC0616g0F);
                    }
                }, E.c.b());
                for (final AbstractC0616g0 abstractC0616g1 : this.f44077i.o()) {
                    f44067p.add(abstractC0616g1);
                    abstractC0616g1.k().d(new Runnable() { // from class: q.O1
                        @Override // java.lang.Runnable
                        public final void run() {
                            P1.y(abstractC0616g1);
                        }
                    }, this.f44071c);
                }
                Z0.h hVar = new Z0.h();
                hVar.b(z10);
                hVar.d();
                hVar.b(this.f44077i);
                f.b(hVar.f(), "Cannot transform the SessionConfig");
                q<Void> qVarC = this.f44073e.c(hVar.c(), (CameraDevice) f.g(cameraDevice), aVar);
                n.j(qVarC, new a(), this.f44071c);
                return qVarC;
            } catch (Throwable th) {
                C3236g0.d("ProcessingCaptureSession", "initSession failed", th);
                C0622j0.c(this.f44074f);
                if (abstractC0616g0F != null) {
                    abstractC0616g0F.e();
                }
                throw th;
            }
        } catch (AbstractC0616g0.a e10) {
            return n.n(e10);
        }
    }

    void C(C3072d1 c3072d1) {
        if (this.f44078j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f44076h = new M0(c3072d1, p(this.f44077i.o()));
        C3236g0.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f44083o + ")");
        this.f44069a.j(this.f44076h);
        this.f44078j = c.ON_CAPTURE_SESSION_STARTED;
        Z0 z10 = this.f44075g;
        if (z10 != null) {
            a(z10);
        }
        if (this.f44079k != null) {
            f(this.f44079k);
            this.f44079k = null;
        }
    }

    @Override // p249q.InterfaceC3075e1
    public void a(Z0 z10) {
        C3236g0.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f44083o + ")");
        this.f44075g = z10;
        if (z10 == null) {
            return;
        }
        M0 m10 = this.f44076h;
        if (m10 != null) {
            m10.k(z10);
        }
        if (this.f44078j == c.ON_CAPTURE_SESSION_STARTED) {
            k kVarD = k.a.e(z10.f()).d();
            this.f44081m = kVarD;
            D(kVarD, this.f44082n);
            if (q(z10.k())) {
                this.f44069a.b(z10.k().j(), this.f44080l);
            } else {
                this.f44069a.a();
            }
        }
    }

    @Override // p249q.InterfaceC3075e1
    public void b() {
        C3236g0.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f44083o + ")");
        if (this.f44079k != null) {
            for (X x10 : this.f44079k) {
                Iterator<AbstractC0633p> it = x10.c().iterator();
                while (it.hasNext()) {
                    it.next().a(x10.f());
                }
            }
            this.f44079k = null;
        }
    }

    @Override // p249q.InterfaceC3075e1
    public q<Void> c(final Z0 z10, final CameraDevice cameraDevice, final U1.a aVar) {
        f.b(this.f44078j == c.UNINITIALIZED, "Invalid state state:" + this.f44078j);
        f.b(z10.o().isEmpty() ^ true, "SessionConfig contains no surfaces");
        C3236g0.a("ProcessingCaptureSession", "open (id=" + this.f44083o + ")");
        List<AbstractC0616g0> listO = z10.o();
        this.f44074f = listO;
        return F.d.a(C0622j0.g(listO, false, 5000L, this.f44071c, this.f44072d)).f(new F.a() { // from class: q.L1
            @Override // F.a
            public final q apply(Object obj) {
                return this.f44034a.z(z10, cameraDevice, aVar, (List) obj);
            }
        }, this.f44071c).e(new p189m.a() { // from class: q.M1
            @Override // p189m.a
            public final Object apply(Object obj) {
                return this.f44049a.A((Void) obj);
            }
        }, this.f44071c);
    }

    @Override // p249q.InterfaceC3075e1
    public void close() {
        C3236g0.a("ProcessingCaptureSession", "close (id=" + this.f44083o + ") state=" + this.f44078j);
        if (this.f44078j == c.ON_CAPTURE_SESSION_STARTED) {
            C3236g0.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f44083o + ")");
            this.f44069a.f();
            M0 m10 = this.f44076h;
            if (m10 != null) {
                m10.g();
            }
            this.f44078j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f44073e.close();
    }

    @Override // p249q.InterfaceC3075e1
    public q<Void> d(boolean z10) {
        C3236g0.a("ProcessingCaptureSession", "release (id=" + this.f44083o + ") mProcessorState=" + this.f44078j);
        q<Void> qVarD = this.f44073e.d(z10);
        int iOrdinal = this.f44078j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            qVarD.d(new Runnable() { // from class: q.K1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44024q.B();
                }
            }, E.c.b());
        }
        this.f44078j = c.DE_INITIALIZED;
        return qVarD;
    }

    @Override // p249q.InterfaceC3075e1
    public List<X> e() {
        return this.f44079k != null ? this.f44079k : Collections.emptyList();
    }

    @Override // p249q.InterfaceC3075e1
    public void f(List<X> list) {
        if (list.isEmpty()) {
            return;
        }
        C3236g0.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f44083o + ") + state =" + this.f44078j);
        int iOrdinal = this.f44078j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f44079k == null) {
                this.f44079k = list;
                return;
            } else {
                o(list);
                C3236g0.a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (X x10 : list) {
                if (x10.k() == 2) {
                    v(x10);
                } else {
                    w(x10);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            C3236g0.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f44078j);
            o(list);
        }
    }

    @Override // p249q.InterfaceC3075e1
    public Z0 g() {
        return this.f44075g;
    }

    @Override // p249q.InterfaceC3075e1
    public boolean h() {
        return this.f44073e.h();
    }

    void v(X x10) {
        k.a aVarE = k.a.e(x10.g());
        Z zG = x10.g();
        Z.a<Integer> aVar = X.f86i;
        if (zG.b(aVar)) {
            aVarE.g(CaptureRequest.JPEG_ORIENTATION, (Integer) x10.g().f(aVar));
        }
        Z zG2 = x10.g();
        Z.a<Integer> aVar2 = X.f87j;
        if (zG2.b(aVar2)) {
            aVarE.g(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) x10.g().f(aVar2)).byteValue()));
        }
        k kVarD = aVarE.d();
        this.f44082n = kVarD;
        D(this.f44081m, kVarD);
        this.f44069a.c(x10.m(), x10.j(), new b(x10.f(), x10.c(), null));
    }

    void w(X x10) {
        C3236g0.a("ProcessingCaptureSession", "issueTriggerRequest");
        k kVarD = k.a.e(x10.g()).d();
        Iterator<Z.a<?>> it = kVarD.c().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                this.f44069a.i(kVarD, x10.j(), new b(x10.f(), x10.c(), null));
                return;
            }
        }
        o(Arrays.asList(x10));
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    class a implements F.c<Void> {
        a() {
        }

        @Override // F.c
        public void a(Throwable th) {
            C3236g0.d("ProcessingCaptureSession", "open session failed ", th);
            P1.this.close();
            P1.this.d(false);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class d implements b1.a {
        d() {
        }

        @Override // A.b1.a
        public void a(int i10) {
        }

        @Override // A.b1.a
        public void b(int i10) {
        }

        @Override // A.b1.a
        public void c(int i10) {
        }

        @Override // A.b1.a
        public void onCaptureSequenceAborted(int i10) {
        }

        @Override // A.b1.a
        public void d(int i10, long j10) {
        }

        @Override // A.b1.a
        public void e(long j10, int i10, InterfaceC0652z interfaceC0652z) {
        }
    }

    @Override // p249q.InterfaceC3075e1
    public void i(Map<AbstractC0616g0, Long> map) {
    }
}
