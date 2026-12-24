package androidx.camera.core;

import A.InterfaceC0645v0;

/* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends i {
    j() {
    }

    @Override // androidx.camera.core.i
    n d(InterfaceC0645v0 interfaceC0645v0) {
        return interfaceC0645v0.h();
    }

    @Override // androidx.camera.core.i
    void o(n nVar) {
        F.n.j(e(nVar), new a(nVar), E.c.b());
    }

    @Override // androidx.camera.core.i
    void g() {
    }

    /* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
    class a implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f15141a;

        a(n nVar) {
            this.f15141a = nVar;
        }

        @Override // F.c
        public void a(Throwable th) {
            this.f15141a.close();
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
