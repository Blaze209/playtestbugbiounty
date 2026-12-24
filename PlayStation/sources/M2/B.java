package M2;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class B implements G2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5808d = G2.i.i("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N2.b f5809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.foreground.a f5810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final L2.v f5811c;

    /* JADX INFO: compiled from: WorkForegroundUpdater.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f5812q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ UUID f5813u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ G2.e f5814v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f5815w;

        a(androidx.work.impl.utils.futures.c cVar, UUID uuid, G2.e eVar, Context context) {
            this.f5812q = cVar;
            this.f5813u = uuid;
            this.f5814v = eVar;
            this.f5815w = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f5812q.isCancelled()) {
                    String string = this.f5813u.toString();
                    L2.u uVarQ = B.this.f5811c.q(string);
                    if (uVarQ == null || uVarQ.state.d()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    B.this.f5810b.c(string, this.f5814v);
                    this.f5815w.startService(androidx.work.impl.foreground.b.d(this.f5815w, L2.x.a(uVarQ), this.f5814v));
                }
                this.f5812q.p(null);
            } catch (Throwable th) {
                this.f5812q.q(th);
            }
        }
    }

    public B(WorkDatabase workDatabase, androidx.work.impl.foreground.a aVar, N2.b bVar) {
        this.f5810b = aVar;
        this.f5809a = bVar;
        this.f5811c = workDatabase.J();
    }

    @Override // G2.f
    public com.google.common.util.concurrent.q<Void> a(Context context, UUID uuid, G2.e eVar) {
        androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        this.f5809a.c(new a(cVarT, uuid, eVar, context));
        return cVarT;
    }
}
