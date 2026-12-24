package M2;

import L2.WorkGenerationalId;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: WorkTimer.java */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5820e = G2.i.i("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final G2.q f5821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<WorkGenerationalId, b> f5822b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<WorkGenerationalId, a> f5823c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f5824d = new Object();

    /* JADX INFO: compiled from: WorkTimer.java */
    public interface a {
        void a(WorkGenerationalId workGenerationalId);
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final D f5825q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final WorkGenerationalId f5826u;

        b(D d10, WorkGenerationalId workGenerationalId) {
            this.f5825q = d10;
            this.f5826u = workGenerationalId;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f5825q.f5824d) {
                try {
                    if (this.f5825q.f5822b.remove(this.f5826u) != null) {
                        a aVarRemove = this.f5825q.f5823c.remove(this.f5826u);
                        if (aVarRemove != null) {
                            aVarRemove.a(this.f5826u);
                        }
                    } else {
                        G2.i.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f5826u));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public D(G2.q qVar) {
        this.f5821a = qVar;
    }

    public void a(WorkGenerationalId workGenerationalId, long j10, a aVar) {
        synchronized (this.f5824d) {
            G2.i.e().a(f5820e, "Starting timer for " + workGenerationalId);
            b(workGenerationalId);
            b bVar = new b(this, workGenerationalId);
            this.f5822b.put(workGenerationalId, bVar);
            this.f5823c.put(workGenerationalId, aVar);
            this.f5821a.a(j10, bVar);
        }
    }

    public void b(WorkGenerationalId workGenerationalId) {
        synchronized (this.f5824d) {
            try {
                if (this.f5822b.remove(workGenerationalId) != null) {
                    G2.i.e().a(f5820e, "Stopping timer for " + workGenerationalId);
                    this.f5823c.remove(workGenerationalId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
