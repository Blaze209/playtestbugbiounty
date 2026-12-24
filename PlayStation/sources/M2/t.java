package M2;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutorImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements N2.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Executor f5850u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f5851v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayDeque<a> f5849q = new ArrayDeque<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Object f5852w = new Object();

    /* JADX INFO: compiled from: SerialExecutorImpl.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final t f5853q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final Runnable f5854u;

        a(t tVar, Runnable runnable) {
            this.f5853q = tVar;
            this.f5854u = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5854u.run();
                synchronized (this.f5853q.f5852w) {
                    this.f5853q.a();
                }
            } catch (Throwable th) {
                synchronized (this.f5853q.f5852w) {
                    this.f5853q.a();
                    throw th;
                }
            }
        }
    }

    public t(Executor executor) {
        this.f5850u = executor;
    }

    @Override // N2.a
    public boolean B0() {
        boolean z10;
        synchronized (this.f5852w) {
            z10 = !this.f5849q.isEmpty();
        }
        return z10;
    }

    void a() {
        a aVarPoll = this.f5849q.poll();
        this.f5851v = aVarPoll;
        if (aVarPoll != null) {
            this.f5850u.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f5852w) {
            try {
                this.f5849q.add(new a(this, runnable));
                if (this.f5851v == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
