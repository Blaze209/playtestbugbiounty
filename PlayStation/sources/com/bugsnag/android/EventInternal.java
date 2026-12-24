package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.InternalMetrics;
import com.bugsnag.android.internal.InternalMetricsNoop;
import com.bugsnag.android.internal.JsonHelper;
import com.bugsnag.android.internal.TrimMetrics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.E;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: EventInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B9\b\u0011\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B¯\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0015\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0015\u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u000f\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020&¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020&H\u0004¢\u0006\u0004\b*\u0010(J\u0017\u0010-\u001a\u00020&2\u0006\u0010,\u001a\u00020+H\u0004¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002040\u0018H\u0000¢\u0006\u0004\b5\u00106J\u000f\u0010:\u001a\u000201H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u0002012\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010@\u001a\u0002012\u0006\u0010?\u001a\u00020>H\u0004¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u0002012\u0006\u0010B\u001a\u00020\u0011H\u0004¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0011¢\u0006\u0004\bE\u0010FJ\u0015\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020I2\u0006\u0010L\u001a\u00020G¢\u0006\u0004\bM\u0010KJ-\u0010Q\u001a\u0002012\b\u0010N\u001a\u0004\u0018\u00010\u00112\b\u0010O\u001a\u0004\u0018\u00010\u00112\b\u0010P\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\"H\u0016¢\u0006\u0004\bS\u0010TJ-\u0010Y\u001a\u0002012\u0006\u0010U\u001a\u00020\u00112\u0014\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010W0VH\u0016¢\u0006\u0004\bY\u0010ZJ)\u0010Y\u001a\u0002012\u0006\u0010U\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u00112\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010\\J\u0017\u0010]\u001a\u0002012\u0006\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010DJ\u001f\u0010]\u001a\u0002012\u0006\u0010U\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010^J%\u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020W\u0018\u00010V2\u0006\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010`J!\u0010_\u001a\u0004\u0018\u00010W2\u0006\u0010U\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010aJ\u0017\u0010b\u001a\u0002012\u0006\u0010P\u001a\u00020\u0011H\u0016¢\u0006\u0004\bb\u0010DJ!\u0010b\u001a\u0002012\u0006\u0010P\u001a\u00020\u00112\b\u0010c\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bb\u0010^J\u001d\u0010f\u001a\u0002012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020e0dH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u0002012\u0006\u0010P\u001a\u00020\u0011H\u0016¢\u0006\u0004\bh\u0010DJ\u000f\u0010i\u001a\u000201H\u0016¢\u0006\u0004\bi\u00109J\u0017\u0010k\u001a\u00020\u001b2\b\u0010j\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bk\u0010lJ+\u0010k\u001a\u00020\u001b2\b\u0010m\u001a\u0004\u0018\u00010\u00112\b\u0010n\u001a\u0004\u0018\u00010\u00112\b\u0010o\u001a\u0004\u0018\u000104¢\u0006\u0004\bk\u0010pJ9\u0010s\u001a\u00020 2\b\u0010N\u001a\u0004\u0018\u00010\u00112\b\u0010P\u001a\u0004\u0018\u00010\u00112\u0006\u0010o\u001a\u0002042\u0006\u0010q\u001a\u00020&2\u0006\u0010r\u001a\u00020\u0011¢\u0006\u0004\bs\u0010tJ9\u0010y\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u00112\b\u0010w\u001a\u0004\u0018\u00010v2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010W\u0018\u00010x¢\u0006\u0004\by\u0010zR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010{\u001a\u0004\b|\u0010}R$\u0010\n\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b\n\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0005\b\u0081\u0001\u0010<R\u001a\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u000f\n\u0005\b\u0014\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u001d\u001a\u00020\u000b8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010\u0085\u0001\u001a\u0005\b_\u0010\u0086\u0001R\u001a\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\u000f\n\u0005\b\u000e\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u008a\u0001R-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u001f\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R%\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0012\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010F\"\u0005\b\u0098\u0001\u0010DR*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0017\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R-\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010§\u0001\u001a\u0006\b¬\u0001\u0010©\u0001\"\u0006\b\u00ad\u0001\u0010«\u0001R-\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b!\u0010§\u0001\u001a\u0006\b®\u0001\u0010©\u0001\"\u0006\b¯\u0001\u0010«\u0001R)\u0010°\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b°\u0001\u0010\u0096\u0001\u001a\u0005\b±\u0001\u0010F\"\u0005\b²\u0001\u0010DR)\u0010³\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b³\u0001\u0010\u0096\u0001\u001a\u0005\b´\u0001\u0010F\"\u0005\bµ\u0001\u0010DR*\u0010·\u0001\u001a\u00030¶\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R(\u0010½\u0001\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0005\b¿\u0001\u0010T\"\u0006\bÀ\u0001\u0010Á\u0001R,\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R'\u0010?\u001a\u00020>2\u0006\u0010X\u001a\u00020>8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0005\bË\u0001\u0010AR(\u0010Ï\u0001\u001a\u00020&2\u0006\u0010X\u001a\u00020&8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÌ\u0001\u0010(\"\u0006\bÍ\u0001\u0010Î\u0001R5\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÐ\u0001\u0010\u008d\u0001\"\u0006\bÑ\u0001\u0010\u008f\u0001¨\u0006Ó\u0001"}, d2 = {"Lcom/bugsnag/android/EventInternal;", "Lcom/bugsnag/android/FeatureFlagAware;", "Lcom/bugsnag/android/JsonStream$Streamable;", "Lcom/bugsnag/android/MetadataAware;", "Lcom/bugsnag/android/UserAware;", "", "originalError", "Lcom/bugsnag/android/internal/ImmutableConfig;", "config", "Lcom/bugsnag/android/SeverityReason;", "severityReason", "Lcom/bugsnag/android/Metadata;", "data", "Lcom/bugsnag/android/FeatureFlags;", "featureFlags", "<init>", "(Ljava/lang/Throwable;Lcom/bugsnag/android/internal/ImmutableConfig;Lcom/bugsnag/android/SeverityReason;Lcom/bugsnag/android/Metadata;Lcom/bugsnag/android/FeatureFlags;)V", "", "apiKey", "Lcom/bugsnag/android/Logger;", "logger", "", "Lcom/bugsnag/android/Breadcrumb;", "breadcrumbs", "", "Ljava/util/regex/Pattern;", "discardClasses", "Lcom/bugsnag/android/Error;", "errors", "metadata", "", "projectPackages", "Lcom/bugsnag/android/Thread;", "threads", "Lcom/bugsnag/android/User;", "user", "redactionKeys", "(Ljava/lang/String;Lcom/bugsnag/android/Logger;Ljava/util/List;Ljava/util/Set;Ljava/util/List;Lcom/bugsnag/android/Metadata;Lcom/bugsnag/android/FeatureFlags;Ljava/lang/Throwable;Ljava/util/Collection;Lcom/bugsnag/android/SeverityReason;Ljava/util/List;Lcom/bugsnag/android/User;Ljava/util/Set;)V", "", "getUnhandledOverridden", "()Z", "getOriginalUnhandled", "shouldDiscardClass", "Lcom/bugsnag/android/Event;", "event", "isAnr", "(Lcom/bugsnag/android/Event;)Z", "Lcom/bugsnag/android/JsonStream;", "parentWriter", "Lqc/E;", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "Lcom/bugsnag/android/ErrorType;", "getErrorTypesFromStackframes$bugsnag_android_core_release", "()Ljava/util/Set;", "getErrorTypesFromStackframes", "normalizeStackframeErrorTypes$bugsnag_android_core_release", "()V", "normalizeStackframeErrorTypes", "updateSeverityReasonInternal$bugsnag_android_core_release", "(Lcom/bugsnag/android/SeverityReason;)V", "updateSeverityReasonInternal", "Lcom/bugsnag/android/Severity;", "severity", "updateSeverityInternal", "(Lcom/bugsnag/android/Severity;)V", "reason", "updateSeverityReason", "(Ljava/lang/String;)V", "getSeverityReasonType", "()Ljava/lang/String;", "", "maxLength", "Lcom/bugsnag/android/internal/TrimMetrics;", "trimMetadataStringsTo", "(I)Lcom/bugsnag/android/internal/TrimMetrics;", "byteCount", "trimBreadcrumbsBy", "id", "email", "name", "setUser", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUser", "()Lcom/bugsnag/android/User;", "section", "", "", "value", "addMetadata", "(Ljava/lang/String;Ljava/util/Map;)V", "key", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "clearMetadata", "(Ljava/lang/String;Ljava/lang/String;)V", "getMetadata", "(Ljava/lang/String;)Ljava/util/Map;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "addFeatureFlag", "variant", "", "Lcom/bugsnag/android/FeatureFlag;", "addFeatureFlags", "(Ljava/lang/Iterable;)V", "clearFeatureFlag", "clearFeatureFlags", "thrownError", "addError", "(Ljava/lang/Throwable;)Lcom/bugsnag/android/Error;", "errorClass", "errorMessage", "errorType", "(Ljava/lang/String;Ljava/lang/String;Lcom/bugsnag/android/ErrorType;)Lcom/bugsnag/android/Error;", "isErrorReportingThread", "state", "addThread", "(Ljava/lang/String;Ljava/lang/String;Lcom/bugsnag/android/ErrorType;ZLjava/lang/String;)Lcom/bugsnag/android/Thread;", "message", "Lcom/bugsnag/android/BreadcrumbType;", "type", "", "leaveBreadcrumb", "(Ljava/lang/String;Lcom/bugsnag/android/BreadcrumbType;Ljava/util/Map;)Lcom/bugsnag/android/Breadcrumb;", "Ljava/lang/Throwable;", "getOriginalError", "()Ljava/lang/Throwable;", "Lcom/bugsnag/android/SeverityReason;", "getSeverityReason$bugsnag_android_core_release", "()Lcom/bugsnag/android/SeverityReason;", "setSeverityReason$bugsnag_android_core_release", "Lcom/bugsnag/android/Logger;", "getLogger", "()Lcom/bugsnag/android/Logger;", "Lcom/bugsnag/android/Metadata;", "()Lcom/bugsnag/android/Metadata;", "Lcom/bugsnag/android/FeatureFlags;", "getFeatureFlags", "()Lcom/bugsnag/android/FeatureFlags;", "Ljava/util/Set;", "Ljava/util/Collection;", "getProjectPackages$bugsnag_android_core_release", "()Ljava/util/Collection;", "setProjectPackages$bugsnag_android_core_release", "(Ljava/util/Collection;)V", "Lcom/bugsnag/android/ObjectJsonStreamer;", "jsonStreamer", "Lcom/bugsnag/android/ObjectJsonStreamer;", "Lcom/bugsnag/android/Session;", "session", "Lcom/bugsnag/android/Session;", "Ljava/lang/String;", "getApiKey", "setApiKey", "Lcom/bugsnag/android/AppWithState;", "app", "Lcom/bugsnag/android/AppWithState;", "getApp", "()Lcom/bugsnag/android/AppWithState;", "setApp", "(Lcom/bugsnag/android/AppWithState;)V", "Lcom/bugsnag/android/DeviceWithState;", "device", "Lcom/bugsnag/android/DeviceWithState;", "getDevice", "()Lcom/bugsnag/android/DeviceWithState;", "setDevice", "(Lcom/bugsnag/android/DeviceWithState;)V", "Ljava/util/List;", "getBreadcrumbs", "()Ljava/util/List;", "setBreadcrumbs", "(Ljava/util/List;)V", "getErrors", "setErrors", "getThreads", "setThreads", "groupingHash", "getGroupingHash", "setGroupingHash", "context", "getContext", "setContext", "Lcom/bugsnag/android/internal/InternalMetrics;", "internalMetrics", "Lcom/bugsnag/android/internal/InternalMetrics;", "getInternalMetrics", "()Lcom/bugsnag/android/internal/InternalMetrics;", "setInternalMetrics", "(Lcom/bugsnag/android/internal/InternalMetrics;)V", "userImpl", "Lcom/bugsnag/android/User;", "getUserImpl$bugsnag_android_core_release", "setUserImpl$bugsnag_android_core_release", "(Lcom/bugsnag/android/User;)V", "Lcom/bugsnag/android/TraceCorrelation;", "traceCorrelation", "Lcom/bugsnag/android/TraceCorrelation;", "getTraceCorrelation", "()Lcom/bugsnag/android/TraceCorrelation;", "setTraceCorrelation", "(Lcom/bugsnag/android/TraceCorrelation;)V", "getSeverity", "()Lcom/bugsnag/android/Severity;", "setSeverity", "getUnhandled", "setUnhandled", "(Z)V", "unhandled", "getRedactedKeys", "setRedactedKeys", "redactedKeys", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class EventInternal implements FeatureFlagAware, JsonStream.Streamable, MetadataAware, UserAware {
    private String apiKey;
    public AppWithState app;
    private List<Breadcrumb> breadcrumbs;
    private String context;
    public DeviceWithState device;
    private final Set<Pattern> discardClasses;
    private List<Error> errors;
    private final FeatureFlags featureFlags;
    private String groupingHash;
    private InternalMetrics internalMetrics;
    private final ObjectJsonStreamer jsonStreamer;
    private final Logger logger;
    private final Metadata metadata;
    private final Throwable originalError;
    private Collection<String> projectPackages;
    public Session session;
    private SeverityReason severityReason;
    private List<Thread> threads;
    private TraceCorrelation traceCorrelation;
    private User userImpl;

    public EventInternal(ImmutableConfig immutableConfig, SeverityReason severityReason) {
        this(null, immutableConfig, severityReason, null, null, 25, null);
    }

    public final Error addError(Throwable thrownError) {
        if (thrownError != null) {
            List<Error> listCreateError = Error.createError(thrownError, this.projectPackages, this.logger);
            this.errors.addAll(listCreateError);
            return (Error) C3181o.g0(listCreateError);
        }
        Error error = new Error(new ErrorInternal("null", null, new Stacktrace(new ArrayList()), null, 8, null), this.logger);
        this.errors.add(error);
        return error;
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name) {
        this.featureFlags.addFeatureFlag(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlags(Iterable<FeatureFlag> featureFlags) {
        this.featureFlags.addFeatureFlags(featureFlags);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String section, Map<String, ? extends Object> value) {
        this.metadata.addMetadata(section, value);
    }

    public final Thread addThread(String id2, String name, ErrorType errorType, boolean isErrorReportingThread, String state) {
        Thread thread = new Thread(new ThreadInternal(String.valueOf(id2), String.valueOf(name), errorType, isErrorReportingThread, state, new Stacktrace(new ArrayList())), this.logger);
        this.threads.add(thread);
        return thread;
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlag(String name) {
        this.featureFlags.clearFeatureFlag(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlags() {
        this.featureFlags.clearFeatureFlags();
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String section) {
        this.metadata.clearMetadata(section);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final AppWithState getApp() {
        AppWithState appWithState = this.app;
        if (appWithState != null) {
            return appWithState;
        }
        kotlin.jvm.internal.l.u("app");
        throw null;
    }

    public final List<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }

    public final String getContext() {
        return this.context;
    }

    public final DeviceWithState getDevice() {
        DeviceWithState deviceWithState = this.device;
        if (deviceWithState != null) {
            return deviceWithState;
        }
        kotlin.jvm.internal.l.u("device");
        throw null;
    }

    public final Set<ErrorType> getErrorTypesFromStackframes$bugsnag_android_core_release() {
        List<Error> list = this.errors;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ErrorType type = ((Error) it.next()).getType();
            if (type != null) {
                arrayList.add(type);
            }
        }
        Set setT0 = C3181o.T0(arrayList);
        List<Error> list2 = this.errors;
        ArrayList<List> arrayList2 = new ArrayList(C3181o.w(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Error) it2.next()).getStacktrace());
        }
        ArrayList arrayList3 = new ArrayList();
        for (List list3 : arrayList2) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                ErrorType type2 = ((Stackframe) it3.next()).getType();
                if (type2 != null) {
                    arrayList4.add(type2);
                }
            }
            C3181o.C(arrayList3, arrayList4);
        }
        return Q.k(setT0, arrayList3);
    }

    public final List<Error> getErrors() {
        return this.errors;
    }

    public final FeatureFlags getFeatureFlags() {
        return this.featureFlags;
    }

    public final String getGroupingHash() {
        return this.groupingHash;
    }

    public final InternalMetrics getInternalMetrics() {
        return this.internalMetrics;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final Throwable getOriginalError() {
        return this.originalError;
    }

    public final boolean getOriginalUnhandled() {
        return this.severityReason.originalUnhandled;
    }

    public final Collection<String> getProjectPackages$bugsnag_android_core_release() {
        return this.projectPackages;
    }

    public final Collection<Pattern> getRedactedKeys() {
        return this.jsonStreamer.getRedactedKeys();
    }

    public final Severity getSeverity() {
        return this.severityReason.getCurrentSeverity();
    }

    /* JADX INFO: renamed from: getSeverityReason$bugsnag_android_core_release, reason: from getter */
    public final SeverityReason getSeverityReason() {
        return this.severityReason;
    }

    public final String getSeverityReasonType() {
        return this.severityReason.getSeverityReasonType();
    }

    public final List<Thread> getThreads() {
        return this.threads;
    }

    public final TraceCorrelation getTraceCorrelation() {
        return this.traceCorrelation;
    }

    public final boolean getUnhandled() {
        return this.severityReason.getUnhandled();
    }

    public final boolean getUnhandledOverridden() {
        return this.severityReason.getUnhandledOverridden();
    }

    @Override // com.bugsnag.android.UserAware
    public User getUser() {
        return this.userImpl;
    }

    public final User getUserImpl$bugsnag_android_core_release() {
        return this.userImpl;
    }

    protected final boolean isAnr(Event event) {
        List<Error> errors = event.getErrors();
        return kotlin.jvm.internal.l.c("ANR", !errors.isEmpty() ? errors.get(0).getErrorClass() : null);
    }

    public final Breadcrumb leaveBreadcrumb(String message, BreadcrumbType type, Map<String, Object> metadata) {
        String strValueOf = String.valueOf(message);
        if (type == null) {
            type = BreadcrumbType.MANUAL;
        }
        Breadcrumb breadcrumb = new Breadcrumb(strValueOf, type, metadata, new Date(), this.logger);
        this.breadcrumbs.add(breadcrumb);
        return breadcrumb;
    }

    public final void normalizeStackframeErrorTypes$bugsnag_android_core_release() {
        if (getErrorTypesFromStackframes$bugsnag_android_core_release().size() == 1) {
            List<Error> list = this.errors;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C3181o.C(arrayList, ((Error) it.next()).getStacktrace());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Stackframe) it2.next()).setType(null);
            }
        }
    }

    public final void setApiKey(String str) {
        this.apiKey = str;
    }

    public final void setApp(AppWithState appWithState) {
        this.app = appWithState;
    }

    public final void setBreadcrumbs(List<Breadcrumb> list) {
        this.breadcrumbs = list;
    }

    public final void setContext(String str) {
        this.context = str;
    }

    public final void setDevice(DeviceWithState deviceWithState) {
        this.device = deviceWithState;
    }

    public final void setErrors(List<Error> list) {
        this.errors = list;
    }

    public final void setGroupingHash(String str) {
        this.groupingHash = str;
    }

    public final void setInternalMetrics(InternalMetrics internalMetrics) {
        this.internalMetrics = internalMetrics;
    }

    public final void setProjectPackages$bugsnag_android_core_release(Collection<String> collection) {
        this.projectPackages = collection;
    }

    public final void setRedactedKeys(Collection<Pattern> collection) {
        this.jsonStreamer.setRedactedKeys(C3181o.T0(collection));
        this.metadata.setRedactedKeys(C3181o.T0(collection));
    }

    public final void setSeverity(Severity severity) {
        this.severityReason.setCurrentSeverity(severity);
    }

    public final void setSeverityReason$bugsnag_android_core_release(SeverityReason severityReason) {
        this.severityReason = severityReason;
    }

    public final void setThreads(List<Thread> list) {
        this.threads = list;
    }

    public final void setTraceCorrelation(TraceCorrelation traceCorrelation) {
        this.traceCorrelation = traceCorrelation;
    }

    public final void setUnhandled(boolean z10) {
        this.severityReason.setUnhandled(z10);
    }

    @Override // com.bugsnag.android.UserAware
    public void setUser(String id2, String email, String name) {
        this.userImpl = new User(id2, email, name);
    }

    public final void setUserImpl$bugsnag_android_core_release(User user) {
        this.userImpl = user;
    }

    protected final boolean shouldDiscardClass() {
        if (this.errors.isEmpty()) {
            return true;
        }
        List<Error> list = this.errors;
        if (list == null || !list.isEmpty()) {
            for (Error error : list) {
                Set<Pattern> set = this.discardClasses;
                if (set == null || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        if (((Pattern) it.next()).matcher(error.getErrorClass()).matches()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream parentWriter) {
        JsonStream jsonStream = new JsonStream(parentWriter, this.jsonStreamer);
        jsonStream.beginObject();
        jsonStream.name("context").value(this.context);
        jsonStream.name("metaData").value(this.metadata);
        jsonStream.name("severity").value(getSeverity());
        jsonStream.name("severityReason").value(this.severityReason);
        jsonStream.name("unhandled").value(this.severityReason.getUnhandled());
        jsonStream.name("exceptions");
        jsonStream.beginArray();
        Iterator<T> it = this.errors.iterator();
        while (it.hasNext()) {
            jsonStream.value((Error) it.next());
        }
        jsonStream.endArray();
        jsonStream.name("projectPackages");
        jsonStream.beginArray();
        Iterator<T> it2 = this.projectPackages.iterator();
        while (it2.hasNext()) {
            jsonStream.value((String) it2.next());
        }
        jsonStream.endArray();
        jsonStream.name("user").value(this.userImpl);
        jsonStream.name("app").value(getApp());
        jsonStream.name("device").value(getDevice());
        jsonStream.name("breadcrumbs").value(this.breadcrumbs);
        jsonStream.name("groupingHash").value(this.groupingHash);
        Map<String, Object> jsonableMap = this.internalMetrics.toJsonableMap();
        if (!jsonableMap.isEmpty()) {
            jsonStream.name("usage");
            jsonStream.beginObject();
            for (Map.Entry<String, Object> entry : jsonableMap.entrySet()) {
                jsonStream.name(entry.getKey()).value(entry.getValue());
            }
            jsonStream.endObject();
        }
        jsonStream.name("threads");
        jsonStream.beginArray();
        Iterator<T> it3 = this.threads.iterator();
        while (it3.hasNext()) {
            jsonStream.value((Thread) it3.next());
        }
        jsonStream.endArray();
        jsonStream.name("featureFlags").value(this.featureFlags);
        TraceCorrelation traceCorrelation = this.traceCorrelation;
        if (traceCorrelation != null) {
            jsonStream.name("correlation").value(traceCorrelation);
        }
        Session session = this.session;
        if (session != null) {
            Session sessionCopySession = Session.copySession(session);
            jsonStream.name("session").beginObject();
            jsonStream.name("id").value(sessionCopySession.getId());
            jsonStream.name("startedAt").value(sessionCopySession.getStartedAt());
            jsonStream.name("events").beginObject();
            jsonStream.name("handled").value(sessionCopySession.getHandledCount());
            jsonStream.name("unhandled").value(sessionCopySession.getUnhandledCount());
            jsonStream.endObject();
            jsonStream.endObject();
        }
        jsonStream.endObject();
    }

    public final TrimMetrics trimBreadcrumbsBy(int byteCount) {
        int length = 0;
        int i10 = 0;
        while (length < byteCount && !this.breadcrumbs.isEmpty()) {
            length += JsonHelper.INSTANCE.serialize((JsonStream.Streamable) this.breadcrumbs.remove(0)).length;
            i10++;
        }
        if (i10 == 1) {
            this.breadcrumbs.add(new Breadcrumb("Removed to reduce payload size", this.logger));
        } else {
            List<Breadcrumb> list = this.breadcrumbs;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Removed, along with ");
            sb2.append(i10 - 1);
            sb2.append(" older breadcrumbs, to reduce payload size");
            list.add(new Breadcrumb(sb2.toString(), this.logger));
        }
        return new TrimMetrics(i10, length);
    }

    public final TrimMetrics trimMetadataStringsTo(int maxLength) {
        TrimMetrics trimMetricsTrimMetadataStringsTo = this.metadata.trimMetadataStringsTo(maxLength);
        int itemsTrimmed = trimMetricsTrimMetadataStringsTo.getItemsTrimmed();
        int dataTrimmed = trimMetricsTrimMetadataStringsTo.getDataTrimmed();
        Iterator<Breadcrumb> it = this.breadcrumbs.iterator();
        while (it.hasNext()) {
            TrimMetrics trimMetricsTrimMetadataStringsTo$bugsnag_android_core_release = it.next().impl.trimMetadataStringsTo$bugsnag_android_core_release(maxLength);
            itemsTrimmed += trimMetricsTrimMetadataStringsTo$bugsnag_android_core_release.getItemsTrimmed();
            dataTrimmed += trimMetricsTrimMetadataStringsTo$bugsnag_android_core_release.getDataTrimmed();
        }
        return new TrimMetrics(itemsTrimmed, dataTrimmed);
    }

    protected final void updateSeverityInternal(Severity severity) {
        this.severityReason = new SeverityReason(this.severityReason.getSeverityReasonType(), severity, this.severityReason.getUnhandled(), this.severityReason.getUnhandledOverridden(), this.severityReason.getAttributeValue(), this.severityReason.getAttributeKey());
    }

    protected final void updateSeverityReason(String reason) {
        this.severityReason = new SeverityReason(reason, this.severityReason.getCurrentSeverity(), this.severityReason.getUnhandled(), this.severityReason.getUnhandledOverridden(), this.severityReason.getAttributeValue(), this.severityReason.getAttributeKey());
    }

    public final void updateSeverityReasonInternal$bugsnag_android_core_release(SeverityReason severityReason) {
        this.severityReason = severityReason;
    }

    public EventInternal(Throwable th, ImmutableConfig immutableConfig, SeverityReason severityReason) {
        this(th, immutableConfig, severityReason, null, null, 24, null);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name, String variant) {
        this.featureFlags.addFeatureFlag(name, variant);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String section, String key, Object value) {
        this.metadata.addMetadata(section, key, value);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String section, String key) {
        this.metadata.clearMetadata(section, key);
    }

    @Override // com.bugsnag.android.MetadataAware
    public Map<String, Object> getMetadata(String section) {
        return this.metadata.getMetadata(section);
    }

    public EventInternal(Throwable th, ImmutableConfig immutableConfig, SeverityReason severityReason, Metadata metadata) {
        this(th, immutableConfig, severityReason, metadata, null, 16, null);
    }

    @Override // com.bugsnag.android.MetadataAware
    public Object getMetadata(String section, String key) {
        return this.metadata.getMetadata(section, key);
    }

    public /* synthetic */ EventInternal(Throwable th, ImmutableConfig immutableConfig, SeverityReason severityReason, Metadata metadata, FeatureFlags featureFlags, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : th, immutableConfig, severityReason, (i10 & 8) != 0 ? new Metadata(null, 1, null) : metadata, (i10 & 16) != 0 ? new FeatureFlags() : featureFlags);
    }

    public EventInternal(Throwable th, ImmutableConfig immutableConfig, SeverityReason severityReason, Metadata metadata, FeatureFlags featureFlags) {
        List listCreateError;
        String apiKey = immutableConfig.getApiKey();
        Logger logger = immutableConfig.getLogger();
        ArrayList arrayList = new ArrayList();
        Set setT0 = C3181o.T0(immutableConfig.getDiscardClasses());
        if (th == null) {
            listCreateError = new ArrayList();
        } else {
            listCreateError = Error.createError(th, immutableConfig.getProjectPackages(), immutableConfig.getLogger());
        }
        this(apiKey, logger, arrayList, setT0, listCreateError, metadata.copy(), featureFlags.copy(), th, immutableConfig.getProjectPackages(), severityReason, new ThreadState(th, severityReason.getUnhandled(), immutableConfig).getThreads(), new User(null, null, null, 7, null), C3181o.T0(immutableConfig.getRedactedKeys()));
    }

    public final Error addError(String errorClass, String errorMessage, ErrorType errorType) {
        String strValueOf = String.valueOf(errorClass);
        Stacktrace stacktrace = new Stacktrace(new ArrayList());
        if (errorType == null) {
            errorType = ErrorType.ANDROID;
        }
        Error error = new Error(new ErrorInternal(strValueOf, errorMessage, stacktrace, errorType), this.logger);
        this.errors.add(error);
        return error;
    }

    public /* synthetic */ EventInternal(String str, Logger logger, List list, Set set, List list2, Metadata metadata, FeatureFlags featureFlags, Throwable th, Collection collection, SeverityReason severityReason, List list3, User user, Set set2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, logger, (i10 & 4) != 0 ? new ArrayList() : list, (i10 & 8) != 0 ? Q.d() : set, (i10 & 16) != 0 ? new ArrayList() : list2, (i10 & 32) != 0 ? new Metadata(null, 1, null) : metadata, (i10 & 64) != 0 ? new FeatureFlags() : featureFlags, (i10 & 128) != 0 ? null : th, (i10 & 256) != 0 ? Q.d() : collection, (i10 & 512) != 0 ? SeverityReason.newInstance("handledException") : severityReason, (i10 & 1024) != 0 ? new ArrayList() : list3, (i10 & 2048) != 0 ? new User(null, null, null, 7, null) : user, (i10 & 4096) != 0 ? null : set2);
    }

    public EventInternal(String str, Logger logger, List<Breadcrumb> list, Set<Pattern> set, List<Error> list2, Metadata metadata, FeatureFlags featureFlags, Throwable th, Collection<String> collection, SeverityReason severityReason, List<Thread> list3, User user, Set<Pattern> set2) {
        ObjectJsonStreamer objectJsonStreamer = new ObjectJsonStreamer();
        objectJsonStreamer.setRedactedKeys(C3181o.T0(objectJsonStreamer.getRedactedKeys()));
        E e10 = E.f45250a;
        this.jsonStreamer = objectJsonStreamer;
        this.internalMetrics = new InternalMetricsNoop();
        this.logger = logger;
        this.apiKey = str;
        this.breadcrumbs = list;
        this.discardClasses = set;
        this.errors = list2;
        this.metadata = metadata;
        this.featureFlags = featureFlags;
        this.originalError = th;
        this.projectPackages = collection;
        this.severityReason = severityReason;
        this.threads = list3;
        this.userImpl = user;
        if (set2 == null) {
            return;
        }
        setRedactedKeys(set2);
    }
}
