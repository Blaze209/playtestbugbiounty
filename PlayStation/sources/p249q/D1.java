package p249q;

import A.AbstractC0633p;
import A.F;
import A.InterfaceC0652z;
import A.T0;
import A.X;
import A.Z;
import A.r;
import F.n;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p309u.l;
import p354x.C3236g0;
import p354x.C3242j0;
import p354x.G;
import p354x.InterfaceC3241j;

/* JADX INFO: compiled from: FocusMeteringControl.java */
/* JADX INFO: loaded from: classes.dex */
class D1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final MeteringRectangle[] f43957x = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3123v f43958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f43959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f43960c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f43963f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture<?> f43966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ScheduledFuture<?> f43967j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MeteringRectangle[] f43974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MeteringRectangle[] f43975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MeteringRectangle[] f43976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    c.a<G> f43977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c.a<Void> f43978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f43979v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C3123v.c f43980w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f43961d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Rational f43962e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f43964g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Integer f43965h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f43968k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f43969l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f43970m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f43971n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C3123v.c f43972o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private C3123v.c f43973p = null;

    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class a extends AbstractC0633p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f43981a;

        a(c.a aVar) {
            this.f43981a = aVar;
        }

        @Override // A.AbstractC0633p
        public void a(int i10) {
            c.a aVar = this.f43981a;
            if (aVar != null) {
                aVar.f(new InterfaceC3241j.a("Camera is closed"));
            }
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            c.a aVar = this.f43981a;
            if (aVar != null) {
                aVar.c(interfaceC0652z);
            }
        }

        @Override // A.AbstractC0633p
        public void c(int i10, r rVar) {
            c.a aVar = this.f43981a;
            if (aVar != null) {
                aVar.f(new F.c(rVar));
            }
        }
    }

    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class b extends AbstractC0633p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f43983a;

        b(c.a aVar) {
            this.f43983a = aVar;
        }

        @Override // A.AbstractC0633p
        public void a(int i10) {
            c.a aVar = this.f43983a;
            if (aVar != null) {
                aVar.f(new InterfaceC3241j.a("Camera is closed"));
            }
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            if (this.f43983a != null) {
                C3236g0.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f43983a.c(null);
            }
        }

        @Override // A.AbstractC0633p
        public void c(int i10, r rVar) {
            c.a aVar = this.f43983a;
            if (aVar != null) {
                aVar.f(new F.c(rVar));
            }
        }
    }

    D1(C3123v c3123v, ScheduledExecutorService scheduledExecutorService, Executor executor, T0 t10) {
        MeteringRectangle[] meteringRectangleArr = f43957x;
        this.f43974q = meteringRectangleArr;
        this.f43975r = meteringRectangleArr;
        this.f43976s = meteringRectangleArr;
        this.f43977t = null;
        this.f43978u = null;
        this.f43979v = false;
        this.f43980w = null;
        this.f43958a = c3123v;
        this.f43959b = executor;
        this.f43960c = scheduledExecutorService;
        this.f43963f = new l(t10);
    }

    private Rational B() {
        if (this.f43962e != null) {
            return this.f43962e;
        }
        Rect rectD = this.f43958a.D();
        return new Rational(rectD.width(), rectD.height());
    }

    private static PointF C(C3242j0 c3242j0, Rational rational, Rational rational2, int i10, l lVar) {
        if (c3242j0.b() != null) {
            rational2 = c3242j0.b();
        }
        PointF pointFA = lVar.a(c3242j0, i10);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFA.y = (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointFA.y) * (1.0f / fDoubleValue);
            } else {
                float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                pointFA.x = (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointFA.x) * (1.0f / fDoubleValue2);
            }
        }
        return pointFA;
    }

    private static MeteringRectangle D(C3242j0 c3242j0, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iA = ((int) (c3242j0.a() * rect.width())) / 2;
        int iA2 = ((int) (c3242j0.a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iA, iHeight - iA2, iWidth + iA, iHeight + iA2);
        rect2.left = W(rect2.left, rect.right, rect.left);
        rect2.right = W(rect2.right, rect.right, rect.left);
        rect2.top = W(rect2.top, rect.bottom, rect.top);
        rect2.bottom = W(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    private List<MeteringRectangle> E(List<C3242j0> list, int i10, Rational rational, Rect rect, int i11) {
        if (list.isEmpty() || i10 == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        for (C3242j0 c3242j0 : list) {
            if (arrayList.size() == i10) {
                break;
            }
            if (I(c3242j0)) {
                MeteringRectangle meteringRectangleD = D(c3242j0, C(c3242j0, rational2, rational, i11, this.f43963f), rect);
                if (meteringRectangleD.getWidth() != 0 && meteringRectangleD.getHeight() != 0) {
                    arrayList.add(meteringRectangleD);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private boolean F() {
        return this.f43958a.P(1) == 1;
    }

    private static boolean I(C3242j0 c3242j0) {
        return c3242j0.c() >= 0.0f && c3242j0.c() <= 1.0f && c3242j0.d() >= 0.0f && c3242j0.d() <= 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean J(int i10, long j10, TotalCaptureResult totalCaptureResult) {
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !C3123v.Z(totalCaptureResult, j10)) {
            return false;
        }
        t();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(boolean z10, c.a aVar) {
        this.f43958a.l0(this.f43980w);
        this.f43979v = z10;
        w(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object L(final boolean z10, final c.a aVar) {
        this.f43959b.execute(new Runnable() { // from class: q.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44546q.K(z10, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean M(long j10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        boolean z10 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        C3236g0.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != this.f43979v || !C3123v.Z(totalCaptureResult, j10)) {
            return false;
        }
        C3236g0.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (aVar != null) {
            aVar.c(null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(long j10) {
        if (j10 == this.f43968k) {
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(final long j10) {
        this.f43959b.execute(new Runnable() { // from class: q.s1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44500q.N(j10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean P(boolean z10, long j10, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (a0()) {
            if (!z10 || num == null) {
                this.f43970m = true;
                this.f43969l = true;
            } else if (this.f43965h.intValue() == 3) {
                if (num.intValue() == 4) {
                    this.f43970m = true;
                    this.f43969l = true;
                } else if (num.intValue() == 5) {
                    this.f43970m = false;
                    this.f43969l = true;
                }
            }
        }
        if (this.f43969l && C3123v.Z(totalCaptureResult, j10)) {
            s(this.f43970m);
            return true;
        }
        if (!this.f43965h.equals(num) && num != null) {
            this.f43965h = num;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(long j10) {
        if (j10 == this.f43968k) {
            this.f43970m = false;
            s(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(final long j10) {
        this.f43959b.execute(new Runnable() { // from class: q.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44510q.Q(j10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object T(final p354x.F f10, final long j10, final c.a aVar) {
        this.f43959b.execute(new Runnable() { // from class: q.z1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44589q.S(aVar, f10, j10);
            }
        });
        return "startFocusAndMetering";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object V(final c.a aVar) {
        this.f43959b.execute(new Runnable() { // from class: q.w1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44553q.U(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    private static int W(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i12), i11);
    }

    private boolean a0() {
        return this.f43974q.length > 0;
    }

    private void r() {
        ScheduledFuture<?> scheduledFuture = this.f43967j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f43967j = null;
        }
    }

    private void t() {
        c.a<Void> aVar = this.f43978u;
        if (aVar != null) {
            aVar.c(null);
            this.f43978u = null;
        }
    }

    private void u() {
        ScheduledFuture<?> scheduledFuture = this.f43966i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f43966i = null;
        }
    }

    private void w(final c.a<Void> aVar) {
        if (!this.f43961d) {
            if (aVar != null) {
                aVar.f(new InterfaceC3241j.a("Camera is not active."));
            }
        } else {
            final long jU0 = this.f43958a.u0();
            C3123v.c cVar = new C3123v.c() { // from class: q.x1
                @Override // p249q.C3123v.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return this.f44567a.M(jU0, aVar, totalCaptureResult);
                }
            };
            this.f43980w = cVar;
            this.f43958a.z(cVar);
        }
    }

    private void x(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, p354x.F f10, long j10) {
        final long jU0;
        this.f43958a.l0(this.f43972o);
        u();
        r();
        this.f43974q = meteringRectangleArr;
        this.f43975r = meteringRectangleArr2;
        this.f43976s = meteringRectangleArr3;
        if (a0()) {
            this.f43964g = true;
            this.f43969l = false;
            this.f43970m = false;
            jU0 = this.f43958a.u0();
            g0(null, true);
        } else {
            this.f43964g = false;
            this.f43969l = true;
            this.f43970m = false;
            jU0 = this.f43958a.u0();
        }
        this.f43965h = 0;
        final boolean zF = F();
        C3123v.c cVar = new C3123v.c() { // from class: q.B1
            @Override // p249q.C3123v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return this.f43945a.P(zF, jU0, totalCaptureResult);
            }
        };
        this.f43972o = cVar;
        this.f43958a.z(cVar);
        final long j11 = this.f43968k + 1;
        this.f43968k = j11;
        Runnable runnable = new Runnable() { // from class: q.C1
            @Override // java.lang.Runnable
            public final void run() {
                this.f43953q.R(j11);
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.f43960c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f43967j = scheduledExecutorService.schedule(runnable, j10, timeUnit);
        if (f10.e()) {
            this.f43966i = this.f43960c.schedule(new Runnable() { // from class: q.r1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44487q.O(j11);
                }
            }, f10.a(), timeUnit);
        }
    }

    private void y(String str) {
        this.f43958a.l0(this.f43972o);
        c.a<G> aVar = this.f43977t;
        if (aVar != null) {
            aVar.f(new InterfaceC3241j.a(str));
            this.f43977t = null;
        }
    }

    private void z(String str) {
        this.f43958a.l0(this.f43973p);
        c.a<Void> aVar = this.f43978u;
        if (aVar != null) {
            aVar.f(new InterfaceC3241j.a(str));
            this.f43978u = null;
        }
    }

    int A() {
        return this.f43971n != 3 ? 4 : 3;
    }

    boolean G() {
        return this.f43979v;
    }

    boolean H(p354x.F f10) {
        Rect rectD = this.f43958a.D();
        Rational rationalB = B();
        return (E(f10.c(), this.f43958a.I(), rationalB, rectD, 1).isEmpty() && E(f10.b(), this.f43958a.H(), rationalB, rectD, 2).isEmpty() && E(f10.d(), this.f43958a.J(), rationalB, rectD, 4).isEmpty()) ? false : true;
    }

    void X(boolean z10) {
        if (z10 == this.f43961d) {
            return;
        }
        this.f43961d = z10;
        if (this.f43961d) {
            return;
        }
        q();
    }

    public void Y(Rational rational) {
        this.f43962e = rational;
    }

    void Z(int i10) {
        this.f43971n = i10;
    }

    q<G> b0(p354x.F f10) {
        return c0(f10, 5000L);
    }

    q<G> c0(final p354x.F f10, final long j10) {
        return c.a(new c.InterfaceC0194c() { // from class: q.y1
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44584a.T(f10, j10, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void S(c.a<G> aVar, p354x.F f10, long j10) {
        if (!this.f43961d) {
            aVar.f(new InterfaceC3241j.a("Camera is not active."));
            return;
        }
        Rect rectD = this.f43958a.D();
        Rational rationalB = B();
        List<MeteringRectangle> listE = E(f10.c(), this.f43958a.I(), rationalB, rectD, 1);
        List<MeteringRectangle> listE2 = E(f10.b(), this.f43958a.H(), rationalB, rectD, 2);
        List<MeteringRectangle> listE3 = E(f10.d(), this.f43958a.J(), rationalB, rectD, 4);
        if (listE.isEmpty() && listE2.isEmpty() && listE3.isEmpty()) {
            aVar.f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        y("Cancelled by another startFocusAndMetering()");
        z("Cancelled by another startFocusAndMetering()");
        u();
        this.f43977t = aVar;
        MeteringRectangle[] meteringRectangleArr = f43957x;
        x((MeteringRectangle[]) listE.toArray(meteringRectangleArr), (MeteringRectangle[]) listE2.toArray(meteringRectangleArr), (MeteringRectangle[]) listE3.toArray(meteringRectangleArr), f10, j10);
    }

    q<Void> e0() {
        return c.a(new c.InterfaceC0194c() { // from class: q.u1
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44516a.V(aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void U(c.a<Void> aVar) {
        C3236g0.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f43961d) {
            if (aVar != null) {
                aVar.f(new InterfaceC3241j.a("Camera is not active."));
                return;
            }
            return;
        }
        X.a aVar2 = new X.a();
        aVar2.v(this.f43971n);
        aVar2.w(true);
        p234p.a.C0479a c0479a = new p234p.a.C0479a();
        c0479a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c0479a.a());
        aVar2.c(new b(aVar));
        this.f43958a.s0(Collections.singletonList(aVar2.h()));
    }

    void g0(c.a<InterfaceC0652z> aVar, boolean z10) {
        if (!this.f43961d) {
            if (aVar != null) {
                aVar.f(new InterfaceC3241j.a("Camera is not active."));
                return;
            }
            return;
        }
        X.a aVar2 = new X.a();
        aVar2.v(this.f43971n);
        aVar2.w(true);
        p234p.a.C0479a c0479a = new p234p.a.C0479a();
        c0479a.f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            c0479a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f43958a.N(1)), Z.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.e(c0479a.a());
        aVar2.c(new a(aVar));
        this.f43958a.s0(Collections.singletonList(aVar2.h()));
    }

    void n(p234p.a.C0479a c0479a) {
        int iA = this.f43964g ? 1 : A();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer numValueOf = Integer.valueOf(this.f43958a.P(iA));
        Z.c cVar = Z.c.REQUIRED;
        c0479a.g(key, numValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f43974q;
        if (meteringRectangleArr.length != 0) {
            c0479a.g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f43975r;
        if (meteringRectangleArr2.length != 0) {
            c0479a.g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f43976s;
        if (meteringRectangleArr3.length != 0) {
            c0479a.g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    void o(boolean z10, boolean z11) {
        if (this.f43961d) {
            X.a aVar = new X.a();
            aVar.w(true);
            aVar.v(this.f43971n);
            p234p.a.C0479a c0479a = new p234p.a.C0479a();
            if (z10) {
                c0479a.f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                c0479a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(c0479a.a());
            this.f43958a.s0(Collections.singletonList(aVar.h()));
        }
    }

    void p(c.a<Void> aVar) {
        z("Cancelled by another cancelFocusAndMetering()");
        y("Cancelled by cancelFocusAndMetering()");
        this.f43978u = aVar;
        u();
        r();
        if (a0()) {
            o(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f43957x;
        this.f43974q = meteringRectangleArr;
        this.f43975r = meteringRectangleArr;
        this.f43976s = meteringRectangleArr;
        this.f43964g = false;
        final long jU0 = this.f43958a.u0();
        if (this.f43978u != null) {
            final int iP = this.f43958a.P(A());
            C3123v.c cVar = new C3123v.c() { // from class: q.A1
                @Override // p249q.C3123v.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return this.f43940a.J(iP, jU0, totalCaptureResult);
                }
            };
            this.f43973p = cVar;
            this.f43958a.z(cVar);
        }
    }

    void q() {
        p(null);
    }

    void s(boolean z10) {
        r();
        c.a<G> aVar = this.f43977t;
        if (aVar != null) {
            aVar.c(G.a(z10));
            this.f43977t = null;
        }
    }

    q<Void> v(final boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i10);
            return n.p(null);
        }
        if (this.f43958a.N(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return n.p(null);
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return c.a(new c.InterfaceC0194c() { // from class: q.q1
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44479a.L(z10, aVar);
            }
        });
    }
}
