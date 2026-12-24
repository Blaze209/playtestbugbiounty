package O4;

import java.io.InputStream;

/* JADX INFO: compiled from: PooledByteBufferInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final h f6574q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6575u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6576v;

    public j(h hVar) {
        L4.k.b(Boolean.valueOf(!hVar.isClosed()));
        this.f6574q = (h) L4.k.g(hVar);
        this.f6575u = 0;
        this.f6576v = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f6574q.size() - this.f6575u;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f6576v = this.f6575u;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        h hVar = this.f6574q;
        int i10 = this.f6575u;
        this.f6575u = i10 + 1;
        return hVar.i(i10) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f6575u = this.f6576v;
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        L4.k.b(Boolean.valueOf(j10 >= 0));
        int iMin = Math.min((int) j10, available());
        this.f6575u += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i11 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i11);
            this.f6574q.k(this.f6575u, bArr, i10, iMin);
            this.f6575u += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
