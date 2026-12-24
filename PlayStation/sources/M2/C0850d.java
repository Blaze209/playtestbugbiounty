package M2;

import app.notifee.core.event.NotificationEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: M2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnqueueUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "Landroidx/work/impl/t;", "schedulers", "LL2/u;", "workSpec", "a", "(Ljava/util/List;LL2/u;)LL2/u;", "work-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class C0850d {
    public static final L2.u a(List<? extends androidx.work.impl.t> schedulers, L2.u workSpec) {
        kotlin.jvm.internal.l.g(schedulers, "schedulers");
        kotlin.jvm.internal.l.g(workSpec, "workSpec");
        return workSpec;
    }
}
