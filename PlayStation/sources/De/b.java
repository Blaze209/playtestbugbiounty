package De;

import java.util.logging.Level;

/* JADX INFO: compiled from: BackgroundPoster.java */
/* JADX INFO: loaded from: classes3.dex */
final class b implements Runnable, l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f1675q = new k();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c f1676u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f1677v;

    b(c cVar) {
        this.f1676u = cVar;
    }

    @Override // De.l
    public void a(q qVar, Object obj) {
        j jVarA = j.a(qVar, obj);
        synchronized (this) {
            try {
                this.f1675q.a(jVarA);
                if (!this.f1677v) {
                    this.f1677v = true;
                    this.f1676u.d().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    j jVarC = this.f1675q.c(1000);
                    if (jVarC == null) {
                        synchronized (this) {
                            jVarC = this.f1675q.b();
                            if (jVarC == null) {
                                this.f1677v = false;
                                this.f1677v = false;
                                return;
                            }
                        }
                    }
                    this.f1676u.g(jVarC);
                } catch (InterruptedException e10) {
                    this.f1676u.e().b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.f1677v = false;
                    return;
                }
            } catch (Throwable th) {
                this.f1677v = false;
                throw th;
            }
        }
    }
}
