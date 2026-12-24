package androidx.work.impl;

import L2.WorkGenerationalId;
import M2.AbstractRunnableC0848b;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class E extends G2.t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f21202k = G2.i.i("WorkManagerImpl");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static E f21203l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static E f21204m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f21205n = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f21206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.a f21207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkDatabase f21208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private N2.b f21209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<t> f21210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f21211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private M2.q f21212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f21214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final K2.n f21215j;

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    static class a {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public E(Context context, androidx.work.a aVar, N2.b bVar) {
        this(context, aVar, bVar, context.getResources().getBoolean(G2.p.f2960a));
    }

    public static void i(Context context, androidx.work.a aVar) {
        synchronized (f21205n) {
            try {
                E e10 = f21203l;
                if (e10 != null && f21204m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (e10 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f21204m == null) {
                        f21204m = new E(applicationContext, aVar, new N2.c(aVar.m()));
                    }
                    f21203l = f21204m;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static E p() {
        synchronized (f21205n) {
            try {
                E e10 = f21203l;
                if (e10 != null) {
                    return e10;
                }
                return f21204m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static E q(Context context) {
        E eP;
        synchronized (f21205n) {
            try {
                eP = p();
                if (eP == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof androidx.work.a.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    i(applicationContext, ((androidx.work.a.c) applicationContext).a());
                    eP = q(applicationContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eP;
    }

    private void x(Context context, androidx.work.a aVar, N2.b bVar, WorkDatabase workDatabase, List<t> list, r rVar) {
        Context applicationContext = context.getApplicationContext();
        this.f21206a = applicationContext;
        this.f21207b = aVar;
        this.f21209d = bVar;
        this.f21208c = workDatabase;
        this.f21210e = list;
        this.f21211f = rVar;
        this.f21212g = new M2.q(workDatabase);
        this.f21213h = false;
        if (a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f21209d.c(new ForceStopRunnable(applicationContext, this));
    }

    public void A(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f21205n) {
            try {
                this.f21214i = pendingResult;
                if (this.f21213h) {
                    pendingResult.finish();
                    this.f21214i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void B(v vVar) {
        C(vVar, null);
    }

    public void C(v vVar, WorkerParameters.a aVar) {
        this.f21209d.c(new M2.u(this, vVar, aVar));
    }

    public void D(WorkGenerationalId workGenerationalId) {
        this.f21209d.c(new M2.v(this, new v(workGenerationalId), true));
    }

    public void E(v vVar) {
        this.f21209d.c(new M2.v(this, vVar, false));
    }

    @Override // G2.t
    public G2.l a(String str) {
        AbstractRunnableC0848b abstractRunnableC0848bD = AbstractRunnableC0848b.d(str, this);
        this.f21209d.c(abstractRunnableC0848bD);
        return abstractRunnableC0848bD.e();
    }

    @Override // G2.t
    public G2.l b(String str) {
        AbstractRunnableC0848b abstractRunnableC0848bC = AbstractRunnableC0848b.c(str, this, true);
        this.f21209d.c(abstractRunnableC0848bC);
        return abstractRunnableC0848bC.e();
    }

    @Override // G2.t
    public G2.l d(List<? extends G2.u> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new x(this, list).a();
    }

    @Override // G2.t
    public G2.l e(String str, G2.c cVar, G2.n nVar) {
        return cVar == G2.c.UPDATE ? I.c(this, str, nVar) : m(str, cVar, nVar).a();
    }

    @Override // G2.t
    public G2.l g(String str, G2.d dVar, List<G2.k> list) {
        return new x(this, str, dVar, list).a();
    }

    @Override // G2.t
    public G2.l j() {
        M2.s sVar = new M2.s(this);
        this.f21209d.c(sVar);
        return sVar.a();
    }

    public G2.l k(UUID uuid) {
        AbstractRunnableC0848b abstractRunnableC0848bB = AbstractRunnableC0848b.b(uuid, this);
        this.f21209d.c(abstractRunnableC0848bB);
        return abstractRunnableC0848bB.e();
    }

    public List<t> l(Context context, androidx.work.a aVar, K2.n nVar) {
        return Arrays.asList(u.a(context, this), new H2.b(context, aVar, nVar, this));
    }

    public x m(String str, G2.c cVar, G2.n nVar) {
        return new x(this, str, cVar == G2.c.KEEP ? G2.d.KEEP : G2.d.REPLACE, Collections.singletonList(nVar));
    }

    public Context n() {
        return this.f21206a;
    }

    public androidx.work.a o() {
        return this.f21207b;
    }

    public M2.q r() {
        return this.f21212g;
    }

    public r s() {
        return this.f21211f;
    }

    public List<t> t() {
        return this.f21210e;
    }

    public K2.n u() {
        return this.f21215j;
    }

    public WorkDatabase v() {
        return this.f21208c;
    }

    public N2.b w() {
        return this.f21209d;
    }

    public void y() {
        synchronized (f21205n) {
            try {
                this.f21213h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f21214i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f21214i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z() {
        androidx.work.impl.background.systemjob.e.a(n());
        v().J().x();
        u.b(o(), v(), t());
    }

    public E(Context context, androidx.work.a aVar, N2.b bVar, boolean z10) {
        this(context, aVar, bVar, WorkDatabase.D(context.getApplicationContext(), bVar.b(), z10));
    }

    public E(Context context, androidx.work.a aVar, N2.b bVar, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        G2.i.h(new G2.i.a(aVar.j()));
        K2.n nVar = new K2.n(applicationContext, bVar);
        this.f21215j = nVar;
        List<t> listL = l(applicationContext, aVar, nVar);
        x(context, aVar, bVar, workDatabase, listL, new r(context, aVar, bVar, workDatabase, listL));
    }
}
