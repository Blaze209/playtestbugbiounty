package p037c1;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: c1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LongArrayQueue.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1792t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f22532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22533e;

    public C1792t() {
        this(16);
    }

    public void a() {
        this.f22529a = 0;
        this.f22530b = -1;
        this.f22531c = 0;
    }

    public long b() {
        if (this.f22531c != 0) {
            return this.f22532d[this.f22529a];
        }
        throw new NoSuchElementException();
    }

    public boolean c() {
        return this.f22531c == 0;
    }

    public long d() {
        int i10 = this.f22531c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f22532d;
        int i11 = this.f22529a;
        long j10 = jArr[i11];
        this.f22529a = this.f22533e & (i11 + 1);
        this.f22531c = i10 - 1;
        return j10;
    }

    public C1792t(int i10) {
        C1774a.a(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f22529a = 0;
        this.f22530b = -1;
        this.f22531c = 0;
        long[] jArr = new long[i10];
        this.f22532d = jArr;
        this.f22533e = jArr.length - 1;
    }
}
