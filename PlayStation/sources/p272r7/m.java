package p272r7;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
class m implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f45683q;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Runnable f45684q;

        a(Runnable runnable) {
            this.f45684q = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f45684q.run();
            } catch (Exception e10) {
                p332v7.a.c("Executor", "Background execution failure.", e10);
            }
        }
    }

    m(Executor executor) {
        this.f45683q = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f45683q.execute(new a(runnable));
    }
}
