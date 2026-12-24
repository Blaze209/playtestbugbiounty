package androidx.work.impl;

import L2.InterfaceC0846b;
import L2.WorkGenerationalId;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class K implements Runnable {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final String f21236L = G2.i.i("WorkerWrapper");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private androidx.work.a f21238B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private androidx.work.impl.foreground.a f21239C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private WorkDatabase f21240D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private L2.v f21241E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private InterfaceC0846b f21242F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List<String> f21243G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private String f21244H;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private volatile boolean f21247K;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Context f21248q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f21249u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<t> f21250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private WorkerParameters.a f21251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    L2.u f21252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.work.c f21253y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    N2.b f21254z;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    androidx.work.c.a f21237A = androidx.work.c.a.a();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    androidx.work.impl.utils.futures.c<Boolean> f21245I = androidx.work.impl.utils.futures.c.t();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    final androidx.work.impl.utils.futures.c<androidx.work.c.a> f21246J = androidx.work.impl.utils.futures.c.t();

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.q f21255q;

        a(com.google.common.util.concurrent.q qVar) {
            this.f21255q = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (K.this.f21246J.isCancelled()) {
                return;
            }
            try {
                this.f21255q.get();
                G2.i.e().a(K.f21236L, "Starting work for " + K.this.f21252x.workerClassName);
                K k10 = K.this;
                k10.f21246J.r(k10.f21253y.m());
            } catch (Throwable th) {
                K.this.f21246J.q(th);
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f21257q;

        b(String str) {
            this.f21257q = str;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            try {
                try {
                    androidx.work.c.a aVar = K.this.f21246J.get();
                    if (aVar == null) {
                        G2.i.e().c(K.f21236L, K.this.f21252x.workerClassName + " returned a null result. Treating it as a failure.");
                    } else {
                        G2.i.e().a(K.f21236L, K.this.f21252x.workerClassName + " returned a " + aVar + ".");
                        K.this.f21237A = aVar;
                    }
                } catch (InterruptedException e10) {
                    e = e10;
                    G2.i.e().d(K.f21236L, this.f21257q + " failed because it threw an exception/error", e);
                } catch (CancellationException e11) {
                    G2.i.e().g(K.f21236L, this.f21257q + " was cancelled", e11);
                } catch (ExecutionException e12) {
                    e = e12;
                    G2.i.e().d(K.f21236L, this.f21257q + " failed because it threw an exception/error", e);
                }
                K.this.j();
            } catch (Throwable th) {
                K.this.j();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f21259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.work.c f21260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.work.impl.foreground.a f21261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        N2.b f21262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.work.a f21263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        WorkDatabase f21264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        L2.u f21265g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List<t> f21266h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final List<String> f21267i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        WorkerParameters.a f21268j = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, N2.b bVar, androidx.work.impl.foreground.a aVar2, WorkDatabase workDatabase, L2.u uVar, List<String> list) {
            this.f21259a = context.getApplicationContext();
            this.f21262d = bVar;
            this.f21261c = aVar2;
            this.f21263e = aVar;
            this.f21264f = workDatabase;
            this.f21265g = uVar;
            this.f21267i = list;
        }

        public K b() {
            return new K(this);
        }

        public c c(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f21268j = aVar;
            }
            return this;
        }

        public c d(List<t> list) {
            this.f21266h = list;
            return this;
        }
    }

    K(c cVar) {
        this.f21248q = cVar.f21259a;
        this.f21254z = cVar.f21262d;
        this.f21239C = cVar.f21261c;
        L2.u uVar = cVar.f21265g;
        this.f21252x = uVar;
        this.f21249u = uVar.id;
        this.f21250v = cVar.f21266h;
        this.f21251w = cVar.f21268j;
        this.f21253y = cVar.f21260b;
        this.f21238B = cVar.f21263e;
        WorkDatabase workDatabase = cVar.f21264f;
        this.f21240D = workDatabase;
        this.f21241E = workDatabase.J();
        this.f21242F = this.f21240D.E();
        this.f21243G = cVar.f21267i;
    }

    private String b(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f21249u);
        sb2.append(", tags={ ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void f(androidx.work.c.a aVar) {
        if (aVar instanceof androidx.work.c.a.C0265c) {
            G2.i.e().f(f21236L, "Worker result SUCCESS for " + this.f21244H);
            if (this.f21252x.j()) {
                l();
                return;
            } else {
                q();
                return;
            }
        }
        if (aVar instanceof androidx.work.c.a.b) {
            G2.i.e().f(f21236L, "Worker result RETRY for " + this.f21244H);
            k();
            return;
        }
        G2.i.e().f(f21236L, "Worker result FAILURE for " + this.f21244H);
        if (this.f21252x.j()) {
            l();
        } else {
            p();
        }
    }

    private void h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f21241E.p(str2) != G2.s.a.CANCELLED) {
                this.f21241E.o(G2.s.a.FAILED, str2);
            }
            linkedList.addAll(this.f21242F.a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(com.google.common.util.concurrent.q qVar) {
        if (this.f21246J.isCancelled()) {
            qVar.cancel(true);
        }
    }

    private void k() {
        this.f21240D.e();
        try {
            this.f21241E.o(G2.s.a.ENQUEUED, this.f21249u);
            this.f21241E.s(this.f21249u, System.currentTimeMillis());
            this.f21241E.d(this.f21249u, -1L);
            this.f21240D.B();
        } finally {
            this.f21240D.i();
            m(true);
        }
    }

    private void l() {
        this.f21240D.e();
        try {
            this.f21241E.s(this.f21249u, System.currentTimeMillis());
            this.f21241E.o(G2.s.a.ENQUEUED, this.f21249u);
            this.f21241E.r(this.f21249u);
            this.f21241E.c(this.f21249u);
            this.f21241E.d(this.f21249u, -1L);
            this.f21240D.B();
        } finally {
            this.f21240D.i();
            m(false);
        }
    }

    private void m(boolean z10) {
        this.f21240D.e();
        try {
            if (!this.f21240D.J().m()) {
                M2.p.a(this.f21248q, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f21241E.o(G2.s.a.ENQUEUED, this.f21249u);
                this.f21241E.d(this.f21249u, -1L);
            }
            if (this.f21252x != null && this.f21253y != null && this.f21239C.d(this.f21249u)) {
                this.f21239C.b(this.f21249u);
            }
            this.f21240D.B();
            this.f21240D.i();
            this.f21245I.p(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f21240D.i();
            throw th;
        }
    }

    private void n() {
        G2.s.a aVarP = this.f21241E.p(this.f21249u);
        if (aVarP == G2.s.a.RUNNING) {
            G2.i.e().a(f21236L, "Status for " + this.f21249u + " is RUNNING; not doing any work and rescheduling for later execution");
            m(true);
            return;
        }
        G2.i.e().a(f21236L, "Status for " + this.f21249u + " is " + aVarP + " ; not doing any work");
        m(false);
    }

    private void o() {
        androidx.work.b bVarB;
        if (r()) {
            return;
        }
        this.f21240D.e();
        try {
            L2.u uVar = this.f21252x;
            if (uVar.state != G2.s.a.ENQUEUED) {
                n();
                this.f21240D.B();
                G2.i.e().a(f21236L, this.f21252x.workerClassName + " is not in ENQUEUED state. Nothing more to do");
                this.f21240D.i();
                return;
            }
            if ((uVar.j() || this.f21252x.i()) && System.currentTimeMillis() < this.f21252x.c()) {
                G2.i.e().a(f21236L, String.format("Delaying execution for %s because it is being executed before schedule.", this.f21252x.workerClassName));
                m(true);
                this.f21240D.B();
                this.f21240D.i();
                return;
            }
            this.f21240D.B();
            this.f21240D.i();
            if (this.f21252x.j()) {
                bVarB = this.f21252x.input;
            } else {
                G2.g gVarB = this.f21238B.f().b(this.f21252x.inputMergerClassName);
                if (gVarB == null) {
                    G2.i.e().c(f21236L, "Could not create Input Merger " + this.f21252x.inputMergerClassName);
                    p();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f21252x.input);
                arrayList.addAll(this.f21241E.u(this.f21249u));
                bVarB = gVarB.b(arrayList);
            }
            androidx.work.b bVar = bVarB;
            UUID uuidFromString = UUID.fromString(this.f21249u);
            List<String> list = this.f21243G;
            WorkerParameters.a aVar = this.f21251w;
            L2.u uVar2 = this.f21252x;
            WorkerParameters workerParameters = new WorkerParameters(uuidFromString, bVar, list, aVar, uVar2.runAttemptCount, uVar2.getGeneration(), this.f21238B.d(), this.f21254z, this.f21238B.n(), new M2.C(this.f21240D, this.f21254z), new M2.B(this.f21240D, this.f21239C, this.f21254z));
            if (this.f21253y == null) {
                this.f21253y = this.f21238B.n().b(this.f21248q, this.f21252x.workerClassName, workerParameters);
            }
            androidx.work.c cVar = this.f21253y;
            if (cVar == null) {
                G2.i.e().c(f21236L, "Could not create Worker " + this.f21252x.workerClassName);
                p();
                return;
            }
            if (cVar.j()) {
                G2.i.e().c(f21236L, "Received an already-used Worker " + this.f21252x.workerClassName + "; Worker Factory should return new instances");
                p();
                return;
            }
            this.f21253y.l();
            if (!s()) {
                n();
                return;
            }
            if (r()) {
                return;
            }
            M2.A a10 = new M2.A(this.f21248q, this.f21252x, this.f21253y, workerParameters.b(), this.f21254z);
            this.f21254z.a().execute(a10);
            final com.google.common.util.concurrent.q<Void> qVarB = a10.b();
            this.f21246J.d(new Runnable() { // from class: androidx.work.impl.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21234q.i(qVarB);
                }
            }, new M2.w());
            qVarB.d(new a(qVarB), this.f21254z.a());
            this.f21246J.d(new b(this.f21244H), this.f21254z.b());
        } catch (Throwable th) {
            this.f21240D.i();
            throw th;
        }
    }

    private void q() {
        this.f21240D.e();
        try {
            this.f21241E.o(G2.s.a.SUCCEEDED, this.f21249u);
            this.f21241E.j(this.f21249u, ((androidx.work.c.a.C0265c) this.f21237A).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f21242F.a(this.f21249u)) {
                if (this.f21241E.p(str) == G2.s.a.BLOCKED && this.f21242F.b(str)) {
                    G2.i.e().f(f21236L, "Setting status to enqueued for " + str);
                    this.f21241E.o(G2.s.a.ENQUEUED, str);
                    this.f21241E.s(str, jCurrentTimeMillis);
                }
            }
            this.f21240D.B();
        } finally {
            this.f21240D.i();
            m(false);
        }
    }

    private boolean r() {
        if (!this.f21247K) {
            return false;
        }
        G2.i.e().a(f21236L, "Work interrupted for " + this.f21244H);
        G2.s.a aVarP = this.f21241E.p(this.f21249u);
        if (aVarP == null) {
            m(false);
        } else {
            m(!aVarP.d());
        }
        return true;
    }

    private boolean s() {
        boolean z10;
        this.f21240D.e();
        try {
            if (this.f21241E.p(this.f21249u) == G2.s.a.ENQUEUED) {
                this.f21241E.o(G2.s.a.RUNNING, this.f21249u);
                this.f21241E.v(this.f21249u);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f21240D.B();
            return z10;
        } finally {
            this.f21240D.i();
        }
    }

    public com.google.common.util.concurrent.q<Boolean> c() {
        return this.f21245I;
    }

    public WorkGenerationalId d() {
        return L2.x.a(this.f21252x);
    }

    public L2.u e() {
        return this.f21252x;
    }

    public void g() {
        this.f21247K = true;
        r();
        this.f21246J.cancel(true);
        if (this.f21253y != null && this.f21246J.isCancelled()) {
            this.f21253y.n();
            return;
        }
        G2.i.e().a(f21236L, "WorkSpec " + this.f21252x + " is already done. Not interrupting.");
    }

    void j() {
        if (!r()) {
            this.f21240D.e();
            try {
                G2.s.a aVarP = this.f21241E.p(this.f21249u);
                this.f21240D.I().a(this.f21249u);
                if (aVarP == null) {
                    m(false);
                } else if (aVarP == G2.s.a.RUNNING) {
                    f(this.f21237A);
                } else if (!aVarP.d()) {
                    k();
                }
                this.f21240D.B();
                this.f21240D.i();
            } catch (Throwable th) {
                this.f21240D.i();
                throw th;
            }
        }
        List<t> list = this.f21250v;
        if (list != null) {
            Iterator<t> it = list.iterator();
            while (it.hasNext()) {
                it.next().d(this.f21249u);
            }
            u.b(this.f21238B, this.f21240D, this.f21250v);
        }
    }

    void p() {
        this.f21240D.e();
        try {
            h(this.f21249u);
            this.f21241E.j(this.f21249u, ((androidx.work.c.a.C0264a) this.f21237A).e());
            this.f21240D.B();
        } finally {
            this.f21240D.i();
            m(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f21244H = b(this.f21243G);
        o();
    }
}
