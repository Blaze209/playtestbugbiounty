package com.google.android.gms.common.api.internal;

import L7.m;
import M7.C0860j;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepName
public abstract class BasePendingResult<R extends L7.m> extends L7.i<R> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final ThreadLocal f26502o = new B0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f26503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a f26504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final WeakReference f26505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CountDownLatch f26506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f26507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private L7.n f26508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f26509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private L7.m f26510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Status f26511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f26512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f26513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ICancelToken f26515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26516n;

    @KeepName
    private D0 resultGuardian;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<R extends L7.m> extends Z7.i {
        public a(Looper looper) {
            super(looper);
        }

        public final void a(L7.n nVar, L7.m mVar) {
            ThreadLocal threadLocal = BasePendingResult.f26502o;
            sendMessage(obtainMessage(1, new Pair((L7.n) C0860j.l(nVar), mVar)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    ((BasePendingResult) message.obj).e(Status.f26484B);
                    return;
                }
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i10, new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            L7.n nVar = (L7.n) pair.first;
            L7.m mVar = (L7.m) pair.second;
            try {
                nVar.a(mVar);
            } catch (RuntimeException e10) {
                BasePendingResult.l(mVar);
                throw e10;
            }
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f26503a = new Object();
        this.f26506d = new CountDownLatch(1);
        this.f26507e = new ArrayList();
        this.f26509g = new AtomicReference();
        this.f26516n = false;
        this.f26504b = new a(Looper.getMainLooper());
        this.f26505c = new WeakReference(null);
    }

    private final L7.m h() {
        L7.m mVar;
        synchronized (this.f26503a) {
            C0860j.p(!this.f26512j, "Result has already been consumed.");
            C0860j.p(f(), "Result is not ready.");
            mVar = this.f26510h;
            this.f26510h = null;
            this.f26508f = null;
            this.f26512j = true;
        }
        if (((q0) this.f26509g.getAndSet(null)) == null) {
            return (L7.m) C0860j.l(mVar);
        }
        throw null;
    }

    private final void i(L7.m mVar) {
        this.f26510h = mVar;
        this.f26511i = mVar.a();
        C0 c10 = null;
        this.f26515m = null;
        this.f26506d.countDown();
        if (this.f26513k) {
            this.f26508f = null;
        } else {
            L7.n nVar = this.f26508f;
            if (nVar != null) {
                this.f26504b.removeMessages(2);
                this.f26504b.a(nVar, h());
            } else if (this.f26510h instanceof L7.k) {
                this.resultGuardian = new D0(this, c10);
            }
        }
        ArrayList arrayList = this.f26507e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((L7.i.a) arrayList.get(i10)).a(this.f26511i);
        }
        this.f26507e.clear();
    }

    public static void l(L7.m mVar) {
        if (mVar instanceof L7.k) {
            try {
                ((L7.k) mVar).release();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(mVar)), e10);
            }
        }
    }

    @Override // L7.i
    public final void b(L7.i.a aVar) {
        C0860j.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f26503a) {
            try {
                if (f()) {
                    aVar.a(this.f26511i);
                } else {
                    this.f26507e.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // L7.i
    @ResultIgnorabilityUnspecified
    public final R c(long j10, TimeUnit timeUnit) {
        if (j10 > 0) {
            C0860j.k("await must not be called on the UI thread when time is greater than zero.");
        }
        C0860j.p(!this.f26512j, "Result has already been consumed.");
        C0860j.p(true, "Cannot await if then() has been called.");
        try {
            if (!this.f26506d.await(j10, timeUnit)) {
                e(Status.f26484B);
            }
        } catch (InterruptedException unused) {
            e(Status.f26490z);
        }
        C0860j.p(f(), "Result is not ready.");
        return (R) h();
    }

    protected abstract R d(Status status);

    @Deprecated
    public final void e(Status status) {
        synchronized (this.f26503a) {
            try {
                if (!f()) {
                    g(d(status));
                    this.f26514l = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f() {
        return this.f26506d.getCount() == 0;
    }

    public final void g(R r10) {
        synchronized (this.f26503a) {
            try {
                if (this.f26514l || this.f26513k) {
                    l(r10);
                    return;
                }
                f();
                C0860j.p(!f(), "Results have already been set");
                C0860j.p(!this.f26512j, "Result has already been consumed");
                i(r10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        boolean z10 = true;
        if (!this.f26516n && !((Boolean) f26502o.get()).booleanValue()) {
            z10 = false;
        }
        this.f26516n = z10;
    }

    protected BasePendingResult(L7.g gVar) {
        this.f26503a = new Object();
        this.f26506d = new CountDownLatch(1);
        this.f26507e = new ArrayList();
        this.f26509g = new AtomicReference();
        this.f26516n = false;
        this.f26504b = new a(gVar != null ? gVar.c() : Looper.getMainLooper());
        this.f26505c = new WeakReference(gVar);
    }
}
