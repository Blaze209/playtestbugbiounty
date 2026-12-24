package T8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: T8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMultimap.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1075f<K, V> implements J<K, V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Collection<Map.Entry<K, V>> f8725q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient Set<K> f8726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private transient Collection<V> f8727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private transient Map<K, Collection<V>> f8728w;

    /* JADX INFO: renamed from: T8.f$a */
    /* JADX INFO: compiled from: AbstractMultimap.java */
    class a extends L.b<K, V> {
        a() {
        }

        @Override // T8.L.b
        J<K, V> b() {
            return AbstractC1075f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC1075f.this.h();
        }
    }

    /* JADX INFO: renamed from: T8.f$b */
    /* JADX INFO: compiled from: AbstractMultimap.java */
    class b extends AbstractCollection<V> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC1075f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC1075f.this.c(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC1075f.this.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC1075f.this.size();
        }
    }

    AbstractC1075f() {
    }

    @Override // T8.J
    public Collection<Map.Entry<K, V>> a() {
        Collection<Map.Entry<K, V>> collection = this.f8725q;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionE = e();
        this.f8725q = collectionE;
        return collectionE;
    }

    @Override // T8.J
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.f8728w;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapD = d();
        this.f8728w = mapD;
        return mapD;
    }

    @Override // T8.J
    public boolean b(Object obj, Object obj2) {
        Collection<V> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean c(Object obj) {
        Iterator<Collection<V>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map<K, Collection<V>> d();

    abstract Collection<Map.Entry<K, V>> e();

    public boolean equals(Object obj) {
        return L.a(this, obj);
    }

    abstract Set<K> f();

    abstract Collection<V> g();

    abstract Iterator<Map.Entry<K, V>> h();

    public int hashCode() {
        return asMap().hashCode();
    }

    public Set<K> i() {
        Set<K> set = this.f8726u;
        if (set != null) {
            return set;
        }
        Set<K> setF = f();
        this.f8726u = setF;
        return setF;
    }

    public boolean j(K k10, Iterable<? extends V> iterable) {
        S8.n.j(iterable);
        if (iterable instanceof Collection) {
            Collection<? extends V> collection = (Collection) iterable;
            return !collection.isEmpty() && get(k10).addAll(collection);
        }
        Iterator<? extends V> it = iterable.iterator();
        return it.hasNext() && E.a(get(k10), it);
    }

    abstract Iterator<V> k();

    @Override // T8.J
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    @Override // T8.J
    public Collection<V> values() {
        Collection<V> collection = this.f8727v;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionG = g();
        this.f8727v = collectionG;
        return collectionG;
    }
}
