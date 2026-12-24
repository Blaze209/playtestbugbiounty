package p044c8;

import java.io.IOException;

/* JADX INFO: renamed from: c8.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1805f0 extends C1809h0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final char[] f22710i;

    private C1805f0(C1803e0 c1803e0) {
        super(c1803e0, null);
        this.f22710i = new char[512];
        C1826q.c(c1803e0.f22703b.length == 16);
        for (int i10 = 0; i10 < 256; i10++) {
            this.f22710i[i10] = c1803e0.a(i10 >>> 4);
            this.f22710i[i10 | 256] = c1803e0.a(i10 & 15);
        }
    }

    @Override // p044c8.C1809h0, p044c8.AbstractC1811i0
    final void a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        C1826q.e(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & 255;
            appendable.append(this.f22710i[i13]);
            appendable.append(this.f22710i[i13 | 256]);
        }
    }

    @Override // p044c8.C1809h0
    final AbstractC1811i0 f(C1803e0 c1803e0, Character ch) {
        return new C1805f0(c1803e0);
    }

    C1805f0(String str, String str2) {
        this(new C1803e0("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
