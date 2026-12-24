package p060d8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class a0 extends AbstractC2126t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f31045q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f31046u;

    protected a0(int i10, int i11) {
        Y.b(i11, i10, "index");
        this.f31045q = i10;
        this.f31046u = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f31046u < this.f31045q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f31046u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f31046u;
        this.f31046u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f31046u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f31046u - 1;
        this.f31046u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f31046u - 1;
    }
}
