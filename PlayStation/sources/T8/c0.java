package T8;

import java.util.Iterator;

/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c0<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Iterator<? extends F> f8689q;

    c0(Iterator<? extends F> it) {
        this.f8689q = (Iterator) S8.n.j(it);
    }

    abstract T a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8689q.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f8689q.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f8689q.remove();
    }
}
