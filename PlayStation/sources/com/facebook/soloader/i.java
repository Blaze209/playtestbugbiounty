package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: ElfFileChannel.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private File f26146q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private FileInputStream f26147u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FileChannel f26148v;

    public i(File file) {
        this.f26146q = file;
        b();
    }

    public void b() {
        FileInputStream fileInputStream = new FileInputStream(this.f26146q);
        this.f26147u = fileInputStream;
        this.f26148v = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26147u.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f26148v.isOpen();
    }

    @Override // com.facebook.soloader.h
    public int o0(ByteBuffer byteBuffer, long j10) {
        return this.f26148v.read(byteBuffer, j10);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f26148v.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f26148v.write(byteBuffer);
    }
}
