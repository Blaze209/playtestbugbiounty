package p297t2;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p357x2.k;

/* JADX INFO: compiled from: EntityDeletionOrUpdateAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lt2/h;", "T", "Lt2/x;", "Lt2/r;", "database", "<init>", "(Lt2/r;)V", "Lx2/k;", "statement", "entity", "Lqc/E;", "i", "(Lx2/k;Ljava/lang/Object;)V", "", "j", "(Ljava/lang/Object;)I", "room-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public abstract class h<T> extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r database) {
        super(database);
        l.g(database, "database");
    }

    protected abstract void i(k statement, T entity);

    public final int j(T entity) {
        k kVarB = b();
        try {
            i(kVarB, entity);
            return kVarB.O();
        } finally {
            h(kVarB);
        }
    }
}
