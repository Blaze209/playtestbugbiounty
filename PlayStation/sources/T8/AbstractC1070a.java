package T8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: T8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractIndexedListIterator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1070a<E> extends f0<E> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f8675q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8676u;

    protected AbstractC1070a(int i10, int i11) {
        S8.n.m(i11, i10);
        this.f8675q = i10;
        this.f8676u = i11;
    }

    protected abstract E a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f8676u < this.f8675q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f8676u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f8676u;
        this.f8676u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f8676u;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f8676u - 1;
        this.f8676u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f8676u - 1;
    }
}
