package T8;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: Sets.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class a<E> extends e<E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Set f8677q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Set f8678u;

        /* JADX INFO: renamed from: T8.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Sets.java */
        class C0126a extends AbstractC1071b<E> {

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final Iterator<E> f8679v;

            C0126a() {
                this.f8679v = a.this.f8677q.iterator();
            }

            @Override // T8.AbstractC1071b
            protected E a() {
                while (this.f8679v.hasNext()) {
                    E next = this.f8679v.next();
                    if (a.this.f8678u.contains(next)) {
                        return next;
                    }
                }
                return c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f8677q = set;
            this.f8678u = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e0<E> iterator() {
            return new C0126a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f8677q.contains(obj) && this.f8678u.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f8677q.containsAll(collection) && this.f8678u.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f8678u, this.f8677q);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f8677q.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f8678u.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static class b<E> extends C1081l.a<E> implements Set<E> {
        b(Set<E> set, S8.o<? super E> oVar) {
            super(set, oVar);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return a0.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return a0.d(this);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    private static class c<E> extends b<E> implements SortedSet<E> {
        c(SortedSet<E> sortedSet, S8.o<? super E> oVar) {
            super(sortedSet, oVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.f8734q).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) E.j(this.f8734q.iterator(), this.f8735u);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e10) {
            return new c(((SortedSet) this.f8734q).headSet(e10), this.f8735u);
        }

        @Override // java.util.SortedSet
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f8734q;
            while (true) {
                E e10 = (Object) sortedSetHeadSet.last();
                if (this.f8735u.apply(e10)) {
                    return e10;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e10);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e10, E e11) {
            return new c(((SortedSet) this.f8734q).subSet(e10, e11), this.f8735u);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e10) {
            return new c(((SortedSet) this.f8734q).tailSet(e10), this.f8735u);
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    static abstract class d<E> extends AbstractSet<E> {
        d() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return a0.i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) S8.n.j(collection));
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    public static abstract class e<E> extends AbstractSet<E> {
        /* synthetic */ e(Z z10) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        private e() {
        }
    }

    static boolean a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <E> Set<E> b(Set<E> set, S8.o<? super E> oVar) {
        if (set instanceof SortedSet) {
            return c((SortedSet) set, oVar);
        }
        if (!(set instanceof b)) {
            return new b((Set) S8.n.j(set), (S8.o) S8.n.j(oVar));
        }
        b bVar = (b) set;
        return new b((Set) bVar.f8734q, S8.p.b(bVar.f8735u, oVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> c(SortedSet<E> sortedSet, S8.o<? super E> oVar) {
        if (!(sortedSet instanceof b)) {
            return new c((SortedSet) S8.n.j(sortedSet), (S8.o) S8.n.j(oVar));
        }
        b bVar = (b) sortedSet;
        return new c((SortedSet) bVar.f8734q, S8.p.b(bVar.f8735u, oVar));
    }

    static int d(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    public static <E> e<E> e(Set<E> set, Set<?> set2) {
        S8.n.k(set, "set1");
        S8.n.k(set2, "set2");
        return new a(set, set2);
    }

    public static <E> HashSet<E> f() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> g(int i10) {
        return new HashSet<>(I.a(i10));
    }

    public static <E> Set<E> h() {
        return Collections.newSetFromMap(I.g());
    }

    static boolean i(Set<?> set, Collection<?> collection) {
        S8.n.j(collection);
        if (collection instanceof M) {
            collection = ((M) collection).d();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? j(set, collection.iterator()) : E.q(set.iterator(), collection);
    }

    static boolean j(Set<?> set, Iterator<?> it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
