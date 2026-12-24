package p108g8;

import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class J0 extends OutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34302q = 0;

    J0() {
    }

    final long b() {
        return this.f34302q;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f34302q++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f34302q += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 >= 0 && i10 <= (length = bArr.length) && i11 >= 0 && (i12 = i10 + i11) <= length && i12 >= 0) {
            this.f34302q += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
