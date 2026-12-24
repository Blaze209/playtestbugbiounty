package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: FeatureFlagAware.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\bJ\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/bugsnag/android/FeatureFlagAware;", "", "", "name", "Lqc/E;", "addFeatureFlag", "(Ljava/lang/String;)V", "variant", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/bugsnag/android/FeatureFlag;", "featureFlags", "addFeatureFlags", "(Ljava/lang/Iterable;)V", "clearFeatureFlag", "clearFeatureFlags", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public interface FeatureFlagAware {
    void addFeatureFlag(String name);

    void addFeatureFlag(String name, String variant);

    void addFeatureFlags(Iterable<FeatureFlag> featureFlags);

    void clearFeatureFlag(String name);

    void clearFeatureFlags();
}
