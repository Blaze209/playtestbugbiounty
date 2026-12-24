package p092f8;

import java.io.OutputStream;

/* JADX INFO: renamed from: f8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2239k extends OutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33288q = 0;

    C2239k() {
    }

    final long b() {
        return this.f33288q;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f33288q++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f33288q += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 >= 0 && i10 <= (length = bArr.length) && i11 >= 0 && (i12 = i10 + i11) <= length && i12 >= 0) {
            this.f33288q += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
