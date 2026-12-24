package p044c8;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class U extends J {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final U f22657y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient A f22658x;

    static {
        int i10 = A.f22602v;
        f22657y = new U(S.f22645y, O.f22641q);
    }

    U(A a10, Comparator comparator) {
        super(comparator);
        this.f22658x = a10;
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final AbstractC1799c0 descendingIterator() {
        return this.f22658x.o().listIterator(0);
    }

    final int C(Object obj, boolean z10) {
        A a10 = this.f22658x;
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(a10, obj, this.f22632v);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    final int D(Object obj, boolean z10) {
        A a10 = this.f22658x;
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(a10, obj, this.f22632v);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    final U E(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == this.f22658x.size()) {
                return this;
            }
            i10 = 0;
        }
        return i10 < i11 ? new U(this.f22658x.subList(i10, i11), this.f22632v) : J.A(this.f22632v);
    }

    @Override // p044c8.AbstractC1837w
    final int b(Object[] objArr, int i10) {
        return this.f22658x.b(objArr, 0);
    }

    @Override // p044c8.AbstractC1837w
    final int c() {
        return this.f22658x.c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iD = D(obj, true);
        if (iD == this.f22658x.size()) {
            return null;
        }
        return this.f22658x.get(iD);
    }

    @Override // p044c8.AbstractC1837w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f22658x, obj, this.f22632v) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof N) {
            collection = ((N) collection).zza();
        }
        if (!C1797b0.a(this.f22632v, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC1801d0 abstractC1801d0ListIterator = this.f22658x.listIterator(0);
        Iterator it = collection.iterator();
        if (!abstractC1801d0ListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        E next2 = abstractC1801d0ListIterator.next();
        while (true) {
            try {
                int iCompare = this.f22632v.compare(next2, next);
                if (iCompare < 0) {
                    if (!abstractC1801d0ListIterator.hasNext()) {
                        return false;
                    }
                    next2 = abstractC1801d0ListIterator.next();
                } else {
                    if (iCompare != 0) {
                        return false;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // p044c8.D, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f22658x.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!C1797b0.a(this.f22632v, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            AbstractC1801d0 abstractC1801d0ListIterator = this.f22658x.listIterator(0);
            while (abstractC1801d0ListIterator.hasNext()) {
                E next = abstractC1801d0ListIterator.next();
                Object next2 = it.next();
                if (next2 == null || this.f22632v.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // p044c8.AbstractC1837w
    final int f() {
        return this.f22658x.f();
    }

    @Override // p044c8.J, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f22658x.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iC = C(obj, true) - 1;
        if (iC == -1) {
            return null;
        }
        return this.f22658x.get(iC);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iD = D(obj, false);
        if (iD == this.f22658x.size()) {
            return null;
        }
        return this.f22658x.get(iD);
    }

    @Override // p044c8.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f22658x.listIterator(0);
    }

    @Override // p044c8.J, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        A a10 = this.f22658x;
        return a10.get(a10.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iC = C(obj, false) - 1;
        if (iC == -1) {
            return null;
        }
        return this.f22658x.get(iC);
    }

    @Override // p044c8.D, p044c8.AbstractC1837w
    /* JADX INFO: renamed from: m */
    public final AbstractC1799c0 iterator() {
        return this.f22658x.listIterator(0);
    }

    @Override // p044c8.AbstractC1837w
    final Object[] n() {
        return this.f22658x.n();
    }

    @Override // p044c8.D
    public final A r() {
        return this.f22658x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22658x.size();
    }

    @Override // p044c8.J
    final J u() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f22632v);
        return isEmpty() ? J.A(comparatorReverseOrder) : new U(this.f22658x.o(), comparatorReverseOrder);
    }

    @Override // p044c8.J
    final J w(Object obj, boolean z10) {
        return E(0, C(obj, z10));
    }

    @Override // p044c8.J
    final J y(Object obj, boolean z10, Object obj2, boolean z11) {
        return z(obj, z10).w(obj2, z11);
    }

    @Override // p044c8.J
    final J z(Object obj, boolean z10) {
        return E(D(obj, z10), this.f22658x.size());
    }
}
