package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: ElfZipFileChannel.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InputStream f26149q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ZipEntry f26150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ZipFile f26151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f26152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f26153x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f26154y = 0;

    public j(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.f26151v = zipFile;
        this.f26150u = zipEntry;
        this.f26152w = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f26149q = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    public h b(long j10) throws IOException {
        InputStream inputStream = this.f26149q;
        if (inputStream == null) {
            throw new IOException(this.f26150u.getName() + "'s InputStream is null");
        }
        long j11 = this.f26154y;
        if (j10 == j11) {
            return this;
        }
        long j12 = this.f26152w;
        if (j10 > j12) {
            j10 = j12;
        }
        if (j10 >= j11) {
            inputStream.skip(j10 - j11);
        } else {
            inputStream.close();
            InputStream inputStream2 = this.f26151v.getInputStream(this.f26150u);
            this.f26149q = inputStream2;
            if (inputStream2 == null) {
                throw new IOException(this.f26150u.getName() + "'s InputStream is null");
            }
            inputStream2.skip(j10);
        }
        this.f26154y = j10;
        return this;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f26149q;
        if (inputStream != null) {
            inputStream.close();
            this.f26153x = false;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f26153x;
    }

    @Override // com.facebook.soloader.h
    public int o0(ByteBuffer byteBuffer, long j10) throws IOException {
        if (this.f26149q == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j11 = this.f26152w - j10;
        if (j11 <= 0) {
            return -1;
        }
        int i10 = (int) j11;
        if (iRemaining > i10) {
            iRemaining = i10;
        }
        b(j10);
        if (byteBuffer.hasArray()) {
            this.f26149q.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f26149q.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f26154y += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return o0(byteBuffer, this.f26154y);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
