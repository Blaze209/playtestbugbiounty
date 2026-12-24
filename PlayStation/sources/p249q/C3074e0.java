package p249q;

import A.A;
import A.AbstractC0633p;
import A.C0608c0;
import A.InterfaceC0652z;
import A.T0;
import A.X;
import A.r;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p309u.B;
import p309u.n;
import p354x.C3236g0;
import p354x.Y;
import p384z.InterfaceC3334l;

/* JADX INFO: renamed from: q.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CapturePipeline.java */
/* JADX INFO: loaded from: classes.dex */
class C3074e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3123v f44325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f44326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T0 f44328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f44329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f44330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f44331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44332h = 1;

    /* JADX INFO: renamed from: q.e0$a */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C3123v f44333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f44334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f44335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f44336d = false;

        a(C3123v c3123v, int i10, n nVar) {
            this.f44333a = c3123v;
            this.f44335c = i10;
            this.f44334b = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object f(androidx.concurrent.futures.c.a aVar) {
            this.f44333a.G().U(aVar);
            this.f44334b.b();
            return "AePreCapture";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean g(Void r10) {
            return Boolean.TRUE;
        }

        @Override // p249q.C3074e0.e
        public q<Boolean> a(TotalCaptureResult totalCaptureResult) {
            if (!C3074e0.e(this.f44335c, totalCaptureResult)) {
                return F.n.p(Boolean.FALSE);
            }
            C3236g0.a("Camera2CapturePipeline", "Trigger AE");
            this.f44336d = true;
            return F.d.a(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.c0
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f44278a.f(aVar);
                }
            })).e(new p189m.a() { // from class: q.d0
                @Override // p189m.a
                public final Object apply(Object obj) {
                    return C3074e0.a.g((Void) obj);
                }
            }, E.c.b());
        }

        @Override // p249q.C3074e0.e
        public boolean b() {
            return this.f44335c == 0;
        }

        @Override // p249q.C3074e0.e
        public void c() {
            if (this.f44336d) {
                C3236g0.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f44333a.G().o(false, true);
                this.f44334b.a();
            }
        }
    }

    /* JADX INFO: renamed from: q.e0$b */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C3123v f44337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f44338b = false;

        b(C3123v c3123v) {
            this.f44337a = c3123v;
        }

        @Override // p249q.C3074e0.e
        public q<Boolean> a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            q<Boolean> qVarP = F.n.p(Boolean.TRUE);
            if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
                return qVarP;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                C3236g0.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    C3236g0.a("Camera2CapturePipeline", "Trigger AF");
                    this.f44338b = true;
                    this.f44337a.G().g0(null, false);
                }
            }
            return qVarP;
        }

        @Override // p249q.C3074e0.e
        public boolean b() {
            return true;
        }

        @Override // p249q.C3074e0.e
        public void c() {
            if (this.f44338b) {
                C3236g0.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f44337a.G().o(true, false);
            }
        }
    }

    /* JADX INFO: renamed from: q.e0$c */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class c implements InterfaceC3334l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f44339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f44340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f44341c;

        c(d dVar, Executor executor, int i10) {
            this.f44340b = dVar;
            this.f44339a = executor;
            this.f44341c = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object e(androidx.concurrent.futures.c.a aVar) {
            this.f44340b.j();
            aVar.c(null);
            return "invokePostCaptureFuture";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void f(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // p384z.InterfaceC3334l
        public q<Void> a() {
            C3236g0.a("Camera2CapturePipeline", "invokePreCapture");
            return F.d.a(this.f44340b.k(this.f44341c)).e(new p189m.a() { // from class: q.g0
                @Override // p189m.a
                public final Object apply(Object obj) {
                    return C3074e0.c.f((TotalCaptureResult) obj);
                }
            }, this.f44339a);
        }

        @Override // p384z.InterfaceC3334l
        public q<Void> b() {
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.f0
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f44381a.e(aVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: q.e0$d */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f44342j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f44343k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f44345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f44346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C3123v f44347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final n f44348e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f44349f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f44350g = f44342j;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final List<e> f44351h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final e f44352i = new a();

        /* JADX INFO: renamed from: q.e0$d$a */
        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class a implements e {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ Boolean e(List list) {
                return Boolean.valueOf(list.contains(Boolean.TRUE));
            }

            @Override // p249q.C3074e0.e
            public q<Boolean> a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator<e> it = d.this.f44351h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().a(totalCaptureResult));
                }
                return F.n.G(F.n.k(arrayList), new p189m.a() { // from class: q.n0
                    @Override // p189m.a
                    public final Object apply(Object obj) {
                        return C3074e0.d.a.e((List) obj);
                    }
                }, E.c.b());
            }

            @Override // p249q.C3074e0.e
            public boolean b() {
                Iterator<e> it = d.this.f44351h.iterator();
                while (it.hasNext()) {
                    if (it.next().b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // p249q.C3074e0.e
            public void c() {
                Iterator<e> it = d.this.f44351h.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
            }
        }

        /* JADX INFO: renamed from: q.e0$d$b */
        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class b extends AbstractC0633p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.concurrent.futures.c.a f44354a;

            b(androidx.concurrent.futures.c.a aVar) {
                this.f44354a = aVar;
            }

            @Override // A.AbstractC0633p
            public void a(int i10) {
                this.f44354a.f(new Y(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // A.AbstractC0633p
            public void b(int i10, InterfaceC0652z interfaceC0652z) {
                this.f44354a.c(null);
            }

            @Override // A.AbstractC0633p
            public void c(int i10, r rVar) {
                this.f44354a.f(new Y(2, "Capture request failed with reason " + rVar.b(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f44342j = timeUnit.toNanos(1L);
            f44343k = timeUnit.toNanos(5L);
        }

        d(int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, C3123v c3123v, boolean z10, n nVar) {
            this.f44344a = i10;
            this.f44345b = executor;
            this.f44346c = scheduledExecutorService;
            this.f44347d = c3123v;
            this.f44349f = z10;
            this.f44348e = nVar;
        }

        private void g(X.a aVar) {
            p234p.a.C0479a c0479a = new p234p.a.C0479a();
            c0479a.f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(c0479a.a());
        }

        private void h(X.a aVar, X x10) {
            int i10;
            if (this.f44344a != 3 || this.f44349f) {
                i10 = (x10.k() == -1 || x10.k() == 5) ? 2 : -1;
            } else {
                i10 = 4;
            }
            if (i10 != -1) {
                aVar.v(i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q l(List list, int i10, TotalCaptureResult totalCaptureResult) {
            return r(list, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q m(int i10, TotalCaptureResult totalCaptureResult) {
            if (C3074e0.e(i10, totalCaptureResult)) {
                q(f44343k);
            }
            return this.f44352i.a(totalCaptureResult);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean n(TotalCaptureResult totalCaptureResult) {
            return C3074e0.d(totalCaptureResult, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q o(Boolean bool) {
            return Boolean.TRUE.equals(bool) ? C3074e0.j(this.f44350g, this.f44346c, this.f44347d, new f.a() { // from class: q.h0
                @Override // p249q.C3074e0.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C3074e0.d.n(totalCaptureResult);
                }
            }) : F.n.p(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object p(X.a aVar, androidx.concurrent.futures.c.a aVar2) {
            aVar.c(new b(aVar2));
            return "submitStillCapture";
        }

        private void q(long j10) {
            this.f44350g = j10;
        }

        void f(e eVar) {
            this.f44351h.add(eVar);
        }

        q<List<Void>> i(final List<X> list, final int i10) {
            F.d dVarF = F.d.a(k(i10)).f(new F.a() { // from class: q.i0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44403a.l(list, i10, (TotalCaptureResult) obj);
                }
            }, this.f44345b);
            dVarF.d(new Runnable() { // from class: q.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44411q.j();
                }
            }, this.f44345b);
            return dVarF;
        }

        public void j() {
            this.f44352i.c();
        }

        public q<TotalCaptureResult> k(final int i10) {
            q<TotalCaptureResult> qVarP = F.n.p(null);
            if (this.f44351h.isEmpty()) {
                return qVarP;
            }
            return F.d.a(this.f44352i.b() ? C3074e0.k(this.f44347d, null) : F.n.p(null)).f(new F.a() { // from class: q.l0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44437a.m(i10, (TotalCaptureResult) obj);
                }
            }, this.f44345b).f(new F.a() { // from class: q.m0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44443a.o((Boolean) obj);
                }
            }, this.f44345b);
        }

        q<List<Void>> r(List<X> list, int i10) {
            androidx.camera.core.n nVarF;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (X x10 : list) {
                final X.a aVarK = X.a.k(x10);
                InterfaceC0652z interfaceC0652zA = (x10.k() != 5 || this.f44347d.U().c() || this.f44347d.U().b() || (nVarF = this.f44347d.U().f()) == null || !this.f44347d.U().g(nVarF)) ? null : A.a(nVarF.l());
                if (interfaceC0652zA != null) {
                    aVarK.p(interfaceC0652zA);
                } else {
                    h(aVarK, x10);
                }
                if (this.f44348e.c(i10)) {
                    g(aVarK);
                }
                arrayList.add(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.k0
                    @Override // androidx.concurrent.futures.c.InterfaceC0194c
                    public final Object a(c.a aVar) {
                        return this.f44425a.p(aVarK, aVar);
                    }
                }));
                arrayList2.add(aVarK.h());
            }
            this.f44347d.s0(arrayList2);
            return F.n.k(arrayList);
        }
    }

    /* JADX INFO: renamed from: q.e0$e */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    interface e {
        q<Boolean> a(TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    /* JADX INFO: renamed from: q.e0$f */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class f implements C3123v.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.concurrent.futures.c.a<TotalCaptureResult> f44356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q<TotalCaptureResult> f44357b = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.o0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44460a.d(aVar);
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f44358c;

        /* JADX INFO: renamed from: q.e0$f$a */
        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        f(a aVar) {
            this.f44358c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object d(androidx.concurrent.futures.c.a aVar) {
            this.f44356a = aVar;
            return "waitFor3AResult";
        }

        @Override // p249q.C3123v.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f44358c;
            if (aVar != null && !aVar.a(totalCaptureResult)) {
                return false;
            }
            this.f44356a.c(totalCaptureResult);
            return true;
        }

        public q<TotalCaptureResult> c() {
            return this.f44357b;
        }
    }

    /* JADX INFO: renamed from: q.e0$g */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class g implements e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f44359f = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C3123v f44360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f44361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f44362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final x.X.i f44363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p309u.A f44364e;

        g(C3123v c3123v, Executor executor, ScheduledExecutorService scheduledExecutorService, p309u.A a10) {
            this.f44360a = c3123v;
            this.f44361b = executor;
            this.f44362c = scheduledExecutorService;
            this.f44364e = a10;
            x.X.i iVarK = c3123v.K();
            Objects.requireNonNull(iVarK);
            this.f44363d = iVarK;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q A(q qVar, Object obj) {
            return F.n.A(TimeUnit.SECONDS.toMillis(3L), this.f44362c, null, true, qVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q B(Void r10) {
            return this.f44360a.G().e0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean C(TotalCaptureResult totalCaptureResult) {
            return C3074e0.d(totalCaptureResult, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void r(androidx.concurrent.futures.c.a aVar) {
            C3236g0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.c(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object s(AtomicReference atomicReference, final androidx.concurrent.futures.c.a aVar) {
            atomicReference.set(new x.X.j() { // from class: q.r0
                @Override // x.X.j
                public final void a() {
                    C3074e0.g.r(aVar);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q t(Void r10) {
            return C3074e0.j(f44359f, this.f44362c, this.f44360a, new f.a() { // from class: q.q0
                @Override // p249q.C3074e0.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C3074e0.g.C(totalCaptureResult);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean u(TotalCaptureResult totalCaptureResult) {
            return Boolean.FALSE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(AtomicReference atomicReference, androidx.concurrent.futures.c.a aVar) {
            C3236g0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            this.f44363d.a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (x.X.j) atomicReference.get());
            aVar.c(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object w(final AtomicReference atomicReference, final androidx.concurrent.futures.c.a aVar) {
            E.c.e().execute(new Runnable() { // from class: q.C0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f43950q.v(atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q x(Void r10) {
            return this.f44360a.G().v(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object y(androidx.concurrent.futures.c.a aVar) {
            if (!this.f44364e.a()) {
                aVar.c(null);
                return "EnableTorchInternal";
            }
            C3236g0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            this.f44360a.C(true);
            aVar.c(null);
            return "EnableTorchInternal";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q z(Void r10) {
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.B0
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f43944a.y(aVar);
                }
            });
        }

        @Override // p249q.C3074e0.e
        public q<Boolean> a(TotalCaptureResult totalCaptureResult) {
            C3236g0.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final q qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.p0
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return C3074e0.g.s(atomicReference, aVar);
                }
            });
            return F.d.a(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.u0
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f44514a.w(atomicReference, aVar);
                }
            })).f(new F.a() { // from class: q.v0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44545a.x((Void) obj);
                }
            }, this.f44361b).f(new F.a() { // from class: q.w0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44552a.z((Void) obj);
                }
            }, this.f44361b).f(new F.a() { // from class: q.x0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44565a.A(qVarA, obj);
                }
            }, this.f44361b).f(new F.a() { // from class: q.y0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44583a.B((Void) obj);
                }
            }, this.f44361b).f(new F.a() { // from class: q.z0
                @Override // F.a
                public final q apply(Object obj) {
                    return this.f44588a.t((Void) obj);
                }
            }, this.f44361b).e(new p189m.a() { // from class: q.A0
                @Override // p189m.a
                public final Object apply(Object obj) {
                    return C3074e0.g.u((TotalCaptureResult) obj);
                }
            }, E.c.b());
        }

        @Override // p249q.C3074e0.e
        public boolean b() {
            return false;
        }

        @Override // p249q.C3074e0.e
        public void c() {
            C3236g0.a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f44364e.a()) {
                this.f44360a.C(false);
            }
            this.f44360a.G().v(false).d(new Runnable() { // from class: q.s0
                @Override // java.lang.Runnable
                public final void run() {
                    Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                }
            }, this.f44361b);
            this.f44360a.G().o(false, true);
            ScheduledExecutorService scheduledExecutorServiceE = E.c.e();
            final x.X.i iVar = this.f44363d;
            Objects.requireNonNull(iVar);
            scheduledExecutorServiceE.execute(new Runnable() { // from class: q.t0
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.clear();
                }
            });
        }
    }

    /* JADX INFO: renamed from: q.e0$h */
    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class h implements e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f44365g = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C3123v f44366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f44368c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Executor f44369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ScheduledExecutorService f44370e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f44371f;

        h(C3123v c3123v, int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z10) {
            this.f44366a = c3123v;
            this.f44367b = i10;
            this.f44369d = executor;
            this.f44370e = scheduledExecutorService;
            this.f44371f = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object i(androidx.concurrent.futures.c.a aVar) {
            this.f44366a.R().g(aVar, true);
            return "TorchOn";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q j(Void r10) {
            return this.f44371f ? this.f44366a.G().e0() : F.n.p(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean k(TotalCaptureResult totalCaptureResult) {
            return C3074e0.d(totalCaptureResult, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ q l(Void r10) {
            return C3074e0.j(f44365g, this.f44370e, this.f44366a, new f.a() { // from class: q.H0
                @Override // p249q.C3074e0.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C3074e0.h.k(totalCaptureResult);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean m(TotalCaptureResult totalCaptureResult) {
            return Boolean.FALSE;
        }

        @Override // p249q.C3074e0.e
        public q<Boolean> a(TotalCaptureResult totalCaptureResult) {
            C3236g0.a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + C3074e0.e(this.f44367b, totalCaptureResult));
            if (C3074e0.e(this.f44367b, totalCaptureResult)) {
                if (!this.f44366a.a0()) {
                    C3236g0.a("Camera2CapturePipeline", "Turn on torch");
                    this.f44368c = true;
                    return F.d.a(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: q.D0
                        @Override // androidx.concurrent.futures.c.InterfaceC0194c
                        public final Object a(c.a aVar) {
                            return this.f43956a.i(aVar);
                        }
                    })).f(new F.a() { // from class: q.E0
                        @Override // F.a
                        public final q apply(Object obj) {
                            return this.f43986a.j((Void) obj);
                        }
                    }, this.f44369d).f(new F.a() { // from class: q.F0
                        @Override // F.a
                        public final q apply(Object obj) {
                            return this.f43989a.l((Void) obj);
                        }
                    }, this.f44369d).e(new p189m.a() { // from class: q.G0
                        @Override // p189m.a
                        public final Object apply(Object obj) {
                            return C3074e0.h.m((TotalCaptureResult) obj);
                        }
                    }, E.c.b());
                }
                C3236g0.a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return F.n.p(Boolean.FALSE);
        }

        @Override // p249q.C3074e0.e
        public boolean b() {
            return this.f44367b == 0;
        }

        @Override // p249q.C3074e0.e
        public void c() {
            if (this.f44368c) {
                this.f44366a.R().g(null, false);
                C3236g0.a("Camera2CapturePipeline", "Turning off torch");
                if (this.f44371f) {
                    this.f44366a.G().o(false, true);
                }
            }
        }
    }

    C3074e0(C3123v c3123v, p264r.B b10, T0 t10, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f44325a = c3123v;
        Integer num = (Integer) b10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f44331g = num != null && num.intValue() == 2;
        this.f44329e = executor;
        this.f44330f = scheduledExecutorService;
        this.f44328d = t10;
        this.f44326b = new B(t10);
        this.f44327c = p309u.g.a(new W(b10));
    }

    static boolean d(TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        return C0608c0.a(new C3082h(totalCaptureResult), z10);
    }

    static boolean e(int i10, TotalCaptureResult totalCaptureResult) {
        C3236g0.a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i10);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return false;
                }
                if (i10 != 3) {
                    throw new AssertionError(i10);
                }
            }
            return true;
        }
        Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
        C3236g0.a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        return num != null && num.intValue() == 4;
    }

    private boolean f(int i10) {
        return this.f44326b.a() || this.f44332h == 3 || i10 == 1;
    }

    static q<TotalCaptureResult> j(long j10, ScheduledExecutorService scheduledExecutorService, C3123v c3123v, f.a aVar) {
        return F.n.A(TimeUnit.NANOSECONDS.toMillis(j10), scheduledExecutorService, null, true, k(c3123v, aVar));
    }

    static q<TotalCaptureResult> k(final C3123v c3123v, f.a aVar) {
        final f fVar = new f(aVar);
        c3123v.z(fVar);
        q<TotalCaptureResult> qVarC = fVar.c();
        qVarC.d(new Runnable() { // from class: q.b0
            @Override // java.lang.Runnable
            public final void run() {
                c3123v.l0(fVar);
            }
        }, c3123v.f44518c);
        return qVarC;
    }

    d b(int i10, int i11, int i12) {
        n nVar = new n(this.f44328d);
        d dVar = new d(this.f44332h, this.f44329e, this.f44330f, this.f44325a, this.f44331g, nVar);
        if (i10 == 0) {
            dVar.f(new b(this.f44325a));
        }
        if (i11 == 3) {
            dVar.f(new g(this.f44325a, this.f44329e, this.f44330f, new p309u.A(this.f44328d)));
        } else if (this.f44327c) {
            if (f(i12)) {
                dVar.f(new h(this.f44325a, i11, this.f44329e, this.f44330f, (this.f44326b.a() || this.f44325a.X()) ? false : true));
            } else {
                dVar.f(new a(this.f44325a, i11, nVar));
            }
        }
        C3236g0.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i11 + ", flashType = " + i12 + ", pipeline tasks = " + dVar.f44351h);
        return dVar;
    }

    InterfaceC3334l c(int i10, int i11, int i12) {
        return new c(b(i10, i11, i12), this.f44329e, i11);
    }

    public void h(int i10) {
        this.f44332h = i10;
    }

    public q<List<Void>> i(List<X> list, int i10, int i11, int i12) {
        return F.n.B(b(i10, i11, i12).i(list, i11));
    }
}
