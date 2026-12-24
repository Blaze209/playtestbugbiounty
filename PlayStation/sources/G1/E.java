package G1;

import p037c1.C1774a;

/* JADX INFO: compiled from: IndexSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class E implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f2704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f2705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2707d;

    public E(long[] jArr, long[] jArr2, long j10) {
        C1774a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f2707d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f2704a = jArr;
            this.f2705b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f2704a = jArr3;
            long[] jArr4 = new long[i10];
            this.f2705b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f2706c = j10;
    }

    @Override // G1.J
    public boolean f() {
        return this.f2707d;
    }

    @Override // G1.J
    public J.a j(long j10) {
        if (!this.f2707d) {
            return new J.a(K.f2727c);
        }
        int iK = p037c1.S.k(this.f2705b, j10, true, true);
        K k10 = new K(this.f2705b[iK], this.f2704a[iK]);
        if (k10.f2728a == j10 || iK == this.f2705b.length - 1) {
            return new J.a(k10);
        }
        int i10 = iK + 1;
        return new J.a(k10, new K(this.f2705b[i10], this.f2704a[i10]));
    }

    @Override // G1.J
    public long l() {
        return this.f2706c;
    }
}
