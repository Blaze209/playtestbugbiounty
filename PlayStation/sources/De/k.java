package De;

/* JADX INFO: compiled from: PendingPostQueue.java */
/* JADX INFO: loaded from: classes3.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f1730b;

    k() {
    }

    synchronized void a(j jVar) {
        try {
            if (jVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            j jVar2 = this.f1730b;
            if (jVar2 != null) {
                jVar2.f1728c = jVar;
                this.f1730b = jVar;
            } else {
                if (this.f1729a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f1730b = jVar;
                this.f1729a = jVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized j b() {
        j jVar;
        jVar = this.f1729a;
        if (jVar != null) {
            j jVar2 = jVar.f1728c;
            this.f1729a = jVar2;
            if (jVar2 == null) {
                this.f1730b = null;
            }
        }
        return jVar;
    }

    synchronized j c(int i10) {
        try {
            if (this.f1729a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
