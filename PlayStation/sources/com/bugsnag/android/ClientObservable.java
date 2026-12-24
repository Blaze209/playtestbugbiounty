package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.StateObserver;
import com.bugsnag.android.internal.dag.Provider;
import java.util.Iterator;

/* JADX INFO: compiled from: ClientObservable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/bugsnag/android/ClientObservable;", "Lcom/bugsnag/android/BaseObservable;", "<init>", "()V", "", "orientation", "Lqc/E;", "postOrientationChange", "(Ljava/lang/String;)V", "Lcom/bugsnag/android/internal/ImmutableConfig;", "conf", "lastRunInfoPath", "", "consecutiveLaunchCrashes", "postNdkInstall", "(Lcom/bugsnag/android/internal/ImmutableConfig;Ljava/lang/String;I)V", "postNdkDeliverPending", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ClientObservable extends BaseObservable {
    public final void postNdkDeliverPending() {
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        StateEvent.DeliverPending deliverPending = StateEvent.DeliverPending.INSTANCE;
        Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
        while (it.hasNext()) {
            ((StateObserver) it.next()).onStateChange(deliverPending);
        }
    }

    public final void postNdkInstall(ImmutableConfig conf, String lastRunInfoPath, int consecutiveLaunchCrashes) {
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        String apiKey = conf.getApiKey();
        boolean ndkCrashes = conf.getEnabledErrorTypes().getNdkCrashes();
        String appVersion = conf.getAppVersion();
        Provider<String> buildUuid = conf.getBuildUuid();
        StateEvent.Install install = new StateEvent.Install(apiKey, ndkCrashes, appVersion, buildUuid == null ? null : buildUuid.getOrNull(), conf.getReleaseStage(), lastRunInfoPath, consecutiveLaunchCrashes, conf.getSendThreads(), conf.getMaxBreadcrumbs());
        Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
        while (it.hasNext()) {
            ((StateObserver) it.next()).onStateChange(install);
        }
    }

    public final void postOrientationChange(String orientation) {
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        StateEvent.UpdateOrientation updateOrientation = new StateEvent.UpdateOrientation(orientation);
        Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
        while (it.hasNext()) {
            ((StateObserver) it.next()).onStateChange(updateOrientation);
        }
    }
}
