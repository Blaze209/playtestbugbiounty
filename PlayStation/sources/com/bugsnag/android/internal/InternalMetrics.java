package com.bugsnag.android.internal;

import app.notifee.core.event.BlockStateEvent;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: InternalMetrics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0002H&¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/bugsnag/android/internal/InternalMetrics;", "", "", "", "toJsonableMap", "()Ljava/util/Map;", "differences", "Lqc/E;", "setConfigDifferences", "(Ljava/util/Map;)V", "", "newCallbackCounts", "setCallbackCounts", "callback", "notifyAddCallback", "(Ljava/lang/String;)V", "notifyRemoveCallback", "stringsTrimmed", "charsRemoved", "setMetadataTrimMetrics", "(II)V", "breadcrumbsRemoved", "bytesRemoved", "setBreadcrumbTrimMetrics", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public interface InternalMetrics {
    void notifyAddCallback(String callback);

    void notifyRemoveCallback(String callback);

    void setBreadcrumbTrimMetrics(int breadcrumbsRemoved, int bytesRemoved);

    void setCallbackCounts(Map<String, Integer> newCallbackCounts);

    void setConfigDifferences(Map<String, ? extends Object> differences);

    void setMetadataTrimMetrics(int stringsTrimmed, int charsRemoved);

    Map<String, Object> toJsonableMap();
}
