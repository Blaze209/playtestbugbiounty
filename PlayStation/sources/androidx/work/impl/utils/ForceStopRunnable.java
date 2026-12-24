package androidx.work.impl.utils;

import G2.i;
import G2.s;
import L2.r;
import L2.u;
import L2.v;
import M2.f;
import M2.q;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.a;
import androidx.work.impl.A;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.e;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f21409x = i.i("ForceStopRunnable");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final long f21410y = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f21411q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final E f21412u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final q f21413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21414w = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f21415a = i.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            i.e().j(f21415a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, E e10) {
        this.f21411q = context.getApplicationContext();
        this.f21412u = e10;
        this.f21413v = e10.r();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f21410y;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = e.i(this.f21411q, this.f21412u);
        WorkDatabase workDatabaseV = this.f21412u.v();
        v vVarJ = workDatabaseV.J();
        r rVarI = workDatabaseV.I();
        workDatabaseV.e();
        try {
            List<u> listL = vVarJ.l();
            boolean z10 = (listL == null || listL.isEmpty()) ? false : true;
            if (z10) {
                for (u uVar : listL) {
                    vVarJ.o(s.a.ENQUEUED, uVar.id);
                    vVarJ.d(uVar.id, -1L);
                }
            }
            rVarI.b();
            workDatabaseV.B();
            workDatabaseV.i();
            return z10 || zI;
        } catch (Throwable th) {
            workDatabaseV.i();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            i.e().a(f21409x, "Rescheduling Workers.");
            this.f21412u.z();
            this.f21412u.r().e(false);
        } else if (e()) {
            i.e().a(f21409x, "Application was force-stopped, rescheduling.");
            this.f21412u.z();
            this.f21413v.d(System.currentTimeMillis());
        } else if (zA) {
            i.e().a(f21409x, "Found unfinished work, scheduling it.");
            androidx.work.impl.u.b(this.f21412u.o(), this.f21412u.v(), this.f21412u.t());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    public boolean e() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentD = d(this.f21411q, i10 >= 31 ? 570425344 : 536870912);
            if (i10 >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f21411q.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jA = this.f21413v.a();
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfoA = f.a(historicalProcessExitReasons.get(i11));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jA) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.f21411q);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            i.e().l(f21409x, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            i.e().l(f21409x, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        a aVarO = this.f21412u.o();
        if (TextUtils.isEmpty(aVarO.c())) {
            i.e().a(f21409x, "The default process name was not specified.");
            return true;
        }
        boolean zB = M2.r.b(this.f21411q, aVarO);
        i.e().a(f21409x, "Is default app process = " + zB);
        return zB;
    }

    public boolean h() {
        return this.f21412u.r().b();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (!f()) {
                this.f21412u.y();
                return;
            }
            while (true) {
                try {
                    A.d(this.f21411q);
                    i.e().a(f21409x, "Performing cleanup operations.");
                    try {
                        b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e10) {
                        i10 = this.f21414w + 1;
                        this.f21414w = i10;
                        if (i10 >= 3) {
                            i iVarE = i.e();
                            String str = f21409x;
                            iVarE.d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            p340w0.a<Throwable> aVarE = this.f21412u.o().e();
                            if (aVarE == null) {
                                throw illegalStateException;
                            }
                            i.e().b(str, "Routing exception to the specified exception handler", illegalStateException);
                            aVarE.accept(illegalStateException);
                            break;
                        }
                        i.e().b(f21409x, "Retrying after " + (((long) i10) * 300), e10);
                        i(((long) this.f21414w) * 300);
                    }
                    i.e().b(f21409x, "Retrying after " + (((long) i10) * 300), e10);
                    i(((long) this.f21414w) * 300);
                } catch (SQLiteException e11) {
                    i.e().c(f21409x, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    p340w0.a<Throwable> aVarE2 = this.f21412u.o().e();
                    if (aVarE2 == null) {
                        throw illegalStateException2;
                    }
                    aVarE2.accept(illegalStateException2);
                }
            }
            this.f21412u.y();
        } catch (Throwable th) {
            this.f21412u.y();
            throw th;
        }
    }
}
