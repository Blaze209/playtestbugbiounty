package p384z;

import D.s;
import android.graphics.Bitmap;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.Objects;
import p340w0.f;
import p354x.X;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class Y implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f50261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.a f50262b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Void> f50265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.a<Void> f50266f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q<Void> f50269i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f50267g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f50268h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q<Void> f50263c = c.a(new c.InterfaceC0194c() { // from class: z.W
        @Override // androidx.concurrent.futures.c.InterfaceC0194c
        public final Object a(c.a aVar) {
            return this.f50259a.q(aVar);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q<Void> f50264d = c.a(new c.InterfaceC0194c() { // from class: z.X
        @Override // androidx.concurrent.futures.c.InterfaceC0194c
        public final Object a(c.a aVar) {
            return this.f50260a.r(aVar);
        }
    });

    Y(l0 l0Var, l0.a aVar) {
        this.f50261a = l0Var;
        this.f50262b = aVar;
    }

    private void k(p354x.Y y10) {
        s.b();
        this.f50267g = true;
        q<Void> qVar = this.f50269i;
        Objects.requireNonNull(qVar);
        qVar.cancel(true);
        this.f50265e.f(y10);
        this.f50266f.c(null);
    }

    private void n() {
        f.j(this.f50263c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(c.a aVar) {
        this.f50265e = aVar;
        return "CaptureCompleteFuture";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(c.a aVar) {
        this.f50266f = aVar;
        return "RequestCompleteFuture";
    }

    private void s() {
        if (!this.f50261a.t() || this.f50261a.s()) {
            if (!this.f50261a.t()) {
                f.j(!this.f50264d.isDone(), "The callback can only complete once.");
            }
            this.f50266f.c(null);
        }
    }

    private void t(p354x.Y y10) {
        s.b();
        this.f50261a.C(y10);
    }

    @Override // p384z.a0
    public void a(Bitmap bitmap) {
        s.b();
        if (this.f50267g) {
            return;
        }
        this.f50261a.D(bitmap);
    }

    @Override // p384z.a0
    public void b() {
        s.b();
        if (this.f50267g || this.f50268h) {
            return;
        }
        this.f50268h = true;
        this.f50261a.j();
        X.f fVarL = this.f50261a.l();
        if (fVarL != null) {
            fVarL.b();
        }
    }

    @Override // p384z.a0
    public boolean c() {
        return this.f50267g;
    }

    @Override // p384z.a0
    public void d(p354x.Y y10) {
        s.b();
        if (this.f50267g) {
            return;
        }
        boolean zF = this.f50261a.f();
        if (!zF) {
            t(y10);
        }
        s();
        this.f50265e.f(y10);
        if (zF) {
            this.f50262b.f(this.f50261a);
        }
    }

    @Override // p384z.a0
    public void e(p354x.Y y10) {
        s.b();
        if (this.f50267g) {
            return;
        }
        n();
        s();
        t(y10);
    }

    @Override // p384z.a0
    public void f() {
        s.b();
        if (this.f50267g) {
            return;
        }
        if (!this.f50268h) {
            b();
        }
        this.f50265e.c(null);
    }

    @Override // p384z.a0
    public void g(X.h hVar) {
        s.b();
        if (this.f50267g) {
            return;
        }
        n();
        s();
        this.f50261a.F(hVar);
    }

    @Override // p384z.a0
    public void h(n nVar) {
        s.b();
        if (this.f50267g) {
            nVar.close();
            return;
        }
        n();
        s();
        this.f50261a.E(nVar);
    }

    void l(p354x.Y y10) {
        s.b();
        if (this.f50264d.isDone()) {
            return;
        }
        k(y10);
        t(y10);
    }

    void m() {
        s.b();
        if (this.f50264d.isDone()) {
            return;
        }
        k(new p354x.Y(3, "The request is aborted silently and retried.", null));
        this.f50262b.f(this.f50261a);
    }

    q<Void> o() {
        s.b();
        return this.f50263c;
    }

    @Override // p384z.a0
    public void onCaptureProcessProgressed(int i10) {
        s.b();
        if (this.f50267g) {
            return;
        }
        this.f50261a.B(i10);
    }

    q<Void> p() {
        s.b();
        return this.f50264d;
    }

    public void u(q<Void> qVar) {
        s.b();
        f.j(this.f50269i == null, "CaptureRequestFuture can only be set once.");
        this.f50269i = qVar;
    }
}
