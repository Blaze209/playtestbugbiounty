package androidx.work.impl;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: renamed from: androidx.work.impl.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WorkDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/work/impl/c;", "Lt2/r$b;", "<init>", "()V", "Lx2/g;", "db", "Lqc/E;", "c", "(Lx2/g;)V", "", "e", "()Ljava/lang/String;", "pruneSQL", "", "d", "()J", "pruneDate", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class C1702c extends t2.r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1702c f21343a = new C1702c();

    private C1702c() {
    }

    private final String e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // t2.r.b
    public void c(p357x2.g db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        super.c(db2);
        db2.s();
        try {
            db2.E(e());
            db2.q0();
        } finally {
            db2.H0();
        }
    }

    public final long d() {
        return System.currentTimeMillis() - z.f21464a;
    }
}
