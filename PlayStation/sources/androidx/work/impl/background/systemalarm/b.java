package androidx.work.impl.background.systemalarm;

import G2.i;
import L2.WorkGenerationalId;
import L2.u;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.InterfaceC1704e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.v;
import androidx.work.impl.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements InterfaceC1704e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f21290x = i.i("CommandHandler");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f21291q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map<WorkGenerationalId, f> f21292u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f21293v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final w f21294w;

    b(Context context, w wVar) {
        this.f21291q = context;
        this.f21294w = wVar;
    }

    static Intent b(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent c(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return q(intent, workGenerationalId);
    }

    static Intent d(Context context, WorkGenerationalId workGenerationalId, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return q(intent, workGenerationalId);
    }

    static Intent e(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return q(intent, workGenerationalId);
    }

    static Intent f(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return q(intent, workGenerationalId);
    }

    private void g(Intent intent, int i10, g gVar) {
        i.e().a(f21290x, "Handling constraints changed " + intent);
        new c(this.f21291q, i10, gVar).a();
    }

    private void h(Intent intent, int i10, g gVar) {
        synchronized (this.f21293v) {
            try {
                WorkGenerationalId workGenerationalIdP = p(intent);
                i iVarE = i.e();
                String str = f21290x;
                iVarE.a(str, "Handing delay met for " + workGenerationalIdP);
                if (this.f21292u.containsKey(workGenerationalIdP)) {
                    i.e().a(str, "WorkSpec " + workGenerationalIdP + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    f fVar = new f(this.f21291q, i10, gVar, this.f21294w.d(workGenerationalIdP));
                    this.f21292u.put(workGenerationalIdP, fVar);
                    fVar.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(Intent intent, int i10) {
        WorkGenerationalId workGenerationalIdP = p(intent);
        boolean z10 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        i.e().a(f21290x, "Handling onExecutionCompleted " + intent + ", " + i10);
        l(workGenerationalIdP, z10);
    }

    private void j(Intent intent, int i10, g gVar) {
        i.e().a(f21290x, "Handling reschedule " + intent + ", " + i10);
        gVar.g().z();
    }

    private void k(Intent intent, int i10, g gVar) {
        WorkGenerationalId workGenerationalIdP = p(intent);
        i iVarE = i.e();
        String str = f21290x;
        iVarE.a(str, "Handling schedule work for " + workGenerationalIdP);
        WorkDatabase workDatabaseV = gVar.g().v();
        workDatabaseV.e();
        try {
            u uVarQ = workDatabaseV.J().q(workGenerationalIdP.getWorkSpecId());
            if (uVarQ == null) {
                i.e().k(str, "Skipping scheduling " + workGenerationalIdP + " because it's no longer in the DB");
                return;
            }
            if (uVarQ.state.d()) {
                i.e().k(str, "Skipping scheduling " + workGenerationalIdP + "because it is finished.");
                return;
            }
            long jC = uVarQ.c();
            if (uVarQ.h()) {
                i.e().a(str, "Opportunistically setting an alarm for " + workGenerationalIdP + "at " + jC);
                a.c(this.f21291q, workDatabaseV, workGenerationalIdP, jC);
                gVar.f().a().execute(new g.b(gVar, b(this.f21291q), i10));
            } else {
                i.e().a(str, "Setting up Alarms for " + workGenerationalIdP + "at " + jC);
                a.c(this.f21291q, workDatabaseV, workGenerationalIdP, jC);
            }
            workDatabaseV.B();
        } finally {
            workDatabaseV.i();
        }
    }

    private void l(Intent intent, g gVar) {
        List<v> listC;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i10 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listC = new ArrayList<>(1);
            v vVarB = this.f21294w.b(new WorkGenerationalId(string, i10));
            if (vVarB != null) {
                listC.add(vVarB);
            }
        } else {
            listC = this.f21294w.c(string);
        }
        for (v vVar : listC) {
            i.e().a(f21290x, "Handing stopWork work for " + string);
            gVar.g().E(vVar);
            a.a(this.f21291q, gVar.g().v(), vVar.getId());
            gVar.l(vVar.getId(), false);
        }
    }

    private static boolean m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static WorkGenerationalId p(Intent intent) {
        return new WorkGenerationalId(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent q(Intent intent, WorkGenerationalId workGenerationalId) {
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_WORKSPEC_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    @Override // androidx.work.impl.InterfaceC1704e
    /* JADX INFO: renamed from: a */
    public void l(WorkGenerationalId workGenerationalId, boolean z10) {
        synchronized (this.f21293v) {
            try {
                f fVarRemove = this.f21292u.remove(workGenerationalId);
                this.f21294w.b(workGenerationalId);
                if (fVarRemove != null) {
                    fVarRemove.h(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean n() {
        boolean z10;
        synchronized (this.f21293v) {
            z10 = !this.f21292u.isEmpty();
        }
        return z10;
    }

    void o(Intent intent, int i10, g gVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i10, gVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i10, gVar);
            return;
        }
        if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            i.e().c(f21290x, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i10, gVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i10, gVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, gVar);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i10);
            return;
        }
        i.e().k(f21290x, "Ignoring intent " + intent);
    }
}
