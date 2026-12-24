package p044c8;

import java.io.IOException;

/* JADX INFO: renamed from: c8.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1807g0 extends C1809h0 {
    private C1807g0(C1803e0 c1803e0, Character ch) {
        super(c1803e0, ch);
        C1826q.c(c1803e0.f22703b.length == 64);
    }

    @Override // p044c8.C1809h0, p044c8.AbstractC1811i0
    final void a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        C1826q.e(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = bArr[i12] & 255;
            int i15 = ((bArr[i12 + 1] & 255) << 8) | (i14 << 16) | (bArr[i12 + 2] & 255);
            appendable.append(this.f22713f.a(i15 >>> 18));
            appendable.append(this.f22713f.a((i15 >>> 12) & 63));
            appendable.append(this.f22713f.a((i15 >>> 6) & 63));
            appendable.append(this.f22713f.a(i15 & 63));
            i12 += 3;
        }
        if (i12 < i11) {
            g(appendable, bArr, i12, i11 - i12);
        }
    }

    @Override // p044c8.C1809h0
    final AbstractC1811i0 f(C1803e0 c1803e0, Character ch) {
        return new C1807g0(c1803e0, ch);
    }

    C1807g0(String str, String str2, Character ch) {
        this(new C1803e0(str, str2.toCharArray()), ch);
    }
}
