package androidx.work.impl.background.systemjob;

import G2.i;
import L2.WorkGenerationalId;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1704e;
import androidx.work.impl.v;
import androidx.work.impl.w;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC1704e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f21331w = i.i("SystemJobService");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private E f21332q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map<WorkGenerationalId, JobParameters> f21333u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final w f21334v = new w();

    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    private static WorkGenerationalId b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.InterfaceC1704e
    /* JADX INFO: renamed from: a */
    public void l(WorkGenerationalId workGenerationalId, boolean z10) {
        JobParameters jobParametersRemove;
        i.e().a(f21331w, workGenerationalId.getWorkSpecId() + " executed on JobScheduler");
        synchronized (this.f21333u) {
            jobParametersRemove = this.f21333u.remove(workGenerationalId);
        }
        this.f21334v.b(workGenerationalId);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            E eQ = E.q(getApplicationContext());
            this.f21332q = eQ;
            eQ.s().g(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            i.e().k(f21331w, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        E e10 = this.f21332q;
        if (e10 != null) {
            e10.s().n(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f21332q == null) {
            i.e().a(f21331w, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdB = b(jobParameters);
        if (workGenerationalIdB == null) {
            i.e().c(f21331w, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f21333u) {
            try {
                if (this.f21333u.containsKey(workGenerationalIdB)) {
                    i.e().a(f21331w, "Job is already being executed by SystemJobService: " + workGenerationalIdB);
                    return false;
                }
                i.e().a(f21331w, "onStartJob for " + workGenerationalIdB);
                this.f21333u.put(workGenerationalIdB, jobParameters);
                int i10 = Build.VERSION.SDK_INT;
                WorkerParameters.a aVar = new WorkerParameters.a();
                if (a.b(jobParameters) != null) {
                    aVar.f21158b = Arrays.asList(a.b(jobParameters));
                }
                if (a.a(jobParameters) != null) {
                    aVar.f21157a = Arrays.asList(a.a(jobParameters));
                }
                if (i10 >= 28) {
                    aVar.f21159c = b.a(jobParameters);
                }
                this.f21332q.C(this.f21334v.d(workGenerationalIdB), aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f21332q == null) {
            i.e().a(f21331w, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdB = b(jobParameters);
        if (workGenerationalIdB == null) {
            i.e().c(f21331w, "WorkSpec id not found!");
            return false;
        }
        i.e().a(f21331w, "onStopJob for " + workGenerationalIdB);
        synchronized (this.f21333u) {
            this.f21333u.remove(workGenerationalIdB);
        }
        v vVarB = this.f21334v.b(workGenerationalIdB);
        if (vVarB != null) {
            this.f21332q.E(vVarB);
        }
        return !this.f21332q.s().j(workGenerationalIdB.getWorkSpecId());
    }
}
