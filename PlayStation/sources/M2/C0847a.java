package M2;

import android.app.Application;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: renamed from: M2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProcessUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LM2/a;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "processName", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
final class C0847a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0847a f5827a = new C0847a();

    private C0847a() {
    }

    public final String a() {
        String processName = Application.getProcessName();
        kotlin.jvm.internal.l.f(processName, "getProcessName()");
        return processName;
    }
}
