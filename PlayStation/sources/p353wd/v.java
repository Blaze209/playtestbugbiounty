package p353wd;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes3.dex */
class v<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f48358q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<v<K, V>.c> f48359u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map<K, V> f48360v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f48361w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile v<K, V>.e f48362x;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    static class a<FieldDescriptorType> extends v<FieldDescriptorType, Object> {
        a(int i10) {
            super(i10, null);
        }

        @Override // p353wd.v
        public void n() {
            if (!m()) {
                for (int i10 = 0; i10 < j(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> entryI = i(i10);
                    if (((h.b) entryI.getKey()).c()) {
                        entryI.setValue(Collections.unmodifiableList((List) entryI.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : k()) {
                    if (((h.b) entry.getKey()).c()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.n();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.p((h.b) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f48363a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f48364b = new C0573b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: wd.v$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class C0573b implements Iterable<Object> {
            C0573b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f48363a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f48364b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c implements Comparable<v<K, V>.c>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final K f48365q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private V f48366u;

        c(v vVar, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean d(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(v<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f48365q;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return d(this.f48365q, entry.getKey()) && d(this.f48366u, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f48366u;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f48365q;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f48366u;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            v.this.g();
            V v11 = this.f48366u;
            this.f48366u = v10;
            return v11;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f48365q);
            String strValueOf2 = String.valueOf(this.f48366u);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        c(K k10, V v10) {
            this.f48365q = k10;
            this.f48366u = v10;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e extends AbstractSet<Map.Entry<K, V>> {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            v.this.p(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            v.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = v.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(v.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            v.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return v.this.size();
        }

        /* synthetic */ e(v vVar, a aVar) {
            this();
        }
    }

    /* synthetic */ v(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int e(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f48359u.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f48359u.get(i12).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.f48359u.get(i13).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f48359u.get(i12).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f48361w) {
            throw new UnsupportedOperationException();
        }
    }

    private void h() {
        g();
        if (!this.f48359u.isEmpty() || (this.f48359u instanceof ArrayList)) {
            return;
        }
        this.f48359u = new ArrayList(this.f48358q);
    }

    private SortedMap<K, V> l() {
        g();
        if (this.f48360v.isEmpty() && !(this.f48360v instanceof TreeMap)) {
            this.f48360v = new TreeMap();
        }
        return (SortedMap) this.f48360v;
    }

    static <FieldDescriptorType extends h.b<FieldDescriptorType>> v<FieldDescriptorType, Object> o(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V q(int i10) {
        g();
        V value = this.f48359u.remove(i10).getValue();
        if (!this.f48360v.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = l().entrySet().iterator();
            this.f48359u.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f48359u.isEmpty()) {
            this.f48359u.clear();
        }
        if (this.f48360v.isEmpty()) {
            return;
        }
        this.f48360v.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f48360v.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f48362x == null) {
            this.f48362x = new e(this, null);
        }
        return this.f48362x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? this.f48359u.get(iE).getValue() : this.f48360v.get(comparable);
    }

    public Map.Entry<K, V> i(int i10) {
        return this.f48359u.get(i10);
    }

    public int j() {
        return this.f48359u.size();
    }

    public Iterable<Map.Entry<K, V>> k() {
        return this.f48360v.isEmpty() ? b.b() : this.f48360v.entrySet();
    }

    public boolean m() {
        return this.f48361w;
    }

    public void n() {
        if (this.f48361w) {
            return;
        }
        this.f48360v = this.f48360v.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f48360v);
        this.f48361w = true;
    }

    public V p(K k10, V v10) {
        g();
        int iE = e(k10);
        if (iE >= 0) {
            return this.f48359u.get(iE).setValue(v10);
        }
        h();
        int i10 = -(iE + 1);
        if (i10 >= this.f48358q) {
            return l().put(k10, v10);
        }
        int size = this.f48359u.size();
        int i11 = this.f48358q;
        if (size == i11) {
            v<K, V>.c cVarRemove = this.f48359u.remove(i11 - 1);
            l().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f48359u.add(i10, new c(k10, v10));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return q(iE);
        }
        if (this.f48360v.isEmpty()) {
            return null;
        }
        return this.f48360v.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f48359u.size() + this.f48360v.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f48368q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f48369u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f48370v;

        private d() {
            this.f48368q = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f48370v == null) {
                this.f48370v = v.this.f48360v.entrySet().iterator();
            }
            return this.f48370v;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f48369u = true;
            int i10 = this.f48368q + 1;
            this.f48368q = i10;
            return i10 < v.this.f48359u.size() ? (Map.Entry) v.this.f48359u.get(this.f48368q) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48368q + 1 < v.this.f48359u.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f48369u) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f48369u = false;
            v.this.g();
            if (this.f48368q >= v.this.f48359u.size()) {
                a().remove();
                return;
            }
            v vVar = v.this;
            int i10 = this.f48368q;
            this.f48368q = i10 - 1;
            vVar.q(i10);
        }

        /* synthetic */ d(v vVar, a aVar) {
            this();
        }
    }

    private v(int i10) {
        this.f48358q = i10;
        this.f48359u = Collections.emptyList();
        this.f48360v = Collections.emptyMap();
    }
}
