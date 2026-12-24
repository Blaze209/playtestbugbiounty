package H2;

import G2.i;
import G2.q;
import L2.u;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f3478d = i.i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f3479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f3480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Runnable> f3481c = new HashMap();

    /* JADX INFO: renamed from: H2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DelayedWorkTracker.java */
    class RunnableC0050a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ u f3482q;

        RunnableC0050a(u uVar) {
            this.f3482q = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.e().a(a.f3478d, "Scheduling work " + this.f3482q.id);
            a.this.f3479a.f(this.f3482q);
        }
    }

    public a(b bVar, q qVar) {
        this.f3479a = bVar;
        this.f3480b = qVar;
    }

    public void a(u uVar) {
        Runnable runnableRemove = this.f3481c.remove(uVar.id);
        if (runnableRemove != null) {
            this.f3480b.b(runnableRemove);
        }
        RunnableC0050a runnableC0050a = new RunnableC0050a(uVar);
        this.f3481c.put(uVar.id, runnableC0050a);
        this.f3480b.a(uVar.c() - System.currentTimeMillis(), runnableC0050a);
    }

    public void b(String str) {
        Runnable runnableRemove = this.f3481c.remove(str);
        if (runnableRemove != null) {
            this.f3480b.b(runnableRemove);
        }
    }
}
