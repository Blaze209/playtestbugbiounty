package G1;

import java.util.Arrays;

/* JADX INFO: renamed from: G1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkIndex.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0706g implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f2832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f2833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f2834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f2835f;

    public C0706g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f2831b = iArr;
        this.f2832c = jArr;
        this.f2833d = jArr2;
        this.f2834e = jArr3;
        int length = iArr.length;
        this.f2830a = length;
        if (length > 0) {
            this.f2835f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f2835f = 0L;
        }
    }

    public int b(long j10) {
        return p037c1.S.k(this.f2834e, j10, true, true);
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.J
    public J.a j(long j10) {
        int iB = b(j10);
        K k10 = new K(this.f2834e[iB], this.f2832c[iB]);
        if (k10.f2728a >= j10 || iB == this.f2830a - 1) {
            return new J.a(k10);
        }
        int i10 = iB + 1;
        return new J.a(k10, new K(this.f2834e[i10], this.f2832c[i10]));
    }

    @Override // G1.J
    public long l() {
        return this.f2835f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f2830a + ", sizes=" + Arrays.toString(this.f2831b) + ", offsets=" + Arrays.toString(this.f2832c) + ", timeUs=" + Arrays.toString(this.f2834e) + ", durationsUs=" + Arrays.toString(this.f2833d) + ")";
    }
}
