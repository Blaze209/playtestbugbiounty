package E;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile d f1761q;

    d() {
    }

    static Executor a() {
        if (f1761q != null) {
            return f1761q;
        }
        synchronized (d.class) {
            try {
                if (f1761q == null) {
                    f1761q = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1761q;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
