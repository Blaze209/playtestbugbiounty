package p044c8;

/* JADX INFO: renamed from: c8.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1834u0 extends C1840x0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f22739y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f22740z;

    C1834u0(byte[] bArr, int i10, int i11) {
        super(bArr);
        A0.r(i10, i10 + i11, bArr.length);
        this.f22739y = i10;
        this.f22740z = i11;
    }

    @Override // p044c8.C1840x0, p044c8.A0
    public final byte b(int i10) {
        int i11 = this.f22740z;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f22743x[this.f22739y + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // p044c8.C1840x0, p044c8.A0
    final byte c(int i10) {
        return this.f22743x[this.f22739y + i10];
    }

    @Override // p044c8.C1840x0, p044c8.A0
    public final int f() {
        return this.f22740z;
    }

    @Override // p044c8.C1840x0, p044c8.A0
    protected final void m(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f22743x, this.f22739y, bArr, 0, i12);
    }

    @Override // p044c8.C1840x0
    protected final int v() {
        return this.f22739y;
    }
}
