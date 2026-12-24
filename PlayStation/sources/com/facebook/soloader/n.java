package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: FileLocker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FileOutputStream f26166q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final FileLock f26167u;

    private n(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f26166q = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.f26167u = fileLockLock;
        } catch (Throwable th) {
            this.f26166q.close();
            throw th;
        }
    }

    public static n b(File file) {
        return new n(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.f26167u;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            this.f26166q.close();
        }
    }
}
