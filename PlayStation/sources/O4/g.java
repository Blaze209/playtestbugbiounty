package O4;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: PooledByteArrayBufferedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f6568q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f6569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final P4.h<byte[]> f6570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6571w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6572x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6573y = false;

    public g(InputStream inputStream, byte[] bArr, P4.h<byte[]> hVar) {
        this.f6568q = (InputStream) L4.k.g(inputStream);
        this.f6569u = (byte[]) L4.k.g(bArr);
        this.f6570v = (P4.h) L4.k.g(hVar);
    }

    private boolean b() throws IOException {
        if (this.f6572x < this.f6571w) {
            return true;
        }
        int i10 = this.f6568q.read(this.f6569u);
        if (i10 <= 0) {
            return false;
        }
        this.f6571w = i10;
        this.f6572x = 0;
        return true;
    }

    private void c() throws IOException {
        if (this.f6573y) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        L4.k.i(this.f6572x <= this.f6571w);
        c();
        return (this.f6571w - this.f6572x) + this.f6568q.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f6573y) {
            return;
        }
        this.f6573y = true;
        this.f6570v.a(this.f6569u);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f6573y) {
            M4.a.m("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        L4.k.i(this.f6572x <= this.f6571w);
        c();
        if (!b()) {
            return -1;
        }
        byte[] bArr = this.f6569u;
        int i10 = this.f6572x;
        this.f6572x = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        L4.k.i(this.f6572x <= this.f6571w);
        c();
        int i10 = this.f6571w;
        int i11 = this.f6572x;
        long j11 = i10 - i11;
        if (j11 >= j10) {
            this.f6572x = (int) (((long) i11) + j10);
            return j10;
        }
        this.f6572x = i10;
        return j11 + this.f6568q.skip(j10 - j11);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        L4.k.i(this.f6572x <= this.f6571w);
        c();
        if (!b()) {
            return -1;
        }
        int iMin = Math.min(this.f6571w - this.f6572x, i11);
        System.arraycopy(this.f6569u, this.f6572x, bArr, i10, iMin);
        this.f6572x += iMin;
        return iMin;
    }
}
