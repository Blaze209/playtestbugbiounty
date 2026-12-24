package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleCloseImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class s extends e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f15178w;

    s(n nVar) {
        super(nVar);
        this.f15178w = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        if (this.f15178w.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
