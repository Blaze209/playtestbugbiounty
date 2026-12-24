package p174l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    c<K, V> f38664q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c<K, V> f38665u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f38666v = new WeakHashMap<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f38667w = 0;

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f38671w;
        }

        @Override // l.b.e
        c<K, V> d(c<K, V> cVar) {
            return cVar.f38670v;
        }
    }

    /* JADX INFO: renamed from: l.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static class C0441b<K, V> extends e<K, V> {
        C0441b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f38670v;
        }

        @Override // l.b.e
        c<K, V> d(c<K, V> cVar) {
            return cVar.f38671w;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final K f38668q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final V f38669u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        c<K, V> f38670v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        c<K, V> f38671w;

        c(K k10, V v10) {
            this.f38668q = k10;
            this.f38669u = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f38668q.equals(cVar.f38668q) && this.f38669u.equals(cVar.f38669u);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f38668q;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f38669u;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f38668q.hashCode() ^ this.f38669u.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f38668q + "=" + this.f38669u;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private c<K, V> f38672q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f38673u = true;

        d() {
        }

        @Override // l.b.f
        void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f38672q;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f38671w;
                this.f38672q = cVar3;
                this.f38673u = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f38673u) {
                this.f38673u = false;
                this.f38672q = b.this.f38664q;
            } else {
                c<K, V> cVar = this.f38672q;
                this.f38672q = cVar != null ? cVar.f38670v : null;
            }
            return this.f38672q;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f38673u) {
                return b.this.f38664q != null;
            }
            c<K, V> cVar = this.f38672q;
            return (cVar == null || cVar.f38670v == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        c<K, V> f38675q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        c<K, V> f38676u;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f38675q = cVar2;
            this.f38676u = cVar;
        }

        private c<K, V> f() {
            c<K, V> cVar = this.f38676u;
            c<K, V> cVar2 = this.f38675q;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // l.b.f
        public void a(c<K, V> cVar) {
            if (this.f38675q == cVar && cVar == this.f38676u) {
                this.f38676u = null;
                this.f38675q = null;
            }
            c<K, V> cVar2 = this.f38675q;
            if (cVar2 == cVar) {
                this.f38675q = c(cVar2);
            }
            if (this.f38676u == cVar) {
                this.f38676u = f();
            }
        }

        abstract c<K, V> c(c<K, V> cVar);

        abstract c<K, V> d(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f38676u;
            this.f38676u = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f38676u != null;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> b() {
        return this.f38664q;
    }

    protected c<K, V> c(K k10) {
        c<K, V> cVar = this.f38664q;
        while (cVar != null && !cVar.f38668q.equals(k10)) {
            cVar = cVar.f38670v;
        }
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0441b c0441b = new C0441b(this.f38665u, this.f38664q);
        this.f38666v.put(c0441b, Boolean.FALSE);
        return c0441b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public b<K, V>.d f() {
        b<K, V>.d dVar = new d();
        this.f38666v.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f38664q, this.f38665u);
        this.f38666v.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Map.Entry<K, V> m() {
        return this.f38665u;
    }

    c<K, V> n(K k10, V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f38667w++;
        c<K, V> cVar2 = this.f38665u;
        if (cVar2 == null) {
            this.f38664q = cVar;
            this.f38665u = cVar;
            return cVar;
        }
        cVar2.f38670v = cVar;
        cVar.f38671w = cVar2;
        this.f38665u = cVar;
        return cVar;
    }

    public V o(K k10, V v10) {
        c<K, V> cVarC = c(k10);
        if (cVarC != null) {
            return cVarC.f38669u;
        }
        n(k10, v10);
        return null;
    }

    public V p(K k10) {
        c<K, V> cVarC = c(k10);
        if (cVarC == null) {
            return null;
        }
        this.f38667w--;
        if (!this.f38666v.isEmpty()) {
            Iterator<f<K, V>> it = this.f38666v.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarC);
            }
        }
        c<K, V> cVar = cVarC.f38671w;
        if (cVar != null) {
            cVar.f38670v = cVarC.f38670v;
        } else {
            this.f38664q = cVarC.f38670v;
        }
        c<K, V> cVar2 = cVarC.f38670v;
        if (cVar2 != null) {
            cVar2.f38671w = cVar;
        } else {
            this.f38665u = cVar;
        }
        cVarC.f38670v = null;
        cVarC.f38671w = null;
        return cVarC.f38669u;
    }

    public int size() {
        return this.f38667w;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
