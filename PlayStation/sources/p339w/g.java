package p339w;

import A.Z;
import F.n;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.concurrent.Executor;
import p234p.a;
import p249q.C3123v;
import p354x.InterfaceC3241j;

/* JADX INFO: compiled from: Camera2CameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3123v f47930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f47931d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    c.a<Void> f47934g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f47928a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47929b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f47932e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.C0479a f47933f = new a.C0479a();

    public g(C3123v c3123v, Executor executor) {
        this.f47930c = c3123v;
        this.f47931d = executor;
    }

    private void h(k kVar) {
        synchronized (this.f47932e) {
            this.f47933f.d(kVar);
        }
    }

    private void k() {
        synchronized (this.f47932e) {
            this.f47933f = new a.C0479a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        c.a<Void> aVar = this.f47934g;
        if (aVar != null) {
            aVar.c(null);
            this.f47934g = null;
        }
    }

    private void m(Exception exc) {
        c.a<Void> aVar = this.f47934g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.f(exc);
            this.f47934g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(final c.a aVar) {
        this.f47931d.execute(new Runnable() { // from class: w.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f47926q.o(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(final c.a aVar) {
        this.f47931d.execute(new Runnable() { // from class: w.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f47923q.q(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void s(boolean z10) {
        if (this.f47928a == z10) {
            return;
        }
        this.f47928a = z10;
        if (!z10) {
            m(new InterfaceC3241j.a("The camera control has became inactive."));
        } else if (this.f47929b) {
            w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void q(c.a<Void> aVar) {
        this.f47929b = true;
        m(new InterfaceC3241j.a("Camera2CameraControl was updated with new options."));
        this.f47934g = aVar;
        if (this.f47928a) {
            w();
        }
    }

    private void w() {
        this.f47930c.t0().d(new Runnable() { // from class: w.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f47925q.l();
            }
        }, this.f47931d);
        this.f47929b = false;
    }

    public q<Void> g(k kVar) {
        h(kVar);
        return n.B(c.a(new c.InterfaceC0194c() { // from class: w.a
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f47919a.p(aVar);
            }
        }));
    }

    public void i(a.C0479a c0479a) {
        synchronized (this.f47932e) {
            c0479a.e(this.f47933f.b(), Z.c.ALWAYS_OVERRIDE);
        }
    }

    public q<Void> j() {
        k();
        return n.B(c.a(new c.InterfaceC0194c() { // from class: w.c
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f47922a.r(aVar);
            }
        }));
    }

    public a n() {
        a aVarA;
        synchronized (this.f47932e) {
            aVarA = this.f47933f.a();
        }
        return aVarA;
    }

    public void t(final boolean z10) {
        this.f47931d.execute(new Runnable() { // from class: w.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f47920q.s(z10);
            }
        });
    }
}
