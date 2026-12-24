package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: CallbackAware.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/CallbackAware;", "", "Lcom/bugsnag/android/OnErrorCallback;", "onError", "Lqc/E;", "addOnError", "(Lcom/bugsnag/android/OnErrorCallback;)V", "removeOnError", "Lcom/bugsnag/android/OnBreadcrumbCallback;", "onBreadcrumb", "addOnBreadcrumb", "(Lcom/bugsnag/android/OnBreadcrumbCallback;)V", "removeOnBreadcrumb", "Lcom/bugsnag/android/OnSessionCallback;", "onSession", "addOnSession", "(Lcom/bugsnag/android/OnSessionCallback;)V", "removeOnSession", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public interface CallbackAware {
    void addOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb);

    void addOnError(OnErrorCallback onError);

    void addOnSession(OnSessionCallback onSession);

    void removeOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb);

    void removeOnError(OnErrorCallback onError);

    void removeOnSession(OnSessionCallback onSession);
}
