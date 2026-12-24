package R4;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: TailAppendingInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends FilterInputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f7716q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f7717u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f7718v;

    public b(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        inputStream.getClass();
        bArr.getClass();
        this.f7716q = bArr;
    }

    private int b() {
        int i10 = this.f7717u;
        byte[] bArr = this.f7716q;
        if (i10 >= bArr.length) {
            return -1;
        }
        this.f7717u = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i10);
            this.f7718v = this.f7717u;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = ((FilterInputStream) this).in.read();
        return i10 != -1 ? i10 : b();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        ((FilterInputStream) this).in.reset();
        this.f7717u = this.f7718v;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (i12 != -1) {
            return i12;
        }
        int i13 = 0;
        if (i11 == 0) {
            return 0;
        }
        while (i13 < i11) {
            int iB = b();
            if (iB == -1) {
                break;
            }
            bArr[i10 + i13] = (byte) iB;
            i13++;
        }
        if (i13 > 0) {
            return i13;
        }
        return -1;
    }
}
