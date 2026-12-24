package X2;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: renamed from: X2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExifUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fJ'\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LX2/k;", "Ljava/io/InputStream;", "delegate", "<init>", "(Ljava/io/InputStream;)V", "", "bytesRead", "b", "(I)I", "read", "()I", "", "([B)I", "off", "len", "([BII)I", "", "n", "skip", "(J)J", "available", "Lqc/E;", "close", "()V", "q", "Ljava/io/InputStream;", "u", "I", "availableBytes", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1202k extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InputStream delegate;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int availableBytes = 1073741824;

    public C1202k(InputStream inputStream) {
        this.delegate = inputStream;
    }

    private final int b(int bytesRead) {
        if (bytesRead == -1) {
            this.availableBytes = 0;
        }
        return bytesRead;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.availableBytes;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // java.io.InputStream
    public int read() {
        return b(this.delegate.read());
    }

    @Override // java.io.InputStream
    public long skip(long n10) {
        return this.delegate.skip(n10);
    }

    @Override // java.io.InputStream
    public int read(byte[] b10) {
        return b(this.delegate.read(b10));
    }

    @Override // java.io.InputStream
    public int read(byte[] b10, int off, int len) {
        return b(this.delegate.read(b10, off, len));
    }
}
