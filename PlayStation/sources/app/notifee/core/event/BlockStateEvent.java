package app.notifee.core.event;

import android.os.Bundle;
import app.notifee.core.KeepForSdk;
import app.notifee.core.interfaces.MethodCallResult;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class BlockStateEvent {

    @KeepForSdk
    public static final int TYPE_APP_BLOCKED = 4;

    @KeepForSdk
    public static final int TYPE_CHANNEL_BLOCKED = 5;

    @KeepForSdk
    public static final int TYPE_CHANNEL_GROUP_BLOCKED = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f21498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MethodCallResult<Void> f21499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21500e = false;

    public BlockStateEvent(int i10, Bundle bundle, boolean z10, MethodCallResult<Void> methodCallResult) {
        this.f21496a = i10;
        this.f21499d = methodCallResult;
        this.f21497b = z10;
        this.f21498c = bundle;
    }

    @KeepForSdk
    public Bundle getChannelOrGroupBundle() {
        return this.f21498c;
    }

    @KeepForSdk
    public int getType() {
        return this.f21496a;
    }

    @KeepForSdk
    public boolean isBlocked() {
        return this.f21497b;
    }

    @KeepForSdk
    public void setCompletionResult() {
        if (this.f21500e) {
            return;
        }
        this.f21500e = true;
        this.f21499d.onComplete(null, null);
    }
}
