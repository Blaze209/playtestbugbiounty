package Z3;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f12487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<X3.f, c> f12488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<p<?>> f12489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p.a f12490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f12491f;

    /* JADX INFO: renamed from: Z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0171a implements ThreadFactory {

        /* JADX INFO: renamed from: Z3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0172a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Runnable f12492q;

            RunnableC0172a(Runnable runnable) {
                this.f12492q = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f12492q.run();
            }
        }

        ThreadFactoryC0171a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0172a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    static final class c extends WeakReference<p<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final X3.f f12495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f12496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v<?> f12497c;

        c(X3.f fVar, p<?> pVar, ReferenceQueue<? super p<?>> referenceQueue, boolean z10) {
            super(pVar, referenceQueue);
            this.f12495a = (X3.f) p284s4.j.d(fVar);
            this.f12497c = (pVar.e() && z10) ? (v) p284s4.j.d(pVar.d()) : null;
            this.f12496b = pVar.e();
        }

        void a() {
            this.f12497c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0171a()));
    }

    synchronized void a(X3.f fVar, p<?> pVar) {
        c cVarPut = this.f12488c.put(fVar, new c(fVar, pVar, this.f12489d, this.f12486a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f12491f) {
            try {
                c((c) this.f12489d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        v<?> vVar;
        synchronized (this) {
            this.f12488c.remove(cVar.f12495a);
            if (cVar.f12496b && (vVar = cVar.f12497c) != null) {
                this.f12490e.a(cVar.f12495a, new p<>(vVar, true, false, cVar.f12495a, this.f12490e));
            }
        }
    }

    synchronized void d(X3.f fVar) {
        c cVarRemove = this.f12488c.remove(fVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized p<?> e(X3.f fVar) {
        c cVar = this.f12488c.get(fVar);
        if (cVar == null) {
            return null;
        }
        p<?> pVar = cVar.get();
        if (pVar == null) {
            c(cVar);
        }
        return pVar;
    }

    void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f12490e = aVar;
            }
        }
    }

    void g() {
        this.f12491f = true;
        Executor executor = this.f12487b;
        if (executor instanceof ExecutorService) {
            p284s4.e.c((ExecutorService) executor);
        }
    }

    a(boolean z10, Executor executor) {
        this.f12488c = new HashMap();
        this.f12489d = new ReferenceQueue<>();
        this.f12486a = z10;
        this.f12487b = executor;
        executor.execute(new b());
    }
}
