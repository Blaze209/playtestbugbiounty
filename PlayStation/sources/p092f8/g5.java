package p092f8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class g5 extends AbstractC2221h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f33057q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f33058u;

    protected g5(int i10, int i11) {
        C2238j4.b(i11, i10, "index");
        this.f33057q = i10;
        this.f33058u = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f33058u < this.f33057q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f33058u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f33058u;
        this.f33058u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f33058u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f33058u - 1;
        this.f33058u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f33058u - 1;
    }
}
