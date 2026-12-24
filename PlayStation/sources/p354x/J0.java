package p354x;

import A.AbstractC0616g0;
import A.J;
import A.e1;
import F.n;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class J0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Range<Integer> f48461p = e1.f190a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f48462a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f48463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f48464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f48465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final J f48466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f48467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final q<Surface> f48468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Surface> f48469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q<Void> f48470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f48471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f48472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AbstractC0616g0 f48473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h f48474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i f48475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Executor f48476o;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class a implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f48477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f48478b;

        a(androidx.concurrent.futures.c.a aVar, q qVar) {
            this.f48477a = aVar;
            this.f48478b = qVar;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (th instanceof f) {
                p340w0.f.i(this.f48478b.cancel(false));
            } else {
                p340w0.f.i(this.f48477a.c(null));
            }
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            p340w0.f.i(this.f48477a.c(null));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class b extends AbstractC0616g0 {
        b(Size size, int i10) {
            super(size, i10);
        }

        @Override // A.AbstractC0616g0
        protected q<Surface> r() {
            return J0.this.f48468g;
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class c implements F.c<Surface> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f48481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f48482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f48483c;

        c(q qVar, androidx.concurrent.futures.c.a aVar, String str) {
            this.f48481a = qVar;
            this.f48482b = aVar;
            this.f48483c = str;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (!(th instanceof CancellationException)) {
                this.f48482b.c(null);
                return;
            }
            p340w0.f.i(this.f48482b.f(new f(this.f48483c + " cancelled.", th)));
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            n.C(this.f48481a, this.f48482b);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class d implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p340w0.a f48485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Surface f48486b;

        d(p340w0.a aVar, Surface surface) {
            this.f48485a = aVar;
            this.f48486b = surface;
        }

        @Override // F.c
        public void a(Throwable th) {
            p340w0.f.j(th instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
            this.f48485a.accept(g.c(1, this.f48486b));
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f48485a.accept(g.c(0, this.f48486b));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    private static final class f extends RuntimeException {
        f(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class g {
        g() {
        }

        static g c(int i10, Surface surface) {
            return new C3235g(i10, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class h {
        h() {
        }

        public static h g(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new C3237h(rect, i10, i11, z10, matrix, z11);
        }

        public abstract Rect a();

        public abstract int b();

        public abstract Matrix c();

        public abstract int d();

        public abstract boolean e();

        public abstract boolean f();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public interface i {
        void a(h hVar);
    }

    public J0(Size size, J j10, boolean z10, C c10, Range<Integer> range, Runnable runnable) {
        this.f48463b = size;
        this.f48466e = j10;
        this.f48467f = z10;
        p340w0.f.b(c10.e(), "SurfaceRequest's DynamicRange must always be fully specified.");
        this.f48464c = c10;
        this.f48465d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        q qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: x.C0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return J0.v(atomicReference, str, aVar);
            }
        });
        androidx.concurrent.futures.c.a<Void> aVar = (androidx.concurrent.futures.c.a) p340w0.f.g((androidx.concurrent.futures.c.a) atomicReference.get());
        this.f48472k = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        q<Void> qVarA2 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: x.D0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar2) {
                return J0.w(atomicReference2, str, aVar2);
            }
        });
        this.f48470i = qVarA2;
        n.j(qVarA2, new a(aVar, qVarA), E.c.b());
        androidx.concurrent.futures.c.a aVar2 = (androidx.concurrent.futures.c.a) p340w0.f.g((androidx.concurrent.futures.c.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        q<Surface> qVarA3 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: x.E0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar3) {
                return J0.x(atomicReference3, str, aVar3);
            }
        });
        this.f48468g = qVarA3;
        this.f48469h = (androidx.concurrent.futures.c.a) p340w0.f.g((androidx.concurrent.futures.c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f48473l = bVar;
        q<Void> qVarK = bVar.k();
        n.j(qVarA3, new c(qVarK, aVar2, str), E.c.b());
        qVarK.d(new Runnable() { // from class: x.F0
            @Override // java.lang.Runnable
            public final void run() {
                this.f48453q.y();
            }
        }, E.c.b());
        this.f48471j = q(E.c.b(), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(p340w0.a aVar, Surface surface) {
        aVar.accept(g.c(4, surface));
    }

    private androidx.concurrent.futures.c.a<Void> q(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        n.j(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: x.G0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f48455a.u(atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (androidx.concurrent.futures.c.a) p340w0.f.g((androidx.concurrent.futures.c.a) atomicReference.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object u(AtomicReference atomicReference, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + hashCode() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v(AtomicReference atomicReference, String str, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object w(AtomicReference atomicReference, String str, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object x(AtomicReference atomicReference, String str, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f48468g.cancel(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(p340w0.a aVar, Surface surface) {
        aVar.accept(g.c(3, surface));
    }

    public void D(final Surface surface, Executor executor, final p340w0.a<g> aVar) {
        if (this.f48469h.c(surface) || this.f48468g.isCancelled()) {
            n.j(this.f48470i, new d(aVar, surface), executor);
            return;
        }
        p340w0.f.i(this.f48468g.isDone());
        try {
            this.f48468g.get();
            executor.execute(new Runnable() { // from class: x.H0
                @Override // java.lang.Runnable
                public final void run() {
                    J0.z(aVar, surface);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: x.I0
                @Override // java.lang.Runnable
                public final void run() {
                    J0.A(aVar, surface);
                }
            });
        }
    }

    public void E(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f48462a) {
            this.f48475n = iVar;
            this.f48476o = executor;
            hVar = this.f48474m;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: x.B0
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.a(hVar);
                }
            });
        }
    }

    public void F(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f48462a) {
            this.f48474m = hVar;
            iVar = this.f48475n;
            executor = this.f48476o;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: x.A0
            @Override // java.lang.Runnable
            public final void run() {
                iVar.a(hVar);
            }
        });
    }

    public boolean G() {
        return this.f48469h.f(new AbstractC0616g0.b("Surface request will not complete."));
    }

    @SuppressLint({"PairedRegistration"})
    public void j(Executor executor, Runnable runnable) {
        this.f48472k.a(runnable, executor);
    }

    public void k() {
        synchronized (this.f48462a) {
            this.f48475n = null;
            this.f48476o = null;
        }
    }

    public J l() {
        return this.f48466e;
    }

    public AbstractC0616g0 m() {
        return this.f48473l;
    }

    public C n() {
        return this.f48464c;
    }

    public Range<Integer> o() {
        return this.f48465d;
    }

    public Size p() {
        return this.f48463b;
    }

    public boolean r() {
        G();
        return this.f48471j.c(null);
    }

    public boolean s() {
        return this.f48467f;
    }

    public boolean t() {
        return this.f48468g.isDone();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class e implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f48488a;

        e(Runnable runnable) {
            this.f48488a = runnable;
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f48488a.run();
        }

        @Override // F.c
        public void a(Throwable th) {
        }
    }
}
