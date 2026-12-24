package androidx.work.impl.workers;

import G2.i;
import I2.e;
import K2.n;
import L2.u;
import L2.v;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.E;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import app.notifee.core.event.NotificationEvent;
import com.google.common.util.concurrent.q;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u001d\u0010\u0014\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR8\u0010%\u001a&\u0012\f\u0012\n \"*\u0004\u0018\u00010\r0\r \"*\u0012\u0012\f\u0012\n \"*\u0004\u0018\u00010\r0\r\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010&\u001a\u0004\u0018\u00010\u00018G@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/c;", "LI2/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lqc/E;", "q", "()V", "Lcom/google/common/util/concurrent/q;", "Landroidx/work/c$a;", "m", "()Lcom/google/common/util/concurrent/q;", "k", "", "LL2/u;", "workSpecs", "e", "(Ljava/util/List;)V", "b", "x", "Landroidx/work/WorkerParameters;", "", "y", "Ljava/lang/Object;", "lock", "", "z", "Z", "areConstraintsUnmet", "Landroidx/work/impl/utils/futures/c;", "kotlin.jvm.PlatformType", "A", "Landroidx/work/impl/utils/futures/c;", "future", "<set-?>", "B", "Landroidx/work/c;", "getDelegate", "()Landroidx/work/c;", "delegate", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class ConstraintTrackingWorker extends c implements I2.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final androidx.work.impl.utils.futures.c<c.a> future;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private c delegate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final WorkerParameters workerParameters;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private volatile boolean areConstraintsUnmet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        l.g(appContext, "appContext");
        l.g(workerParameters, "workerParameters");
        this.workerParameters = workerParameters;
        this.lock = new Object();
        this.future = androidx.work.impl.utils.futures.c.t();
    }

    private final void q() {
        if (this.future.isCancelled()) {
            return;
        }
        String strM = g().m("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        i iVarE = i.e();
        l.f(iVarE, "get()");
        if (strM == null || strM.length() == 0) {
            iVarE.c(O2.c.f6451a, "No worker to delegate to.");
            androidx.work.impl.utils.futures.c<c.a> future = this.future;
            l.f(future, "future");
            O2.c.d(future);
            return;
        }
        c cVarB = h().b(a(), strM, this.workerParameters);
        this.delegate = cVarB;
        if (cVarB == null) {
            iVarE.a(O2.c.f6451a, "No worker to delegate to.");
            androidx.work.impl.utils.futures.c<c.a> future2 = this.future;
            l.f(future2, "future");
            O2.c.d(future2);
            return;
        }
        E eQ = E.q(a());
        l.f(eQ, "getInstance(applicationContext)");
        v vVarJ = eQ.v().J();
        String string = f().toString();
        l.f(string, "id.toString()");
        u uVarQ = vVarJ.q(string);
        if (uVarQ == null) {
            androidx.work.impl.utils.futures.c<c.a> future3 = this.future;
            l.f(future3, "future");
            O2.c.d(future3);
            return;
        }
        n nVarU = eQ.u();
        l.f(nVarU, "workManagerImpl.trackers");
        e eVar = new e(nVarU, this);
        eVar.a(C3181o.e(uVarQ));
        String string2 = f().toString();
        l.f(string2, "id.toString()");
        if (!eVar.d(string2)) {
            iVarE.a(O2.c.f6451a, "Constraints not met for delegate " + strM + ". Requesting retry.");
            androidx.work.impl.utils.futures.c<c.a> future4 = this.future;
            l.f(future4, "future");
            O2.c.e(future4);
            return;
        }
        iVarE.a(O2.c.f6451a, "Constraints met for delegate " + strM);
        try {
            c cVar = this.delegate;
            l.d(cVar);
            final q<c.a> qVarM = cVar.m();
            l.f(qVarM, "delegate!!.startWork()");
            qVarM.d(new Runnable() { // from class: O2.b
                @Override // java.lang.Runnable
                public final void run() {
                    ConstraintTrackingWorker.r(this.f6449q, qVarM);
                }
            }, c());
        } catch (Throwable th) {
            iVarE.b(O2.c.f6451a, "Delegated worker " + strM + " threw exception in startWork.", th);
            synchronized (this.lock) {
                try {
                    if (!this.areConstraintsUnmet) {
                        androidx.work.impl.utils.futures.c<c.a> future5 = this.future;
                        l.f(future5, "future");
                        O2.c.d(future5);
                    } else {
                        iVarE.a(O2.c.f6451a, "Constraints were unmet, Retrying.");
                        androidx.work.impl.utils.futures.c<c.a> future6 = this.future;
                        l.f(future6, "future");
                        O2.c.e(future6);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(ConstraintTrackingWorker this$0, q innerFuture) {
        l.g(this$0, "this$0");
        l.g(innerFuture, "$innerFuture");
        synchronized (this$0.lock) {
            try {
                if (this$0.areConstraintsUnmet) {
                    androidx.work.impl.utils.futures.c<c.a> future = this$0.future;
                    l.f(future, "future");
                    O2.c.e(future);
                } else {
                    this$0.future.r(innerFuture);
                }
                p262qc.E e10 = p262qc.E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(ConstraintTrackingWorker this$0) {
        l.g(this$0, "this$0");
        this$0.q();
    }

    @Override // I2.c
    public void b(List<u> workSpecs) {
        l.g(workSpecs, "workSpecs");
        i.e().a(O2.c.f6451a, "Constraints changed for " + workSpecs);
        synchronized (this.lock) {
            this.areConstraintsUnmet = true;
            p262qc.E e10 = p262qc.E.f45250a;
        }
    }

    @Override // I2.c
    public void e(List<u> workSpecs) {
        l.g(workSpecs, "workSpecs");
    }

    @Override // androidx.work.c
    public void k() {
        super.k();
        c cVar = this.delegate;
        if (cVar == null || cVar.i()) {
            return;
        }
        cVar.n();
    }

    @Override // androidx.work.c
    public q<c.a> m() {
        c().execute(new Runnable() { // from class: O2.a
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.s(this.f6448q);
            }
        });
        androidx.work.impl.utils.futures.c<c.a> future = this.future;
        l.f(future, "future");
        return future;
    }
}
