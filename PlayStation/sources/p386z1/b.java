package p386z1;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BaseMediaChunkIterator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f50379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f50380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f50381d;

    public b(long j10, long j11) {
        this.f50379b = j10;
        this.f50380c = j11;
        f();
    }

    protected final void c() {
        long j10 = this.f50381d;
        if (j10 < this.f50379b || j10 > this.f50380c) {
            throw new NoSuchElementException();
        }
    }

    protected final long d() {
        return this.f50381d;
    }

    public boolean e() {
        return this.f50381d > this.f50380c;
    }

    public void f() {
        this.f50381d = this.f50379b - 1;
    }

    @Override // p386z1.n
    public boolean next() {
        this.f50381d++;
        return !e();
    }
}
