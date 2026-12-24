package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p262qc.E;

/* JADX INFO: compiled from: LastRunInfoStore.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\fR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/bugsnag/android/LastRunInfoStore;", "", "Lcom/bugsnag/android/internal/ImmutableConfig;", "config", "<init>", "(Lcom/bugsnag/android/internal/ImmutableConfig;)V", "Lcom/bugsnag/android/LastRunInfo;", "lastRunInfo", "Lqc/E;", "persistImpl", "(Lcom/bugsnag/android/LastRunInfo;)V", "loadImpl", "()Lcom/bugsnag/android/LastRunInfo;", "", "key", "", "asIntValue", "(Ljava/lang/String;Ljava/lang/String;)I", "", "asBooleanValue", "(Ljava/lang/String;Ljava/lang/String;)Z", "persist", "load", "Ljava/io/File;", "file", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "Lcom/bugsnag/android/Logger;", "logger", "Lcom/bugsnag/android/Logger;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class LastRunInfoStore {
    private final File file;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private final Logger logger;

    public LastRunInfoStore(ImmutableConfig immutableConfig) {
        this.file = new File(immutableConfig.getPersistenceDirectory().getValue(), "bugsnag/last-run-info");
        this.logger = immutableConfig.getLogger();
    }

    private final boolean asBooleanValue(String str, String str2) {
        return Boolean.parseBoolean(Zd.l.N0(str, kotlin.jvm.internal.l.n(str2, "="), null, 2, null));
    }

    private final int asIntValue(String str, String str2) {
        return Integer.parseInt(Zd.l.N0(str, kotlin.jvm.internal.l.n(str2, "="), null, 2, null));
    }

    private final LastRunInfo loadImpl() {
        if (!this.file.exists()) {
            return null;
        }
        List listA0 = Zd.l.A0(Cc.d.d(this.file, null, 1, null), new String[]{"\n"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!Zd.l.b0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != 3) {
            this.logger.w(kotlin.jvm.internal.l.n("Unexpected number of lines when loading LastRunInfo. Skipping load. ", arrayList));
            return null;
        }
        try {
            LastRunInfo lastRunInfo = new LastRunInfo(asIntValue((String) arrayList.get(0), "consecutiveLaunchCrashes"), asBooleanValue((String) arrayList.get(1), "crashed"), asBooleanValue((String) arrayList.get(2), "crashedDuringLaunch"));
            this.logger.d(kotlin.jvm.internal.l.n("Loaded: ", lastRunInfo));
            return lastRunInfo;
        } catch (NumberFormatException e10) {
            this.logger.w("Failed to read consecutiveLaunchCrashes from saved lastRunInfo", e10);
            return null;
        }
    }

    private final void persistImpl(LastRunInfo lastRunInfo) {
        KeyValueWriter keyValueWriter = new KeyValueWriter();
        keyValueWriter.add("consecutiveLaunchCrashes", Integer.valueOf(lastRunInfo.getConsecutiveLaunchCrashes()));
        keyValueWriter.add("crashed", Boolean.valueOf(lastRunInfo.getCrashed()));
        keyValueWriter.add("crashedDuringLaunch", Boolean.valueOf(lastRunInfo.getCrashedDuringLaunch()));
        String string = keyValueWriter.toString();
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        Cc.d.f(this.file, string, null, 2, null);
        this.logger.d(kotlin.jvm.internal.l.n("Persisted: ", string));
    }

    public final File getFile() {
        return this.file;
    }

    public final LastRunInfo load() {
        LastRunInfo lastRunInfoLoadImpl;
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        try {
            lastRunInfoLoadImpl = loadImpl();
        } catch (Throwable th) {
            try {
                this.logger.w("Unexpectedly failed to load LastRunInfo.", th);
                lastRunInfoLoadImpl = null;
            } finally {
                lock.unlock();
            }
        }
        return lastRunInfoLoadImpl;
    }

    public final void persist(LastRunInfo lastRunInfo) {
        ReentrantReadWriteLock.WriteLock writeLock = this.lock.writeLock();
        writeLock.lock();
        try {
            try {
                persistImpl(lastRunInfo);
            } catch (Throwable th) {
                this.logger.w("Unexpectedly failed to persist LastRunInfo.", th);
            }
            E e10 = E.f45250a;
        } finally {
            writeLock.unlock();
        }
    }
}
