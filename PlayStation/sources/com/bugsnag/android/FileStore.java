package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p277rc.C3175i;
import p277rc.Q;

/* JADX INFO: compiled from: FileStore.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001:\u00017B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00122\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00122\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!¢\u0006\u0004\b&\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u001a\u0010\u0007\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/bugsnag/android/FileStore;", "", "Ljava/io/File;", "storageDir", "", "maxStoreCount", "Lcom/bugsnag/android/Logger;", "logger", "Lcom/bugsnag/android/FileStore$Delegate;", "delegate", "<init>", "(Ljava/io/File;ILcom/bugsnag/android/Logger;Lcom/bugsnag/android/FileStore$Delegate;)V", "", "isStorageDirValid", "(Ljava/io/File;)Z", "", "content", "filename", "Lqc/E;", "enqueueContentForDelivery", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/bugsnag/android/JsonStream$Streamable;", "streamable", "write", "(Lcom/bugsnag/android/JsonStream$Streamable;)Ljava/lang/String;", "discardOldestFileIfNeeded", "()V", "obj", "getFilename", "(Ljava/lang/Object;)Ljava/lang/String;", "", "findStoredFiles", "()Ljava/util/List;", "", "files", "cancelQueuedFiles", "(Ljava/util/Collection;)V", "storedFiles", "deleteStoredFiles", "Ljava/io/File;", "getStorageDir", "()Ljava/io/File;", "I", "Lcom/bugsnag/android/Logger;", "getLogger", "()Lcom/bugsnag/android/Logger;", "Lcom/bugsnag/android/FileStore$Delegate;", "getDelegate", "()Lcom/bugsnag/android/FileStore$Delegate;", "Ljava/util/concurrent/locks/Lock;", "lock", "Ljava/util/concurrent/locks/Lock;", "", "queuedFiles", "Ljava/util/Collection;", "Delegate", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public abstract class FileStore {
    private final Delegate delegate;
    private final Logger logger;
    private final int maxStoreCount;
    private final File storageDir;
    private final Lock lock = new ReentrantLock();
    private final Collection<File> queuedFiles = new ConcurrentSkipListSet();

    /* JADX INFO: compiled from: FileStore.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/FileStore$Delegate;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Ljava/io/File;", "errorFile", "", "context", "Lqc/E;", "onErrorIOFailure", "(Ljava/lang/Exception;Ljava/io/File;Ljava/lang/String;)V", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public interface Delegate {
        void onErrorIOFailure(Exception exception, File errorFile, String context);
    }

    public FileStore(File file, int i10, Logger logger, Delegate delegate) {
        this.storageDir = file;
        this.maxStoreCount = i10;
        this.logger = logger;
        this.delegate = delegate;
    }

    private final boolean isStorageDirValid(File storageDir) {
        try {
            storageDir.mkdirs();
            return true;
        } catch (Exception e10) {
            getLogger().e("Could not prepare file storage directory", e10);
            return false;
        }
    }

    public final void cancelQueuedFiles(Collection<? extends File> files) {
        this.lock.lock();
        if (files != null) {
            try {
                this.queuedFiles.removeAll(files);
            } finally {
                this.lock.unlock();
            }
        }
    }

    public final void deleteStoredFiles(Collection<? extends File> storedFiles) {
        this.lock.lock();
        if (storedFiles != null) {
            try {
                this.queuedFiles.removeAll(storedFiles);
                for (File file : storedFiles) {
                    if (!file.delete()) {
                        file.deleteOnExit();
                    }
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
    }

    public final void discardOldestFileIfNeeded() {
        File[] fileArrListFiles;
        if (!isStorageDirValid(this.storageDir) || (fileArrListFiles = this.storageDir.listFiles()) == null || fileArrListFiles.length < this.maxStoreCount) {
            return;
        }
        List<File> listG0 = C3175i.g0(fileArrListFiles, new Comparator<T>() { // from class: com.bugsnag.android.FileStore$discardOldestFileIfNeeded$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return p322uc.a.d(Long.valueOf(((File) t10).lastModified()), Long.valueOf(((File) t11).lastModified()));
            }
        });
        int length = (fileArrListFiles.length - this.maxStoreCount) + 1;
        int i10 = 0;
        for (File file : listG0) {
            if (i10 == length) {
                return;
            }
            if (!this.queuedFiles.contains(file)) {
                getLogger().w("Discarding oldest error as stored error limit reached: '" + ((Object) file.getPath()) + '\'');
                deleteStoredFiles(Q.c(file));
                i10++;
            }
        }
    }

    public final void enqueueContentForDelivery(String content, String filename) throws Throwable {
        if (!isStorageDirValid(this.storageDir)) {
            return;
        }
        discardOldestFileIfNeeded();
        this.lock.lock();
        String absolutePath = new File(this.storageDir, filename).getAbsolutePath();
        BufferedWriter bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(absolutePath), "UTF-8"));
                try {
                    bufferedWriter2.write(content);
                    try {
                        bufferedWriter2.close();
                    } catch (Exception e10) {
                        e = e10;
                        getLogger().w(kotlin.jvm.internal.l.n("Failed to close unsent payload writer: ", filename), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    bufferedWriter = bufferedWriter2;
                    File file = new File(absolutePath);
                    Delegate delegate = this.delegate;
                    if (delegate != null) {
                        delegate.onErrorIOFailure(e, file, "NDK Crash report copy");
                    }
                    IOUtils.deleteFile(file, getLogger());
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (Exception e12) {
                            e = e12;
                            getLogger().w(kotlin.jvm.internal.l.n("Failed to close unsent payload writer: ", filename), e);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (Exception e13) {
                            getLogger().w(kotlin.jvm.internal.l.n("Failed to close unsent payload writer: ", filename), e13);
                        }
                    }
                    this.lock.unlock();
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
            }
            this.lock.unlock();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final List<File> findStoredFiles() {
        File[] fileArrListFiles;
        this.lock.lock();
        try {
            ArrayList arrayList = new ArrayList();
            if (isStorageDirValid(this.storageDir) && (fileArrListFiles = this.storageDir.listFiles()) != null) {
                int length = fileArrListFiles.length;
                int i10 = 0;
                while (i10 < length) {
                    File file = fileArrListFiles[i10];
                    i10++;
                    if (file.length() == 0) {
                        if (!file.delete()) {
                            file.deleteOnExit();
                        }
                    } else if (file.isFile() && !this.queuedFiles.contains(file)) {
                        arrayList.add(file);
                    }
                }
            }
            this.queuedFiles.addAll(arrayList);
            return arrayList;
        } finally {
            this.lock.unlock();
        }
    }

    protected final Delegate getDelegate() {
        return this.delegate;
    }

    public abstract String getFilename(Object obj);

    protected Logger getLogger() {
        return this.logger;
    }

    public final File getStorageDir() {
        return this.storageDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String write(JsonStream.Streamable streamable) throws Throwable {
        JsonStream jsonStream;
        ?? r10 = 0;
        if (!isStorageDirValid(this.storageDir) || this.maxStoreCount == 0) {
            return null;
        }
        discardOldestFileIfNeeded();
        String absolutePath = new File(this.storageDir, getFilename(streamable)).getAbsolutePath();
        Lock lock = this.lock;
        lock.lock();
        try {
            try {
                jsonStream = new JsonStream(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(absolutePath), "UTF-8")));
                try {
                    jsonStream.value(streamable);
                    getLogger().i("Saved unsent payload to disk: '" + ((Object) absolutePath) + '\'');
                    IOUtils.closeQuietly(jsonStream);
                    this.lock.unlock();
                    return absolutePath;
                } catch (FileNotFoundException e10) {
                    e = e10;
                    getLogger().w("Ignoring FileNotFoundException - unable to create file", e);
                    IOUtils.closeQuietly(jsonStream);
                    this.lock.unlock();
                    return null;
                } catch (Exception e11) {
                    e = e11;
                    File file = new File(absolutePath);
                    Delegate delegate = this.delegate;
                    if (delegate != null) {
                        delegate.onErrorIOFailure(e, file, "Crash report serialization");
                    }
                    IOUtils.deleteFile(file, getLogger());
                    IOUtils.closeQuietly(jsonStream);
                    this.lock.unlock();
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r10 = lock;
                IOUtils.closeQuietly(r10);
                this.lock.unlock();
                throw th;
            }
        } catch (FileNotFoundException e12) {
            e = e12;
            jsonStream = null;
        } catch (Exception e13) {
            e = e13;
            jsonStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.closeQuietly(r10);
            this.lock.unlock();
            throw th;
        }
    }
}
