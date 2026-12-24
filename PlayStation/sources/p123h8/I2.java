package p123h8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class I2 extends AbstractC2659d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35869q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35870u;

    protected I2(int i10, int i11) {
        G1.b(i11, i10, "index");
        this.f35869q = i10;
        this.f35870u = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f35870u < this.f35869q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f35870u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f35870u;
        this.f35870u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f35870u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f35870u - 1;
        this.f35870u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f35870u - 1;
    }
}
