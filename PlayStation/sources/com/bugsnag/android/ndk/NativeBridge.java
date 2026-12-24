package com.bugsnag.android.ndk;

import android.os.Build;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.BreadcrumbType;
import com.bugsnag.android.Logger;
import com.bugsnag.android.NativeInterface;
import com.bugsnag.android.StateEvent;
import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.StateObserver;
import com.bugsnag.android.internal.TaskType;
import java.io.File;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: NativeBridge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0082 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\b*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ`\u0010*\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0086 ¢\u0006\u0004\b*\u0010+J0\u00100\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0086 ¢\u0006\u0004\b0\u00101J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u00102J(\u00105\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b5\u00106J(\u00108\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u00104\u001a\u000207H\u0086 ¢\u0006\u0004\b8\u00109J(\u0010:\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b:\u0010;J(\u0010<\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b<\u00106J\u0010\u0010=\u001a\u00020\rH\u0086 ¢\u0006\u0004\b=\u0010\u0011J\u0010\u0010>\u001a\u00020\rH\u0086 ¢\u0006\u0004\b>\u0010\u0011J\u0018\u0010?\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b?\u0010@J \u0010A\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\rH\u0086 ¢\u0006\u0004\bC\u0010\u0011J\u0018\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bE\u0010@J \u0010H\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bH\u0010IJ\u0018\u0010K\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\bK\u0010LJ\u0018\u0010M\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0086 ¢\u0006\u0004\bM\u0010NJ\u0018\u0010P\u001a\u00020\r2\u0006\u0010O\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bP\u0010@J\u0018\u0010R\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bR\u0010@J\u0018\u0010S\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bS\u0010@J\u0018\u0010T\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bT\u0010@J\u0010\u0010V\u001a\u00020UH\u0086 ¢\u0006\u0004\bV\u0010WJ \u0010Y\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010X\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bY\u0010IJ\"\u0010[\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010Z\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b[\u0010BJ\u0018\u0010\\\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\\\u0010@J\u0010\u0010]\u001a\u00020\rH\u0086 ¢\u0006\u0004\b]\u0010\u0011J\u0010\u0010^\u001a\u00020\rH\u0086 ¢\u0006\u0004\b^\u0010\u0011J$\u0010a\u001a\u00020\r2\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0_H\u0086 ¢\u0006\u0004\ba\u0010bJ\u0018\u0010d\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bd\u0010@J\u0018\u0010e\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\be\u0010@J\u001e\u0010f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010_H\u0086 ¢\u0006\u0004\bf\u0010gJ\u001e\u0010h\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010_H\u0086 ¢\u0006\u0004\bh\u0010gJ\u0018\u0010j\u001a\u00020\r2\u0006\u0010i\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bj\u0010@J\u0018\u0010l\u001a\u00020\r2\u0006\u0010k\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\bl\u0010LJ\u0017\u0010o\u001a\u00020\r2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010qR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010v\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010y\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010|\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010'\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010~¨\u0006\u007f"}, d2 = {"Lcom/bugsnag/android/ndk/NativeBridge;", "Lcom/bugsnag/android/internal/StateObserver;", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "bgTaskService", "<init>", "(Lcom/bugsnag/android/internal/BackgroundTaskService;)V", "", "name", "", "type", "timestamp", "", "metadata", "Lqc/E;", "addBreadcrumb", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Object;)V", "deliverPendingReports", "()V", "msg", "", "isInvalidMessage", "(Ljava/lang/Object;)Z", "Lcom/bugsnag/android/StateEvent$Install;", "arg", "handleInstallMessage", "(Lcom/bugsnag/android/StateEvent$Install;)V", "Lcom/bugsnag/android/StateEvent$AddMetadata;", "handleAddMetadata", "(Lcom/bugsnag/android/StateEvent$AddMetadata;)V", "Lcom/bugsnag/android/BreadcrumbType;", "toNativeValue", "(Lcom/bugsnag/android/BreadcrumbType;)I", "apiKey", "reportingDirectory", "lastRunInfoPath", "eventUUID", "consecutiveLaunchCrashes", "autoDetectNdkCrashes", "apiLevel", "is32bit", "threadSendPolicy", "maxBreadcrumbs", "install", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIZII)V", "sessionID", "key", "handledCount", "unhandledCount", "startedSession", "(Ljava/lang/String;Ljava/lang/String;II)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "tab", "value", "addMetadataString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "addMetadataDouble", "(Ljava/lang/String;Ljava/lang/String;D)V", "addMetadataBoolean", "(Ljava/lang/String;Ljava/lang/String;Z)V", "addMetadataOpaque", "addHandledEvent", "addUnhandledEvent", "clearMetadataTab", "(Ljava/lang/String;)V", "removeMetadata", "(Ljava/lang/String;Ljava/lang/String;)V", "pausedSession", "context", "updateContext", "inForeground", "activityName", "updateInForeground", "(ZLjava/lang/String;)V", "isLaunching", "updateIsLaunching", "(Z)V", "updateLastRunInfo", "(I)V", "orientation", "updateOrientation", "newValue", "updateUserId", "updateUserEmail", "updateUserName", "", "getSignalUnwindStackFunction", "()J", "memoryTrimLevelDescription", "updateLowMemory", "variant", "addFeatureFlag", "clearFeatureFlag", "clearFeatureFlags", "refreshSymbolTable", "", "counts", "initCallbackCounts", "(Ljava/util/Map;)V", "callback", "notifyAddCallback", "notifyRemoveCallback", "getCurrentCallbackSetCounts", "()Ljava/util/Map;", "getCurrentNativeApiCallUsage", "data", "setStaticJsonData", "enabled", "setInternalMetricsEnabled", "Lcom/bugsnag/android/StateEvent;", "event", "onStateChange", "(Lcom/bugsnag/android/StateEvent;)V", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "installed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/io/File;", "reportDirectory", "Ljava/io/File;", "Lcom/bugsnag/android/Logger;", "logger", "Lcom/bugsnag/android/Logger;", "()Z", "bugsnag-plugin-android-ndk_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class NativeBridge implements StateObserver {
    private final BackgroundTaskService bgTaskService;
    private final ReentrantLock lock = new ReentrantLock();
    private final AtomicBoolean installed = new AtomicBoolean(false);
    private final File reportDirectory = NativeInterface.getNativeReportPath();
    private final Logger logger = NativeInterface.getLogger();

    /* JADX INFO: compiled from: NativeBridge.kt */
    @Metadata(k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BreadcrumbType.valuesCustom().length];
            iArr[BreadcrumbType.ERROR.ordinal()] = 1;
            iArr[BreadcrumbType.LOG.ordinal()] = 2;
            iArr[BreadcrumbType.MANUAL.ordinal()] = 3;
            iArr[BreadcrumbType.NAVIGATION.ordinal()] = 4;
            iArr[BreadcrumbType.PROCESS.ordinal()] = 5;
            iArr[BreadcrumbType.REQUEST.ordinal()] = 6;
            iArr[BreadcrumbType.STATE.ordinal()] = 7;
            iArr[BreadcrumbType.USER.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NativeBridge(BackgroundTaskService backgroundTaskService) {
        this.bgTaskService = backgroundTaskService;
    }

    private final native void addBreadcrumb(String name, int type, String timestamp, Object metadata);

    private final void deliverPendingReports() {
        ReportDiscardScanner reportDiscardScanner = new ReportDiscardScanner(this.logger, null, 2, null);
        File[] fileArrListFiles = this.reportDirectory.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (reportDiscardScanner.shouldDiscard(file)) {
                file.delete();
            } else {
                NativeInterface.deliverReport(file);
            }
        }
    }

    private final void handleAddMetadata(StateEvent.AddMetadata arg) {
        if (arg.key != null) {
            Object objMakeSafe = OpaqueValue.INSTANCE.makeSafe(arg.value);
            if (objMakeSafe instanceof String) {
                String str = arg.section;
                String str2 = arg.key;
                l.d(str2);
                addMetadataString(str, str2, (String) objMakeSafe);
                return;
            }
            if (objMakeSafe instanceof Boolean) {
                String str3 = arg.section;
                String str4 = arg.key;
                l.d(str4);
                addMetadataBoolean(str3, str4, ((Boolean) objMakeSafe).booleanValue());
                return;
            }
            if (objMakeSafe instanceof Number) {
                String str5 = arg.section;
                String str6 = arg.key;
                l.d(str6);
                addMetadataDouble(str5, str6, ((Number) objMakeSafe).doubleValue());
                return;
            }
            if (objMakeSafe instanceof OpaqueValue) {
                String str7 = arg.section;
                String str8 = arg.key;
                l.d(str8);
                addMetadataOpaque(str7, str8, ((OpaqueValue) objMakeSafe).getJson());
            }
        }
    }

    private final void handleInstallMessage(StateEvent.Install arg) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.installed.get()) {
                this.logger.w(l.n("Received duplicate setup message with arg: ", arg));
            } else {
                install(arg.apiKey, this.reportDirectory.getAbsolutePath(), arg.lastRunInfoPath, UUID.randomUUID().toString(), arg.consecutiveLaunchCrashes, arg.autoDetectNdkCrashes, Build.VERSION.SDK_INT, is32bit(), arg.sendThreads.ordinal(), arg.maxBreadcrumbs);
                this.installed.set(true);
            }
            E e10 = E.f45250a;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final boolean is32bit() {
        boolean z10 = false;
        for (String str : NativeInterface.getCpuAbi()) {
            if (Zd.l.M(str, "64", false, 2, null)) {
                z10 = true;
                break;
            }
        }
        return !z10;
    }

    private final boolean isInvalidMessage(Object msg) {
        if (msg == null || !(msg instanceof StateEvent)) {
            return true;
        }
        if (this.installed.get() || (msg instanceof StateEvent.Install)) {
            return false;
        }
        this.logger.w(l.n("Received message before INSTALL: ", msg));
        return true;
    }

    private final int toNativeValue(BreadcrumbType breadcrumbType) {
        switch (WhenMappings.$EnumSwitchMapping$0[breadcrumbType.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return 4;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 5;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 6;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 7;
            default:
                throw new p262qc.l();
        }
    }

    public final void addBreadcrumb(String name, String type, String timestamp, Object metadata) {
        BreadcrumbType breadcrumbType;
        BreadcrumbType[] breadcrumbTypeArrValuesCustom = BreadcrumbType.valuesCustom();
        int length = breadcrumbTypeArrValuesCustom.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                breadcrumbType = null;
                break;
            }
            breadcrumbType = breadcrumbTypeArrValuesCustom[i10];
            if (l.c(breadcrumbType.toString(), type)) {
                break;
            } else {
                i10++;
            }
        }
        if (breadcrumbType == null) {
            breadcrumbType = BreadcrumbType.MANUAL;
        }
        addBreadcrumb(name, toNativeValue(breadcrumbType), timestamp, metadata);
    }

    public final native void addFeatureFlag(String name, String variant);

    public final native void addHandledEvent();

    public final native void addMetadataBoolean(String tab, String key, boolean value);

    public final native void addMetadataDouble(String tab, String key, double value);

    public final native void addMetadataOpaque(String tab, String key, String value);

    public final native void addMetadataString(String tab, String key, String value);

    public final native void addUnhandledEvent();

    public final native void clearFeatureFlag(String name);

    public final native void clearFeatureFlags();

    public final native void clearMetadataTab(String tab);

    public final native Map<String, Integer> getCurrentCallbackSetCounts();

    public final native Map<String, Boolean> getCurrentNativeApiCallUsage();

    public final native long getSignalUnwindStackFunction();

    public final native void initCallbackCounts(Map<String, Integer> counts);

    public final native void install(String apiKey, String reportingDirectory, String lastRunInfoPath, String eventUUID, int consecutiveLaunchCrashes, boolean autoDetectNdkCrashes, int apiLevel, boolean is32bit, int threadSendPolicy, int maxBreadcrumbs);

    public final native void notifyAddCallback(String callback);

    public final native void notifyRemoveCallback(String callback);

    @Override // com.bugsnag.android.internal.StateObserver
    public void onStateChange(StateEvent event) {
        if (isInvalidMessage(event)) {
            return;
        }
        if (event instanceof StateEvent.Install) {
            handleInstallMessage((StateEvent.Install) event);
            return;
        }
        if (event instanceof StateEvent.DeliverPending) {
            deliverPendingReports();
            return;
        }
        if (event instanceof StateEvent.AddMetadata) {
            handleAddMetadata((StateEvent.AddMetadata) event);
            return;
        }
        if (event instanceof StateEvent.ClearMetadataSection) {
            clearMetadataTab(((StateEvent.ClearMetadataSection) event).section);
            return;
        }
        if (event instanceof StateEvent.ClearMetadataValue) {
            StateEvent.ClearMetadataValue clearMetadataValue = (StateEvent.ClearMetadataValue) event;
            String str = clearMetadataValue.section;
            String str2 = clearMetadataValue.key;
            removeMetadata(str, str2 != null ? str2 : "");
            return;
        }
        if (event instanceof StateEvent.AddBreadcrumb) {
            StateEvent.AddBreadcrumb addBreadcrumb = (StateEvent.AddBreadcrumb) event;
            addBreadcrumb(addBreadcrumb.message, toNativeValue(addBreadcrumb.type), addBreadcrumb.timestamp, addBreadcrumb.metadata);
            return;
        }
        if (l.c(event, StateEvent.NotifyHandled.INSTANCE)) {
            addHandledEvent();
            return;
        }
        if (l.c(event, StateEvent.NotifyUnhandled.INSTANCE)) {
            addUnhandledEvent();
            return;
        }
        if (l.c(event, StateEvent.PauseSession.INSTANCE)) {
            pausedSession();
            return;
        }
        if (event instanceof StateEvent.StartSession) {
            StateEvent.StartSession startSession = (StateEvent.StartSession) event;
            startedSession(startSession.id, startSession.startedAt, startSession.handledCount, startSession.getUnhandledCount());
            return;
        }
        if (event instanceof StateEvent.UpdateContext) {
            String str3 = ((StateEvent.UpdateContext) event).context;
            updateContext(str3 != null ? str3 : "");
            return;
        }
        if (event instanceof StateEvent.UpdateInForeground) {
            StateEvent.UpdateInForeground updateInForeground = (StateEvent.UpdateInForeground) event;
            boolean z10 = updateInForeground.inForeground;
            String contextActivity = updateInForeground.getContextActivity();
            updateInForeground(z10, contextActivity != null ? contextActivity : "");
            return;
        }
        if (event instanceof StateEvent.UpdateLastRunInfo) {
            updateLastRunInfo(((StateEvent.UpdateLastRunInfo) event).consecutiveLaunchCrashes);
            return;
        }
        if (event instanceof StateEvent.UpdateIsLaunching) {
            StateEvent.UpdateIsLaunching updateIsLaunching = (StateEvent.UpdateIsLaunching) event;
            updateIsLaunching(updateIsLaunching.isLaunching);
            if (updateIsLaunching.isLaunching) {
                return;
            }
            this.bgTaskService.submitTask(TaskType.DEFAULT, new Runnable() { // from class: T3.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8526q.refreshSymbolTable();
                }
            });
            return;
        }
        if (event instanceof StateEvent.UpdateOrientation) {
            String str4 = ((StateEvent.UpdateOrientation) event).orientation;
            updateOrientation(str4 != null ? str4 : "");
            return;
        }
        if (event instanceof StateEvent.UpdateUser) {
            StateEvent.UpdateUser updateUser = (StateEvent.UpdateUser) event;
            String id2 = updateUser.user.getId();
            if (id2 == null) {
                id2 = "";
            }
            updateUserId(id2);
            String name = updateUser.user.getName();
            if (name == null) {
                name = "";
            }
            updateUserName(name);
            String email = updateUser.user.getEmail();
            updateUserEmail(email != null ? email : "");
            return;
        }
        if (event instanceof StateEvent.UpdateMemoryTrimEvent) {
            StateEvent.UpdateMemoryTrimEvent updateMemoryTrimEvent = (StateEvent.UpdateMemoryTrimEvent) event;
            updateLowMemory(updateMemoryTrimEvent.isLowMemory, updateMemoryTrimEvent.memoryTrimLevelDescription);
        } else if (event instanceof StateEvent.AddFeatureFlag) {
            StateEvent.AddFeatureFlag addFeatureFlag = (StateEvent.AddFeatureFlag) event;
            addFeatureFlag(addFeatureFlag.name, addFeatureFlag.variant);
        } else if (event instanceof StateEvent.ClearFeatureFlag) {
            clearFeatureFlag(((StateEvent.ClearFeatureFlag) event).name);
        } else if (event instanceof StateEvent.ClearFeatureFlags) {
            clearFeatureFlags();
        }
    }

    public final native void pausedSession();

    public final native void refreshSymbolTable();

    public final native void removeMetadata(String tab, String key);

    public final native void setInternalMetricsEnabled(boolean enabled);

    public final native void setStaticJsonData(String data);

    public final native void startedSession(String sessionID, String key, int handledCount, int unhandledCount);

    public final native void updateContext(String context);

    public final native void updateInForeground(boolean inForeground, String activityName);

    public final native void updateIsLaunching(boolean isLaunching);

    public final native void updateLastRunInfo(int consecutiveLaunchCrashes);

    public final native void updateLowMemory(boolean newValue, String memoryTrimLevelDescription);

    public final native void updateOrientation(String orientation);

    public final native void updateUserEmail(String newValue);

    public final native void updateUserId(String newValue);

    public final native void updateUserName(String newValue);
}
