package com.bumptech.glide.request;

import Z3.q;
import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: classes.dex */
public class f<R> implements c<R>, g<R> {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final a f23370D = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f23371A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f23372B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private q f23373C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f23374q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f23375u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f23376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a f23377w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private R f23378x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f23379y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f23380z;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public f(int i10, int i11) {
        this(i10, i11, true, f23370D);
    }

    private synchronized R a(Long l10) {
        try {
            if (this.f23376v && !isDone()) {
                p284s4.k.a();
            }
            if (this.f23380z) {
                throw new CancellationException();
            }
            if (this.f23372B) {
                throw new ExecutionException(this.f23373C);
            }
            if (this.f23371A) {
                return this.f23378x;
            }
            if (l10 == null) {
                this.f23377w.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f23377w.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f23372B) {
                throw new ExecutionException(this.f23373C);
            }
            if (this.f23380z) {
                throw new CancellationException();
            }
            if (!this.f23371A) {
                throw new TimeoutException();
            }
            return this.f23378x;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p239p4.j
    public synchronized d b() {
        return this.f23379y;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f23380z = true;
                this.f23377w.a(this);
                d dVar = null;
                if (z10) {
                    d dVar2 = this.f23379y;
                    this.f23379y = null;
                    dVar = dVar2;
                }
                if (dVar != null) {
                    dVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p239p4.j
    public synchronized void e(d dVar) {
        this.f23379y = dVar;
    }

    @Override // p239p4.j
    public void f(p239p4.i iVar) {
        iVar.f(this.f23374q, this.f23375u);
    }

    @Override // p239p4.j
    public synchronized void g(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public R get() {
        try {
            return a(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // p239p4.j
    public synchronized void h(R r10, p254q4.d<? super R> dVar) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f23380z;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f23380z || this.f23371A || this.f23372B;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean onLoadFailed(q qVar, Object obj, p239p4.j<R> jVar, boolean z10) {
        this.f23372B = true;
        this.f23373C = qVar;
        this.f23377w.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean onResourceReady(R r10, Object obj, p239p4.j<R> jVar, X3.a aVar, boolean z10) {
        this.f23371A = true;
        this.f23378x = r10;
        this.f23377w.a(this);
        return false;
    }

    f(int i10, int i11, boolean z10, a aVar) {
        this.f23374q = i10;
        this.f23375u = i11;
        this.f23376v = z10;
        this.f23377w = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j10, TimeUnit timeUnit) {
        return a(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // p194m4.m
    public void onDestroy() {
    }

    @Override // p194m4.m
    public void onStart() {
    }

    @Override // p194m4.m
    public void onStop() {
    }

    @Override // p239p4.j
    public void c(p239p4.i iVar) {
    }

    @Override // p239p4.j
    public void i(Drawable drawable) {
    }

    @Override // p239p4.j
    public void j(Drawable drawable) {
    }
}
