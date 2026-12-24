package com.bugsnag.android.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.BreadcrumbType;
import com.bugsnag.android.Configuration;
import com.bugsnag.android.Connectivity;
import com.bugsnag.android.DebugLogger;
import com.bugsnag.android.DefaultDelivery;
import com.bugsnag.android.Delivery;
import com.bugsnag.android.EndpointConfiguration;
import com.bugsnag.android.ErrorTypes;
import com.bugsnag.android.Logger;
import com.bugsnag.android.ManifestConfigLoader;
import com.bugsnag.android.NoopLogger;
import com.bugsnag.android.ThreadSendPolicy;
import com.bugsnag.android.internal.dag.Provider;
import com.bugsnag.android.internal.dag.RunnableProvider;
import com.bugsnag.android.internal.dag.ValueProvider;
import java.io.File;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.h;
import p262qc.o;
import p262qc.p;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: ImmutableConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\u001aS\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010#\"\u0014\u0010&\u001a\u00020%8\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/bugsnag/android/Configuration;", "config", "Lcom/bugsnag/android/internal/dag/Provider;", "", "buildUuid", "Landroid/content/pm/PackageInfo;", "packageInfo", "Landroid/content/pm/ApplicationInfo;", "appInfo", "Lkotlin/Lazy;", "Ljava/io/File;", "persistenceDir", "Lcom/bugsnag/android/internal/ImmutableConfig;", "convertToImmutableConfig", "(Lcom/bugsnag/android/Configuration;Lcom/bugsnag/android/internal/dag/Provider;Landroid/content/pm/PackageInfo;Landroid/content/pm/ApplicationInfo;Lkotlin/Lazy;)Lcom/bugsnag/android/internal/ImmutableConfig;", "value", "Lqc/E;", "validateApiKey", "(Ljava/lang/String;)V", "apiKey", "", "isInvalidApiKey", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "appContext", "configuration", "Lcom/bugsnag/android/Connectivity;", "connectivity", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "backgroundTaskService", "sanitiseConfiguration", "(Landroid/content/Context;Lcom/bugsnag/android/Configuration;Lcom/bugsnag/android/Connectivity;Lcom/bugsnag/android/internal/BackgroundTaskService;)Lcom/bugsnag/android/internal/ImmutableConfig;", "collectBuildUuid", "(Landroid/content/pm/ApplicationInfo;Lcom/bugsnag/android/internal/BackgroundTaskService;)Lcom/bugsnag/android/internal/dag/Provider;", "RELEASE_STAGE_DEVELOPMENT", "Ljava/lang/String;", "RELEASE_STAGE_PRODUCTION", "", "VALID_API_KEY_LEN", "I", "bugsnag-android-core_release"}, k = 2, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ImmutableConfigKt {
    public static final String RELEASE_STAGE_DEVELOPMENT = "development";
    public static final String RELEASE_STAGE_PRODUCTION = "production";
    public static final int VALID_API_KEY_LEN = 32;

    /* JADX INFO: renamed from: com.bugsnag.android.internal.ImmutableConfigKt$convertToImmutableConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImmutableConfig.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/io/File;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    static final class AnonymousClass1 extends n implements Fc.a<File> {
        final /* synthetic */ Configuration $config;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Configuration configuration) {
            super(0);
            this.$config = configuration;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // Fc.a
        public final File invoke() {
            File persistenceDirectory = this.$config.getPersistenceDirectory();
            if (persistenceDirectory != null) {
                return persistenceDirectory;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: com.bugsnag.android.internal.ImmutableConfigKt$sanitiseConfiguration$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImmutableConfig.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "kotlin.jvm.PlatformType"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    static final class C18671 extends n implements Fc.a<File> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ Configuration $configuration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18671(Configuration configuration, Context context) {
            super(0);
            this.$configuration = configuration;
            this.$appContext = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // Fc.a
        public final File invoke() {
            File persistenceDirectory = this.$configuration.getPersistenceDirectory();
            return persistenceDirectory == null ? this.$appContext.getCacheDir() : persistenceDirectory;
        }
    }

    private static final Provider<String> collectBuildUuid(final ApplicationInfo applicationInfo, BackgroundTaskService backgroundTaskService) {
        Bundle bundle = applicationInfo == null ? null : applicationInfo.metaData;
        if (l.c(bundle == null ? null : Boolean.valueOf(bundle.containsKey(ManifestConfigLoader.BUILD_UUID)), Boolean.TRUE)) {
            String string = bundle.getString(ManifestConfigLoader.BUILD_UUID);
            if (string == null) {
                string = String.valueOf(bundle.getInt(ManifestConfigLoader.BUILD_UUID));
            }
            return new ValueProvider(string.length() > 0 ? string : null);
        }
        if (applicationInfo == null) {
            return null;
        }
        TaskType taskType = TaskType.IO;
        RunnableProvider<String> runnableProvider = new RunnableProvider<String>() { // from class: com.bugsnag.android.internal.ImmutableConfigKt$collectBuildUuid$$inlined$provider$1
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public String invoke() {
                return DexBuildIdGenerator.INSTANCE.generateBuildId(applicationInfo);
            }
        };
        backgroundTaskService.execute(taskType, runnableProvider);
        return runnableProvider;
    }

    public static final ImmutableConfig convertToImmutableConfig(Configuration configuration) {
        return convertToImmutableConfig$default(configuration, null, null, null, null, 30, null);
    }

    public static /* synthetic */ ImmutableConfig convertToImmutableConfig$default(Configuration configuration, Provider provider, PackageInfo packageInfo, ApplicationInfo applicationInfo, Lazy lazy, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            provider = null;
        }
        if ((i10 & 4) != 0) {
            packageInfo = null;
        }
        if ((i10 & 8) != 0) {
            applicationInfo = null;
        }
        if ((i10 & 16) != 0) {
            lazy = h.a(new AnonymousClass1(configuration));
        }
        return convertToImmutableConfig(configuration, provider, packageInfo, applicationInfo, lazy);
    }

    public static final boolean isInvalidApiKey(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("No Bugsnag API Key set");
        }
        if (str.length() != 32) {
            return true;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (!Character.isDigit(cCharAt) && ('a' > cCharAt || cCharAt > 'f')) {
                return !z10;
            }
        }
        z10 = true;
        return !z10;
    }

    public static final ImmutableConfig sanitiseConfiguration(Context context, Configuration configuration, Connectivity connectivity, BackgroundTaskService backgroundTaskService) {
        Object objB;
        Object objB2;
        Integer versionCode;
        validateApiKey(configuration.getApiKey());
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        try {
            o.Companion companion = o.INSTANCE;
            objB = o.b(packageManager.getPackageInfo(packageName, 0));
        } catch (Throwable th) {
            o.Companion companion2 = o.INSTANCE;
            objB = o.b(p.a(th));
        }
        if (o.f(objB)) {
            objB = null;
        }
        PackageInfo packageInfo = (PackageInfo) objB;
        try {
            objB2 = o.b(packageManager.getApplicationInfo(packageName, 128));
        } catch (Throwable th2) {
            o.Companion companion3 = o.INSTANCE;
            objB2 = o.b(p.a(th2));
        }
        if (o.f(objB2)) {
            objB2 = null;
        }
        ApplicationInfo applicationInfo = (ApplicationInfo) objB2;
        if (configuration.getReleaseStage() == null) {
            configuration.setReleaseStage((applicationInfo == null || (applicationInfo.flags & 2) == 0) ? RELEASE_STAGE_PRODUCTION : RELEASE_STAGE_DEVELOPMENT);
        }
        if (configuration.getLogger() == null || l.c(configuration.getLogger(), DebugLogger.INSTANCE)) {
            if (l.c(RELEASE_STAGE_PRODUCTION, configuration.getReleaseStage())) {
                configuration.setLogger(NoopLogger.INSTANCE);
            } else {
                configuration.setLogger(DebugLogger.INSTANCE);
            }
        }
        if (configuration.getVersionCode() == null || ((versionCode = configuration.getVersionCode()) != null && versionCode.intValue() == 0)) {
            configuration.setVersionCode(packageInfo != null ? Integer.valueOf(packageInfo.versionCode) : null);
        }
        if (configuration.getProjectPackages().isEmpty()) {
            configuration.setProjectPackages(Q.c(packageName));
        }
        Provider<String> providerCollectBuildUuid = collectBuildUuid(applicationInfo, backgroundTaskService);
        if (configuration.getDelivery() == null) {
            Logger logger = configuration.getLogger();
            l.d(logger);
            configuration.setDelivery(new DefaultDelivery(connectivity, logger));
        }
        return convertToImmutableConfig(configuration, providerCollectBuildUuid, packageInfo, applicationInfo, h.a(new C18671(configuration, context)));
    }

    private static final void validateApiKey(String str) {
        if (isInvalidApiKey(str)) {
            DebugLogger.INSTANCE.w(l.n("Invalid configuration. apiKey should be a 32-character hexademical string, got ", str));
        }
    }

    public static final ImmutableConfig convertToImmutableConfig(Configuration configuration, Provider<String> provider) {
        return convertToImmutableConfig$default(configuration, provider, null, null, null, 28, null);
    }

    public static final ImmutableConfig convertToImmutableConfig(Configuration configuration, Provider<String> provider, PackageInfo packageInfo) {
        return convertToImmutableConfig$default(configuration, provider, packageInfo, null, null, 24, null);
    }

    public static final ImmutableConfig convertToImmutableConfig(Configuration configuration, Provider<String> provider, PackageInfo packageInfo, ApplicationInfo applicationInfo) {
        return convertToImmutableConfig$default(configuration, provider, packageInfo, applicationInfo, null, 16, null);
    }

    public static final ImmutableConfig convertToImmutableConfig(Configuration configuration, Provider<String> provider, PackageInfo packageInfo, ApplicationInfo applicationInfo, Lazy<? extends File> lazy) {
        ErrorTypes errorTypesCopy$bugsnag_android_core_release = configuration.getAutoDetectErrors() ? configuration.getEnabledErrorTypes().copy$bugsnag_android_core_release() : new ErrorTypes(false);
        String apiKey = configuration.getApiKey();
        boolean autoDetectErrors = configuration.getAutoDetectErrors();
        boolean autoTrackSessions = configuration.getAutoTrackSessions();
        ThreadSendPolicy sendThreads = configuration.getSendThreads();
        Set setT0 = C3181o.T0(configuration.getDiscardClasses());
        Set<String> enabledReleaseStages = configuration.getEnabledReleaseStages();
        Set setT1 = enabledReleaseStages == null ? null : C3181o.T0(enabledReleaseStages);
        Set setT2 = C3181o.T0(configuration.getProjectPackages());
        String releaseStage = configuration.getReleaseStage();
        String appVersion = configuration.getAppVersion();
        Integer versionCode = configuration.getVersionCode();
        String appType = configuration.getAppType();
        Delivery delivery = configuration.getDelivery();
        EndpointConfiguration endpoints = configuration.getEndpoints();
        boolean persistUser = configuration.getPersistUser();
        boolean generateAnonymousId = configuration.getGenerateAnonymousId();
        long launchDurationMillis = configuration.getLaunchDurationMillis();
        Logger logger = configuration.getLogger();
        l.d(logger);
        int maxBreadcrumbs = configuration.getMaxBreadcrumbs();
        int maxPersistedEvents = configuration.getMaxPersistedEvents();
        int maxPersistedSessions = configuration.getMaxPersistedSessions();
        int maxReportedThreads = configuration.getMaxReportedThreads();
        int maxStringValueLength = configuration.getMaxStringValueLength();
        long threadCollectionTimeLimitMillis = configuration.getThreadCollectionTimeLimitMillis();
        Set<BreadcrumbType> enabledBreadcrumbTypes = configuration.getEnabledBreadcrumbTypes();
        return new ImmutableConfig(apiKey, autoDetectErrors, errorTypesCopy$bugsnag_android_core_release, autoTrackSessions, sendThreads, setT0, setT1, setT2, enabledBreadcrumbTypes == null ? null : C3181o.T0(enabledBreadcrumbTypes), C3181o.T0(configuration.getTelemetry()), releaseStage, provider, appVersion, versionCode, appType, delivery, endpoints, persistUser, launchDurationMillis, logger, maxBreadcrumbs, maxPersistedEvents, maxPersistedSessions, maxReportedThreads, maxStringValueLength, threadCollectionTimeLimitMillis, lazy, configuration.getSendLaunchCrashesSynchronously(), configuration.isAttemptDeliveryOnCrash(), generateAnonymousId, packageInfo, applicationInfo, C3181o.T0(configuration.getRedactedKeys()));
    }
}
