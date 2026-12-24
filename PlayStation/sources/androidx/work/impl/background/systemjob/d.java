package androidx.work.impl.background.systemjob;

import G2.i;
import G2.j;
import L2.u;
import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import java.util.Iterator;

/* JADX INFO: compiled from: SystemJobInfoConverter.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21335b = i.i("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ComponentName f21336a;

    /* JADX INFO: compiled from: SystemJobInfoConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21337a;

        static {
            int[] iArr = new int[j.values().length];
            f21337a = iArr;
            try {
                iArr[j.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21337a[j.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21337a[j.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21337a[j.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21337a[j.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    d(Context context) {
        this.f21336a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    private static JobInfo.TriggerContentUri b(G2.b.C0043b c0043b) {
        return new JobInfo.TriggerContentUri(c0043b.getUri(), c0043b.getIsTriggeredForDescendants() ? 1 : 0);
    }

    static int c(j jVar) {
        int i10 = a.f21337a[jVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        i.e().a(f21335b, "API version too low. Cannot convert network type value " + jVar);
        return 1;
    }

    static void d(JobInfo.Builder builder, j jVar) {
        if (Build.VERSION.SDK_INT < 30 || jVar != j.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(jVar));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(u uVar, int i10) {
        G2.b bVar = uVar.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", uVar.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", uVar.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", uVar.j());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f21336a).setRequiresCharging(bVar.getRequiresCharging()).setRequiresDeviceIdle(bVar.getRequiresDeviceIdle()).setExtras(persistableBundle);
        d(extras, bVar.getRequiredNetworkType());
        if (!bVar.getRequiresDeviceIdle()) {
            extras.setBackoffCriteria(uVar.backoffDelayDuration, uVar.backoffPolicy == G2.a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(uVar.c() - System.currentTimeMillis(), 0L);
        if (Build.VERSION.SDK_INT <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!uVar.expedited) {
            extras.setImportantWhileForeground(true);
        }
        if (bVar.e()) {
            Iterator<G2.b.C0043b> it = bVar.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(bVar.getContentTriggerUpdateDelayMillis());
            extras.setTriggerContentMaxDelay(bVar.getContentTriggerMaxDelayMillis());
        }
        extras.setPersisted(false);
        int i11 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(bVar.getRequiresBatteryNotLow());
        extras.setRequiresStorageNotLow(bVar.getRequiresStorageNotLow());
        boolean z10 = uVar.runAttemptCount > 0;
        boolean z11 = jMax > 0;
        if (i11 >= 31 && uVar.expedited && !z10 && !z11) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
