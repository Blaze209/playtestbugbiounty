package p108g8;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
class A implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Iterator f34058q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Collection f34059u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ B f34060v;

    A(B b10, Iterator it) {
        this.f34060v = b10;
        this.f34059u = b10.f34078u;
        this.f34058q = it;
    }

    final void a() {
        this.f34060v.c();
        if (this.f34060v.f34078u != this.f34059u) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f34058q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f34058q.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f34058q.remove();
        this.f34060v.f34081x.f34121w--;
        this.f34060v.f();
    }

    A(B b10) {
        this.f34060v = b10;
        Collection collection = b10.f34078u;
        this.f34059u = collection;
        this.f34058q = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
