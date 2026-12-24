package androidx.work.impl.background.systemalarm;

import G2.i;
import L2.SystemIdInfo;
import L2.WorkGenerationalId;
import L2.j;
import L2.l;
import M2.k;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: Alarms.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21289a = i.i("Alarms");

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Alarms.java */
    static class C0266a {
        static void a(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
            alarmManager.setExact(i10, j10, pendingIntent);
        }
    }

    public static void a(Context context, WorkDatabase workDatabase, WorkGenerationalId workGenerationalId) {
        j jVarG = workDatabase.G();
        SystemIdInfo systemIdInfoB = jVarG.b(workGenerationalId);
        if (systemIdInfoB != null) {
            b(context, workGenerationalId, systemIdInfoB.systemId);
            i.e().a(f21289a, "Removing SystemIdInfo for workSpecId (" + workGenerationalId + ")");
            jVarG.e(workGenerationalId);
        }
    }

    private static void b(Context context, WorkGenerationalId workGenerationalId, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.c(context, workGenerationalId), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        i.e().a(f21289a, "Cancelling existing alarm with (workSpecId, systemId) (" + workGenerationalId + ", " + i10 + ")");
        alarmManager.cancel(service);
    }

    public static void c(Context context, WorkDatabase workDatabase, WorkGenerationalId workGenerationalId, long j10) {
        j jVarG = workDatabase.G();
        SystemIdInfo systemIdInfoB = jVarG.b(workGenerationalId);
        if (systemIdInfoB != null) {
            b(context, workGenerationalId, systemIdInfoB.systemId);
            d(context, workGenerationalId, systemIdInfoB.systemId, j10);
        } else {
            int iC = new k(workDatabase).c();
            jVarG.c(l.a(workGenerationalId, iC));
            d(context, workGenerationalId, iC, j10);
        }
    }

    private static void d(Context context, WorkGenerationalId workGenerationalId, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.c(context, workGenerationalId), 201326592);
        if (alarmManager != null) {
            C0266a.a(alarmManager, 0, j10, service);
        }
    }
}
