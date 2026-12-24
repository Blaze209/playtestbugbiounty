package androidx.work;

import G2.e;
import android.content.Context;
import com.google.common.util.concurrent.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    androidx.work.impl.utils.futures.c<c.a> f21142x;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.f21142x.p(Worker.this.o());
            } catch (Throwable th) {
                Worker.this.f21142x.q(th);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f21144q;

        b(androidx.work.impl.utils.futures.c cVar) {
            this.f21144q = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f21144q.p(Worker.this.p());
            } catch (Throwable th) {
                this.f21144q.q(th);
            }
        }
    }

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.c
    public q<e> d() {
        androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        c().execute(new b(cVarT));
        return cVarT;
    }

    @Override // androidx.work.c
    public final q<c.a> m() {
        this.f21142x = androidx.work.impl.utils.futures.c.t();
        c().execute(new a());
        return this.f21142x;
    }

    public abstract c.a o();

    public e p() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }
}
