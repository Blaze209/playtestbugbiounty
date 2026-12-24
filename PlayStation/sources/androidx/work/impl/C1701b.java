package androidx.work.impl;

import android.content.ContentValues;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: renamed from: androidx.work.impl.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/b;", "Lu2/a;", "<init>", "()V", "Lx2/g;", "db", "Lqc/E;", "a", "(Lx2/g;)V", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class C1701b implements p312u2.a {
    @Override // p312u2.a
    public void a(p357x2.g db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.E("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        db2.u0("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }
}
