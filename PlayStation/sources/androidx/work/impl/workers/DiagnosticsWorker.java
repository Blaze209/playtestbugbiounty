package androidx.work.impl.workers;

import G2.i;
import L2.j;
import L2.o;
import L2.u;
import L2.v;
import L2.z;
import O2.d;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import app.notifee.core.event.NotificationEvent;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "o", "()Landroidx/work/c$a;", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        l.g(context, "context");
        l.g(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public c.a o() {
        E eQ = E.q(a());
        l.f(eQ, "getInstance(applicationContext)");
        WorkDatabase workDatabaseV = eQ.v();
        l.f(workDatabaseV, "workManager.workDatabase");
        v vVarJ = workDatabaseV.J();
        o oVarH = workDatabaseV.H();
        z zVarK = workDatabaseV.K();
        j jVarG = workDatabaseV.G();
        List<u> listG = vVarJ.g(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<u> listL = vVarJ.l();
        List<u> listW = vVarJ.w(200);
        if (!listG.isEmpty()) {
            i.e().f(d.f6452a, "Recently completed work:\n\n");
            i.e().f(d.f6452a, d.d(oVarH, zVarK, jVarG, listG));
        }
        if (!listL.isEmpty()) {
            i.e().f(d.f6452a, "Running work:\n\n");
            i.e().f(d.f6452a, d.d(oVarH, zVarK, jVarG, listL));
        }
        if (!listW.isEmpty()) {
            i.e().f(d.f6452a, "Enqueued work:\n\n");
            i.e().f(d.f6452a, d.d(oVarH, zVarK, jVarG, listW));
        }
        c.a aVarC = c.a.c();
        l.f(aVarC, "success()");
        return aVarC;
    }
}
