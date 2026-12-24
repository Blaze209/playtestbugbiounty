package com.facebook.datasource;

import L4.k;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements com.facebook.datasource.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f23473a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f23476d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f23477e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f23478f = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23475c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f23474b = d.IN_PROGRESS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConcurrentLinkedQueue<Pair<e<T>, Executor>> f23479g = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: com.facebook.datasource.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractDataSource.java */
    class RunnableC0293a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f23480q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ e f23481u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f23482v;

        RunnableC0293a(boolean z10, e eVar, boolean z11) {
            this.f23480q = z10;
            this.f23481u = eVar;
            this.f23482v = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f23480q) {
                this.f23481u.onFailure(a.this);
            } else if (this.f23482v) {
                this.f23481u.onCancellation(a.this);
            } else {
                this.f23481u.onNewResult(a.this);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractDataSource.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f23484q;

        b(e eVar) {
            this.f23484q = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23484q.onProgressUpdate(a.this);
        }
    }

    /* JADX INFO: compiled from: AbstractDataSource.java */
    public interface c {
    }

    /* JADX INFO: compiled from: AbstractDataSource.java */
    private enum d {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    protected a() {
    }

    public static c h() {
        return null;
    }

    private void l() {
        boolean zI = i();
        boolean zV = v();
        for (Pair<e<T>, Executor> pair : this.f23479g) {
            k((e) pair.first, (Executor) pair.second, zI, zV);
        }
    }

    private synchronized boolean q(Throwable th, Map<String, Object> map) {
        if (!this.f23475c && this.f23474b == d.IN_PROGRESS) {
            this.f23474b = d.FAILURE;
            this.f23477e = th;
            this.f23473a = map;
            return true;
        }
        return false;
    }

    private synchronized boolean s(float f10) {
        if (!this.f23475c && this.f23474b == d.IN_PROGRESS) {
            if (f10 < this.f23478f) {
                return false;
            }
            this.f23478f = f10;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0027, code lost:
    
        if (r4 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0029, code lost:
    
        g(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0033, code lost:
    
        if (r4 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0035, code lost:
    
        g(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return false;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean u(T r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3c
            boolean r1 = r3.f23475c     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L32
            com.facebook.datasource.a$d r1 = r3.f23474b     // Catch: java.lang.Throwable -> L18
            com.facebook.datasource.a$d r2 = com.facebook.datasource.a.d.IN_PROGRESS     // Catch: java.lang.Throwable -> L18
            if (r1 == r2) goto Ld
            goto L32
        Ld:
            if (r5 == 0) goto L1a
            com.facebook.datasource.a$d r5 = com.facebook.datasource.a.d.SUCCESS     // Catch: java.lang.Throwable -> L18
            r3.f23474b = r5     // Catch: java.lang.Throwable -> L18
            r5 = 1065353216(0x3f800000, float:1.0)
            r3.f23478f = r5     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r4 = move-exception
            goto L3a
        L1a:
            T r5 = r3.f23476d     // Catch: java.lang.Throwable -> L18
            if (r5 == r4) goto L25
            r3.f23476d = r4     // Catch: java.lang.Throwable -> L22
            r4 = r5
            goto L26
        L22:
            r4 = move-exception
            r0 = r5
            goto L3a
        L25:
            r4 = r0
        L26:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L2c
            r3.g(r4)
        L2c:
            r4 = 1
            return r4
        L2e:
            r5 = move-exception
            r0 = r4
            r4 = r5
            goto L3a
        L32:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L38
            r3.g(r4)
        L38:
            r4 = 0
            return r4
        L3a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            throw r4     // Catch: java.lang.Throwable -> L3c
        L3c:
            r4 = move-exception
            if (r0 == 0) goto L42
            r3.g(r0)
        L42:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.a.u(java.lang.Object, boolean):boolean");
    }

    private synchronized boolean v() {
        return j() && !b();
    }

    @Override // com.facebook.datasource.c
    public synchronized boolean a() {
        return this.f23476d != null;
    }

    @Override // com.facebook.datasource.c
    public synchronized boolean b() {
        return this.f23474b != d.IN_PROGRESS;
    }

    @Override // com.facebook.datasource.c
    public synchronized Throwable c() {
        return this.f23477e;
    }

    @Override // com.facebook.datasource.c
    public boolean close() {
        synchronized (this) {
            try {
                if (this.f23475c) {
                    return false;
                }
                this.f23475c = true;
                T t10 = this.f23476d;
                this.f23476d = null;
                if (t10 != null) {
                    g(t10);
                }
                if (!b()) {
                    l();
                }
                synchronized (this) {
                    this.f23479g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.datasource.c
    public synchronized float d() {
        return this.f23478f;
    }

    @Override // com.facebook.datasource.c
    public boolean e() {
        return false;
    }

    @Override // com.facebook.datasource.c
    public void f(e<T> eVar, Executor executor) {
        k.g(eVar);
        k.g(executor);
        synchronized (this) {
            try {
                if (this.f23475c) {
                    return;
                }
                if (this.f23474b == d.IN_PROGRESS) {
                    this.f23479g.add(Pair.create(eVar, executor));
                }
                boolean z10 = a() || b() || v();
                if (z10) {
                    k(eVar, executor, i(), v());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.datasource.c
    public Map<String, Object> getExtras() {
        return this.f23473a;
    }

    @Override // com.facebook.datasource.c
    public synchronized T getResult() {
        return this.f23476d;
    }

    public synchronized boolean i() {
        return this.f23474b == d.FAILURE;
    }

    public synchronized boolean j() {
        return this.f23475c;
    }

    protected void k(e<T> eVar, Executor executor, boolean z10, boolean z11) {
        RunnableC0293a runnableC0293a = new RunnableC0293a(z10, eVar, z11);
        h();
        executor.execute(runnableC0293a);
    }

    protected void m() {
        for (Pair<e<T>, Executor> pair : this.f23479g) {
            ((Executor) pair.second).execute(new b((e) pair.first));
        }
    }

    protected void n(Map<String, Object> map) {
        this.f23473a = map;
    }

    protected boolean o(Throwable th) {
        return p(th, null);
    }

    protected boolean p(Throwable th, Map<String, Object> map) {
        boolean zQ = q(th, map);
        if (zQ) {
            l();
        }
        return zQ;
    }

    protected boolean r(float f10) {
        boolean zS = s(f10);
        if (zS) {
            m();
        }
        return zS;
    }

    protected boolean t(T t10, boolean z10, Map<String, Object> map) {
        n(map);
        boolean zU = u(t10, z10);
        if (zU) {
            l();
        }
        return zU;
    }

    protected void g(T t10) {
    }
}
