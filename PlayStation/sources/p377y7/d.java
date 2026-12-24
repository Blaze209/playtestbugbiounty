package p377y7;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p272r7.o;
import p332v7.a;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3351d f49909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f49910c;

    public d(Context context, InterfaceC3351d interfaceC3351d, f fVar) {
        this.f49908a = context;
        this.f49909b = interfaceC3351d;
        this.f49910c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                return i12 >= i11;
            }
        }
        return false;
    }

    @Override // p377y7.x
    public void a(o oVar, int i10) {
        b(oVar, i10, false);
    }

    @Override // p377y7.x
    public void b(o oVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f49908a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f49908a.getSystemService("jobscheduler");
        int iC = c(oVar);
        if (!z10 && d(jobScheduler, iC, i10)) {
            a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long jU0 = this.f49909b.U0(oVar);
        JobInfo.Builder builderC = this.f49910c.c(new JobInfo.Builder(iC, componentName), oVar.d(), jU0, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", C7.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(iC), Long.valueOf(this.f49910c.g(oVar.d(), jU0, i10)), Long.valueOf(jU0), Integer.valueOf(i10));
        jobScheduler.schedule(builderC.build());
    }

    int c(o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f49908a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(C7.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
