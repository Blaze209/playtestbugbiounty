package U;

import A.j1;
import android.view.Surface;
import java.util.Objects;
import java.util.concurrent.Executor;
import p020b0.InterfaceC1722l;
import p020b0.InterfaceC1725o;
import p354x.C3236g0;

/* JADX INFO: compiled from: VideoEncoderSession.java */
/* JADX INFO: loaded from: classes.dex */
final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f8999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1725o f9000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC1722l f9001d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f9002e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p354x.J0 f9003f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Executor f9004g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1722l.c.a f9005h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f9006i = b.NOT_INITIALIZED;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.common.util.concurrent.q<Void> f9007j = F.n.n(new IllegalStateException("Cannot close the encoder before configuring."));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f9008k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.common.util.concurrent.q<InterfaceC1722l> f9009l = F.n.n(new IllegalStateException("Cannot close the encoder before configuring."));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<InterfaceC1722l> f9010m = null;

    /* JADX INFO: compiled from: VideoEncoderSession.java */
    private enum b {
        NOT_INITIALIZED,
        INITIALIZING,
        PENDING_RELEASE,
        READY,
        RELEASED
    }

    H0(InterfaceC1725o interfaceC1725o, Executor executor, Executor executor2) {
        this.f8998a = executor2;
        this.f8999b = executor;
        this.f9000c = interfaceC1725o;
    }

    private void h() {
        int iOrdinal = this.f9006i.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            x();
            return;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            C3236g0.a("VideoEncoderSession", "closeInternal in " + this.f9006i + " state");
            this.f9006i = b.PENDING_RELEASE;
            return;
        }
        if (iOrdinal == 4) {
            C3236g0.a("VideoEncoderSession", "closeInternal in RELEASED state, No-op");
            return;
        }
        throw new IllegalStateException("State " + this.f9006i + " is not handled");
    }

    private void j(final p354x.J0 j10, j1 j1Var, W.i iVar, AbstractC1124s abstractC1124s, final androidx.concurrent.futures.c.a<InterfaceC1722l> aVar) {
        p354x.C cN = j10.n();
        try {
            InterfaceC1722l interfaceC1722lA = this.f9000c.a(this.f8998a, p003a0.k.c(p003a0.k.d(abstractC1124s, cN, iVar), j1Var, abstractC1124s.d(), j10.p(), cN, j10.o()));
            this.f9001d = interfaceC1722lA;
            InterfaceC1722l.b bVarC = interfaceC1722lA.c();
            if (bVarC instanceof InterfaceC1722l.c) {
                ((InterfaceC1722l.c) bVarC).d(this.f8999b, new InterfaceC1722l.c.a() { // from class: U.E0
                    @Override // p020b0.InterfaceC1722l.c.a
                    public final void a(Surface surface) {
                        this.f8987a.s(aVar, j10, surface);
                    }
                });
            } else {
                aVar.f(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
            }
        } catch (p020b0.k0 e10) {
            C3236g0.d("VideoEncoderSession", "Unable to initialize video encoder.", e10);
            aVar.f(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(androidx.concurrent.futures.c.a aVar) {
        this.f9008k = aVar;
        return "ReleasedFuture " + this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(androidx.concurrent.futures.c.a aVar) {
        this.f9010m = aVar;
        return "ReadyToReleaseFuture " + this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(p354x.J0 j10, j1 j1Var, W.i iVar, AbstractC1124s abstractC1124s, androidx.concurrent.futures.c.a aVar) {
        j(j10, j1Var, iVar, abstractC1124s, aVar);
        return "ConfigureVideoEncoderFuture " + this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Surface surface) {
        this.f9005h.a(surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(androidx.concurrent.futures.c.a aVar, p354x.J0 j10, final Surface surface) {
        Executor executor;
        int iOrdinal = this.f9006i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (j10.t()) {
                    C3236g0.a("VideoEncoderSession", "Not provide surface, " + Objects.toString(j10, "EMPTY") + " is already serviced.");
                    aVar.c(null);
                    h();
                    return;
                }
                this.f9002e = surface;
                C3236g0.a("VideoEncoderSession", "provide surface: " + surface);
                j10.D(surface, this.f8999b, new p340w0.a() { // from class: U.F0
                    @Override // p340w0.a
                    public final void accept(Object obj) {
                        this.f8992a.u((x.J0.g) obj);
                    }
                });
                this.f9006i = b.READY;
                aVar.c(this.f9001d);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    if (this.f9005h != null && (executor = this.f9004g) != null) {
                        executor.execute(new Runnable() { // from class: U.G0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f8995q.r(surface);
                            }
                        });
                    }
                    C3236g0.l("VideoEncoderSession", "Surface is updated in READY state: " + surface);
                    return;
                }
                if (iOrdinal != 4) {
                    throw new IllegalStateException("State " + this.f9006i + " is not handled");
                }
            }
        }
        C3236g0.a("VideoEncoderSession", "Not provide surface in " + this.f9006i);
        aVar.c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.f9008k.c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(x.J0.g gVar) {
        C3236g0.a("VideoEncoderSession", "Surface can be closed: " + gVar.b().hashCode());
        Surface surfaceB = gVar.b();
        if (surfaceB != this.f9002e) {
            surfaceB.release();
            return;
        }
        this.f9002e = null;
        this.f9010m.c(this.f9001d);
        h();
    }

    com.google.common.util.concurrent.q<InterfaceC1722l> i(final p354x.J0 j10, final j1 j1Var, final AbstractC1124s abstractC1124s, final W.i iVar) {
        if (this.f9006i.ordinal() != 0) {
            return F.n.n(new IllegalStateException("configure() shouldn't be called in " + this.f9006i));
        }
        this.f9006i = b.INITIALIZING;
        this.f9003f = j10;
        C3236g0.a("VideoEncoderSession", "Create VideoEncoderSession: " + this);
        this.f9007j = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: U.B0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f8975a.o(aVar);
            }
        });
        this.f9009l = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: U.C0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f8978a.p(aVar);
            }
        });
        com.google.common.util.concurrent.q qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: U.D0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f8980a.q(j10, j1Var, iVar, abstractC1124s, aVar);
            }
        });
        F.n.j(qVarA, new a(), this.f8999b);
        return F.n.B(qVarA);
    }

    Surface k() {
        if (this.f9006i != b.READY) {
            return null;
        }
        return this.f9002e;
    }

    com.google.common.util.concurrent.q<InterfaceC1722l> l() {
        return F.n.B(this.f9009l);
    }

    InterfaceC1722l m() {
        return this.f9001d;
    }

    boolean n(p354x.J0 j10) {
        int iOrdinal = this.f9006i.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    return false;
                }
                throw new IllegalStateException("State " + this.f9006i + " is not handled");
            }
        }
        return this.f9003f == j10;
    }

    public String toString() {
        return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString(this.f9003f, "SURFACE_REQUEST_NOT_CONFIGURED");
    }

    void v(Executor executor, InterfaceC1722l.c.a aVar) {
        this.f9004g = executor;
        this.f9005h = aVar;
    }

    com.google.common.util.concurrent.q<Void> w() {
        h();
        return F.n.B(this.f9007j);
    }

    void x() {
        int iOrdinal = this.f9006i.ordinal();
        if (iOrdinal == 0) {
            this.f9006i = b.RELEASED;
            return;
        }
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new IllegalStateException("State " + this.f9006i + " is not handled");
            }
            C3236g0.a("VideoEncoderSession", "terminateNow in " + this.f9006i + ", No-op");
            return;
        }
        this.f9006i = b.RELEASED;
        this.f9010m.c(this.f9001d);
        this.f9003f = null;
        if (this.f9001d == null) {
            C3236g0.l("VideoEncoderSession", "There's no VideoEncoder to release! Finish release completer.");
            this.f9008k.c(null);
            return;
        }
        C3236g0.a("VideoEncoderSession", "VideoEncoder is releasing: " + this.f9001d);
        this.f9001d.release();
        this.f9001d.f().d(new Runnable() { // from class: U.A0
            @Override // java.lang.Runnable
            public final void run() {
                this.f8974q.t();
            }
        }, this.f8999b);
        this.f9001d = null;
    }

    /* JADX INFO: compiled from: VideoEncoderSession.java */
    class a implements F.c<InterfaceC1722l> {
        a() {
        }

        @Override // F.c
        public void a(Throwable th) {
            C3236g0.m("VideoEncoderSession", "VideoEncoder configuration failed.", th);
            H0.this.x();
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC1722l interfaceC1722l) {
        }
    }
}
