package G9;

import M7.C0860j;
import java.io.Closeable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class K implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ o f3345q;

    /* synthetic */ K(o oVar, J j10) {
        this.f3345q = oVar;
        C0860j.o(((Thread) oVar.f3406d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3345q.f3406d.set(null);
        this.f3345q.e();
    }
}
