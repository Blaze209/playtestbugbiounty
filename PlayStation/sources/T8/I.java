package T8;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Maps.java */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Maps.java */
    class a<K, V> extends c0<Map.Entry<K, V>, V> {
        a(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // T8.c0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public V a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Maps.java */
    private static abstract class b implements S8.f<Map.Entry<?, ?>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f8629q = new a("KEY", 0);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final b f8630u = new C0124b("VALUE", 1);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ b[] f8631v = b();

        /* JADX INFO: compiled from: Maps.java */
        final enum a extends b {
            a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // S8.f
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: T8.I$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Maps.java */
        final enum C0124b extends b {
            C0124b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // S8.f
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        private b(String str, int i10) {
            super(str, i10);
        }

        private static /* synthetic */ b[] b() {
            return new b[]{f8629q, f8630u};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f8631v.clone();
        }

        /* synthetic */ b(String str, int i10, H h10) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static abstract class c<K, V> extends a0.d<Map.Entry<K, V>> {
        c() {
        }

        abstract Map<K, V> b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return b().isEmpty();
        }

        @Override // T8.a0.d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) S8.n.j(collection));
            } catch (UnsupportedOperationException unused) {
                return a0.j(this, collection.iterator());
            }
        }

        @Override // T8.a0.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) S8.n.j(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetG = a0.g(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetG.add(((Map.Entry) obj).getKey());
                    }
                }
                return b().keySet().retainAll(hashSetG);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b().size();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class d<K, V> extends a0.d<K> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Map<K, V> f8632q;

        d(Map<K, V> map) {
            this.f8632q = (Map) S8.n.j(map);
        }

        Map<K, V> b() {
            return this.f8632q;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return b().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b().size();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class e<K, V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Map<K, V> f8633q;

        e(Map<K, V> map) {
            this.f8633q = (Map) S8.n.j(map);
        }

        final Map<K, V> b() {
            return this.f8633q;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return I.m(b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : b().entrySet()) {
                    if (S8.j.a(obj, entry.getValue())) {
                        b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) S8.n.j(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetF = a0.f();
                for (Map.Entry<K, V> entry : b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetF.add(entry.getKey());
                    }
                }
                return b().keySet().removeAll(hashSetF);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) S8.n.j(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetF = a0.f();
                for (Map.Entry<K, V> entry : b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetF.add(entry.getKey());
                    }
                }
                return b().keySet().retainAll(hashSetF);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return b().size();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static abstract class f<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private transient Set<Map.Entry<K, V>> f8634q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private transient Collection<V> f8635u;

        f() {
        }

        abstract Set<Map.Entry<K, V>> a();

        Collection<V> b() {
            return new e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f8634q;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setA = a();
            this.f8634q = setA;
            return setA;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f8635u;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionB = b();
            this.f8635u = collectionB;
            return collectionB;
        }
    }

    static int a(int i10) {
        if (i10 < 3) {
            C1080k.b(i10, "expectedSize");
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) Math.ceil(((double) i10) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    static boolean b(Map<?, ?> map, Object obj) {
        return E.d(m(map.entrySet().iterator()), obj);
    }

    static boolean c(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static <K, V> Map.Entry<K, V> d(K k10, V v10) {
        return new C1092x(k10, v10);
    }

    static <K> S8.f<Map.Entry<K, ?>, K> e() {
        return b.f8629q;
    }

    public static <K, V> HashMap<K, V> f(int i10) {
        return new HashMap<>(a(i10));
    }

    public static <K, V> IdentityHashMap<K, V> g() {
        return new IdentityHashMap<>();
    }

    static boolean h(Map<?, ?> map, Object obj) {
        S8.n.j(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static <V> V i(Map<?, V> map, Object obj) {
        S8.n.j(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static <V> V j(Map<?, V> map, Object obj) {
        S8.n.j(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static String k(Map<?, ?> map) {
        StringBuilder sbB = C1081l.b(map.size());
        sbB.append('{');
        boolean z10 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z10) {
                sbB.append(", ");
            }
            sbB.append(entry.getKey());
            sbB.append('=');
            sbB.append(entry.getValue());
            z10 = false;
        }
        sbB.append('}');
        return sbB.toString();
    }

    static <V> S8.f<Map.Entry<?, V>, V> l() {
        return b.f8630u;
    }

    static <K, V> Iterator<V> m(Iterator<Map.Entry<K, V>> it) {
        return new a(it);
    }
}
