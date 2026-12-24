package C6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Task.java */
/* JADX INFO: loaded from: classes2.dex */
public class d<TResult> implements p166k6.a<TResult> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Executor f1304i = C6.c.IMMEDIATE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Executor f1305j = C6.c.UI_THREAD;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static d<?> f1306k = new d<>((Object) null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static d<Boolean> f1307l = new d<>(Boolean.TRUE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static d<Boolean> f1308m = new d<>(Boolean.FALSE);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static d<?> f1309n = new d<>(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TResult f1313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f1314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C6.f f1316g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1310a = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<C6.a<TResult, Void>> f1317h = new ArrayList();

    /* JADX INFO: compiled from: Task.java */
    class a implements C6.a<TResult, d<Void>> {
        a() {
        }

        @Override // C6.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d<Void> a(d<TResult> dVar) {
            if (dVar.p()) {
                return d.d();
            }
            return dVar.r() ? d.k(dVar.m()) : d.l(null);
        }
    }

    /* JADX INFO: compiled from: Task.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C6.e f1319q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Callable f1320u;

        b(C6.e eVar, Callable callable) {
            this.f1319q = eVar;
            this.f1320u = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1319q.d(this.f1320u.call());
            } catch (CancellationException unused) {
                this.f1319q.b();
            } catch (Exception e10) {
                this.f1319q.c(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    class c implements C6.a<TResult, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C6.e f1321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C6.a f1322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f1323c;

        c(C6.e eVar, C6.a aVar, Executor executor) {
            this.f1321a = eVar;
            this.f1322b = aVar;
            this.f1323c = executor;
        }

        @Override // C6.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(d<TResult> dVar) {
            d.f(this.f1321a, this.f1322b, dVar, this.f1323c);
            return null;
        }
    }

    /* JADX INFO: renamed from: C6.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Task.java */
    class C0020d implements C6.a<TResult, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C6.e f1325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C6.a f1326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f1327c;

        C0020d(C6.e eVar, C6.a aVar, Executor executor) {
            this.f1325a = eVar;
            this.f1326b = aVar;
            this.f1327c = executor;
        }

        @Override // C6.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(d<TResult> dVar) {
            d.e(this.f1325a, this.f1326b, dVar, this.f1327c);
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [TContinuationResult] */
    /* JADX INFO: compiled from: Task.java */
    class e<TContinuationResult> implements C6.a<TResult, d<TContinuationResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C6.a f1329a;

        e(C6.a aVar) {
            this.f1329a = aVar;
        }

        @Override // C6.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d<TContinuationResult> a(d<TResult> dVar) {
            if (dVar.r()) {
                return d.k(dVar.m());
            }
            return dVar.p() ? d.d() : dVar.g(this.f1329a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [TContinuationResult] */
    /* JADX INFO: compiled from: Task.java */
    class f<TContinuationResult> implements C6.a<TResult, d<TContinuationResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C6.a f1331a;

        f(C6.a aVar) {
            this.f1331a = aVar;
        }

        @Override // C6.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d<TContinuationResult> a(d<TResult> dVar) {
            if (dVar.r()) {
                return d.k(dVar.m());
            }
            return dVar.p() ? d.d() : dVar.i(this.f1331a);
        }
    }

    /* JADX INFO: compiled from: Task.java */
    class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C6.a f1333q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f1334u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C6.e f1335v;

        g(C6.a aVar, d dVar, C6.e eVar) {
            this.f1333q = aVar;
            this.f1334u = dVar;
            this.f1335v = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1335v.d(this.f1333q.a(this.f1334u));
            } catch (CancellationException unused) {
                this.f1335v.b();
            } catch (Exception e10) {
                this.f1335v.c(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    class h implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C6.a f1336q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f1337u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C6.e f1338v;

        /* JADX INFO: Add missing generic type declarations: [TContinuationResult] */
        /* JADX INFO: compiled from: Task.java */
        class a<TContinuationResult> implements C6.a<TContinuationResult, Void> {
            a() {
            }

            @Override // C6.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(d<TContinuationResult> dVar) {
                if (dVar.p()) {
                    h.this.f1338v.b();
                    return null;
                }
                if (dVar.r()) {
                    h.this.f1338v.c(dVar.m());
                    return null;
                }
                h.this.f1338v.d(dVar.n());
                return null;
            }
        }

        h(C6.a aVar, d dVar, C6.e eVar) {
            this.f1336q = aVar;
            this.f1337u = dVar;
            this.f1338v = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d dVar = (d) this.f1336q.a(this.f1337u);
                if (dVar == null) {
                    this.f1338v.d(null);
                } else {
                    dVar.g(new a());
                }
            } catch (CancellationException unused) {
                this.f1338v.b();
            } catch (Exception e10) {
                this.f1338v.c(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Task.java */
    public interface i {
    }

    d() {
    }

    public static <TResult> d<TResult> c(Callable<TResult> callable, Executor executor) {
        C6.e eVar = new C6.e();
        try {
            executor.execute(new b(eVar, callable));
        } catch (Exception e10) {
            eVar.c(new C6.b(e10));
        }
        return eVar.a();
    }

    public static <TResult> d<TResult> d() {
        return (d<TResult>) f1309n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void e(C6.e<TContinuationResult> eVar, C6.a<TResult, d<TContinuationResult>> aVar, d<TResult> dVar, Executor executor) {
        try {
            executor.execute(new h(aVar, dVar, eVar));
        } catch (Exception e10) {
            eVar.c(new C6.b(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void f(C6.e<TContinuationResult> eVar, C6.a<TResult, TContinuationResult> aVar, d<TResult> dVar, Executor executor) {
        try {
            executor.execute(new g(aVar, dVar, eVar));
        } catch (Exception e10) {
            eVar.c(new C6.b(e10));
        }
    }

    public static <TResult> d<TResult> k(Exception exc) {
        C6.e eVar = new C6.e();
        eVar.c(exc);
        return eVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> d<TResult> l(TResult tresult) {
        if (tresult == 0) {
            return (d<TResult>) f1306k;
        }
        if (tresult instanceof Boolean) {
            return ((Boolean) tresult).booleanValue() ? (d<TResult>) f1307l : (d<TResult>) f1308m;
        }
        C6.e eVar = new C6.e();
        eVar.d(tresult);
        return eVar.a();
    }

    public static i o() {
        return null;
    }

    private void v() {
        synchronized (this.f1310a) {
            Iterator<C6.a<TResult, Void>> it = this.f1317h.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f1317h = null;
        }
    }

    public <TContinuationResult> d<TContinuationResult> g(C6.a<TResult, TContinuationResult> aVar) {
        return h(aVar, f1304i);
    }

    public <TContinuationResult> d<TContinuationResult> h(C6.a<TResult, TContinuationResult> aVar, Executor executor) {
        boolean zQ;
        C6.e eVar = new C6.e();
        synchronized (this.f1310a) {
            try {
                zQ = q();
                if (!zQ) {
                    this.f1317h.add(new c(eVar, aVar, executor));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zQ) {
            f(eVar, aVar, this, executor);
        }
        return eVar.a();
    }

    public <TContinuationResult> d<TContinuationResult> i(C6.a<TResult, d<TContinuationResult>> aVar) {
        return j(aVar, f1304i);
    }

    public <TContinuationResult> d<TContinuationResult> j(C6.a<TResult, d<TContinuationResult>> aVar, Executor executor) {
        boolean zQ;
        C6.e eVar = new C6.e();
        synchronized (this.f1310a) {
            try {
                zQ = q();
                if (!zQ) {
                    this.f1317h.add(new C0020d(eVar, aVar, executor));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zQ) {
            e(eVar, aVar, this, executor);
        }
        return eVar.a();
    }

    public Exception m() {
        Exception exc;
        synchronized (this.f1310a) {
            try {
                if (this.f1314e != null) {
                    this.f1315f = true;
                }
                exc = this.f1314e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public TResult n() {
        TResult tresult;
        synchronized (this.f1310a) {
            tresult = this.f1313d;
        }
        return tresult;
    }

    public boolean p() {
        boolean z10;
        synchronized (this.f1310a) {
            z10 = this.f1312c;
        }
        return z10;
    }

    public boolean q() {
        boolean z10;
        synchronized (this.f1310a) {
            z10 = this.f1311b;
        }
        return z10;
    }

    public boolean r() {
        boolean z10;
        synchronized (this.f1310a) {
            z10 = m() != null;
        }
        return z10;
    }

    public d<Void> s() {
        return i(new a());
    }

    public <TContinuationResult> d<TContinuationResult> t(C6.a<TResult, TContinuationResult> aVar, Executor executor) {
        return j(new e(aVar), executor);
    }

    public <TContinuationResult> d<TContinuationResult> u(C6.a<TResult, d<TContinuationResult>> aVar, Executor executor) {
        return j(new f(aVar), executor);
    }

    boolean w() {
        synchronized (this.f1310a) {
            try {
                if (this.f1311b) {
                    return false;
                }
                this.f1311b = true;
                this.f1312c = true;
                this.f1310a.notifyAll();
                v();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean x(Exception exc) {
        synchronized (this.f1310a) {
            try {
                if (this.f1311b) {
                    return false;
                }
                this.f1311b = true;
                this.f1314e = exc;
                this.f1315f = false;
                this.f1310a.notifyAll();
                v();
                if (!this.f1315f) {
                    o();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean y(TResult tresult) {
        synchronized (this.f1310a) {
            try {
                if (this.f1311b) {
                    return false;
                }
                this.f1311b = true;
                this.f1313d = tresult;
                this.f1310a.notifyAll();
                v();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private d(TResult tresult) {
        y(tresult);
    }

    private d(boolean z10) {
        if (z10) {
            w();
        } else {
            y(null);
        }
    }
}
