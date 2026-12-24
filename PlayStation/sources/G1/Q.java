package G1;

import p037c1.C1774a;

/* JADX INFO: compiled from: VorbisBitArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2753d;

    public Q(byte[] bArr) {
        this.f2750a = bArr;
        this.f2751b = bArr.length;
    }

    private void a() {
        int i10;
        int i11 = this.f2752c;
        C1774a.h(i11 >= 0 && (i11 < (i10 = this.f2751b) || (i11 == i10 && this.f2753d == 0)));
    }

    public int b() {
        return (this.f2752c * 8) + this.f2753d;
    }

    public boolean c() {
        boolean z10 = (((this.f2750a[this.f2752c] & 255) >> this.f2753d) & 1) == 1;
        e(1);
        return z10;
    }

    public int d(int i10) {
        int i11 = this.f2752c;
        int iMin = Math.min(i10, 8 - this.f2753d);
        int i12 = i11 + 1;
        int i13 = ((this.f2750a[i11] & 255) >> this.f2753d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f2750a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        e(i10);
        return i14;
    }

    public void e(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f2752c + i11;
        this.f2752c = i12;
        int i13 = this.f2753d + (i10 - (i11 * 8));
        this.f2753d = i13;
        if (i13 > 7) {
            this.f2752c = i12 + 1;
            this.f2753d = i13 - 8;
        }
        a();
    }
}
