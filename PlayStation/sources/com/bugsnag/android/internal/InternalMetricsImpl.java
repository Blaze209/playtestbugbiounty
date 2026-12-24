package com.bugsnag.android.internal;

import Lc.g;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.NdkPluginCaller;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: InternalMetricsImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010%\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0012\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0007J#\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0007J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001bR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010$¨\u0006("}, d2 = {"Lcom/bugsnag/android/internal/InternalMetricsImpl;", "Lcom/bugsnag/android/internal/InternalMetrics;", "", "", "", "source", "<init>", "(Ljava/util/Map;)V", "callback", "", "delta", "Lqc/E;", "modifyCallback", "(Ljava/lang/String;I)V", "allCallbacks", "()Ljava/util/Map;", "toJsonableMap", "differences", "setConfigDifferences", "newCallbackCounts", "setCallbackCounts", "notifyAddCallback", "(Ljava/lang/String;)V", "notifyRemoveCallback", "stringsTrimmed", "charsRemoved", "setMetadataTrimMetrics", "(II)V", "breadcrumbsRemoved", "bytesRemoved", "setBreadcrumbTrimMetrics", "", "configDifferences", "Ljava/util/Map;", "callbackCounts", "metadataStringsTrimmedCount", "I", "metadataCharsTruncatedCount", "breadcrumbsRemovedCount", "breadcrumbBytesRemovedCount", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class InternalMetricsImpl implements InternalMetrics {
    private int breadcrumbBytesRemovedCount;
    private int breadcrumbsRemovedCount;
    private final Map<String, Integer> callbackCounts;
    private final Map<String, Object> configDifferences;
    private int metadataCharsTruncatedCount;
    private int metadataStringsTrimmedCount;

    /* JADX WARN: Multi-variable type inference failed */
    public InternalMetricsImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final Map<String, Object> allCallbacks() throws IllegalAccessException, InvocationTargetException {
        Integer num;
        HashMap map = new HashMap();
        map.putAll(this.callbackCounts);
        NdkPluginCaller ndkPluginCaller = NdkPluginCaller.INSTANCE;
        Map<String, Integer> currentCallbackSetCounts = ndkPluginCaller.getCurrentCallbackSetCounts();
        if (currentCallbackSetCounts != null && (num = currentCallbackSetCounts.get("ndkOnError")) != null) {
            map.put("ndkOnError", num);
        }
        Map<String, Boolean> currentNativeApiCallUsage = ndkPluginCaller.getCurrentNativeApiCallUsage();
        if (currentNativeApiCallUsage != null) {
            map.putAll(currentNativeApiCallUsage);
        }
        return map;
    }

    private final void modifyCallback(String callback, int delta) {
        Integer num = this.callbackCounts.get(callback);
        this.callbackCounts.put(callback, Integer.valueOf(g.d((num == null ? 0 : num.intValue()) + delta, 0)));
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public void notifyAddCallback(String callback) throws IllegalAccessException, InvocationTargetException {
        modifyCallback(callback, 1);
        NdkPluginCaller.INSTANCE.notifyAddCallback(callback);
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public void notifyRemoveCallback(String callback) throws IllegalAccessException, InvocationTargetException {
        modifyCallback(callback, -1);
        NdkPluginCaller.INSTANCE.notifyRemoveCallback(callback);
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public void setBreadcrumbTrimMetrics(int breadcrumbsRemoved, int bytesRemoved) {
        this.breadcrumbsRemovedCount = breadcrumbsRemoved;
        this.breadcrumbBytesRemovedCount = bytesRemoved;
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public void setCallbackCounts(Map<String, Integer> newCallbackCounts) throws IllegalAccessException, InvocationTargetException {
        this.callbackCounts.clear();
        this.callbackCounts.putAll(newCallbackCounts);
        NdkPluginCaller.INSTANCE.initCallbackCounts(newCallbackCounts);
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public void setConfigDifferences(Map<String, ? extends Object> differences) throws IllegalAccessException, InvocationTargetException {
        this.configDifferences.clear();
        this.configDifferences.putAll(differences);
        NdkPluginCaller.INSTANCE.setStaticData(I.e(t.a("config", this.configDifferences)));
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public void setMetadataTrimMetrics(int stringsTrimmed, int charsRemoved) {
        this.metadataStringsTrimmedCount = stringsTrimmed;
        this.metadataCharsTruncatedCount = charsRemoved;
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public Map<String, Object> toJsonableMap() throws IllegalAccessException, InvocationTargetException {
        Map<String, Object> mapAllCallbacks = allCallbacks();
        int i10 = this.metadataStringsTrimmedCount;
        n nVarA = i10 > 0 ? t.a("stringsTruncated", Integer.valueOf(i10)) : null;
        int i11 = this.metadataCharsTruncatedCount;
        n nVarA2 = i11 > 0 ? t.a("stringCharsTruncated", Integer.valueOf(i11)) : null;
        int i12 = this.breadcrumbsRemovedCount;
        n nVarA3 = i12 > 0 ? t.a("breadcrumbsRemoved", Integer.valueOf(i12)) : null;
        int i13 = this.breadcrumbBytesRemovedCount;
        Map mapS = I.s(C3181o.q(nVarA, nVarA2, nVarA3, i13 > 0 ? t.a("breadcrumbBytesRemoved", Integer.valueOf(i13)) : null));
        return I.s(C3181o.q(!this.configDifferences.isEmpty() ? t.a("config", this.configDifferences) : null, !mapAllCallbacks.isEmpty() ? t.a("callbacks", mapAllCallbacks) : null, mapS.isEmpty() ? null : t.a("system", mapS)));
    }

    public InternalMetricsImpl(Map<String, ? extends Object> map) {
        if (map == null) {
            this.configDifferences = new HashMap();
            this.callbackCounts = new HashMap();
            return;
        }
        Map<String, Object> mapD = kotlin.jvm.internal.I.d(map.get("config"));
        this.configDifferences = mapD == null ? new HashMap<>() : mapD;
        Map<String, Integer> mapD2 = kotlin.jvm.internal.I.d(map.get("callbacks"));
        this.callbackCounts = mapD2 == null ? new HashMap<>() : mapD2;
        Map mapD3 = kotlin.jvm.internal.I.d(map.get("system"));
        if (mapD3 != null) {
            Number number = (Number) mapD3.get("stringsTruncated");
            this.metadataStringsTrimmedCount = number == null ? 0 : number.intValue();
            Number number2 = (Number) mapD3.get("stringCharsTruncated");
            this.metadataCharsTruncatedCount = number2 == null ? 0 : number2.intValue();
            Number number3 = (Number) mapD3.get("breadcrumbsRemovedCount");
            this.breadcrumbsRemovedCount = number3 == null ? 0 : number3.intValue();
            Number number4 = (Number) mapD3.get("breadcrumbBytesRemoved");
            this.breadcrumbBytesRemovedCount = number4 != null ? number4.intValue() : 0;
        }
    }

    public /* synthetic */ InternalMetricsImpl(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map);
    }
}
