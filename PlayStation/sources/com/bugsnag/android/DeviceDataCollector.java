package com.bugsnag.android;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.util.DisplayMetrics;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.TaskType;
import com.bugsnag.android.internal.dag.Provider;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import p277rc.I;

/* JADX INFO: compiled from: DeviceDataCollector.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u00020 2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010&\u001a\u00020\u001eH\u0002¢\u0006\u0004\b&\u0010$J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b*\u0010$J\u0019\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\u0002052\u0006\u00104\u001a\u00020,¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u0002052\u0006\u00104\u001a\u00020,¢\u0006\u0004\b8\u00107J\u001b\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u000109¢\u0006\u0004\b:\u0010;J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e0<¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020,H\u0007¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u0004\u0018\u00010,¢\u0006\u0004\bA\u00100J\u0011\u0010C\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\bB\u0010$J\u0017\u0010G\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020\u001aH\u0000¢\u0006\u0004\bE\u0010FJ\u001d\u0010J\u001a\u00020 2\u0006\u0010H\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020\u001e¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010OR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010PR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010NR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010QR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010RR\u001c\u0010U\u001a\n T*\u0004\u0018\u00010S0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010W\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u0004\u0018\u00010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u0004\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010_\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010^R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001e0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001e\u0010d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006i"}, d2 = {"Lcom/bugsnag/android/DeviceDataCollector;", "", "Lcom/bugsnag/android/Connectivity;", "connectivity", "Landroid/content/Context;", "appContext", "Landroid/content/res/Resources;", "resources", "Lcom/bugsnag/android/internal/dag/Provider;", "Lcom/bugsnag/android/DeviceIdStore$DeviceIds;", "deviceIdStore", "Lcom/bugsnag/android/DeviceBuildInfo;", "buildInfo", "Ljava/io/File;", "dataDirectory", "", "rootedFuture", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "bgTaskService", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Lcom/bugsnag/android/Connectivity;Landroid/content/Context;Landroid/content/res/Resources;Lcom/bugsnag/android/internal/dag/Provider;Lcom/bugsnag/android/DeviceBuildInfo;Ljava/io/File;Lcom/bugsnag/android/internal/dag/Provider;Lcom/bugsnag/android/internal/BackgroundTaskService;Lcom/bugsnag/android/Logger;)V", "checkIsRooted", "()Z", "isEmulator", "", "getScreenDensityDpi", "()Ljava/lang/Integer;", "", "", "into", "Lqc/E;", "populateBatteryInfo", "(Ljava/util/Map;)V", "getLocationStatus", "()Ljava/lang/String;", "isLocationEnabled", "getNetworkAccess", "", "getScreenDensity", "()Ljava/lang/Float;", "getScreenResolution", "Ljava/util/concurrent/Future;", "", "retrieveTotalDeviceMemory", "()Ljava/util/concurrent/Future;", "calculateTotalMemory", "()Ljava/lang/Long;", "Lcom/bugsnag/android/Device;", "generateDevice", "()Lcom/bugsnag/android/Device;", "now", "Lcom/bugsnag/android/DeviceWithState;", "generateDeviceWithState", "(J)Lcom/bugsnag/android/DeviceWithState;", "generateInternalDeviceWithState", "", "getDeviceMetadata", "()Ljava/util/Map;", "", "getCpuAbi", "()[Ljava/lang/String;", "calculateFreeDisk", "()J", "calculateFreeMemory", "getOrientationAsString$bugsnag_android_core_release", "getOrientationAsString", "newOrientation", "updateOrientation$bugsnag_android_core_release", "(I)Z", "updateOrientation", "key", "value", "addRuntimeVersionInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/bugsnag/android/Connectivity;", "Landroid/content/Context;", "Lcom/bugsnag/android/internal/dag/Provider;", "Lcom/bugsnag/android/DeviceBuildInfo;", "Ljava/io/File;", "Lcom/bugsnag/android/internal/BackgroundTaskService;", "Lcom/bugsnag/android/Logger;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "displayMetrics", "Landroid/util/DisplayMetrics;", "emulator", "Z", "screenDensity", "Ljava/lang/Float;", "dpi", "Ljava/lang/Integer;", "screenResolution", "Ljava/lang/String;", "locale", "cpuAbi", "[Ljava/lang/String;", "runtimeVersions", "Ljava/util/Map;", "totalMemoryFuture", "Ljava/util/concurrent/Future;", "Ljava/util/concurrent/atomic/AtomicInteger;", "orientation", "Ljava/util/concurrent/atomic/AtomicInteger;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DeviceDataCollector {
    private final Context appContext;
    private final BackgroundTaskService bgTaskService;
    private final DeviceBuildInfo buildInfo;
    private final Connectivity connectivity;
    private final File dataDirectory;
    private final Provider<DeviceIdStore.DeviceIds> deviceIdStore;
    private final DisplayMetrics displayMetrics;
    private final Logger logger;
    private AtomicInteger orientation;
    private final Provider<Boolean> rootedFuture;
    private Map<String, Object> runtimeVersions;
    private final boolean emulator = isEmulator();
    private final Float screenDensity = getScreenDensity();
    private final Integer dpi = getScreenDensityDpi();
    private final String screenResolution = getScreenResolution();
    private final String locale = Locale.getDefault().toString();
    private final String[] cpuAbi = getCpuAbi();
    private final Future<Long> totalMemoryFuture = retrieveTotalDeviceMemory();

    public DeviceDataCollector(Connectivity connectivity, Context context, Resources resources, Provider<DeviceIdStore.DeviceIds> provider, DeviceBuildInfo deviceBuildInfo, File file, Provider<Boolean> provider2, BackgroundTaskService backgroundTaskService, Logger logger) {
        this.connectivity = connectivity;
        this.appContext = context;
        this.deviceIdStore = provider;
        this.buildInfo = deviceBuildInfo;
        this.dataDirectory = file;
        this.rootedFuture = provider2;
        this.bgTaskService = backgroundTaskService;
        this.logger = logger;
        this.displayMetrics = resources.getDisplayMetrics();
        this.orientation = new AtomicInteger(resources.getConfiguration().orientation);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer apiLevel = deviceBuildInfo.getApiLevel();
        if (apiLevel != null) {
            linkedHashMap.put("androidApiLevel", Integer.valueOf(apiLevel.intValue()));
        }
        String osBuild = deviceBuildInfo.getOsBuild();
        if (osBuild != null) {
            linkedHashMap.put("osBuild", osBuild);
        }
        this.runtimeVersions = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: calculateFreeDisk$lambda-6$lambda-5, reason: not valid java name */
    public static final Long m16calculateFreeDisk$lambda6$lambda5(DeviceDataCollector deviceDataCollector) {
        return Long.valueOf(deviceDataCollector.dataDirectory.getUsableSpace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Long calculateTotalMemory() {
        Long lValueOf;
        Object objB;
        ActivityManager activityManagerFrom = ContextExtensionsKt.getActivityManagerFrom(this.appContext);
        if (activityManagerFrom == null) {
            lValueOf = null;
        } else {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManagerFrom.getMemoryInfo(memoryInfo);
            lValueOf = Long.valueOf(memoryInfo.totalMem);
        }
        if (lValueOf != null) {
            return lValueOf;
        }
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b((Long) Process.class.getDeclaredMethod("getTotalMemory", new Class[0]).invoke(null, new Object[0]));
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        return (Long) (p262qc.o.f(objB) ? null : objB);
    }

    private final boolean checkIsRooted() {
        try {
            Provider<Boolean> provider = this.rootedFuture;
            return provider != null && provider.get().booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    private final String getLocationStatus() {
        try {
            return isLocationEnabled() ? "allowed" : "disallowed";
        } catch (Exception unused) {
            this.logger.w("Could not get locationStatus");
            return null;
        }
    }

    private final String getNetworkAccess() {
        return this.connectivity.retrieveNetworkAccessState();
    }

    private final Float getScreenDensity() {
        DisplayMetrics displayMetrics = this.displayMetrics;
        if (displayMetrics == null) {
            return null;
        }
        return Float.valueOf(displayMetrics.density);
    }

    private final Integer getScreenDensityDpi() {
        DisplayMetrics displayMetrics = this.displayMetrics;
        if (displayMetrics == null) {
            return null;
        }
        return Integer.valueOf(displayMetrics.densityDpi);
    }

    private final String getScreenResolution() {
        DisplayMetrics displayMetrics = this.displayMetrics;
        if (displayMetrics == null) {
            return null;
        }
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        DisplayMetrics displayMetrics2 = this.displayMetrics;
        int iMin = Math.min(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iMax);
        sb2.append('x');
        sb2.append(iMin);
        return sb2.toString();
    }

    private final boolean isEmulator() {
        String fingerprint = this.buildInfo.getFingerprint();
        if (fingerprint != null) {
            return Zd.l.H(fingerprint, "unknown", false, 2, null) || Zd.l.M(fingerprint, "generic", false, 2, null) || Zd.l.M(fingerprint, "vbox", false, 2, null);
        }
        return false;
    }

    private final boolean isLocationEnabled() {
        if (Build.VERSION.SDK_INT >= 31) {
            LocationManager locationManager = ContextExtensionsKt.getLocationManager(this.appContext);
            return kotlin.jvm.internal.l.c(locationManager == null ? null : Boolean.valueOf(locationManager.isLocationEnabled()), Boolean.TRUE);
        }
        String string = Settings.Secure.getString(this.appContext.getContentResolver(), "location_providers_allowed");
        return string != null && string.length() > 0;
    }

    private final void populateBatteryInfo(Map<String, Object> into) {
        try {
            Intent intentRegisterReceiverSafe = ContextExtensionsKt.registerReceiverSafe(this.appContext, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), this.logger);
            if (intentRegisterReceiverSafe != null) {
                int intExtra = intentRegisterReceiverSafe.getIntExtra("level", -1);
                int intExtra2 = intentRegisterReceiverSafe.getIntExtra("scale", -1);
                if (intExtra != -1 || intExtra2 != -1) {
                    into.put("batteryLevel", Float.valueOf(intExtra / intExtra2));
                }
                int intExtra3 = intentRegisterReceiverSafe.getIntExtra("status", -1);
                into.put("charging", Boolean.valueOf(intExtra3 == 2 || intExtra3 == 5));
            }
        } catch (Exception unused) {
            this.logger.w("Could not get battery status");
        }
    }

    private final Future<Long> retrieveTotalDeviceMemory() {
        try {
            return this.bgTaskService.submitTask(TaskType.DEFAULT, new Callable() { // from class: com.bugsnag.android.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f23231a.calculateTotalMemory();
                }
            });
        } catch (RejectedExecutionException e10) {
            this.logger.w("Failed to lookup available device memory", e10);
            return null;
        }
    }

    public final void addRuntimeVersionInfo(String key, String value) {
        Map<String, Object> mapW = I.w(this.runtimeVersions);
        mapW.put(key, value);
        this.runtimeVersions = mapW;
    }

    @SuppressLint({"UsableSpace"})
    public final long calculateFreeDisk() {
        Object objB;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b((Long) this.bgTaskService.submitTask(TaskType.IO, new Callable() { // from class: com.bugsnag.android.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return DeviceDataCollector.m16calculateFreeDisk$lambda6$lambda5(this.f23232a);
                }
            }).get());
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        if (p262qc.o.f(objB)) {
            objB = 0L;
        }
        return ((Number) objB).longValue();
    }

    public final Long calculateFreeMemory() {
        Long lValueOf;
        try {
            ActivityManager activityManagerFrom = ContextExtensionsKt.getActivityManagerFrom(this.appContext);
            if (activityManagerFrom == null) {
                lValueOf = null;
            } else {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManagerFrom.getMemoryInfo(memoryInfo);
                lValueOf = Long.valueOf(memoryInfo.availMem);
            }
            return lValueOf != null ? lValueOf : (Long) Process.class.getDeclaredMethod("getFreeMemory", new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Device generateDevice() {
        Object objB;
        DeviceBuildInfo deviceBuildInfo = this.buildInfo;
        String[] strArr = this.cpuAbi;
        Boolean boolValueOf = Boolean.valueOf(checkIsRooted());
        DeviceIdStore.DeviceIds deviceIds = this.deviceIdStore.get();
        String deviceId = deviceIds == null ? null : deviceIds.getDeviceId();
        String str = this.locale;
        Future<Long> future = this.totalMemoryFuture;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b(future == null ? null : future.get());
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        return new Device(deviceBuildInfo, strArr, boolValueOf, deviceId, str, (Long) (p262qc.o.f(objB) ? null : objB), I.w(this.runtimeVersions));
    }

    public final DeviceWithState generateDeviceWithState(long now) {
        Object objB;
        DeviceBuildInfo deviceBuildInfo = this.buildInfo;
        Boolean boolValueOf = Boolean.valueOf(checkIsRooted());
        DeviceIdStore.DeviceIds deviceIds = this.deviceIdStore.get();
        String deviceId = deviceIds == null ? null : deviceIds.getDeviceId();
        String str = this.locale;
        Future<Long> future = this.totalMemoryFuture;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b(future == null ? null : future.get());
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        return new DeviceWithState(deviceBuildInfo, boolValueOf, deviceId, str, (Long) (p262qc.o.f(objB) ? null : objB), I.w(this.runtimeVersions), Long.valueOf(calculateFreeDisk()), calculateFreeMemory(), getOrientationAsString$bugsnag_android_core_release(), new Date(now));
    }

    public final DeviceWithState generateInternalDeviceWithState(long now) {
        Object objB;
        DeviceBuildInfo deviceBuildInfo = this.buildInfo;
        Boolean boolValueOf = Boolean.valueOf(checkIsRooted());
        DeviceIdStore.DeviceIds deviceIds = this.deviceIdStore.get();
        String internalDeviceId = deviceIds == null ? null : deviceIds.getInternalDeviceId();
        String str = this.locale;
        Future<Long> future = this.totalMemoryFuture;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b(future == null ? null : future.get());
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        return new DeviceWithState(deviceBuildInfo, boolValueOf, internalDeviceId, str, (Long) (p262qc.o.f(objB) ? null : objB), I.w(this.runtimeVersions), Long.valueOf(calculateFreeDisk()), calculateFreeMemory(), getOrientationAsString$bugsnag_android_core_release(), new Date(now));
    }

    public final String[] getCpuAbi() {
        String[] cpuAbis = this.buildInfo.getCpuAbis();
        return cpuAbis == null ? new String[0] : cpuAbis;
    }

    public final Map<String, Object> getDeviceMetadata() {
        HashMap map = new HashMap();
        populateBatteryInfo(map);
        map.put("locationStatus", getLocationStatus());
        map.put("networkAccess", getNetworkAccess());
        map.put("brand", this.buildInfo.getBrand());
        map.put("screenDensity", this.screenDensity);
        map.put("dpi", this.dpi);
        map.put("emulator", Boolean.valueOf(this.emulator));
        map.put("screenResolution", this.screenResolution);
        return map;
    }

    public final String getOrientationAsString$bugsnag_android_core_release() {
        int i10 = this.orientation.get();
        if (i10 == 1) {
            return "portrait";
        }
        if (i10 != 2) {
            return null;
        }
        return "landscape";
    }

    public final boolean updateOrientation$bugsnag_android_core_release(int newOrientation) {
        return this.orientation.getAndSet(newOrientation) != newOrientation;
    }
}
