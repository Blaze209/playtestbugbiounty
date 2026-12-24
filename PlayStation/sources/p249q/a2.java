package p249q;

import A.AbstractC0616g0;
import A.C0622j0;
import F.d;
import F.n;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p264r.C;
import p264r.C3152h;
import p279s.k;
import p340w0.f;
import p354x.C3236g0;

/* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class a2 extends U1.c implements U1, U1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C3084h1 f44253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f44254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f44255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f44256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    U1.c f44257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    C3152h f44258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    q<Void> f44259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c.a<Void> f44260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private q<List<Surface>> f44261j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f44252a = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<AbstractC0616g0> f44262k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f44263l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f44264m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f44265n = false;

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            a2.this.B(cameraCaptureSession);
            a2 a2Var = a2.this;
            a2Var.o(a2Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            a2.this.B(cameraCaptureSession);
            a2 a2Var = a2.this;
            a2Var.p(a2Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            a2.this.B(cameraCaptureSession);
            a2 a2Var = a2.this;
            a2Var.q(a2Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                a2.this.B(cameraCaptureSession);
                a2 a2Var = a2.this;
                a2Var.r(a2Var);
                synchronized (a2.this.f44252a) {
                    f.h(a2.this.f44260i, "OpenCaptureSession completer should not null");
                    a2 a2Var2 = a2.this;
                    aVar = a2Var2.f44260i;
                    a2Var2.f44260i = null;
                }
            } finally {
                synchronized (a2.this.f44252a) {
                    f.h(a2.this.f44260i, "OpenCaptureSession completer should not null");
                    a2 a2Var3 = a2.this;
                    aVar = a2Var3.f44260i;
                    a2Var3.f44260i = null;
                    aVar.f(new IllegalStateException("onConfigureFailed"));
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                a2.this.B(cameraCaptureSession);
                a2 a2Var = a2.this;
                a2Var.s(a2Var);
                synchronized (a2.this.f44252a) {
                    f.h(a2.this.f44260i, "OpenCaptureSession completer should not null");
                    a2 a2Var2 = a2.this;
                    aVar = a2Var2.f44260i;
                    a2Var2.f44260i = null;
                }
            } finally {
                synchronized (a2.this.f44252a) {
                    f.h(a2.this.f44260i, "OpenCaptureSession completer should not null");
                    a2 a2Var3 = a2.this;
                    aVar = a2Var3.f44260i;
                    a2Var3.f44260i = null;
                    aVar.c(null);
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            a2.this.B(cameraCaptureSession);
            a2 a2Var = a2.this;
            a2Var.t(a2Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            a2.this.B(cameraCaptureSession);
            a2 a2Var = a2.this;
            a2Var.v(a2Var, surface);
        }
    }

    a2(C3084h1 c3084h1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f44253b = c3084h1;
        this.f44254c = handler;
        this.f44255d = executor;
        this.f44256e = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        u(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(U1 u10) {
        this.f44253b.g(this);
        u(u10);
        if (this.f44258g != null) {
            Objects.requireNonNull(this.f44257f);
            this.f44257f.q(u10);
            return;
        }
        C3236g0.l("SyncCaptureSessionBase", "[" + this + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(U1 u10) {
        Objects.requireNonNull(this.f44257f);
        this.f44257f.u(u10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object H(List list, C c10, p279s.q qVar, c.a aVar) {
        String str;
        synchronized (this.f44252a) {
            C(list);
            f.j(this.f44260i == null, "The openCaptureSessionCompleter can only set once!");
            this.f44260i = aVar;
            c10.a(qVar);
            str = "openCaptureSession[session=" + this + "]";
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q I(List list, List list2) {
        C3236g0.a("SyncCaptureSessionBase", "[" + this + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return n.n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? n.n(new AbstractC0616g0.a("Surface closed", (AbstractC0616g0) list.get(list2.indexOf(null)))) : n.p(list2);
    }

    void B(CameraCaptureSession cameraCaptureSession) {
        if (this.f44258g == null) {
            this.f44258g = C3152h.d(cameraCaptureSession, this.f44254c);
        }
    }

    void C(List<AbstractC0616g0> list) {
        synchronized (this.f44252a) {
            J();
            C0622j0.d(list);
            this.f44262k = list;
        }
    }

    boolean D() {
        boolean z10;
        synchronized (this.f44252a) {
            z10 = this.f44259h != null;
        }
        return z10;
    }

    void J() {
        synchronized (this.f44252a) {
            try {
                List<AbstractC0616g0> list = this.f44262k;
                if (list != null) {
                    C0622j0.c(list);
                    this.f44262k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p249q.U1
    public void a() throws CameraAccessException {
        f.h(this.f44258g, "Need to call openCaptureSession before using this API.");
        this.f44258g.c().stopRepeating();
    }

    @Override // q.U1.a
    public Executor b() {
        return this.f44255d;
    }

    @Override // p249q.U1
    public void c() {
        f.h(this.f44258g, "Need to call openCaptureSession before using this API.");
        this.f44258g.c().abortCaptures();
    }

    @Override // p249q.U1
    public void close() {
        f.h(this.f44258g, "Need to call openCaptureSession before using this API.");
        this.f44253b.h(this);
        this.f44258g.c().close();
        b().execute(new Runnable() { // from class: q.Y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44241q.E();
            }
        });
    }

    @Override // p249q.U1
    public void e() {
        J();
    }

    @Override // p249q.U1
    public int f(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        f.h(this.f44258g, "Need to call openCaptureSession before using this API.");
        return this.f44258g.a(list, b(), captureCallback);
    }

    @Override // p249q.U1
    public C3152h g() {
        f.g(this.f44258g);
        return this.f44258g;
    }

    @Override // q.U1.a
    public p279s.q i(int i10, List<k> list, U1.c cVar) {
        this.f44257f = cVar;
        return new p279s.q(i10, list, b(), new b());
    }

    @Override // p249q.U1
    public CameraDevice j() {
        f.g(this.f44258g);
        return this.f44258g.c().getDevice();
    }

    @Override // p249q.U1
    public int k(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        f.h(this.f44258g, "Need to call openCaptureSession before using this API.");
        return this.f44258g.b(captureRequest, b(), captureCallback);
    }

    @Override // q.U1.a
    public q<List<Surface>> l(final List<AbstractC0616g0> list, long j10) {
        synchronized (this.f44252a) {
            try {
                if (this.f44264m) {
                    return n.n(new CancellationException("Opener is disabled"));
                }
                d dVarF = d.a(C0622j0.g(list, false, j10, b(), this.f44256e)).f(new F.a() { // from class: q.W1
                    @Override // F.a
                    public final q apply(Object obj) {
                        return this.f44221a.I(list, (List) obj);
                    }
                }, b());
                this.f44261j = dVarF;
                return n.B(dVarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // q.U1.a
    public q<Void> n(CameraDevice cameraDevice, final p279s.q qVar, final List<AbstractC0616g0> list) {
        synchronized (this.f44252a) {
            try {
                if (this.f44264m) {
                    return n.n(new CancellationException("Opener is disabled"));
                }
                this.f44253b.k(this);
                final C cB = C.b(cameraDevice, this.f44254c);
                q<Void> qVarA = c.a(new c.InterfaceC0194c() { // from class: q.Z1
                    @Override // androidx.concurrent.futures.c.InterfaceC0194c
                    public final Object a(c.a aVar) {
                        return this.f44244a.H(list, cB, qVar, aVar);
                    }
                });
                this.f44259h = qVarA;
                n.j(qVarA, new a(), E.c.b());
                return n.B(this.f44259h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // q.U1.c
    public void o(U1 u10) {
        Objects.requireNonNull(this.f44257f);
        this.f44257f.o(u10);
    }

    @Override // q.U1.c
    public void p(U1 u10) {
        Objects.requireNonNull(this.f44257f);
        this.f44257f.p(u10);
    }

    @Override // q.U1.c
    public void q(final U1 u10) {
        q<Void> qVar;
        synchronized (this.f44252a) {
            try {
                if (this.f44263l) {
                    qVar = null;
                } else {
                    this.f44263l = true;
                    f.h(this.f44259h, "Need to call openCaptureSession before using this API.");
                    qVar = this.f44259h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e();
        if (qVar != null) {
            qVar.d(new Runnable() { // from class: q.V1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44217q.F(u10);
                }
            }, E.c.b());
        }
    }

    @Override // q.U1.c
    public void r(U1 u10) {
        Objects.requireNonNull(this.f44257f);
        e();
        this.f44253b.i(this);
        this.f44257f.r(u10);
    }

    @Override // q.U1.c
    public void s(U1 u10) {
        Objects.requireNonNull(this.f44257f);
        this.f44253b.j(this);
        this.f44257f.s(u10);
    }

    @Override // q.U1.a
    public boolean stop() {
        boolean z10;
        q<List<Surface>> qVar = null;
        try {
            synchronized (this.f44252a) {
                try {
                    if (!this.f44264m) {
                        q<List<Surface>> qVar2 = this.f44261j;
                        qVar = qVar2 != null ? qVar2 : null;
                        this.f44264m = true;
                    }
                    z10 = !D();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (qVar != null) {
                qVar.cancel(true);
            }
            return z10;
        } catch (Throwable th2) {
            if (qVar != null) {
                qVar.cancel(true);
            }
            throw th2;
        }
    }

    @Override // q.U1.c
    public void t(U1 u10) {
        Objects.requireNonNull(this.f44257f);
        this.f44257f.t(u10);
    }

    @Override // q.U1.c
    void u(final U1 u10) {
        q<Void> qVar;
        synchronized (this.f44252a) {
            try {
                if (this.f44265n) {
                    qVar = null;
                } else {
                    this.f44265n = true;
                    f.h(this.f44259h, "Need to call openCaptureSession before using this API.");
                    qVar = this.f44259h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (qVar != null) {
            qVar.d(new Runnable() { // from class: q.X1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f44225q.G(u10);
                }
            }, E.c.b());
        }
    }

    @Override // q.U1.c
    public void v(U1 u10, Surface surface) {
        Objects.requireNonNull(this.f44257f);
        this.f44257f.v(u10, surface);
    }

    @Override // p249q.U1
    public U1.c d() {
        return this;
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class a implements F.c<Void> {
        a() {
        }

        @Override // F.c
        public void a(Throwable th) {
            a2.this.e();
            a2 a2Var = a2.this;
            a2Var.f44253b.i(a2Var);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    @Override // p249q.U1
    public void h(int i10) {
    }
}
