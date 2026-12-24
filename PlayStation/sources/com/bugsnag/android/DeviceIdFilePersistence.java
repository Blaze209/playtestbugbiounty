package com.bugsnag.android;

import android.util.JsonReader;
import app.notifee.core.event.BlockStateEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;

/* JADX INFO: compiled from: DeviceIdFilePersistence.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/bugsnag/android/DeviceIdFilePersistence;", "Lcom/bugsnag/android/DeviceIdPersistence;", "Ljava/io/File;", "file", "Lkotlin/Function0;", "Ljava/util/UUID;", "deviceIdGenerator", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Ljava/io/File;LFc/a;Lcom/bugsnag/android/Logger;)V", "Lcom/bugsnag/android/DeviceId;", "loadDeviceIdInternal", "()Lcom/bugsnag/android/DeviceId;", "uuid", "", "persistNewDeviceUuid", "(Ljava/util/UUID;)Ljava/lang/String;", "Ljava/nio/channels/FileChannel;", "channel", "persistNewDeviceIdWithLock", "(Ljava/nio/channels/FileChannel;Ljava/util/UUID;)Ljava/lang/String;", "Ljava/nio/channels/FileLock;", "waitForFileLock", "(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileLock;", "", "requestCreateIfDoesNotExist", "loadDeviceId", "(Z)Ljava/lang/String;", "Ljava/io/File;", "LFc/a;", "Lcom/bugsnag/android/Logger;", "Lcom/bugsnag/android/SynchronizedStreamableStore;", "synchronizedStreamableStore", "Lcom/bugsnag/android/SynchronizedStreamableStore;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DeviceIdFilePersistence implements DeviceIdPersistence {
    private static final long FILE_LOCK_WAIT_MS = 25;
    private static final int MAX_FILE_LOCK_ATTEMPTS = 20;
    private final Fc.a<UUID> deviceIdGenerator;
    private final File file;
    private final Logger logger;
    private final SynchronizedStreamableStore<DeviceId> synchronizedStreamableStore;

    /* JADX INFO: renamed from: com.bugsnag.android.DeviceIdFilePersistence$loadDeviceIdInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceIdFilePersistence.kt */
    @kotlin.Metadata(k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends C2926j implements Function1<JsonReader, DeviceId> {
        AnonymousClass1(DeviceId.Companion companion) {
            super(1, companion, DeviceId.Companion.class, "fromReader", "fromReader(Landroid/util/JsonReader;)Lcom/bugsnag/android/DeviceId;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DeviceId invoke(JsonReader jsonReader) {
            return ((DeviceId.Companion) this.receiver).fromReader(jsonReader);
        }
    }

    public DeviceIdFilePersistence(File file, Fc.a<UUID> aVar, Logger logger) {
        this.file = file;
        this.deviceIdGenerator = aVar;
        this.logger = logger;
        try {
            file.createNewFile();
        } catch (Throwable th) {
            this.logger.w("Failed to created device ID file", th);
        }
        this.synchronizedStreamableStore = new SynchronizedStreamableStore<>(this.file);
    }

    private final DeviceId loadDeviceIdInternal() {
        if (this.file.length() <= 0) {
            return null;
        }
        try {
            return (DeviceId) this.synchronizedStreamableStore.load(new AnonymousClass1(DeviceId.INSTANCE));
        } catch (Throwable th) {
            this.logger.w("Failed to load device ID", th);
            return null;
        }
    }

    private final String persistNewDeviceIdWithLock(FileChannel channel, UUID uuid) throws InterruptedException, IOException {
        String id2;
        FileLock fileLockWaitForFileLock = waitForFileLock(channel);
        String id3 = null;
        if (fileLockWaitForFileLock == null) {
            return null;
        }
        try {
            DeviceId deviceIdLoadDeviceIdInternal = loadDeviceIdInternal();
            if (deviceIdLoadDeviceIdInternal != null) {
                id3 = deviceIdLoadDeviceIdInternal.getId();
            }
            if (id3 != null) {
                id2 = deviceIdLoadDeviceIdInternal.getId();
            } else {
                DeviceId deviceId = new DeviceId(uuid.toString());
                this.synchronizedStreamableStore.persist(deviceId);
                id2 = deviceId.getId();
            }
            return id2;
        } finally {
            fileLockWaitForFileLock.release();
        }
    }

    private final String persistNewDeviceUuid(UUID uuid) {
        try {
            FileChannel channel = new FileOutputStream(this.file).getChannel();
            try {
                String strPersistNewDeviceIdWithLock = persistNewDeviceIdWithLock(channel, uuid);
                Cc.a.a(channel, null);
                return strPersistNewDeviceIdWithLock;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(channel, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            this.logger.w("Failed to persist device ID", e10);
            return null;
        }
    }

    private final FileLock waitForFileLock(FileChannel channel) throws InterruptedException {
        for (int i10 = 0; i10 < MAX_FILE_LOCK_ATTEMPTS; i10++) {
            try {
                return channel.tryLock();
            } catch (OverlappingFileLockException unused) {
                java.lang.Thread.sleep(FILE_LOCK_WAIT_MS);
            }
        }
        return null;
    }

    @Override // com.bugsnag.android.DeviceIdPersistence
    public String loadDeviceId(boolean requestCreateIfDoesNotExist) {
        try {
            DeviceId deviceIdLoadDeviceIdInternal = loadDeviceIdInternal();
            if ((deviceIdLoadDeviceIdInternal == null ? null : deviceIdLoadDeviceIdInternal.getId()) != null) {
                return deviceIdLoadDeviceIdInternal.getId();
            }
            if (requestCreateIfDoesNotExist) {
                return persistNewDeviceUuid(this.deviceIdGenerator.invoke());
            }
            return null;
        } catch (Throwable th) {
            this.logger.w("Failed to load device ID", th);
            return null;
        }
    }
}
