package androidx.work.impl.background.systemalarm;

import G2.i;
import K2.n;
import L2.WorkGenerationalId;
import L2.u;
import L2.x;
import M2.D;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.v;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DelayMetCommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements I2.c, D.a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f21302F = i.i("DelayMetCommandHandler");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Executor f21303A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Executor f21304B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private PowerManager.WakeLock f21305C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f21306D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final v f21307E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f21308q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f21309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final WorkGenerationalId f21310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final g f21311w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final I2.e f21312x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Object f21313y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f21314z;

    f(Context context, int i10, g gVar, v vVar) {
        this.f21308q = context;
        this.f21309u = i10;
        this.f21311w = gVar;
        this.f21310v = vVar.getId();
        this.f21307E = vVar;
        n nVarU = gVar.g().u();
        this.f21303A = gVar.f().b();
        this.f21304B = gVar.f().a();
        this.f21312x = new I2.e(nVarU, this);
        this.f21306D = false;
        this.f21314z = 0;
        this.f21313y = new Object();
    }

    private void f() {
        synchronized (this.f21313y) {
            try {
                this.f21312x.reset();
                this.f21311w.h().b(this.f21310v);
                PowerManager.WakeLock wakeLock = this.f21305C;
                if (wakeLock != null && wakeLock.isHeld()) {
                    i.e().a(f21302F, "Releasing wakelock " + this.f21305C + "for WorkSpec " + this.f21310v);
                    this.f21305C.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f21314z != 0) {
            i.e().a(f21302F, "Already started work for " + this.f21310v);
            return;
        }
        this.f21314z = 1;
        i.e().a(f21302F, "onAllConstraintsMet for " + this.f21310v);
        if (this.f21311w.e().p(this.f21307E)) {
            this.f21311w.h().a(this.f21310v, 600000L, this);
        } else {
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String strB = this.f21310v.getWorkSpecId();
        if (this.f21314z >= 2) {
            i.e().a(f21302F, "Already stopped work for " + strB);
            return;
        }
        this.f21314z = 2;
        i iVarE = i.e();
        String str = f21302F;
        iVarE.a(str, "Stopping work for WorkSpec " + strB);
        this.f21304B.execute(new g.b(this.f21311w, b.f(this.f21308q, this.f21310v), this.f21309u));
        if (!this.f21311w.e().k(this.f21310v.getWorkSpecId())) {
            i.e().a(str, "Processor does not have WorkSpec " + strB + ". No need to reschedule");
            return;
        }
        i.e().a(str, "WorkSpec " + strB + " needs to be rescheduled");
        this.f21304B.execute(new g.b(this.f21311w, b.e(this.f21308q, this.f21310v), this.f21309u));
    }

    @Override // M2.D.a
    public void a(WorkGenerationalId mVar) {
        i.e().a(f21302F, "Exceeded time limits on execution for " + mVar);
        this.f21303A.execute(new d(this));
    }

    @Override // I2.c
    public void b(List<u> list) {
        this.f21303A.execute(new d(this));
    }

    @Override // I2.c
    public void e(List<u> list) {
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            if (x.a(it.next()).equals(this.f21310v)) {
                this.f21303A.execute(new Runnable() { // from class: androidx.work.impl.background.systemalarm.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21301q.i();
                    }
                });
                return;
            }
        }
    }

    void g() {
        String strB = this.f21310v.getWorkSpecId();
        this.f21305C = M2.x.b(this.f21308q, strB + " (" + this.f21309u + ")");
        i iVarE = i.e();
        String str = f21302F;
        iVarE.a(str, "Acquiring wakelock " + this.f21305C + "for WorkSpec " + strB);
        this.f21305C.acquire();
        u uVarQ = this.f21311w.g().v().J().q(strB);
        if (uVarQ == null) {
            this.f21303A.execute(new d(this));
            return;
        }
        boolean zH = uVarQ.h();
        this.f21306D = zH;
        if (zH) {
            this.f21312x.a(Collections.singletonList(uVarQ));
            return;
        }
        i.e().a(str, "No constraints for " + strB);
        e(Collections.singletonList(uVarQ));
    }

    void h(boolean z10) {
        i.e().a(f21302F, "onExecuted " + this.f21310v + ", " + z10);
        f();
        if (z10) {
            this.f21304B.execute(new g.b(this.f21311w, b.e(this.f21308q, this.f21310v), this.f21309u));
        }
        if (this.f21306D) {
            this.f21304B.execute(new g.b(this.f21311w, b.b(this.f21308q), this.f21309u));
        }
    }
}
