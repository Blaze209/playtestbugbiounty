package U;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.InterfaceC0628m0;
import A.InterfaceC0641t0;
import A.InterfaceC0643u0;
import A.InterfaceC0652z;
import A.L0;
import A.Z0;
import A.e1;
import A.j1;
import A.q1;
import A.r1;
import L.C0838t;
import U.I0;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.C3236g0;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: VideoCapture.java */
/* JADX INFO: loaded from: classes.dex */
public final class x0<T extends I0> extends p354x.K0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final e f9314E = new e();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f9315A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private f f9316B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Z0.c f9317C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final A.J0.a<AbstractC1115j0> f9318D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    AbstractC0616g0 f9319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private L.N f9320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    AbstractC1115j0 f9321s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Z0.b f9322t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    com.google.common.util.concurrent.q<Void> f9323u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p354x.J0 f9324v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    I0.a f9325w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private L.W f9326x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Rect f9327y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f9328z;

    /* JADX INFO: compiled from: VideoCapture.java */
    class a implements A.J0.a<AbstractC1115j0> {
        a() {
        }

        @Override // A.J0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AbstractC1115j0 abstractC1115j0) {
            if (abstractC1115j0 == null) {
                throw new IllegalArgumentException("StreamInfo can't be null");
            }
            if (x0.this.f9325w == I0.a.INACTIVE) {
                return;
            }
            C3236g0.a("VideoCapture", "Stream info update: old: " + x0.this.f9321s + " new: " + abstractC1115j0);
            x0 x0Var = x0.this;
            AbstractC1115j0 abstractC1115j1 = x0Var.f9321s;
            x0Var.f9321s = abstractC1115j0;
            e1 e1Var = (e1) p340w0.f.g(x0Var.f());
            if (x0.this.I0(abstractC1115j1.a(), abstractC1115j0.a()) || x0.this.e1(abstractC1115j1, abstractC1115j0)) {
                x0.this.R0();
                return;
            }
            if ((abstractC1115j1.a() != -1 && abstractC1115j0.a() == -1) || (abstractC1115j1.a() == -1 && abstractC1115j0.a() != -1)) {
                x0 x0Var2 = x0.this;
                x0Var2.u0(x0Var2.f9322t, abstractC1115j0, e1Var);
                x0 x0Var3 = x0.this;
                x0Var3.Y(p354x.J.a(new Object[]{x0Var3.f9322t.o()}));
                x0.this.H();
                return;
            }
            if (abstractC1115j1.c() != abstractC1115j0.c()) {
                x0 x0Var4 = x0.this;
                x0Var4.u0(x0Var4.f9322t, abstractC1115j0, e1Var);
                x0 x0Var5 = x0.this;
                x0Var5.Y(p354x.J.a(new Object[]{x0Var5.f9322t.o()}));
                x0.this.J();
            }
        }

        @Override // A.J0.a
        public void onError(Throwable th) {
            C3236g0.m("VideoCapture", "Receive onError from StreamState observer", th);
        }
    }

    /* JADX INFO: compiled from: VideoCapture.java */
    class b extends AbstractC0633p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f9330a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f9331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f9332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Z0.b f9333d;

        b(AtomicBoolean atomicBoolean, androidx.concurrent.futures.c.a aVar, Z0.b bVar) {
            this.f9331b = atomicBoolean;
            this.f9332c = aVar;
            this.f9333d = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(Z0.b bVar) {
            bVar.s(this);
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            Object objD;
            super.b(i10, interfaceC0652z);
            if (this.f9330a) {
                this.f9330a = false;
                C3236g0.a("VideoCapture", "cameraCaptureResult timestampNs = " + interfaceC0652z.b() + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
            }
            if (this.f9331b.get() || (objD = interfaceC0652z.c().d("androidx.camera.video.VideoCapture.streamUpdate")) == null || ((Integer) objD).intValue() != this.f9332c.hashCode() || !this.f9332c.c(null) || this.f9331b.getAndSet(true)) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceE = E.c.e();
            final Z0.b bVar = this.f9333d;
            scheduledExecutorServiceE.execute(new Runnable() { // from class: U.y0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9347q.g(bVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: VideoCapture.java */
    class c implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.q f9335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9336b;

        c(com.google.common.util.concurrent.q qVar, boolean z10) {
            this.f9335a = qVar;
            this.f9336b = z10;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (th instanceof CancellationException) {
                return;
            }
            C3236g0.d("VideoCapture", "Surface update completed with unexpected exception", th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            com.google.common.util.concurrent.q<Void> qVar = this.f9335a;
            x0 x0Var = x0.this;
            if (qVar != x0Var.f9323u || x0Var.f9325w == I0.a.INACTIVE) {
                return;
            }
            x0Var.W0(this.f9336b ? I0.a.ACTIVE_STREAMING : I0.a.ACTIVE_NON_STREAMING);
        }
    }

    /* JADX INFO: compiled from: VideoCapture.java */
    public static final class d<T extends I0> implements q1.b<x0<T>, V.a<T>, d<T>>, InterfaceC0643u0.a<d<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A.G0 f9338a;

        public d(T t10) {
            this(f(t10));
        }

        private static <T extends I0> A.G0 f(T t10) {
            A.G0 g0F0 = A.G0.f0();
            g0F0.W(V.a.f9661L, t10);
            return g0F0;
        }

        static d<? extends I0> g(A.Z z10) {
            return new d<>(A.G0.g0(z10));
        }

        @Override // p354x.E
        public A.F0 b() {
            return this.f9338a;
        }

        public x0<T> e() {
            return new x0<>(c());
        }

        @Override // A.q1.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public V.a<T> c() {
            return new V.a<>(L0.d0(this.f9338a));
        }

        public d<T> i(r1.b bVar) {
            b().W(q1.f312C, bVar);
            return this;
        }

        public d<T> j(p354x.C c10) {
            b().W(InterfaceC0641t0.f372j, c10);
            return this;
        }

        public d<T> k(int i10) {
            b().W(InterfaceC0643u0.f381n, Integer.valueOf(i10));
            return this;
        }

        public d<T> l(O.c cVar) {
            b().W(InterfaceC0643u0.f386s, cVar);
            return this;
        }

        public d<T> m(int i10) {
            b().W(q1.f320y, Integer.valueOf(i10));
            return this;
        }

        public d<T> n(Class<x0<T>> cls) {
            b().W(G.m.f2671I, cls);
            if (b().h(G.m.f2670H, null) == null) {
                p(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public d<T> o(Range<Integer> range) {
            b().W(q1.f321z, range);
            return this;
        }

        public d<T> p(String str) {
            b().W(G.m.f2670H, str);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public d<T> a(Size size) {
            throw new UnsupportedOperationException("setTargetResolution is not supported.");
        }

        @Override // A.InterfaceC0643u0.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public d<T> d(int i10) {
            b().W(InterfaceC0643u0.f379l, Integer.valueOf(i10));
            return this;
        }

        d<T> s(p189m.a<p020b0.p0, p020b0.r0> aVar) {
            b().W(V.a.f9662M, aVar);
            return this;
        }

        public d<T> t(boolean z10) {
            b().W(q1.f314E, Integer.valueOf(z10 ? 2 : 1));
            return this;
        }

        private d(A.G0 g10) {
            this.f9338a = g10;
            if (!g10.b(V.a.f9661L)) {
                throw new IllegalArgumentException("VideoOutput is required");
            }
            Class cls = (Class) g10.h(G.m.f2671I, null);
            if (cls == null || cls.equals(x0.class)) {
                i(r1.b.VIDEO_CAPTURE);
                n(x0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: VideoCapture.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final I0 f9339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final V.a<?> f9340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final p189m.a<p020b0.p0, p020b0.r0> f9341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Range<Integer> f9342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final p354x.C f9343e;

        static {
            I0 i10 = new I0() { // from class: U.z0
                @Override // U.I0
                public final void a(p354x.J0 j10) {
                    j10.G();
                }
            };
            f9339a = i10;
            p189m.a<p020b0.p0, p020b0.r0> aVar = p020b0.t0.f21715d;
            f9341c = aVar;
            f9342d = new Range<>(30, 30);
            p354x.C c10 = p354x.C.f48430d;
            f9343e = c10;
            f9340b = new d(i10).m(5).s(aVar).j(c10).c();
        }

        public V.a<?> a() {
            return f9340b;
        }
    }

    /* JADX INFO: compiled from: VideoCapture.java */
    static class f implements A.J0.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private A.F f9344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9345b = false;

        f(A.F f10) {
            this.f9344a = f10;
        }

        private void d(boolean z10) {
            if (this.f9345b == z10) {
                return;
            }
            this.f9345b = z10;
            A.F f10 = this.f9344a;
            if (f10 == null) {
                C3236g0.a("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
            } else if (z10) {
                f10.o();
            } else {
                f10.b();
            }
        }

        public void b() {
            p340w0.f.j(D.s.d(), "SourceStreamRequirementObserver can be closed from main thread only");
            C3236g0.a("VideoCapture", "SourceStreamRequirementObserver#close: mIsSourceStreamRequired = " + this.f9345b);
            if (this.f9344a == null) {
                C3236g0.a("VideoCapture", "SourceStreamRequirementObserver#close: Already closed!");
            } else {
                d(false);
                this.f9344a = null;
            }
        }

        @Override // A.J0.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            p340w0.f.j(D.s.d(), "SourceStreamRequirementObserver can be updated from main thread only");
            d(Boolean.TRUE.equals(bool));
        }

        @Override // A.J0.a
        public void onError(Throwable th) {
            C3236g0.m("VideoCapture", "SourceStreamRequirementObserver#onError", th);
        }
    }

    x0(V.a<T> aVar) {
        super(aVar);
        this.f9321s = AbstractC1115j0.f9245a;
        this.f9322t = new Z0.b();
        this.f9323u = null;
        this.f9325w = I0.a.INACTIVE;
        this.f9315A = false;
        this.f9318D = new a();
    }

    private static List<Size> A0(V.a<?> aVar, AbstractC1124s abstractC1124s, p354x.C c10, InterfaceC1117k0 interfaceC1117k0, List<Size> list, Map<C1129x, Size> map) {
        W.i iVarC;
        if (list.isEmpty()) {
            return list;
        }
        Iterator<Size> it = list.iterator();
        while (it.hasNext()) {
            Size next = it.next();
            if (!map.containsValue(next) && (iVarC = interfaceC1117k0.c(next, c10)) != null) {
                p189m.a<p020b0.p0, p020b0.r0> aVarB0 = aVar.b0();
                Range<Integer> rangeI = aVar.I(e.f9342d);
                Objects.requireNonNull(rangeI);
                p020b0.r0 r0VarB0 = B0(aVarB0, iVarC, c10, abstractC1124s, next, rangeI);
                if (r0VarB0 != null && !r0VarB0.a(next.getWidth(), next.getHeight())) {
                    it.remove();
                }
            }
        }
        return list;
    }

    private static p020b0.r0 B0(p189m.a<p020b0.p0, p020b0.r0> aVar, W.i iVar, p354x.C c10, AbstractC1124s abstractC1124s, Size size, Range<Integer> range) {
        p020b0.r0 r0VarU0;
        int iB;
        if (c10.e()) {
            return U0(aVar, iVar, abstractC1124s, size, c10, range);
        }
        p020b0.r0 r0Var = null;
        int i10 = Integer.MIN_VALUE;
        for (InterfaceC0628m0.c cVar : iVar.d()) {
            if (p036c0.b.f(cVar, c10) && (r0VarU0 = U0(aVar, iVar, abstractC1124s, size, new p354x.C(p036c0.b.h(cVar.g()), p036c0.b.g(cVar.b())), range)) != null && (iB = K.d.b(((Integer) r0VarU0.h().getUpper()).intValue(), ((Integer) r0VarU0.j().getUpper()).intValue())) > i10) {
                r0Var = r0VarU0;
                i10 = iB;
            }
        }
        return r0Var;
    }

    private int C0(A.J j10) {
        boolean zD = D(j10);
        int iS = s(j10, zD);
        if (!Z0()) {
            return iS;
        }
        x.J0.h hVarB = this.f9321s.b();
        Objects.requireNonNull(hVarB);
        int iB = hVarB.b();
        if (zD != hVarB.f()) {
            iB = -iB;
        }
        return D.t.v(iS - iB);
    }

    private AbstractC1124s E0() {
        return (AbstractC1124s) z0(F0().b(), null);
    }

    private InterfaceC1117k0 G0(InterfaceC3250o interfaceC3250o) {
        return F0().c(interfaceC3250o);
    }

    private boolean H0(A.J j10, V.a<?> aVar, Rect rect, Size size) {
        return m() != null || b1(j10, aVar) || c1(j10) || a1(rect, size) || d1(j10) || Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int J0(Rect rect, Size size, Size size2) {
        return (Math.abs(size.getWidth() - rect.width()) + Math.abs(size.getHeight() - rect.height())) - (Math.abs(size2.getWidth() - rect.width()) + Math.abs(size2.getHeight() - rect.height()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(AbstractC0616g0 abstractC0616g0) {
        if (abstractC0616g0 == this.f9319q) {
            w0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(Z0 z10, Z0.g gVar) {
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O0(AtomicBoolean atomicBoolean, Z0.b bVar, AbstractC0633p abstractC0633p) {
        p340w0.f.j(D.s.d(), "Surface update cancellation should only occur on main thread.");
        atomicBoolean.set(true);
        bVar.s(abstractC0633p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object P0(final Z0.b bVar, androidx.concurrent.futures.c.a aVar) {
        bVar.n("androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(aVar.hashCode()));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final b bVar2 = new b(atomicBoolean, aVar, bVar);
        aVar.a(new Runnable() { // from class: U.t0
            @Override // java.lang.Runnable
            public final void run() {
                x0.O0(atomicBoolean, bVar, bVar2);
            }
        }, E.c.b());
        bVar.j(bVar2);
        return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(aVar.hashCode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public void L0(L.N n10, A.J j10, V.a<T> aVar, j1 j1Var) {
        if (j10 == h()) {
            this.f9324v = n10.k(j10);
            aVar.c0().g(this.f9324v, j1Var);
            V0();
        }
    }

    private static Range<Integer> S0(e1 e1Var) {
        Range<Integer> rangeC = e1Var.c();
        return Objects.equals(rangeC, e1.f190a) ? e.f9342d : rangeC;
    }

    private static j1 T0(A.J j10, L.W w10) {
        return (w10 == null && j10.m()) ? j1.UPTIME : j10.q().m();
    }

    private static p020b0.r0 U0(p189m.a<p020b0.p0, p020b0.r0> aVar, W.i iVar, AbstractC1124s abstractC1124s, Size size, p354x.C c10, Range<Integer> range) {
        p020b0.r0 r0VarApply = aVar.apply(p003a0.k.c(p003a0.k.d(abstractC1124s, c10, iVar), j1.UPTIME, abstractC1124s.d(), size, c10, range));
        if (r0VarApply != null) {
            return p052d0.e.l(r0VarApply, iVar != null ? new Size(iVar.k().k(), iVar.k().h()) : null);
        }
        C3236g0.l("VideoCapture", "Can't find videoEncoderInfo");
        return null;
    }

    private void V0() {
        A.J jH = h();
        L.N n10 = this.f9320r;
        if (jH == null || n10 == null) {
            return;
        }
        int iC0 = C0(jH);
        this.f9328z = iC0;
        n10.D(iC0, e());
    }

    private void Y0(final Z0.b bVar, boolean z10) {
        com.google.common.util.concurrent.q<Void> qVar = this.f9323u;
        if (qVar != null && qVar.cancel(false)) {
            C3236g0.a("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        com.google.common.util.concurrent.q<Void> qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: U.o0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f9276a.P0(bVar, aVar);
            }
        });
        this.f9323u = qVarA;
        F.n.j(qVarA, new c(qVarA, z10), E.c.e());
    }

    private boolean Z0() {
        return this.f9321s.b() != null;
    }

    private static boolean a1(Rect rect, Size size) {
        return (size.getWidth() == rect.width() && size.getHeight() == rect.height()) ? false : true;
    }

    private static <T extends I0> boolean b1(A.J j10, V.a<T> aVar) {
        return j10.m() && aVar.d0();
    }

    private static boolean c1(A.J j10) {
        return j10.m() && (SurfaceProcessingQuirk.e(androidx.camera.video.internal.compat.quirk.a.c()) || SurfaceProcessingQuirk.e(j10.q().t()));
    }

    private boolean d1(A.J j10) {
        return j10.m() && D(j10);
    }

    private void f1(A.I i10, q1.b<?, ?, ?> bVar) {
        AbstractC1124s abstractC1124sE0 = E0();
        p340w0.f.b(abstractC1124sE0 != null, "Unable to update target resolution by null MediaSpec.");
        p354x.C cD0 = D0();
        InterfaceC1117k0 interfaceC1117k0G0 = G0(i10);
        List<C1129x> listD = interfaceC1117k0G0.d(cD0);
        if (listD.isEmpty()) {
            C3236g0.l("VideoCapture", "Can't find any supported quality on the device.");
            return;
        }
        K0 k0D = abstractC1124sE0.d();
        A aE = k0D.e();
        List<C1129x> listF = aE.f(listD);
        C3236g0.a("VideoCapture", "Found selectedQualities " + listF + " by " + aE);
        if (listF.isEmpty()) {
            throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
        }
        int iB = k0D.b();
        Map<C1129x, Size> mapH = A.h(interfaceC1117k0G0, cD0);
        C1131z c1131z = new C1131z(i10.u(n()), mapH);
        ArrayList arrayList = new ArrayList();
        Iterator<C1129x> it = listF.iterator();
        while (it.hasNext()) {
            arrayList.addAll(c1131z.g(it.next(), iB));
        }
        List<Size> listA0 = A0((V.a) bVar.c(), abstractC1124sE0, cD0, interfaceC1117k0G0, arrayList, mapH);
        C3236g0.a("VideoCapture", "Set custom ordered resolutions = " + listA0);
        bVar.b().W(InterfaceC0643u0.f387t, listA0);
    }

    private static void m0(Set<Size> set, int i10, int i11, Size size, p020b0.r0 r0Var) {
        if (i10 > size.getWidth() || i11 > size.getHeight()) {
            return;
        }
        try {
            set.add(new Size(i10, ((Integer) r0Var.f(i10).clamp(Integer.valueOf(i11))).intValue()));
        } catch (IllegalArgumentException e10) {
            C3236g0.m("VideoCapture", "No supportedHeights for width: " + i10, e10);
        }
        try {
            set.add(new Size(((Integer) r0Var.e(i11).clamp(Integer.valueOf(i10))).intValue(), i11));
        } catch (IllegalArgumentException e11) {
            C3236g0.m("VideoCapture", "No supportedWidths for height: " + i11, e11);
        }
    }

    private static Rect n0(Rect rect, int i10, boolean z10, p020b0.r0 r0Var) {
        SizeCannotEncodeVideoQuirk sizeCannotEncodeVideoQuirk = (SizeCannotEncodeVideoQuirk) androidx.camera.video.internal.compat.quirk.a.b(SizeCannotEncodeVideoQuirk.class);
        if (sizeCannotEncodeVideoQuirk == null) {
            return rect;
        }
        if (!z10) {
            i10 = 0;
        }
        return sizeCannotEncodeVideoQuirk.g(rect, i10, r0Var);
    }

    private static Rect o0(final Rect rect, Size size, p020b0.r0 r0Var) {
        C3236g0.a("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", D.t.n(rect), Integer.valueOf(r0Var.b()), Integer.valueOf(r0Var.g()), r0Var.h(), r0Var.j()));
        if ((!r0Var.h().contains(Integer.valueOf(rect.width())) || !r0Var.j().contains(Integer.valueOf(rect.height()))) && r0Var.d() && r0Var.j().contains(Integer.valueOf(rect.width())) && r0Var.h().contains(Integer.valueOf(rect.height()))) {
            r0Var = new p020b0.m0(r0Var);
        }
        int iB = r0Var.b();
        int iG = r0Var.g();
        Range<Integer> rangeH = r0Var.h();
        Range<Integer> rangeJ = r0Var.j();
        int iS0 = s0(rect.width(), iB, rangeH);
        int iT0 = t0(rect.width(), iB, rangeH);
        int iS1 = s0(rect.height(), iG, rangeJ);
        int iT1 = t0(rect.height(), iG, rangeJ);
        HashSet hashSet = new HashSet();
        m0(hashSet, iS0, iS1, size, r0Var);
        m0(hashSet, iS0, iT1, size, r0Var);
        m0(hashSet, iT0, iS1, size, r0Var);
        m0(hashSet, iT0, iT1, size, r0Var);
        if (hashSet.isEmpty()) {
            C3236g0.l("VideoCapture", "Can't find valid cropped size");
            return rect;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        C3236g0.a("VideoCapture", "candidatesList = " + arrayList);
        Collections.sort(arrayList, new Comparator() { // from class: U.u0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return x0.J0(rect, (Size) obj, (Size) obj2);
            }
        });
        C3236g0.a("VideoCapture", "sorted candidatesList = " + arrayList);
        Size size2 = (Size) arrayList.get(0);
        int width = size2.getWidth();
        int height = size2.getHeight();
        if (width == rect.width() && height == rect.height()) {
            C3236g0.a("VideoCapture", "No need to adjust cropRect because crop size is valid.");
            return rect;
        }
        p340w0.f.i(width % 2 == 0 && height % 2 == 0 && width <= size.getWidth() && height <= size.getHeight());
        Rect rect2 = new Rect(rect);
        if (width != rect.width()) {
            int iMax = Math.max(0, rect.centerX() - (width / 2));
            rect2.left = iMax;
            int i10 = iMax + width;
            rect2.right = i10;
            if (i10 > size.getWidth()) {
                int width2 = size.getWidth();
                rect2.right = width2;
                rect2.left = width2 - width;
            }
        }
        if (height != rect.height()) {
            int iMax2 = Math.max(0, rect.centerY() - (height / 2));
            rect2.top = iMax2;
            int i11 = iMax2 + height;
            rect2.bottom = i11;
            if (i11 > size.getHeight()) {
                int height2 = size.getHeight();
                rect2.bottom = height2;
                rect2.top = height2 - height;
            }
        }
        C3236g0.a("VideoCapture", String.format("Adjust cropRect from %s to %s", D.t.n(rect), D.t.n(rect2)));
        return rect2;
    }

    private Rect p0(Rect rect, int i10) {
        return Z0() ? D.t.q(D.t.f(((x.J0.h) p340w0.f.g(this.f9321s.b())).a(), i10)) : rect;
    }

    private Size q0(Size size, Rect rect, Rect rect2) {
        if (!Z0() || rect2.equals(rect)) {
            return size;
        }
        float fHeight = rect2.height() / rect.height();
        return new Size((int) Math.ceil(size.getWidth() * fHeight), (int) Math.ceil(size.getHeight() * fHeight));
    }

    private static int r0(boolean z10, int i10, int i11, Range<Integer> range) {
        int i12 = i10 % i11;
        if (i12 != 0) {
            i10 = z10 ? i10 - i12 : i10 + (i11 - i12);
        }
        return ((Integer) range.clamp(Integer.valueOf(i10))).intValue();
    }

    private static int s0(int i10, int i11, Range<Integer> range) {
        return r0(true, i10, i11, range);
    }

    private static int t0(int i10, int i11, Range<Integer> range) {
        return r0(false, i10, i11, range);
    }

    private Rect v0(Size size, p020b0.r0 r0Var) {
        Rect rectB = B() != null ? B() : new Rect(0, 0, size.getWidth(), size.getHeight());
        return (r0Var == null || r0Var.a(rectB.width(), rectB.height())) ? rectB : o0(rectB, size, r0Var);
    }

    private void w0() {
        D.s.b();
        Z0.c cVar = this.f9317C;
        if (cVar != null) {
            cVar.b();
            this.f9317C = null;
        }
        AbstractC0616g0 abstractC0616g0 = this.f9319q;
        if (abstractC0616g0 != null) {
            abstractC0616g0.d();
            this.f9319q = null;
        }
        L.W w10 = this.f9326x;
        if (w10 != null) {
            w10.i();
            this.f9326x = null;
        }
        L.N n10 = this.f9320r;
        if (n10 != null) {
            n10.i();
            this.f9320r = null;
        }
        this.f9327y = null;
        this.f9324v = null;
        this.f9321s = AbstractC1115j0.f9245a;
        this.f9328z = 0;
        this.f9315A = false;
    }

    private L.W x0(A.J j10, V.a<T> aVar, Rect rect, Size size, p354x.C c10) {
        if (!H0(j10, aVar, rect, size)) {
            return null;
        }
        C3236g0.a("VideoCapture", "Surface processing is enabled.");
        A.J jH = h();
        Objects.requireNonNull(jH);
        return new L.W(jH, m() != null ? m().a() : C0838t.a.a(c10));
    }

    @SuppressLint({"WrongConstant"})
    private Z0.b y0(final V.a<T> aVar, e1 e1Var) {
        D.s.b();
        final A.J j10 = (A.J) p340w0.f.g(h());
        Size sizeE = e1Var.e();
        Runnable runnable = new Runnable() { // from class: U.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f9279q.H();
            }
        };
        Range<Integer> rangeS0 = S0(e1Var);
        AbstractC1124s abstractC1124sE0 = E0();
        Objects.requireNonNull(abstractC1124sE0);
        InterfaceC1117k0 interfaceC1117k0G0 = G0(j10.d());
        p354x.C cB = e1Var.b();
        p020b0.r0 r0VarU0 = U0(aVar.b0(), interfaceC1117k0G0.c(sizeE, cB), abstractC1124sE0, sizeE, cB, rangeS0);
        this.f9328z = C0(j10);
        Rect rectV0 = v0(sizeE, r0VarU0);
        Rect rectP0 = p0(rectV0, this.f9328z);
        this.f9327y = rectP0;
        Size sizeQ0 = q0(sizeE, rectV0, rectP0);
        if (Z0()) {
            this.f9315A = true;
        }
        Rect rect = this.f9327y;
        Rect rectN0 = n0(rect, this.f9328z, H0(j10, aVar, rect, sizeE), r0VarU0);
        this.f9327y = rectN0;
        L.W wX0 = x0(j10, aVar, rectN0, sizeE, cB);
        this.f9326x = wX0;
        final j1 j1VarT0 = T0(j10, wX0);
        C3236g0.a("VideoCapture", "camera timebase = " + j10.q().m() + ", processing timebase = " + j1VarT0);
        e1 e1VarA = e1Var.g().e(sizeQ0).c(rangeS0).a();
        p340w0.f.i(this.f9320r == null);
        L.N n10 = new L.N(2, 34, e1VarA, w(), j10.m(), this.f9327y, this.f9328z, e(), d1(j10));
        this.f9320r = n10;
        n10.e(runnable);
        if (this.f9326x != null) {
            N.f fVarJ = N.f.j(this.f9320r);
            final L.N n11 = this.f9326x.m(L.W.b.c(this.f9320r, Collections.singletonList(fVarJ))).get(fVarJ);
            Objects.requireNonNull(n11);
            n11.e(new Runnable() { // from class: U.q0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9280q.L0(n11, j10, aVar, j1VarT0);
                }
            });
            this.f9324v = n11.k(j10);
            final AbstractC0616g0 abstractC0616g0O = this.f9320r.o();
            this.f9319q = abstractC0616g0O;
            abstractC0616g0O.k().d(new Runnable() { // from class: U.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9287q.M0(abstractC0616g0O);
                }
            }, E.c.e());
        } else {
            p354x.J0 j0K = this.f9320r.k(j10);
            this.f9324v = j0K;
            this.f9319q = j0K.m();
        }
        aVar.c0().g(this.f9324v, j1VarT0);
        V0();
        this.f9319q.s(MediaCodec.class);
        Z0.b bVarQ = Z0.b.q(aVar, e1Var.e());
        b(bVarQ, e1Var);
        bVarQ.A(aVar.G());
        Z0.c cVar = this.f9317C;
        if (cVar != null) {
            cVar.b();
        }
        Z0.c cVar2 = new Z0.c(new Z0.d() { // from class: U.s0
            @Override // A.Z0.d
            public final void a(Z0 z10, Z0.g gVar) {
                this.f9289a.N0(z10, gVar);
            }
        });
        this.f9317C = cVar2;
        bVarQ.t(cVar2);
        if (e1Var.d() != null) {
            bVarQ.g(e1Var.d());
        }
        return bVarQ;
    }

    private static <T> T z0(A.J0<T> j10, T t10) {
        com.google.common.util.concurrent.q<T> qVarE = j10.e();
        if (!qVarE.isDone()) {
            return t10;
        }
        try {
            return qVarE.get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // p354x.K0
    public q1.b<?, ?, ?> A(A.Z z10) {
        return d.g(z10);
    }

    public p354x.C D0() {
        return k().u() ? k().k() : e.f9343e;
    }

    public T F0() {
        return (T) ((V.a) k()).c0();
    }

    boolean I0(int i10, int i11) {
        Set<Integer> set = AbstractC1115j0.f9246b;
        return (set.contains(Integer.valueOf(i10)) || set.contains(Integer.valueOf(i11)) || i10 == i11) ? false : true;
    }

    @Override // p354x.K0
    protected q1<?> M(A.I i10, q1.b<?, ?, ?> bVar) {
        f1(i10, bVar);
        return bVar.c();
    }

    @Override // p354x.K0
    public void N() {
        super.N();
        C3236g0.a("VideoCapture", "VideoCapture#onStateAttached: cameraID = " + j());
        if (f() == null || this.f9324v != null) {
            return;
        }
        e1 e1Var = (e1) p340w0.f.g(f());
        this.f9321s = (AbstractC1115j0) z0(F0().d(), AbstractC1115j0.f9245a);
        Z0.b bVarY0 = y0((V.a) k(), e1Var);
        this.f9322t = bVarY0;
        u0(bVarY0, this.f9321s, e1Var);
        Y(p354x.J.a(new Object[]{this.f9322t.o()}));
        F();
        F0().d().c(E.c.e(), this.f9318D);
        f fVar = this.f9316B;
        if (fVar != null) {
            fVar.b();
        }
        this.f9316B = new f(i());
        F0().e().c(E.c.e(), this.f9316B);
        W0(I0.a.ACTIVE_NON_STREAMING);
    }

    @Override // p354x.K0
    public void O() {
        C3236g0.a("VideoCapture", "VideoCapture#onStateDetached");
        p340w0.f.j(D.s.d(), "VideoCapture can only be detached on the main thread.");
        if (this.f9316B != null) {
            F0().e().a(this.f9316B);
            this.f9316B.b();
            this.f9316B = null;
        }
        W0(I0.a.INACTIVE);
        F0().d().a(this.f9318D);
        com.google.common.util.concurrent.q<Void> qVar = this.f9323u;
        if (qVar != null && qVar.cancel(false)) {
            C3236g0.a("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
        w0();
    }

    @Override // p354x.K0
    protected e1 P(A.Z z10) {
        this.f9322t.g(z10);
        Y(p354x.J.a(new Object[]{this.f9322t.o()}));
        e1 e1VarF = f();
        Objects.requireNonNull(e1VarF);
        return e1VarF.g().d(z10).a();
    }

    @Override // p354x.K0
    protected e1 Q(e1 e1Var, e1 e1Var2) {
        C3236g0.a("VideoCapture", "onSuggestedStreamSpecUpdated: " + e1Var);
        List<Size> listR = ((V.a) k()).r(null);
        if (listR != null && !listR.contains(e1Var.e())) {
            C3236g0.l("VideoCapture", "suggested resolution " + e1Var.e() + " is not in custom ordered resolutions " + listR);
        }
        return e1Var;
    }

    void R0() {
        if (h() == null) {
            return;
        }
        w0();
        Z0.b bVarY0 = y0((V.a) k(), (e1) p340w0.f.g(f()));
        this.f9322t = bVarY0;
        u0(bVarY0, this.f9321s, f());
        Y(p354x.J.a(new Object[]{this.f9322t.o()}));
        H();
    }

    @Override // p354x.K0
    public void W(Rect rect) {
        super.W(rect);
        V0();
    }

    void W0(I0.a aVar) {
        if (aVar != this.f9325w) {
            this.f9325w = aVar;
            F0().f(aVar);
        }
    }

    public void X0(int i10) {
        if (V(i10)) {
            V0();
        }
    }

    boolean e1(AbstractC1115j0 abstractC1115j0, AbstractC1115j0 abstractC1115j1) {
        return this.f9315A && abstractC1115j0.b() != null && abstractC1115j1.b() == null;
    }

    @Override // p354x.K0
    public q1<?> l(boolean z10, r1 r1Var) {
        e eVar = f9314E;
        A.Z zA = r1Var.a(eVar.a().F(), 1);
        if (z10) {
            zA = A.Z.a0(zA, eVar.a());
        }
        if (zA == null) {
            return null;
        }
        return A(zA).c();
    }

    public String toString() {
        return "VideoCapture:" + p();
    }

    void u0(Z0.b bVar, AbstractC1115j0 abstractC1115j0, e1 e1Var) {
        AbstractC0616g0 abstractC0616g0;
        boolean z10 = abstractC1115j0.a() == -1;
        boolean z11 = abstractC1115j0.c() == AbstractC1115j0.a.ACTIVE;
        if (z10 && z11) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        bVar.p();
        p354x.C cB = e1Var.b();
        if (!z10 && (abstractC0616g0 = this.f9319q) != null) {
            if (z11) {
                bVar.m(abstractC0616g0, cB, null, -1);
            } else {
                bVar.i(abstractC0616g0, cB);
            }
        }
        Y0(bVar, z11);
    }

    @Override // p354x.K0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }
}
