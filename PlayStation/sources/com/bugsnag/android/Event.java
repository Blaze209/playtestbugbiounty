package com.bugsnag.android;

import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.InternalMetrics;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class Event implements JsonStream.Streamable, MetadataAware, UserAware, FeatureFlagAware {
    private final EventInternal impl;
    private final Logger logger;

    Event(Throwable th, ImmutableConfig immutableConfig, SeverityReason severityReason, Logger logger) {
        this(th, immutableConfig, severityReason, new Metadata(), new FeatureFlags(), logger);
    }

    private void logNull(String str) {
        this.logger.e("Invalid null value supplied to config." + str + ", ignoring");
    }

    public Error addError(Throwable th) {
        return this.impl.addError(th);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String str) {
        if (str != null) {
            this.impl.addFeatureFlag(str);
        } else {
            logNull("addFeatureFlag");
        }
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlags(Iterable<FeatureFlag> iterable) {
        if (iterable != null) {
            this.impl.addFeatureFlags(iterable);
        } else {
            logNull("addFeatureFlags");
        }
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String str, Map<String, ?> map) {
        if (str == null || map == null) {
            logNull("addMetadata");
        } else {
            this.impl.addMetadata(str, map);
        }
    }

    public Thread addThread(String str, String str2) {
        return this.impl.addThread(str, str2, ErrorType.ANDROID, false, Thread.State.RUNNABLE.getDescriptor());
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlag(String str) {
        if (str != null) {
            this.impl.clearFeatureFlag(str);
        } else {
            logNull("clearFeatureFlag");
        }
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlags() {
        this.impl.clearFeatureFlags();
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String str) {
        if (str != null) {
            this.impl.clearMetadata(str);
        } else {
            logNull("clearMetadata");
        }
    }

    public String getApiKey() {
        return this.impl.getApiKey();
    }

    public AppWithState getApp() {
        return this.impl.getApp();
    }

    public List<Breadcrumb> getBreadcrumbs() {
        return this.impl.getBreadcrumbs();
    }

    public String getContext() {
        return this.impl.getContext();
    }

    public DeviceWithState getDevice() {
        return this.impl.getDevice();
    }

    public List<Error> getErrors() {
        return this.impl.getErrors();
    }

    public List<FeatureFlag> getFeatureFlags() {
        return this.impl.getFeatureFlags().toList();
    }

    public String getGroupingHash() {
        return this.impl.getGroupingHash();
    }

    EventInternal getImpl() {
        return this.impl;
    }

    @Override // com.bugsnag.android.MetadataAware
    public Map<String, Object> getMetadata(String str) {
        if (str != null) {
            return this.impl.getMetadata(str);
        }
        logNull("getMetadata");
        return null;
    }

    public Throwable getOriginalError() {
        return this.impl.getOriginalError();
    }

    Session getSession() {
        return this.impl.session;
    }

    public Severity getSeverity() {
        return this.impl.getSeverity();
    }

    public List<Thread> getThreads() {
        return this.impl.getThreads();
    }

    @Override // com.bugsnag.android.UserAware
    /* JADX INFO: renamed from: getUser */
    public User getUserImpl() {
        return this.impl.getUserImpl();
    }

    public boolean isUnhandled() {
        return this.impl.getUnhandled();
    }

    public Breadcrumb leaveBreadcrumb(String str, BreadcrumbType breadcrumbType, Map<String, Object> map) {
        return this.impl.leaveBreadcrumb(str, breadcrumbType, map);
    }

    public void setApiKey(String str) {
        if (str != null) {
            this.impl.setApiKey(str);
        } else {
            logNull("apiKey");
        }
    }

    void setApp(AppWithState appWithState) {
        this.impl.setApp(appWithState);
    }

    void setBreadcrumbs(List<Breadcrumb> list) {
        this.impl.setBreadcrumbs(list);
    }

    public void setContext(String str) {
        this.impl.setContext(str);
    }

    void setDevice(DeviceWithState deviceWithState) {
        this.impl.setDevice(deviceWithState);
    }

    public void setGroupingHash(String str) {
        this.impl.setGroupingHash(str);
    }

    void setInternalMetrics(InternalMetrics internalMetrics) {
        this.impl.setInternalMetrics(internalMetrics);
    }

    void setRedactedKeys(Collection<Pattern> collection) {
        this.impl.setRedactedKeys(collection);
    }

    void setSession(Session session) {
        this.impl.session = session;
    }

    public void setSeverity(Severity severity) {
        if (severity != null) {
            this.impl.setSeverity(severity);
        } else {
            logNull("severity");
        }
    }

    public void setTraceCorrelation(UUID uuid, long j10) {
        if (uuid != null) {
            this.impl.setTraceCorrelation(new TraceCorrelation(uuid, j10));
        } else {
            logNull("traceId");
        }
    }

    public void setUnhandled(boolean z10) {
        this.impl.setUnhandled(z10);
    }

    @Override // com.bugsnag.android.UserAware
    public void setUser(String str, String str2, String str3) {
        this.impl.setUser(str, str2, str3);
    }

    protected boolean shouldDiscardClass() {
        return this.impl.shouldDiscardClass();
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream jsonStream) {
        this.impl.toStream(jsonStream);
    }

    protected void updateSeverityInternal(Severity severity) {
        this.impl.updateSeverityInternal(severity);
    }

    protected void updateSeverityReason(String str) {
        this.impl.updateSeverityReason(str);
    }

    Event(Throwable th, ImmutableConfig immutableConfig, SeverityReason severityReason, Metadata metadata, FeatureFlags featureFlags, Logger logger) {
        this(new EventInternal(th, immutableConfig, severityReason, metadata, featureFlags), logger);
    }

    public Error addError(String str, String str2) {
        return this.impl.addError(str, str2, ErrorType.ANDROID);
    }

    public Breadcrumb leaveBreadcrumb(String str) {
        return this.impl.leaveBreadcrumb(str, BreadcrumbType.MANUAL, null);
    }

    Event(EventInternal eventInternal, Logger logger) {
        this.impl = eventInternal;
        this.logger = logger;
    }

    public Error addError(String str, String str2, ErrorType errorType) {
        return this.impl.addError(str, str2, errorType);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String str, String str2) {
        if (str != null) {
            this.impl.addFeatureFlag(str, str2);
        } else {
            logNull("addFeatureFlag");
        }
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String str, String str2, Object obj) {
        if (str != null && str2 != null) {
            this.impl.addMetadata(str, str2, obj);
        } else {
            logNull("addMetadata");
        }
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String str, String str2) {
        if (str != null && str2 != null) {
            this.impl.clearMetadata(str, str2);
        } else {
            logNull("clearMetadata");
        }
    }

    @Override // com.bugsnag.android.MetadataAware
    public Object getMetadata(String str, String str2) {
        if (str != null && str2 != null) {
            return this.impl.getMetadata(str, str2);
        }
        logNull("getMetadata");
        return null;
    }

    public Thread addThread(long j10, String str) {
        return this.impl.addThread(Long.toString(j10), str, ErrorType.ANDROID, false, Thread.State.RUNNABLE.getDescriptor());
    }
}
