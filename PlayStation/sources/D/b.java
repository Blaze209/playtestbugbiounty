package D;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class b extends FilterOutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final OutputStream f1449q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ByteOrder f1450u;

    b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f1449q = outputStream;
        this.f1450u = byteOrder;
    }

    public void A(long j10) throws IOException {
        p((int) j10);
    }

    public void D(int i10) throws IOException {
        t((short) i10);
    }

    public void b(ByteOrder byteOrder) {
        this.f1450u = byteOrder;
    }

    public void c(int i10) throws IOException {
        this.f1449q.write(i10);
    }

    public void p(int i10) throws IOException {
        ByteOrder byteOrder = this.f1450u;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f1449q.write(i10 & 255);
            this.f1449q.write((i10 >>> 8) & 255);
            this.f1449q.write((i10 >>> 16) & 255);
            this.f1449q.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f1449q.write((i10 >>> 24) & 255);
            this.f1449q.write((i10 >>> 16) & 255);
            this.f1449q.write((i10 >>> 8) & 255);
            this.f1449q.write(i10 & 255);
        }
    }

    public void t(short s10) throws IOException {
        ByteOrder byteOrder = this.f1450u;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f1449q.write(s10 & 255);
            this.f1449q.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f1449q.write((s10 >>> 8) & 255);
            this.f1449q.write(s10 & 255);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f1449q.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f1449q.write(bArr, i10, i11);
    }
}
