package com.bugsnag.android;

import android.content.Context;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.dag.Provider;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeviceIdStore.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001(Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/bugsnag/android/DeviceIdStore;", "", "Landroid/content/Context;", "context", "Ljava/io/File;", "deviceIdFile", "Lkotlin/Function0;", "Ljava/util/UUID;", "deviceIdGenerator", "internalDeviceIdFile", "internalDeviceIdGenerator", "Lcom/bugsnag/android/internal/dag/Provider;", "Lcom/bugsnag/android/SharedPrefMigrator;", "sharedPrefMigrator", "Lcom/bugsnag/android/internal/ImmutableConfig;", "config", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Landroid/content/Context;Ljava/io/File;LFc/a;Ljava/io/File;LFc/a;Lcom/bugsnag/android/internal/dag/Provider;Lcom/bugsnag/android/internal/ImmutableConfig;Lcom/bugsnag/android/Logger;)V", "", "loadDeviceId", "()Ljava/lang/String;", "loadInternalDeviceId", "Lcom/bugsnag/android/DeviceIdStore$DeviceIds;", "load", "()Lcom/bugsnag/android/DeviceIdStore$DeviceIds;", "Ljava/io/File;", "LFc/a;", "Lcom/bugsnag/android/internal/dag/Provider;", "Lcom/bugsnag/android/Logger;", "Lcom/bugsnag/android/DeviceIdPersistence;", "persistence", "Lcom/bugsnag/android/DeviceIdPersistence;", "internalPersistence", "", "generateId", "Z", "deviceIds", "Lcom/bugsnag/android/DeviceIdStore$DeviceIds;", "DeviceIds", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DeviceIdStore {
    private final File deviceIdFile;
    private final Fc.a<UUID> deviceIdGenerator;
    private DeviceIds deviceIds;
    private final boolean generateId;
    private final File internalDeviceIdFile;
    private final Fc.a<UUID> internalDeviceIdGenerator;
    private DeviceIdPersistence internalPersistence;
    private final Logger logger;
    private DeviceIdPersistence persistence;
    private final Provider<SharedPrefMigrator> sharedPrefMigrator;

    /* JADX INFO: renamed from: com.bugsnag.android.DeviceIdStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceIdStore.kt */
    @kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n"}, d2 = {"<anonymous>", "Ljava/util/UUID;", "kotlin.jvm.PlatformType"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    static final class AnonymousClass1 extends kotlin.jvm.internal.n implements Fc.a<UUID> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        @Override // Fc.a
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: renamed from: com.bugsnag.android.DeviceIdStore$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceIdStore.kt */
    @kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n"}, d2 = {"<anonymous>", "Ljava/util/UUID;", "kotlin.jvm.PlatformType"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    static final class AnonymousClass2 extends kotlin.jvm.internal.n implements Fc.a<UUID> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0);
        }

        @Override // Fc.a
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: DeviceIdStore.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/DeviceIdStore$DeviceIds;", "", "deviceId", "", "internalDeviceId", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getInternalDeviceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final /* data */ class DeviceIds {
        private final String deviceId;
        private final String internalDeviceId;

        public DeviceIds(String str, String str2) {
            this.deviceId = str;
            this.internalDeviceId = str2;
        }

        public static /* synthetic */ DeviceIds copy$default(DeviceIds deviceIds, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = deviceIds.deviceId;
            }
            if ((i10 & 2) != 0) {
                str2 = deviceIds.internalDeviceId;
            }
            return deviceIds.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInternalDeviceId() {
            return this.internalDeviceId;
        }

        public final DeviceIds copy(String deviceId, String internalDeviceId) {
            return new DeviceIds(deviceId, internalDeviceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceIds)) {
                return false;
            }
            DeviceIds deviceIds = (DeviceIds) other;
            return kotlin.jvm.internal.l.c(this.deviceId, deviceIds.deviceId) && kotlin.jvm.internal.l.c(this.internalDeviceId, deviceIds.internalDeviceId);
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final String getInternalDeviceId() {
            return this.internalDeviceId;
        }

        public int hashCode() {
            String str = this.deviceId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.internalDeviceId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "DeviceIds(deviceId=" + ((Object) this.deviceId) + ", internalDeviceId=" + ((Object) this.internalDeviceId) + ')';
        }
    }

    public DeviceIdStore(Context context, Provider<SharedPrefMigrator> provider, ImmutableConfig immutableConfig, Logger logger) {
        this(context, null, null, null, null, provider, immutableConfig, logger, 30, null);
    }

    private final String loadDeviceId() {
        if (!this.generateId) {
            return null;
        }
        DeviceIdPersistence deviceIdPersistence = this.persistence;
        if (deviceIdPersistence == null) {
            kotlin.jvm.internal.l.u("persistence");
            throw null;
        }
        String strLoadDeviceId = deviceIdPersistence.loadDeviceId(false);
        if (strLoadDeviceId != null) {
            return strLoadDeviceId;
        }
        String strLoadDeviceId2 = this.sharedPrefMigrator.get().loadDeviceId(false);
        if (strLoadDeviceId2 != null) {
            return strLoadDeviceId2;
        }
        DeviceIdPersistence deviceIdPersistence2 = this.persistence;
        if (deviceIdPersistence2 != null) {
            return deviceIdPersistence2.loadDeviceId(true);
        }
        kotlin.jvm.internal.l.u("persistence");
        throw null;
    }

    private final String loadInternalDeviceId() {
        if (!this.generateId) {
            return null;
        }
        DeviceIdPersistence deviceIdPersistence = this.internalPersistence;
        if (deviceIdPersistence != null) {
            return deviceIdPersistence.loadDeviceId(true);
        }
        kotlin.jvm.internal.l.u("internalPersistence");
        throw null;
    }

    public final DeviceIds load() {
        DeviceIds deviceIds = this.deviceIds;
        if (deviceIds != null) {
            return deviceIds;
        }
        this.persistence = new DeviceIdFilePersistence(this.deviceIdFile, this.deviceIdGenerator, this.logger);
        this.internalPersistence = new DeviceIdFilePersistence(this.internalDeviceIdFile, this.internalDeviceIdGenerator, this.logger);
        String strLoadDeviceId = loadDeviceId();
        String strLoadInternalDeviceId = loadInternalDeviceId();
        if (strLoadDeviceId != null || strLoadInternalDeviceId != null) {
            this.deviceIds = new DeviceIds(strLoadDeviceId, strLoadInternalDeviceId);
        }
        return this.deviceIds;
    }

    public DeviceIdStore(Context context, File file, Fc.a<UUID> aVar, Provider<SharedPrefMigrator> provider, ImmutableConfig immutableConfig, Logger logger) {
        this(context, file, aVar, null, null, provider, immutableConfig, logger, 24, null);
    }

    public DeviceIdStore(Context context, File file, Fc.a<UUID> aVar, File file2, Provider<SharedPrefMigrator> provider, ImmutableConfig immutableConfig, Logger logger) {
        this(context, file, aVar, file2, null, provider, immutableConfig, logger, 16, null);
    }

    public DeviceIdStore(Context context, File file, Provider<SharedPrefMigrator> provider, ImmutableConfig immutableConfig, Logger logger) {
        this(context, file, null, null, null, provider, immutableConfig, logger, 28, null);
    }

    public DeviceIdStore(Context context, File file, Fc.a<UUID> aVar, File file2, Fc.a<UUID> aVar2, Provider<SharedPrefMigrator> provider, ImmutableConfig immutableConfig, Logger logger) {
        this.deviceIdFile = file;
        this.deviceIdGenerator = aVar;
        this.internalDeviceIdFile = file2;
        this.internalDeviceIdGenerator = aVar2;
        this.sharedPrefMigrator = provider;
        this.logger = logger;
        this.generateId = immutableConfig.getGenerateAnonymousId();
    }

    public /* synthetic */ DeviceIdStore(Context context, File file, Fc.a aVar, File file2, Fc.a aVar2, Provider provider, ImmutableConfig immutableConfig, Logger logger, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? new File(context.getFilesDir(), "device-id") : file, (i10 & 4) != 0 ? AnonymousClass1.INSTANCE : aVar, (i10 & 8) != 0 ? new File(context.getFilesDir(), "internal-device-id") : file2, (i10 & 16) != 0 ? AnonymousClass2.INSTANCE : aVar2, provider, immutableConfig, logger);
    }
}
