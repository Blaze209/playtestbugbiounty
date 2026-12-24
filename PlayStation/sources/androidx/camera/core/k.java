package androidx.camera.core;

import A.InterfaceC0645v0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
final class k extends i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Executor f15143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f15144u = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    n f15145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f15146w;

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    static class b extends e {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final WeakReference<k> f15149w;

        b(n nVar, k kVar) {
            super(nVar);
            this.f15149w = new WeakReference<>(kVar);
            b(new e.a() { // from class: androidx.camera.core.l
                @Override // androidx.camera.core.e.a
                public final void c(n nVar2) {
                    this.f15150a.D(nVar2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void D(n nVar) {
            final k kVar = this.f15149w.get();
            if (kVar != null) {
                kVar.f15143t.execute(new Runnable() { // from class: androidx.camera.core.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        kVar.z();
                    }
                });
            }
        }
    }

    k(Executor executor) {
        this.f15143t = executor;
    }

    @Override // androidx.camera.core.i
    n d(InterfaceC0645v0 interfaceC0645v0) {
        return interfaceC0645v0.b();
    }

    @Override // androidx.camera.core.i
    void g() {
        synchronized (this.f15144u) {
            try {
                n nVar = this.f15145v;
                if (nVar != null) {
                    nVar.close();
                    this.f15145v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.i
    void o(n nVar) {
        synchronized (this.f15144u) {
            try {
                if (!this.f15132s) {
                    nVar.close();
                    return;
                }
                if (this.f15146w == null) {
                    b bVar = new b(nVar, this);
                    this.f15146w = bVar;
                    F.n.j(e(bVar), new a(bVar), E.c.b());
                } else {
                    if (nVar.l().b() <= this.f15146w.l().b()) {
                        nVar.close();
                    } else {
                        n nVar2 = this.f15145v;
                        if (nVar2 != null) {
                            nVar2.close();
                        }
                        this.f15145v = nVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        synchronized (this.f15144u) {
            try {
                this.f15146w = null;
                n nVar = this.f15145v;
                if (nVar != null) {
                    this.f15145v = null;
                    o(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    class a implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f15147a;

        a(b bVar) {
            this.f15147a = bVar;
        }

        @Override // F.c
        public void a(Throwable th) {
            this.f15147a.close();
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
