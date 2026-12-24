package M2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: WorkForegroundRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class A implements Runnable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f5799z = G2.i.i("WorkForegroundRunnable");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final androidx.work.impl.utils.futures.c<Void> f5800q = androidx.work.impl.utils.futures.c.t();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Context f5801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final L2.u f5802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final androidx.work.c f5803w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final G2.f f5804x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final N2.b f5805y;

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f5806q;

        a(androidx.work.impl.utils.futures.c cVar) {
            this.f5806q = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (A.this.f5800q.isCancelled()) {
                return;
            }
            try {
                G2.e eVar = (G2.e) this.f5806q.get();
                if (eVar == null) {
                    throw new IllegalStateException("Worker was marked important (" + A.this.f5802v.workerClassName + ") but did not provide ForegroundInfo");
                }
                G2.i.e().a(A.f5799z, "Updating notification for " + A.this.f5802v.workerClassName);
                A a10 = A.this;
                a10.f5800q.r(a10.f5804x.a(a10.f5801u, a10.f5803w.f(), eVar));
            } catch (Throwable th) {
                A.this.f5800q.q(th);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public A(Context context, L2.u uVar, androidx.work.c cVar, G2.f fVar, N2.b bVar) {
        this.f5801u = context;
        this.f5802v = uVar;
        this.f5803w = cVar;
        this.f5804x = fVar;
        this.f5805y = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(androidx.work.impl.utils.futures.c cVar) {
        if (this.f5800q.isCancelled()) {
            cVar.cancel(true);
        } else {
            cVar.r(this.f5803w.d());
        }
    }

    public com.google.common.util.concurrent.q<Void> b() {
        return this.f5800q;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f5802v.expedited || Build.VERSION.SDK_INT >= 31) {
            this.f5800q.p(null);
            return;
        }
        final androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        this.f5805y.a().execute(new Runnable() { // from class: M2.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f5865q.c(cVarT);
            }
        });
        cVarT.d(new a(cVarT), this.f5805y.a());
    }
}
