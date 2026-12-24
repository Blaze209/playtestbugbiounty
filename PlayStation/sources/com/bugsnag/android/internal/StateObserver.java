package com.bugsnag.android.internal;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.StateEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/internal/StateObserver;", "", "Lcom/bugsnag/android/StateEvent;", "event", "Lqc/E;", "onStateChange", "(Lcom/bugsnag/android/StateEvent;)V", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public interface StateObserver {
    void onStateChange(StateEvent event);
}
