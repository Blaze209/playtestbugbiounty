package com.bugsnag.android;

import android.util.JsonReader;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.JsonStream.Streamable;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SynchronizedStreamableStore.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00028\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bugsnag/android/SynchronizedStreamableStore;", "Lcom/bugsnag/android/JsonStream$Streamable;", "T", "", "Ljava/io/File;", "file", "<init>", "(Ljava/io/File;)V", "streamable", "Lqc/E;", "persist", "(Lcom/bugsnag/android/JsonStream$Streamable;)V", "Lkotlin/Function1;", "Landroid/util/JsonReader;", "loadCallback", "load", "(Lkotlin/jvm/functions/Function1;)Lcom/bugsnag/android/JsonStream$Streamable;", "Ljava/io/File;", "getFile$bugsnag_android_core_release", "()Ljava/io/File;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class SynchronizedStreamableStore<T extends JsonStream.Streamable> {
    private final File file;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public SynchronizedStreamableStore(File file) {
        this.file = file;
    }

    /* JADX INFO: renamed from: getFile$bugsnag_android_core_release, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    public final T load(Function1<? super JsonReader, ? extends T> loadCallback) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        try {
            File file = getFile();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Zd.d.UTF_8), 8192);
            try {
                T tInvoke = loadCallback.invoke(new JsonReader(bufferedReader));
                Cc.a.a(bufferedReader, null);
                lock.unlock();
                return tInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            lock.unlock();
            throw th3;
        }
    }

    public final void persist(T streamable) {
        ReentrantReadWriteLock.WriteLock writeLock = this.lock.writeLock();
        writeLock.lock();
        try {
            File file = getFile();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Zd.d.UTF_8), 8192);
            try {
                streamable.toStream(new JsonStream(bufferedWriter));
                Cc.a.a(bufferedWriter, null);
                writeLock.unlock();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            writeLock.unlock();
            throw th3;
        }
    }
}
