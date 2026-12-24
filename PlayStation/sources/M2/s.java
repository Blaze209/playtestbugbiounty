package M2;

import androidx.work.impl.E;

/* JADX INFO: compiled from: PruneWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final E f5847q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.work.impl.o f5848u = new androidx.work.impl.o();

    public s(E e10) {
        this.f5847q = e10;
    }

    public G2.l a() {
        return this.f5848u;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f5847q.v().J().b();
            this.f5848u.a(G2.l.f2953a);
        } catch (Throwable th) {
            this.f5848u.a(new G2.l.b.a(th));
        }
    }
}
