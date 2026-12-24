package M2;

import androidx.work.impl.WorkDatabase;
import app.notifee.core.event.NotificationEvent;
import java.util.concurrent.Callable;
import kotlin.Metadata;

/* JADX INFO: compiled from: IdGenerator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LM2/k;", "", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", "", "minInclusive", "maxInclusive", "e", "(II)I", "c", "()I", "a", "Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final WorkDatabase workDatabase;

    public k(WorkDatabase workDatabase) {
        kotlin.jvm.internal.l.g(workDatabase, "workDatabase");
        this.workDatabase = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer d(k this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        return Integer.valueOf(l.d(this$0.workDatabase, "next_alarm_manager_id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer f(k this$0, int i10, int i11) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        int iD = l.d(this$0.workDatabase, "next_job_scheduler_id");
        if (i10 > iD || iD > i11) {
            l.e(this$0.workDatabase, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iD;
        }
        return Integer.valueOf(i10);
    }

    public final int c() {
        Object objZ = this.workDatabase.z(new Callable() { // from class: M2.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.d(this.f5839a);
            }
        });
        kotlin.jvm.internal.l.f(objZ, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) objZ).intValue();
    }

    public final int e(final int minInclusive, final int maxInclusive) {
        Object objZ = this.workDatabase.z(new Callable() { // from class: M2.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.f(this.f5840a, minInclusive, maxInclusive);
            }
        });
        kotlin.jvm.internal.l.f(objZ, "workDatabase.runInTransa…            id\n        })");
        return ((Number) objZ).intValue();
    }
}
