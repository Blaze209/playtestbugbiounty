package L;

import java.util.Objects;
import java.util.concurrent.Executor;
import p354x.AbstractC3243k;
import p354x.J0;
import p354x.y0;
import p354x.z0;

/* JADX INFO: compiled from: SurfaceProcessorWithExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class Z implements S {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z0 f5292q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Executor f5293u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p340w0.a<Throwable> f5294v;

    public Z(AbstractC3243k abstractC3243k) {
        z0 z0VarF = abstractC3243k.f();
        Objects.requireNonNull(z0VarF);
        this.f5292q = z0VarF;
        this.f5293u = abstractC3243k.c();
        this.f5294v = abstractC3243k.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(J0 j10) {
        this.f5292q.b(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(y0 y0Var) {
        this.f5292q.a(y0Var);
    }

    @Override // p354x.z0
    public void a(final y0 y0Var) {
        this.f5293u.execute(new Runnable() { // from class: L.Y
            @Override // java.lang.Runnable
            public final void run() {
                this.f5290q.g(y0Var);
            }
        });
    }

    @Override // p354x.z0
    public void b(final J0 j10) {
        this.f5293u.execute(new Runnable() { // from class: L.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f5288q.f(j10);
            }
        });
    }

    @Override // L.S
    public com.google.common.util.concurrent.q<Void> c(int i10, int i11) {
        return F.n.n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // L.S
    public void release() {
    }
}
