package S2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Task.java */
/* JADX INFO: loaded from: classes.dex */
public class f<TResult> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ExecutorService f7890i = S2.b.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f7891j = S2.b.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Executor f7892k = S2.a.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static f<?> f7893l = new f<>((Object) null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static f<Boolean> f7894m = new f<>(Boolean.TRUE);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static f<Boolean> f7895n = new f<>(Boolean.FALSE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static f<?> f7896o = new f<>(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TResult f7900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f7901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f7903g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7897a = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<S2.d<TResult, Void>> f7904h = new ArrayList();

    /* JADX INFO: compiled from: Task.java */
    class a implements S2.d<TResult, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f7905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S2.d f7906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f7907c;

        a(g gVar, S2.d dVar, Executor executor, S2.c cVar) {
            this.f7905a = gVar;
            this.f7906b = dVar;
            this.f7907c = executor;
        }

        @Override // S2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(f<TResult> fVar) {
            f.d(this.f7905a, this.f7906b, fVar, this.f7907c, null);
            return null;
        }
    }

    /* JADX INFO: compiled from: Task.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g f7909q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ S2.d f7910u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ f f7911v;

        b(S2.c cVar, g gVar, S2.d dVar, f fVar) {
            this.f7909q = gVar;
            this.f7910u = dVar;
            this.f7911v = fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7909q.d(this.f7910u.a(this.f7911v));
            } catch (CancellationException unused) {
                this.f7909q.b();
            } catch (Exception e10) {
                this.f7909q.c(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    static class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g f7912q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Callable f7913u;

        c(S2.c cVar, g gVar, Callable callable) {
            this.f7912q = gVar;
            this.f7913u = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7912q.d(this.f7913u.call());
            } catch (CancellationException unused) {
                this.f7912q.b();
            } catch (Exception e10) {
                this.f7912q.c(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    public interface d {
    }

    f() {
    }

    public static <TResult> f<TResult> b(Callable<TResult> callable, Executor executor) {
        return c(callable, executor, null);
    }

    public static <TResult> f<TResult> c(Callable<TResult> callable, Executor executor, S2.c cVar) {
        g gVar = new g();
        try {
            executor.execute(new c(cVar, gVar, callable));
        } catch (Exception e10) {
            gVar.c(new e(e10));
        }
        return gVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void d(g<TContinuationResult> gVar, S2.d<TResult, TContinuationResult> dVar, f<TResult> fVar, Executor executor, S2.c cVar) {
        try {
            executor.execute(new b(cVar, gVar, dVar, fVar));
        } catch (Exception e10) {
            gVar.c(new e(e10));
        }
    }

    public static <TResult> f<TResult> g(Exception exc) {
        g gVar = new g();
        gVar.c(exc);
        return gVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> f<TResult> h(TResult tresult) {
        if (tresult == 0) {
            return (f<TResult>) f7893l;
        }
        if (tresult instanceof Boolean) {
            return ((Boolean) tresult).booleanValue() ? (f<TResult>) f7894m : (f<TResult>) f7895n;
        }
        g gVar = new g();
        gVar.d(tresult);
        return gVar.a();
    }

    public static d k() {
        return null;
    }

    private void o() {
        synchronized (this.f7897a) {
            Iterator<S2.d<TResult, Void>> it = this.f7904h.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f7904h = null;
        }
    }

    public <TContinuationResult> f<TContinuationResult> e(S2.d<TResult, TContinuationResult> dVar) {
        return f(dVar, f7891j, null);
    }

    public <TContinuationResult> f<TContinuationResult> f(S2.d<TResult, TContinuationResult> dVar, Executor executor, S2.c cVar) {
        boolean zM;
        g gVar = new g();
        synchronized (this.f7897a) {
            try {
                zM = m();
                if (!zM) {
                    this.f7904h.add(new a(gVar, dVar, executor, cVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM) {
            d(gVar, dVar, this, executor, cVar);
        }
        return gVar.a();
    }

    public Exception i() {
        Exception exc;
        synchronized (this.f7897a) {
            try {
                if (this.f7901e != null) {
                    this.f7902f = true;
                }
                exc = this.f7901e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public TResult j() {
        TResult tresult;
        synchronized (this.f7897a) {
            tresult = this.f7900d;
        }
        return tresult;
    }

    public boolean l() {
        boolean z10;
        synchronized (this.f7897a) {
            z10 = this.f7899c;
        }
        return z10;
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f7897a) {
            z10 = this.f7898b;
        }
        return z10;
    }

    public boolean n() {
        boolean z10;
        synchronized (this.f7897a) {
            z10 = i() != null;
        }
        return z10;
    }

    boolean p() {
        synchronized (this.f7897a) {
            try {
                if (this.f7898b) {
                    return false;
                }
                this.f7898b = true;
                this.f7899c = true;
                this.f7897a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(Exception exc) {
        synchronized (this.f7897a) {
            try {
                if (this.f7898b) {
                    return false;
                }
                this.f7898b = true;
                this.f7901e = exc;
                this.f7902f = false;
                this.f7897a.notifyAll();
                o();
                if (!this.f7902f) {
                    k();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean r(TResult tresult) {
        synchronized (this.f7897a) {
            try {
                if (this.f7898b) {
                    return false;
                }
                this.f7898b = true;
                this.f7900d = tresult;
                this.f7897a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private f(TResult tresult) {
        r(tresult);
    }

    private f(boolean z10) {
        if (z10) {
            p();
        } else {
            r(null);
        }
    }
}
