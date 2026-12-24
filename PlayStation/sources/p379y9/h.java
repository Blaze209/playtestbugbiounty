package p379y9;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LinkedTreeMap.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Comparator<Comparable> f50017B = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private h<K, V>.c f50018A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Comparator<? super K> f50019q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f50020u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    e<K, V> f50021v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f50022w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f50023x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final e<K, V> f50024y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private h<K, V>.b f50025z;

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: compiled from: LinkedTreeMap.java */
        class a extends h<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarC;
            if (!(obj instanceof Map.Entry) || (eVarC = h.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.g(eVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f50022w;
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    final class c extends AbstractSet<K> {

        /* JADX INFO: compiled from: LinkedTreeMap.java */
        class a extends h<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f50041y;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.h(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f50022w;
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        e<K, V> f50030q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        e<K, V> f50031u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f50032v;

        d() {
            this.f50030q = h.this.f50024y.f50039w;
            this.f50032v = h.this.f50023x;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f50030q;
            h hVar = h.this;
            if (eVar == hVar.f50024y) {
                throw new NoSuchElementException();
            }
            if (hVar.f50023x != this.f50032v) {
                throw new ConcurrentModificationException();
            }
            this.f50030q = eVar.f50039w;
            this.f50031u = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f50030q != h.this.f50024y;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f50031u;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.g(eVar, true);
            this.f50031u = null;
            this.f50032v = h.this.f50023x;
        }
    }

    public h() {
        this(f50017B, true);
    }

    private static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void e(e<K, V> eVar, boolean z10) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f50037u;
            e<K, V> eVar3 = eVar.f50038v;
            int i10 = eVar2 != null ? eVar2.f50035B : 0;
            int i11 = eVar3 != null ? eVar3.f50035B : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                e<K, V> eVar4 = eVar3.f50037u;
                e<K, V> eVar5 = eVar3.f50038v;
                int i13 = (eVar4 != null ? eVar4.f50035B : 0) - (eVar5 != null ? eVar5.f50035B : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    j(eVar);
                } else {
                    k(eVar3);
                    j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                e<K, V> eVar6 = eVar2.f50037u;
                e<K, V> eVar7 = eVar2.f50038v;
                int i14 = (eVar6 != null ? eVar6.f50035B : 0) - (eVar7 != null ? eVar7.f50035B : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    k(eVar);
                } else {
                    j(eVar2);
                    k(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                eVar.f50035B = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f50035B = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f50036q;
        }
    }

    private void i(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f50036q;
        eVar.f50036q = null;
        if (eVar2 != null) {
            eVar2.f50036q = eVar3;
        }
        if (eVar3 == null) {
            this.f50021v = eVar2;
        } else if (eVar3.f50037u == eVar) {
            eVar3.f50037u = eVar2;
        } else {
            eVar3.f50038v = eVar2;
        }
    }

    private void j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f50037u;
        e<K, V> eVar3 = eVar.f50038v;
        e<K, V> eVar4 = eVar3.f50037u;
        e<K, V> eVar5 = eVar3.f50038v;
        eVar.f50038v = eVar4;
        if (eVar4 != null) {
            eVar4.f50036q = eVar;
        }
        i(eVar, eVar3);
        eVar3.f50037u = eVar;
        eVar.f50036q = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f50035B : 0, eVar4 != null ? eVar4.f50035B : 0) + 1;
        eVar.f50035B = iMax;
        eVar3.f50035B = Math.max(iMax, eVar5 != null ? eVar5.f50035B : 0) + 1;
    }

    private void k(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f50037u;
        e<K, V> eVar3 = eVar.f50038v;
        e<K, V> eVar4 = eVar2.f50037u;
        e<K, V> eVar5 = eVar2.f50038v;
        eVar.f50037u = eVar5;
        if (eVar5 != null) {
            eVar5.f50036q = eVar;
        }
        i(eVar, eVar2);
        eVar2.f50038v = eVar;
        eVar.f50036q = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f50035B : 0, eVar5 != null ? eVar5.f50035B : 0) + 1;
        eVar.f50035B = iMax;
        eVar2.f50035B = Math.max(iMax, eVar4 != null ? eVar4.f50035B : 0) + 1;
    }

    e<K, V> b(K k10, boolean z10) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f50019q;
        e<K, V> eVar2 = this.f50021v;
        if (eVar2 != null) {
            Comparable comparable = comparator == f50017B ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f50041y) : comparator.compare(k10, eVar2.f50041y);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f50037u : eVar2.f50038v;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z10) {
            return null;
        }
        e<K, V> eVar4 = this.f50024y;
        if (eVar2 != null) {
            eVar = new e<>(this.f50020u, eVar2, k10, eVar4, eVar4.f50040x);
            if (iCompareTo < 0) {
                eVar2.f50037u = eVar;
            } else {
                eVar2.f50038v = eVar;
            }
            e(eVar2, true);
        } else {
            if (comparator == f50017B && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(this.f50020u, eVar2, k10, eVar4, eVar4.f50040x);
            this.f50021v = eVar;
        }
        this.f50022w++;
        this.f50023x++;
        return eVar;
    }

    e<K, V> c(Map.Entry<?, ?> entry) {
        e<K, V> eVarD = d(entry.getKey());
        if (eVarD == null || !a(eVarD.f50034A, entry.getValue())) {
            return null;
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f50021v = null;
        this.f50022w = 0;
        this.f50023x++;
        e<K, V> eVar = this.f50024y;
        eVar.f50040x = eVar;
        eVar.f50039w = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> d(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.b bVar = this.f50025z;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.f50025z = bVar2;
        return bVar2;
    }

    void g(e<K, V> eVar, boolean z10) {
        int i10;
        if (z10) {
            e<K, V> eVar2 = eVar.f50040x;
            eVar2.f50039w = eVar.f50039w;
            eVar.f50039w.f50040x = eVar2;
        }
        e<K, V> eVar3 = eVar.f50037u;
        e<K, V> eVar4 = eVar.f50038v;
        e<K, V> eVar5 = eVar.f50036q;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                i(eVar, eVar3);
                eVar.f50037u = null;
            } else if (eVar4 != null) {
                i(eVar, eVar4);
                eVar.f50038v = null;
            } else {
                i(eVar, null);
            }
            e(eVar5, false);
            this.f50022w--;
            this.f50023x++;
            return;
        }
        e<K, V> eVarB = eVar3.f50035B > eVar4.f50035B ? eVar3.b() : eVar4.a();
        g(eVarB, false);
        e<K, V> eVar6 = eVar.f50037u;
        if (eVar6 != null) {
            i10 = eVar6.f50035B;
            eVarB.f50037u = eVar6;
            eVar6.f50036q = eVarB;
            eVar.f50037u = null;
        } else {
            i10 = 0;
        }
        e<K, V> eVar7 = eVar.f50038v;
        if (eVar7 != null) {
            i11 = eVar7.f50035B;
            eVarB.f50038v = eVar7;
            eVar7.f50036q = eVarB;
            eVar.f50038v = null;
        }
        eVarB.f50035B = Math.max(i10, i11) + 1;
        i(eVar, eVarB);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            return eVarD.f50034A;
        }
        return null;
    }

    e<K, V> h(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            g(eVarD, true);
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        h<K, V>.c cVar = this.f50018A;
        if (cVar != null) {
            return cVar;
        }
        h<K, V>.c cVar2 = new c();
        this.f50018A = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        if (v10 == null && !this.f50020u) {
            throw new NullPointerException("value == null");
        }
        e<K, V> eVarB = b(k10, true);
        V v11 = eVarB.f50034A;
        eVarB.f50034A = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarH = h(obj);
        if (eVarH != null) {
            return eVarH.f50034A;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f50022w;
    }

    public h(boolean z10) {
        this(f50017B, z10);
    }

    public h(Comparator<? super K> comparator, boolean z10) {
        this.f50022w = 0;
        this.f50023x = 0;
        this.f50019q = comparator == null ? f50017B : comparator;
        this.f50020u = z10;
        this.f50024y = new e<>(z10);
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        V f50034A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        int f50035B;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        e<K, V> f50036q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        e<K, V> f50037u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        e<K, V> f50038v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        e<K, V> f50039w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        e<K, V> f50040x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final K f50041y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final boolean f50042z;

        e(boolean z10) {
            this.f50041y = null;
            this.f50042z = z10;
            this.f50040x = this;
            this.f50039w = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f50037u; eVar2 != null; eVar2 = eVar2.f50037u) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f50038v; eVar2 != null; eVar2 = eVar2.f50038v) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k10 = this.f50041y;
            if (k10 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k10.equals(entry.getKey())) {
                return false;
            }
            V v10 = this.f50034A;
            if (v10 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v10.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f50041y;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f50034A;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f50041y;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f50034A;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            if (v10 == null && !this.f50042z) {
                throw new NullPointerException("value == null");
            }
            V v11 = this.f50034A;
            this.f50034A = v10;
            return v11;
        }

        public String toString() {
            return this.f50041y + "=" + this.f50034A;
        }

        e(boolean z10, e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f50036q = eVar;
            this.f50041y = k10;
            this.f50042z = z10;
            this.f50035B = 1;
            this.f50039w = eVar2;
            this.f50040x = eVar3;
            eVar3.f50039w = this;
            eVar2.f50040x = this;
        }
    }
}
