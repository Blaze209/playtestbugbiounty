package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.InternalMetrics;
import com.bugsnag.android.internal.InternalMetricsNoop;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CallbackState.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\r\b\u0080\b\u0018\u0000 U2\u00020\u0001:\u0001UBG\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\"J\u0015\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b'\u0010&J\u0015\u0010(\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b(\u0010&J\u001d\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020-2\u0006\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020-2\u0006\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b8\u0010/J#\u00108\u001a\u00020-2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020)092\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b8\u0010;J\r\u0010<\u001a\u00020\u0000¢\u0006\u0004\b<\u0010=J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b@\u0010?J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\bA\u0010?J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\bB\u0010CJP\u0010<\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b<\u0010DJ\u0010\u0010E\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\bG\u0010HJ\u001a\u0010K\u001a\u00020-2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bK\u0010LR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010M\u001a\u0004\bN\u0010?R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010M\u001a\u0004\bO\u0010?R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010M\u001a\u0004\bP\u0010?R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010Q\u001a\u0004\bR\u0010CR\u0016\u0010S\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lcom/bugsnag/android/CallbackState;", "Lcom/bugsnag/android/CallbackAware;", "", "Lcom/bugsnag/android/OnErrorCallback;", "onErrorTasks", "Lcom/bugsnag/android/OnBreadcrumbCallback;", "onBreadcrumbTasks", "Lcom/bugsnag/android/OnSessionCallback;", "onSessionTasks", "", "Lcom/bugsnag/android/OnSendCallback;", "onSendTasks", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/List;)V", "", "", "", "getCallbackCounts", "()Ljava/util/Map;", "Lcom/bugsnag/android/internal/InternalMetrics;", "metrics", "Lqc/E;", "setInternalMetrics", "(Lcom/bugsnag/android/internal/InternalMetrics;)V", CallbackState.onErrorName, "addOnError", "(Lcom/bugsnag/android/OnErrorCallback;)V", "removeOnError", CallbackState.onBreadcrumbName, "addOnBreadcrumb", "(Lcom/bugsnag/android/OnBreadcrumbCallback;)V", "removeOnBreadcrumb", CallbackState.onSessionName, "addOnSession", "(Lcom/bugsnag/android/OnSessionCallback;)V", "removeOnSession", "onSend", "addOnSend", "(Lcom/bugsnag/android/OnSendCallback;)V", "addPreOnSend", "removeOnSend", "Lcom/bugsnag/android/Event;", "event", "Lcom/bugsnag/android/Logger;", "logger", "", "runOnErrorTasks", "(Lcom/bugsnag/android/Event;Lcom/bugsnag/android/Logger;)Z", "Lcom/bugsnag/android/Breadcrumb;", "breadcrumb", "runOnBreadcrumbTasks", "(Lcom/bugsnag/android/Breadcrumb;Lcom/bugsnag/android/Logger;)Z", "Lcom/bugsnag/android/Session;", "session", "runOnSessionTasks", "(Lcom/bugsnag/android/Session;Lcom/bugsnag/android/Logger;)Z", "runOnSendTasks", "Lkotlin/Function0;", "eventSource", "(LFc/a;Lcom/bugsnag/android/Logger;)Z", "copy", "()Lcom/bugsnag/android/CallbackState;", "component1", "()Ljava/util/Collection;", "component2", "component3", "component4", "()Ljava/util/List;", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/List;)Lcom/bugsnag/android/CallbackState;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Collection;", "getOnErrorTasks", "getOnBreadcrumbTasks", "getOnSessionTasks", "Ljava/util/List;", "getOnSendTasks", "internalMetrics", "Lcom/bugsnag/android/internal/InternalMetrics;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final /* data */ class CallbackState implements CallbackAware {
    private static final String onBreadcrumbName = "onBreadcrumb";
    private static final String onErrorName = "onError";
    private static final String onSendName = "onSendError";
    private static final String onSessionName = "onSession";
    private InternalMetrics internalMetrics;
    private final Collection<OnBreadcrumbCallback> onBreadcrumbTasks;
    private final Collection<OnErrorCallback> onErrorTasks;
    private final List<OnSendCallback> onSendTasks;
    private final Collection<OnSessionCallback> onSessionTasks;

    public CallbackState() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallbackState copy$default(CallbackState callbackState, Collection collection, Collection collection2, Collection collection3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            collection = callbackState.onErrorTasks;
        }
        if ((i10 & 2) != 0) {
            collection2 = callbackState.onBreadcrumbTasks;
        }
        if ((i10 & 4) != 0) {
            collection3 = callbackState.onSessionTasks;
        }
        if ((i10 & 8) != 0) {
            list = callbackState.onSendTasks;
        }
        return callbackState.copy(collection, collection2, collection3, list);
    }

    private final Map<String, Integer> getCallbackCounts() {
        HashMap map = new HashMap();
        if (getOnBreadcrumbTasks().size() > 0) {
            map.put(onBreadcrumbName, Integer.valueOf(getOnBreadcrumbTasks().size()));
        }
        if (getOnErrorTasks().size() > 0) {
            map.put(onErrorName, Integer.valueOf(getOnErrorTasks().size()));
        }
        if (getOnSendTasks().size() > 0) {
            map.put(onSendName, Integer.valueOf(getOnSendTasks().size()));
        }
        if (getOnSessionTasks().size() > 0) {
            map.put(onSessionName, Integer.valueOf(getOnSessionTasks().size()));
        }
        return map;
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb) {
        if (this.onBreadcrumbTasks.add(onBreadcrumb)) {
            this.internalMetrics.notifyAddCallback(onBreadcrumbName);
        }
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnError(OnErrorCallback onError) {
        if (this.onErrorTasks.add(onError)) {
            this.internalMetrics.notifyAddCallback(onErrorName);
        }
    }

    public final void addOnSend(OnSendCallback onSend) {
        if (this.onSendTasks.add(onSend)) {
            this.internalMetrics.notifyAddCallback(onSendName);
        }
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnSession(OnSessionCallback onSession) {
        if (this.onSessionTasks.add(onSession)) {
            this.internalMetrics.notifyAddCallback(onSessionName);
        }
    }

    public final void addPreOnSend(OnSendCallback onSend) {
        this.onSendTasks.add(0, onSend);
        this.internalMetrics.notifyAddCallback(onSendName);
    }

    public final Collection<OnErrorCallback> component1() {
        return this.onErrorTasks;
    }

    public final Collection<OnBreadcrumbCallback> component2() {
        return this.onBreadcrumbTasks;
    }

    public final Collection<OnSessionCallback> component3() {
        return this.onSessionTasks;
    }

    public final List<OnSendCallback> component4() {
        return this.onSendTasks;
    }

    public final CallbackState copy(Collection<OnErrorCallback> onErrorTasks, Collection<OnBreadcrumbCallback> onBreadcrumbTasks, Collection<OnSessionCallback> onSessionTasks, List<OnSendCallback> onSendTasks) {
        return new CallbackState(onErrorTasks, onBreadcrumbTasks, onSessionTasks, onSendTasks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallbackState)) {
            return false;
        }
        CallbackState callbackState = (CallbackState) other;
        return kotlin.jvm.internal.l.c(this.onErrorTasks, callbackState.onErrorTasks) && kotlin.jvm.internal.l.c(this.onBreadcrumbTasks, callbackState.onBreadcrumbTasks) && kotlin.jvm.internal.l.c(this.onSessionTasks, callbackState.onSessionTasks) && kotlin.jvm.internal.l.c(this.onSendTasks, callbackState.onSendTasks);
    }

    public final Collection<OnBreadcrumbCallback> getOnBreadcrumbTasks() {
        return this.onBreadcrumbTasks;
    }

    public final Collection<OnErrorCallback> getOnErrorTasks() {
        return this.onErrorTasks;
    }

    public final List<OnSendCallback> getOnSendTasks() {
        return this.onSendTasks;
    }

    public final Collection<OnSessionCallback> getOnSessionTasks() {
        return this.onSessionTasks;
    }

    public int hashCode() {
        return (((((this.onErrorTasks.hashCode() * 31) + this.onBreadcrumbTasks.hashCode()) * 31) + this.onSessionTasks.hashCode()) * 31) + this.onSendTasks.hashCode();
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb) {
        if (this.onBreadcrumbTasks.remove(onBreadcrumb)) {
            this.internalMetrics.notifyRemoveCallback(onBreadcrumbName);
        }
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnError(OnErrorCallback onError) {
        if (this.onErrorTasks.remove(onError)) {
            this.internalMetrics.notifyRemoveCallback(onErrorName);
        }
    }

    public final void removeOnSend(OnSendCallback onSend) {
        if (this.onSendTasks.remove(onSend)) {
            this.internalMetrics.notifyRemoveCallback(onSendName);
        }
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnSession(OnSessionCallback onSession) {
        if (this.onSessionTasks.remove(onSession)) {
            this.internalMetrics.notifyRemoveCallback(onSessionName);
        }
    }

    public final boolean runOnBreadcrumbTasks(Breadcrumb breadcrumb, Logger logger) {
        if (this.onBreadcrumbTasks.isEmpty()) {
            return true;
        }
        Iterator<T> it = this.onBreadcrumbTasks.iterator();
        while (it.hasNext()) {
            try {
                if (!((OnBreadcrumbCallback) it.next()).onBreadcrumb(breadcrumb)) {
                    return false;
                }
            } catch (Throwable th) {
                logger.w("OnBreadcrumbCallback threw an Exception", th);
            }
        }
        return true;
    }

    public final boolean runOnErrorTasks(Event event, Logger logger) {
        if (this.onErrorTasks.isEmpty()) {
            return true;
        }
        Iterator<T> it = this.onErrorTasks.iterator();
        while (it.hasNext()) {
            try {
                if (!((OnErrorCallback) it.next()).onError(event)) {
                    return false;
                }
            } catch (Throwable th) {
                logger.w("OnBreadcrumbCallback threw an Exception", th);
            }
        }
        return true;
    }

    public final boolean runOnSendTasks(Event event, Logger logger) {
        Iterator<T> it = this.onSendTasks.iterator();
        while (it.hasNext()) {
            try {
                if (!((OnSendCallback) it.next()).onSend(event)) {
                    return false;
                }
            } catch (Throwable th) {
                logger.w("OnSendCallback threw an Exception", th);
            }
        }
        return true;
    }

    public final boolean runOnSessionTasks(Session session, Logger logger) {
        if (this.onSessionTasks.isEmpty()) {
            return true;
        }
        Iterator<T> it = this.onSessionTasks.iterator();
        while (it.hasNext()) {
            try {
                if (!((OnSessionCallback) it.next()).onSession(session)) {
                    return false;
                }
            } catch (Throwable th) {
                logger.w("OnSessionCallback threw an Exception", th);
            }
        }
        return true;
    }

    public final void setInternalMetrics(InternalMetrics metrics) {
        this.internalMetrics = metrics;
        metrics.setCallbackCounts(getCallbackCounts());
    }

    public String toString() {
        return "CallbackState(onErrorTasks=" + this.onErrorTasks + ", onBreadcrumbTasks=" + this.onBreadcrumbTasks + ", onSessionTasks=" + this.onSessionTasks + ", onSendTasks=" + this.onSendTasks + ')';
    }

    public CallbackState(Collection<OnErrorCallback> collection, Collection<OnBreadcrumbCallback> collection2, Collection<OnSessionCallback> collection3, List<OnSendCallback> list) {
        this.onErrorTasks = collection;
        this.onBreadcrumbTasks = collection2;
        this.onSessionTasks = collection3;
        this.onSendTasks = list;
        this.internalMetrics = new InternalMetricsNoop();
    }

    public final CallbackState copy() {
        return copy(this.onErrorTasks, this.onBreadcrumbTasks, this.onSessionTasks, this.onSendTasks);
    }

    public final boolean runOnSendTasks(Fc.a<? extends Event> eventSource, Logger logger) {
        if (this.onSendTasks.isEmpty()) {
            return true;
        }
        return runOnSendTasks(eventSource.invoke(), logger);
    }

    public /* synthetic */ CallbackState(Collection collection, Collection collection2, Collection collection3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new CopyOnWriteArrayList() : collection, (i10 & 2) != 0 ? new CopyOnWriteArrayList() : collection2, (i10 & 4) != 0 ? new CopyOnWriteArrayList() : collection3, (i10 & 8) != 0 ? new CopyOnWriteArrayList() : list);
    }
}
