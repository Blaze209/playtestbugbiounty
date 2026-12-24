package L2;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LL2/u;", "LL2/m;", "a", "(LL2/u;)LL2/m;", "work-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class x {
    public static final WorkGenerationalId a(u uVar) {
        kotlin.jvm.internal.l.g(uVar, "<this>");
        return new WorkGenerationalId(uVar.id, uVar.getGeneration());
    }
}
