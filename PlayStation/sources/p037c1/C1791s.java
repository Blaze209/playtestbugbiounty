package p037c1;

import java.util.Arrays;

/* JADX INFO: renamed from: c1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1791s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f22528b;

    public C1791s() {
        this(32);
    }

    public void a(long j10) {
        int i10 = this.f22527a;
        long[] jArr = this.f22528b;
        if (i10 == jArr.length) {
            this.f22528b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f22528b;
        int i11 = this.f22527a;
        this.f22527a = i11 + 1;
        jArr2[i11] = j10;
    }

    public long b(int i10) {
        if (i10 >= 0 && i10 < this.f22527a) {
            return this.f22528b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f22527a);
    }

    public int c() {
        return this.f22527a;
    }

    public C1791s(int i10) {
        this.f22528b = new long[i10];
    }
}
