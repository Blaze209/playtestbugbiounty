package p284s4;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f46112q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f46113u;

    private c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f46112q = j10;
    }

    private int b(int i10) throws IOException {
        if (i10 >= 0) {
            this.f46113u += i10;
        } else if (this.f46112q - ((long) this.f46113u) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f46112q + ", but read: " + this.f46113u);
        }
        return i10;
    }

    public static InputStream c(InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f46112q - ((long) this.f46113u), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i10;
        i10 = super.read();
        b(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        return b(super.read(bArr, i10, i11));
    }
}
