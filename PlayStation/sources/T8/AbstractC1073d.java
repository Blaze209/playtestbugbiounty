package T8;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: T8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1073d<K, V> extends AbstractC1075f<K, V> implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private transient Map<K, Collection<V>> f8690x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private transient int f8691y;

    /* JADX INFO: renamed from: T8.d$b */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class b extends AbstractC1073d<K, V>.AbstractC0127d<Map.Entry<K, V>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // T8.AbstractC1073d.AbstractC0127d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k10, V v10) {
            return I.d(k10, v10);
        }
    }

    /* JADX INFO: renamed from: T8.d$c */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class c extends I.f<K, Collection<V>> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final transient Map<K, Collection<V>> f8694v;

        /* JADX INFO: renamed from: T8.d$c$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a extends I.c<K, Collection<V>> {
            a() {
            }

            @Override // T8.I.c
            Map<K, Collection<V>> b() {
                return c.this;
            }

            @Override // T8.I.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C1081l.c(c.this.f8694v.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1073d.this.x(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: T8.d$c$b */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final Iterator<Map.Entry<K, Collection<V>>> f8697q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Collection<V> f8698u;

            b() {
                this.f8697q = c.this.f8694v.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f8697q.next();
                this.f8698u = next.getValue();
                return c.this.e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f8697q.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                S8.n.q(this.f8698u != null, "no calls to next() since the last call to remove()");
                this.f8697q.remove();
                AbstractC1073d.q(AbstractC1073d.this, this.f8698u.size());
                this.f8698u.clear();
                this.f8698u = null;
            }
        }

        c(Map<K, Collection<V>> map) {
            this.f8694v = map;
        }

        @Override // T8.I.f
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) I.i(this.f8694v, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC1073d.this.z(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f8694v == AbstractC1073d.this.f8690x) {
                AbstractC1073d.this.clear();
            } else {
                E.c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return I.h(this.f8694v, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f8694v.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionS = AbstractC1073d.this.s();
            collectionS.addAll(collectionRemove);
            AbstractC1073d.q(AbstractC1073d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionS;
        }

        Map.Entry<K, Collection<V>> e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return I.d(key, AbstractC1073d.this.z(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f8694v.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f8694v.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC1073d.this.i();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f8694v.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f8694v.toString();
        }
    }

    /* JADX INFO: renamed from: T8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private abstract class AbstractC0127d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Iterator<Map.Entry<K, Collection<V>>> f8700q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        K f8701u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Collection<V> f8702v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Iterator<V> f8703w = E.h();

        AbstractC0127d() {
            this.f8700q = AbstractC1073d.this.f8690x.entrySet().iterator();
        }

        abstract T a(K k10, V v10);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8700q.hasNext() || this.f8703w.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f8703w.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f8700q.next();
                this.f8701u = next.getKey();
                Collection<V> value = next.getValue();
                this.f8702v = value;
                this.f8703w = value.iterator();
            }
            return a(O.a(this.f8701u), this.f8703w.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f8703w.remove();
            Collection<V> collection = this.f8702v;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f8700q.remove();
            }
            AbstractC1073d.o(AbstractC1073d.this);
        }
    }

    /* JADX INFO: renamed from: T8.d$e */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class e extends I.d<K, Collection<V>> {

        /* JADX INFO: renamed from: T8.d$e$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<K> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Map.Entry<K, Collection<V>> f8706q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Iterator f8707u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ e f8708v;

            a(e eVar, Iterator it) {
                this.f8707u = it;
                this.f8708v = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f8707u.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f8707u.next();
                this.f8706q = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                S8.n.q(this.f8706q != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f8706q.getValue();
                this.f8707u.remove();
                AbstractC1073d.q(AbstractC1073d.this, value.size());
                value.clear();
                this.f8706q = null;
            }
        }

        e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            E.c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = b().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                AbstractC1073d.q(AbstractC1073d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: T8.d$f */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class f extends AbstractC1073d<K, V>.i implements NavigableMap<K, Collection<V>> {
        f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = i().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            return i().ceilingKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(i().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = i().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> entryFloorEntry = i().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            return i().floorKey(k10);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> entryHigherEntry = i().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            return i().higherKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // T8.AbstractC1073d.i
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> g() {
            return new g(i());
        }

        @Override // T8.AbstractC1073d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // T8.AbstractC1073d.i, T8.AbstractC1073d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = i().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> entryLowerEntry = i().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            return i().lowerKey(k10);
        }

        Map.Entry<K, Collection<V>> m(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionS = AbstractC1073d.this.s();
            collectionS.addAll(next.getValue());
            it.remove();
            return I.d(next.getKey(), AbstractC1073d.this.y(collectionS));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // T8.AbstractC1073d.i
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> i() {
            return (NavigableMap) super.i();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return h();
        }

        @Override // T8.AbstractC1073d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // T8.AbstractC1073d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k10) {
            return tailMap(k10, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new f(i().headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new f(i().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new f(i().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: T8.d$g */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class g extends AbstractC1073d<K, V>.j implements NavigableSet<K> {
        g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k10) {
            return c().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(c().descendingMap());
        }

        @Override // T8.AbstractC1073d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k10) {
            return headSet(k10, false);
        }

        @Override // java.util.NavigableSet
        public K floor(K k10) {
            return c().floorKey(k10);
        }

        @Override // java.util.NavigableSet
        public K higher(K k10) {
            return c().higherKey(k10);
        }

        @Override // java.util.NavigableSet
        public K lower(K k10) {
            return c().lowerKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // T8.AbstractC1073d.j
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> c() {
            return (NavigableMap) super.c();
        }

        @Override // T8.AbstractC1073d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k10, K k11) {
            return subSet(k10, true, k11, false);
        }

        @Override // T8.AbstractC1073d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k10) {
            return tailSet(k10, true);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) E.p(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) E.p(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k10, boolean z10) {
            return new g(c().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new g(c().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10, boolean z10) {
            return new g(c().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: T8.d$h */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class h extends AbstractC1073d<K, V>.l implements RandomAccess {
        h(K k10, List<V> list, AbstractC1073d<K, V>.k kVar) {
            super(k10, list, kVar);
        }
    }

    /* JADX INFO: renamed from: T8.d$i */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class i extends AbstractC1073d<K, V>.c implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        SortedSet<K> f8712x;

        i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return i().firstKey();
        }

        SortedSet<K> g() {
            return new j(i());
        }

        @Override // T8.AbstractC1073d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: h */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f8712x;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetG = g();
            this.f8712x = sortedSetG;
            return sortedSetG;
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new i(i().headMap(k10));
        }

        SortedMap<K, Collection<V>> i() {
            return (SortedMap) this.f8694v;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return i().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new i(i().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new i(i().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: T8.d$j */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class j extends AbstractC1073d<K, V>.e implements SortedSet<K> {
        j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        SortedMap<K, Collection<V>> c() {
            return (SortedMap) super.b();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return c().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return c().firstKey();
        }

        public SortedSet<K> headSet(K k10) {
            return new j(c().headMap(k10));
        }

        @Override // java.util.SortedSet
        public K last() {
            return c().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new j(c().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new j(c().tailMap(k10));
        }
    }

    protected AbstractC1073d(Map<K, Collection<V>> map) {
        S8.n.d(map.isEmpty());
        this.f8690x = map;
    }

    static /* synthetic */ int n(AbstractC1073d abstractC1073d) {
        int i10 = abstractC1073d.f8691y;
        abstractC1073d.f8691y = i10 + 1;
        return i10;
    }

    static /* synthetic */ int o(AbstractC1073d abstractC1073d) {
        int i10 = abstractC1073d.f8691y;
        abstractC1073d.f8691y = i10 - 1;
        return i10;
    }

    static /* synthetic */ int p(AbstractC1073d abstractC1073d, int i10) {
        int i11 = abstractC1073d.f8691y + i10;
        abstractC1073d.f8691y = i11;
        return i11;
    }

    static /* synthetic */ int q(AbstractC1073d abstractC1073d, int i10) {
        int i11 = abstractC1073d.f8691y - i10;
        abstractC1073d.f8691y = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> w(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj) {
        Collection collection = (Collection) I.j(this.f8690x, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f8691y -= size;
        }
    }

    final List<V> A(K k10, List<V> list, AbstractC1073d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(k10, list, kVar) : new l(k10, list, kVar);
    }

    @Override // T8.AbstractC1075f, T8.J
    public Collection<Map.Entry<K, V>> a() {
        return super.a();
    }

    @Override // T8.J
    public void clear() {
        Iterator<Collection<V>> it = this.f8690x.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f8690x.clear();
        this.f8691y = 0;
    }

    @Override // T8.AbstractC1075f
    Map<K, Collection<V>> d() {
        return new c(this.f8690x);
    }

    @Override // T8.AbstractC1075f
    Collection<Map.Entry<K, V>> e() {
        return new AbstractC1075f.a();
    }

    @Override // T8.AbstractC1075f
    Set<K> f() {
        return new e(this.f8690x);
    }

    @Override // T8.AbstractC1075f
    Collection<V> g() {
        return new AbstractC1075f.b();
    }

    @Override // T8.J
    public Collection<V> get(K k10) {
        Collection<V> collectionT = this.f8690x.get(k10);
        if (collectionT == null) {
            collectionT = t(k10);
        }
        return z(k10, collectionT);
    }

    @Override // T8.AbstractC1075f
    Iterator<Map.Entry<K, V>> h() {
        return new b();
    }

    @Override // T8.AbstractC1075f
    Iterator<V> k() {
        return new a();
    }

    @Override // T8.J
    public boolean put(K k10, V v10) {
        Collection<V> collection = this.f8690x.get(k10);
        if (collection != null) {
            if (!collection.add(v10)) {
                return false;
            }
            this.f8691y++;
            return true;
        }
        Collection<V> collectionT = t(k10);
        if (!collectionT.add(v10)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f8691y++;
        this.f8690x.put(k10, collectionT);
        return true;
    }

    abstract Collection<V> s();

    @Override // T8.J
    public int size() {
        return this.f8691y;
    }

    Collection<V> t(K k10) {
        return s();
    }

    final Map<K, Collection<V>> u() {
        Map<K, Collection<V>> map = this.f8690x;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f8690x);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f8690x) : new c(this.f8690x);
    }

    final Set<K> v() {
        Map<K, Collection<V>> map = this.f8690x;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f8690x);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f8690x) : new e(this.f8690x);
    }

    @Override // T8.AbstractC1075f, T8.J
    public Collection<V> values() {
        return super.values();
    }

    abstract <E> Collection<E> y(Collection<E> collection);

    abstract Collection<V> z(K k10, Collection<V> collection);

    /* JADX INFO: renamed from: T8.d$k */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class k extends AbstractCollection<V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final K f8715q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Collection<V> f8716u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final AbstractC1073d<K, V>.k f8717v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final Collection<V> f8718w;

        k(K k10, Collection<V> collection, AbstractC1073d<K, V>.k kVar) {
            this.f8715q = k10;
            this.f8716u = collection;
            this.f8717v = kVar;
            this.f8718w = kVar == null ? null : kVar.f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v10) {
            n();
            boolean zIsEmpty = this.f8716u.isEmpty();
            boolean zAdd = this.f8716u.add(v10);
            if (zAdd) {
                AbstractC1073d.n(AbstractC1073d.this);
                if (zIsEmpty) {
                    b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f8716u.addAll(collection);
            if (zAddAll) {
                AbstractC1073d.p(AbstractC1073d.this, this.f8716u.size() - size);
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        void b() {
            AbstractC1073d<K, V>.k kVar = this.f8717v;
            if (kVar != null) {
                kVar.b();
            } else {
                AbstractC1073d.this.f8690x.put(this.f8715q, this.f8716u);
            }
        }

        AbstractC1073d<K, V>.k c() {
            return this.f8717v;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f8716u.clear();
            AbstractC1073d.q(AbstractC1073d.this, size);
            o();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            n();
            return this.f8716u.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            n();
            return this.f8716u.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            n();
            return this.f8716u.equals(obj);
        }

        Collection<V> f() {
            return this.f8716u;
        }

        @Override // java.util.Collection
        public int hashCode() {
            n();
            return this.f8716u.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            n();
            return new a();
        }

        K m() {
            return this.f8715q;
        }

        void n() {
            Collection<V> collection;
            AbstractC1073d<K, V>.k kVar = this.f8717v;
            if (kVar != null) {
                kVar.n();
                if (this.f8717v.f() != this.f8718w) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f8716u.isEmpty() || (collection = (Collection) AbstractC1073d.this.f8690x.get(this.f8715q)) == null) {
                    return;
                }
                this.f8716u = collection;
            }
        }

        void o() {
            AbstractC1073d<K, V>.k kVar = this.f8717v;
            if (kVar != null) {
                kVar.o();
            } else if (this.f8716u.isEmpty()) {
                AbstractC1073d.this.f8690x.remove(this.f8715q);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            n();
            boolean zRemove = this.f8716u.remove(obj);
            if (zRemove) {
                AbstractC1073d.o(AbstractC1073d.this);
                o();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f8716u.removeAll(collection);
            if (zRemoveAll) {
                AbstractC1073d.p(AbstractC1073d.this, this.f8716u.size() - size);
                o();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            S8.n.j(collection);
            int size = size();
            boolean zRetainAll = this.f8716u.retainAll(collection);
            if (zRetainAll) {
                AbstractC1073d.p(AbstractC1073d.this, this.f8716u.size() - size);
                o();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            n();
            return this.f8716u.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            n();
            return this.f8716u.toString();
        }

        /* JADX INFO: renamed from: T8.d$k$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<V> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final Iterator<V> f8720q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final Collection<V> f8721u;

            a() {
                Collection<V> collection = k.this.f8716u;
                this.f8721u = collection;
                this.f8720q = AbstractC1073d.w(collection);
            }

            Iterator<V> a() {
                c();
                return this.f8720q;
            }

            void c() {
                k.this.n();
                if (k.this.f8716u != this.f8721u) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                c();
                return this.f8720q.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                c();
                return this.f8720q.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f8720q.remove();
                AbstractC1073d.o(AbstractC1073d.this);
                k.this.o();
            }

            a(Iterator<V> it) {
                this.f8721u = k.this.f8716u;
                this.f8720q = it;
            }
        }
    }

    /* JADX INFO: renamed from: T8.d$l */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class l extends AbstractC1073d<K, V>.k implements List<V> {

        /* JADX INFO: renamed from: T8.d$l$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        private class a extends AbstractC1073d<K, V>.k.a implements ListIterator<V> {
            a() {
                super();
            }

            private ListIterator<V> d() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(V v10) {
                boolean zIsEmpty = l.this.isEmpty();
                d().add(v10);
                AbstractC1073d.n(AbstractC1073d.this);
                if (zIsEmpty) {
                    l.this.b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return d().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return d().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return d().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return d().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v10) {
                d().set(v10);
            }

            public a(int i10) {
                super(l.this.p().listIterator(i10));
            }
        }

        l(K k10, List<V> list, AbstractC1073d<K, V>.k kVar) {
            super(k10, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, V v10) {
            n();
            boolean zIsEmpty = f().isEmpty();
            p().add(i10, v10);
            AbstractC1073d.n(AbstractC1073d.this);
            if (zIsEmpty) {
                b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = p().addAll(i10, collection);
            if (zAddAll) {
                AbstractC1073d.p(AbstractC1073d.this, f().size() - size);
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i10) {
            n();
            return p().get(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            n();
            return p().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            n();
            return p().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            n();
            return new a();
        }

        List<V> p() {
            return (List) f();
        }

        @Override // java.util.List
        public V remove(int i10) {
            n();
            V vRemove = p().remove(i10);
            AbstractC1073d.o(AbstractC1073d.this);
            o();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i10, V v10) {
            n();
            return p().set(i10, v10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i10, int i11) {
            n();
            return AbstractC1073d.this.A(m(), p().subList(i10, i11), c() == null ? this : c());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i10) {
            n();
            return new a(i10);
        }
    }

    /* JADX INFO: renamed from: T8.d$a */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class a extends AbstractC1073d<K, V>.AbstractC0127d<V> {
        a() {
            super();
        }

        @Override // T8.AbstractC1073d.AbstractC0127d
        V a(K k10, V v10) {
            return v10;
        }
    }
}
