package app.notifee.core.event;

import app.notifee.core.KeepForSdk;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class ForegroundServiceEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationModel f21501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodCallResult<Void> f21502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21503c = false;

    public ForegroundServiceEvent(NotificationModel notificationModel, MethodCallResult<Void> methodCallResult) {
        this.f21501a = notificationModel;
        this.f21502b = methodCallResult;
    }

    @KeepForSdk
    public NotificationModel getNotification() {
        return this.f21501a;
    }

    @KeepForSdk
    public void setCompletionResult() {
        if (this.f21503c) {
            return;
        }
        this.f21503c = true;
        this.f21502b.onComplete(null, null);
    }
}
