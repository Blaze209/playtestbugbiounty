package p123h8;

import java.io.OutputStream;

/* JADX INFO: renamed from: h8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2680g extends OutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f36172q = 0;

    C2680g() {
    }

    final long b() {
        return this.f36172q;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f36172q++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f36172q += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 >= 0 && i10 <= (length = bArr.length) && i11 >= 0 && (i12 = i10 + i11) <= length && i12 >= 0) {
            this.f36172q += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
