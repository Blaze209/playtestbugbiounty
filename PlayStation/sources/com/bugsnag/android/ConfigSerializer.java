package com.bugsnag.android;

import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.dag.Provider;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class ConfigSerializer implements MapSerializer<ImmutableConfig> {
    ConfigSerializer() {
    }

    private Collection<String> serializeBreadrumbTypes(ImmutableConfig immutableConfig) {
        Set<BreadcrumbType> enabledBreadcrumbTypes = immutableConfig.getEnabledBreadcrumbTypes();
        if (enabledBreadcrumbTypes == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Iterator<BreadcrumbType> it = enabledBreadcrumbTypes.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().toString());
        }
        return hashSet;
    }

    private Map<String, Object> serializeEndpoints(ImmutableConfig immutableConfig) {
        HashMap map = new HashMap();
        EndpointConfiguration endpoints = immutableConfig.getEndpoints();
        map.put("notify", endpoints.getNotify());
        map.put("sessions", endpoints.getSessions());
        return map;
    }

    private Map<String, Object> serializeErrorTypes(ImmutableConfig immutableConfig) {
        HashMap map = new HashMap();
        ErrorTypes enabledErrorTypes = immutableConfig.getEnabledErrorTypes();
        map.put("anrs", Boolean.valueOf(enabledErrorTypes.getAnrs()));
        map.put("ndkCrashes", Boolean.valueOf(enabledErrorTypes.getNdkCrashes()));
        map.put("unhandledExceptions", Boolean.valueOf(enabledErrorTypes.getUnhandledExceptions()));
        map.put("unhandledRejections", Boolean.valueOf(enabledErrorTypes.getUnhandledRejections()));
        return map;
    }

    @Override // com.bugsnag.android.MapSerializer
    public /* bridge */ /* synthetic */ void serialize(Map map, ImmutableConfig immutableConfig) {
        serialize2((Map<String, Object>) map, immutableConfig);
    }

    /* JADX INFO: renamed from: serialize, reason: avoid collision after fix types in other method */
    public void serialize2(Map<String, Object> map, ImmutableConfig immutableConfig) {
        map.put("apiKey", immutableConfig.getApiKey());
        map.put("autoDetectErrors", Boolean.valueOf(immutableConfig.getAutoDetectErrors()));
        map.put("autoTrackSessions", Boolean.valueOf(immutableConfig.getAutoTrackSessions()));
        map.put("sendThreads", immutableConfig.getSendThreads().toString());
        map.put("projectPackages", immutableConfig.getProjectPackages());
        map.put("enabledReleaseStages", immutableConfig.getEnabledReleaseStages());
        map.put("releaseStage", immutableConfig.getReleaseStage());
        Provider<String> buildUuid = immutableConfig.getBuildUuid();
        if (buildUuid != null) {
            map.put("buildUuid", buildUuid.getOrNull());
        }
        if (immutableConfig.getAppVersion() != null) {
            map.put("appVersion", immutableConfig.getAppVersion());
        }
        map.put("versionCode", immutableConfig.getVersionCode());
        map.put("type", immutableConfig.getAppType());
        map.put("persistUser", Boolean.valueOf(immutableConfig.getPersistUser()));
        map.put("generateAnonymousId", Boolean.valueOf(immutableConfig.getGenerateAnonymousId()));
        map.put("launchCrashThresholdMs", Integer.valueOf((int) immutableConfig.getLaunchDurationMillis()));
        map.put("maxBreadcrumbs", Integer.valueOf(immutableConfig.getMaxBreadcrumbs()));
        map.put("enabledBreadcrumbTypes", serializeBreadrumbTypes(immutableConfig));
        map.put("enabledErrorTypes", serializeErrorTypes(immutableConfig));
        map.put("endpoints", serializeEndpoints(immutableConfig));
    }
}
