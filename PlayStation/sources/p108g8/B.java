package p108g8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
class B extends AbstractCollection {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Object f34077q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Collection f34078u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final B f34079v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Collection f34080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ E f34081x;

    B(E e10, Object obj, Collection collection, B b10) {
        this.f34081x = e10;
        this.f34077q = obj;
        this.f34078u = collection;
        this.f34079v = b10;
        this.f34080w = b10 == null ? null : b10.f34078u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        c();
        boolean zIsEmpty = this.f34078u.isEmpty();
        boolean zAdd = this.f34078u.add(obj);
        if (zAdd) {
            this.f34081x.f34121w++;
            if (zIsEmpty) {
                b();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f34078u.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f34078u.size();
        this.f34081x.f34121w += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        b();
        return true;
    }

    final void b() {
        B b10 = this.f34079v;
        if (b10 != null) {
            b10.b();
            return;
        }
        E e10 = this.f34081x;
        e10.f34120v.put(this.f34077q, this.f34078u);
    }

    final void c() {
        B b10 = this.f34079v;
        if (b10 != null) {
            b10.c();
            B b11 = this.f34079v;
            if (b11.f34078u != this.f34080w) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f34078u.isEmpty()) {
            E e10 = this.f34081x;
            Collection collection = (Collection) e10.f34120v.get(this.f34077q);
            if (collection != null) {
                this.f34078u = collection;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f34078u.clear();
        this.f34081x.f34121w -= size;
        f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        c();
        return this.f34078u.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        c();
        return this.f34078u.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        c();
        return this.f34078u.equals(obj);
    }

    final void f() {
        B b10 = this.f34079v;
        if (b10 != null) {
            b10.f();
        } else if (this.f34078u.isEmpty()) {
            E e10 = this.f34081x;
            e10.f34120v.remove(this.f34077q);
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        c();
        return this.f34078u.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c();
        return new A(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        c();
        boolean zRemove = this.f34078u.remove(obj);
        if (zRemove) {
            this.f34081x.f34121w--;
            f();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f34078u.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f34078u.size();
            this.f34081x.f34121w += size2 - size;
            f();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f34078u.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f34078u.size();
            this.f34081x.f34121w += size2 - size;
            f();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        c();
        return this.f34078u.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        c();
        return this.f34078u.toString();
    }
}
