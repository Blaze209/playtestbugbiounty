package p372y2;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p357x2.h;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelperFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ly2/f;", "Lx2/h$c;", "<init>", "()V", "Lx2/h$b;", "configuration", "Lx2/h;", "a", "(Lx2/h$b;)Lx2/h;", "sqlite-framework_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class f implements h.c {
    @Override // x2.h.c
    public h a(h.b configuration) {
        l.g(configuration, "configuration");
        return new d(configuration.context, configuration.name, configuration.callback, configuration.useNoBackupDirectory, configuration.allowDataLossOnRecovery);
    }
}
