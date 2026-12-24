package androidx.work.impl.background.systemalarm;

import G2.i;
import L2.WorkGenerationalId;
import M2.D;
import M2.x;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1704e;
import androidx.work.impl.r;
import androidx.work.impl.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SystemAlarmDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements InterfaceC1704e {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final String f21315D = i.i("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    Intent f21316A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private c f21317B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private w f21318C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Context f21319q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final N2.b f21320u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final D f21321v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final r f21322w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final E f21323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f21324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final List<Intent> f21325z;

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executorA;
            d dVar;
            synchronized (g.this.f21325z) {
                g gVar = g.this;
                gVar.f21316A = gVar.f21325z.get(0);
            }
            Intent intent = g.this.f21316A;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = g.this.f21316A.getIntExtra("KEY_START_ID", 0);
                i iVarE = i.e();
                String str = g.f21315D;
                iVarE.a(str, "Processing command " + g.this.f21316A + ", " + intExtra);
                PowerManager.WakeLock wakeLockB = x.b(g.this.f21319q, action + " (" + intExtra + ")");
                try {
                    i.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockB);
                    wakeLockB.acquire();
                    g gVar2 = g.this;
                    gVar2.f21324y.o(gVar2.f21316A, intExtra, gVar2);
                    i.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                    wakeLockB.release();
                    executorA = g.this.f21320u.a();
                    dVar = new d(g.this);
                } catch (Throwable th) {
                    try {
                        i iVarE2 = i.e();
                        String str2 = g.f21315D;
                        iVarE2.d(str2, "Unexpected error in onHandleIntent", th);
                        i.e().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                        wakeLockB.release();
                        executorA = g.this.f21320u.a();
                        dVar = new d(g.this);
                    } catch (Throwable th2) {
                        i.e().a(g.f21315D, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                        wakeLockB.release();
                        g.this.f21320u.a().execute(new d(g.this));
                        throw th2;
                    }
                }
                executorA.execute(dVar);
            }
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final g f21327q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Intent f21328u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f21329v;

        b(g gVar, Intent intent, int i10) {
            this.f21327q = gVar;
            this.f21328u = intent;
            this.f21329v = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21327q.b(this.f21328u, this.f21329v);
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    interface c {
        void a();
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final g f21330q;

        d(g gVar) {
            this.f21330q = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21330q.d();
        }
    }

    g(Context context) {
        this(context, null, null);
    }

    private void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        c();
        synchronized (this.f21325z) {
            try {
                Iterator<Intent> it = this.f21325z.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k() {
        c();
        PowerManager.WakeLock wakeLockB = x.b(this.f21319q, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.f21323x.w().c(new a());
        } finally {
            wakeLockB.release();
        }
    }

    @Override // androidx.work.impl.InterfaceC1704e
    /* JADX INFO: renamed from: a */
    public void l(WorkGenerationalId workGenerationalId, boolean z10) {
        this.f21320u.a().execute(new b(this, androidx.work.impl.background.systemalarm.b.d(this.f21319q, workGenerationalId, z10), 0));
    }

    public boolean b(Intent intent, int i10) {
        i iVarE = i.e();
        String str = f21315D;
        iVarE.a(str, "Adding command " + intent + " (" + i10 + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            i.e().k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f21325z) {
            try {
                boolean zIsEmpty = this.f21325z.isEmpty();
                this.f21325z.add(intent);
                if (zIsEmpty) {
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void d() {
        i iVarE = i.e();
        String str = f21315D;
        iVarE.a(str, "Checking if commands are complete.");
        c();
        synchronized (this.f21325z) {
            try {
                if (this.f21316A != null) {
                    i.e().a(str, "Removing command " + this.f21316A);
                    if (!this.f21325z.remove(0).equals(this.f21316A)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f21316A = null;
                }
                N2.a aVarB = this.f21320u.b();
                if (!this.f21324y.n() && this.f21325z.isEmpty() && !aVarB.B0()) {
                    i.e().a(str, "No more commands & intents.");
                    c cVar = this.f21317B;
                    if (cVar != null) {
                        cVar.a();
                    }
                } else if (!this.f21325z.isEmpty()) {
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    r e() {
        return this.f21322w;
    }

    N2.b f() {
        return this.f21320u;
    }

    E g() {
        return this.f21323x;
    }

    D h() {
        return this.f21321v;
    }

    void j() {
        i.e().a(f21315D, "Destroying SystemAlarmDispatcher");
        this.f21322w.n(this);
        this.f21317B = null;
    }

    void l(c cVar) {
        if (this.f21317B != null) {
            i.e().c(f21315D, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f21317B = cVar;
        }
    }

    g(Context context, r rVar, E e10) {
        Context applicationContext = context.getApplicationContext();
        this.f21319q = applicationContext;
        this.f21318C = new w();
        this.f21324y = new androidx.work.impl.background.systemalarm.b(applicationContext, this.f21318C);
        e10 = e10 == null ? E.q(context) : e10;
        this.f21323x = e10;
        this.f21321v = new D(e10.o().k());
        rVar = rVar == null ? e10.s() : rVar;
        this.f21322w = rVar;
        this.f21320u = e10.w();
        rVar.g(this);
        this.f21325z = new ArrayList();
        this.f21316A = null;
    }
}
