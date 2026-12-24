package androidx.work.impl.background.systemjob;

import G2.i;
import G2.m;
import G2.s;
import L2.SystemIdInfo;
import L2.WorkGenerationalId;
import L2.l;
import L2.u;
import L2.v;
import L2.x;
import M2.k;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements t {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f21338x = i.i("SystemJobScheduler");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f21339q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final JobScheduler f21340u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final E f21341v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d f21342w;

    public e(Context context, E e10) {
        this(context, e10, (JobScheduler) context.getSystemService("jobscheduler"), new d(context));
    }

    public static void a(Context context) {
        List<JobInfo> listG;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listG = g(context, jobScheduler)) == null || listG.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listG.iterator();
        while (it.hasNext()) {
            b(jobScheduler, it.next().getId());
        }
    }

    private static void b(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            i.e().d(f21338x, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    private static List<Integer> e(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            WorkGenerationalId workGenerationalIdH = h(jobInfo);
            if (workGenerationalIdH != null && str.equals(workGenerationalIdH.getWorkSpecId())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List<JobInfo> g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            i.e().d(f21338x, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static WorkGenerationalId h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, E e10) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        List<String> listA = e10.v().G().a();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                WorkGenerationalId workGenerationalIdH = h(jobInfo);
                if (workGenerationalIdH != null) {
                    hashSet.add(workGenerationalIdH.getWorkSpecId());
                } else {
                    b(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listA.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                i.e().a(f21338x, "Reconciling jobs");
                z10 = true;
                break;
            }
        }
        if (z10) {
            WorkDatabase workDatabaseV = e10.v();
            workDatabaseV.e();
            try {
                v vVarJ = workDatabaseV.J();
                Iterator<String> it2 = listA.iterator();
                while (it2.hasNext()) {
                    vVarJ.d(it2.next(), -1L);
                }
                workDatabaseV.B();
            } finally {
                workDatabaseV.i();
            }
        }
        return z10;
    }

    @Override // androidx.work.impl.t
    public boolean c() {
        return true;
    }

    @Override // androidx.work.impl.t
    public void d(String str) {
        List<Integer> listE = e(this.f21339q, this.f21340u, str);
        if (listE == null || listE.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listE.iterator();
        while (it.hasNext()) {
            b(this.f21340u, it.next().intValue());
        }
        this.f21341v.v().G().f(str);
    }

    @Override // androidx.work.impl.t
    public void f(u... uVarArr) {
        WorkDatabase workDatabaseV = this.f21341v.v();
        k kVar = new k(workDatabaseV);
        for (u uVar : uVarArr) {
            workDatabaseV.e();
            try {
                u uVarQ = workDatabaseV.J().q(uVar.id);
                if (uVarQ == null) {
                    i.e().k(f21338x, "Skipping scheduling " + uVar.id + " because it's no longer in the DB");
                    workDatabaseV.B();
                } else if (uVarQ.state != s.a.ENQUEUED) {
                    i.e().k(f21338x, "Skipping scheduling " + uVar.id + " because it is no longer enqueued");
                    workDatabaseV.B();
                } else {
                    WorkGenerationalId workGenerationalIdA = x.a(uVar);
                    SystemIdInfo systemIdInfoB = workDatabaseV.G().b(workGenerationalIdA);
                    int iE = systemIdInfoB != null ? systemIdInfoB.systemId : kVar.e(this.f21341v.o().i(), this.f21341v.o().g());
                    if (systemIdInfoB == null) {
                        this.f21341v.v().G().c(l.a(workGenerationalIdA, iE));
                    }
                    j(uVar, iE);
                    workDatabaseV.B();
                }
                workDatabaseV.i();
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    public void j(u uVar, int i10) {
        JobInfo jobInfoA = this.f21342w.a(uVar, i10);
        i iVarE = i.e();
        String str = f21338x;
        iVarE.a(str, "Scheduling work ID " + uVar.id + "Job ID " + i10);
        try {
            if (this.f21340u.schedule(jobInfoA) == 0) {
                i.e().k(str, "Unable to schedule work ID " + uVar.id);
                if (uVar.expedited && uVar.outOfQuotaPolicy == m.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    uVar.expedited = false;
                    i.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", uVar.id));
                    j(uVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List<JobInfo> listG = g(this.f21339q, this.f21340u);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.f21341v.v().J().i().size()), Integer.valueOf(this.f21341v.o().h()));
            i.e().c(f21338x, str2);
            IllegalStateException illegalStateException = new IllegalStateException(str2, e10);
            p340w0.a<Throwable> aVarL = this.f21341v.o().l();
            if (aVarL == null) {
                throw illegalStateException;
            }
            aVarL.accept(illegalStateException);
        } catch (Throwable th) {
            i.e().d(f21338x, "Unable to schedule " + uVar, th);
        }
    }

    public e(Context context, E e10, JobScheduler jobScheduler, d dVar) {
        this.f21339q = context;
        this.f21341v = e10;
        this.f21340u = jobScheduler;
        this.f21342w = dVar;
    }
}
