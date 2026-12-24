package p044c8;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: c8.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class C1840x0 extends AbstractC1838w0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final byte[] f22743x;

    C1840x0(byte[] bArr) {
        bArr.getClass();
        this.f22743x = bArr;
    }

    @Override // p044c8.A0
    public byte b(int i10) {
        return this.f22743x[i10];
    }

    @Override // p044c8.A0
    byte c(int i10) {
        return this.f22743x[i10];
    }

    @Override // p044c8.A0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A0) || f() != ((A0) obj).f()) {
            return false;
        }
        if (f() == 0) {
            return true;
        }
        if (!(obj instanceof C1840x0)) {
            return obj.equals(this);
        }
        C1840x0 c1840x0 = (C1840x0) obj;
        int iS = s();
        int iS2 = c1840x0.s();
        if (iS != 0 && iS2 != 0 && iS != iS2) {
            return false;
        }
        int iF = f();
        if (iF > c1840x0.f()) {
            throw new IllegalArgumentException("Length too large: " + iF + f());
        }
        if (iF > c1840x0.f()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iF + ", " + c1840x0.f());
        }
        byte[] bArr = this.f22743x;
        byte[] bArr2 = c1840x0.f22743x;
        int iV = v() + iF;
        int iV2 = v();
        int iV3 = c1840x0.v();
        while (iV2 < iV) {
            if (bArr[iV2] != bArr2[iV3]) {
                return false;
            }
            iV2++;
            iV3++;
        }
        return true;
    }

    @Override // p044c8.A0
    public int f() {
        return this.f22743x.length;
    }

    @Override // p044c8.A0
    protected void m(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f22743x, 0, bArr, 0, i12);
    }

    @Override // p044c8.A0
    protected final int n(int i10, int i11, int i12) {
        byte[] bArr = this.f22743x;
        int iV = v();
        byte[] bArr2 = F0.f22620d;
        for (int i13 = iV; i13 < iV + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    @Override // p044c8.A0
    public final A0 o(int i10, int i11) {
        int iR = A0.r(i10, i11, f());
        return iR == 0 ? A0.f22603u : new C1834u0(this.f22743x, v() + i10, iR);
    }

    @Override // p044c8.A0
    public final InputStream p() {
        return new ByteArrayInputStream(this.f22743x, v(), f());
    }

    @Override // p044c8.A0
    public final ByteBuffer q() {
        return ByteBuffer.wrap(this.f22743x, v(), f()).asReadOnlyBuffer();
    }

    protected int v() {
        return 0;
    }
}
