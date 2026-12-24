package T8;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ImmutableMultimap.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B<K, V> extends AbstractC1078i<K, V> implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient A<K, ? extends AbstractC1091w<V>> f8597x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final transient int f8598y;

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    class a extends e0<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Iterator<? extends Map.Entry<K, ? extends AbstractC1091w<V>>> f8599q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        K f8600u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Iterator<V> f8601v = E.f();

        a() {
            this.f8599q = B.this.f8597x.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.f8601v.hasNext()) {
                Map.Entry<K, ? extends AbstractC1091w<V>> next = this.f8599q.next();
                this.f8600u = next.getKey();
                this.f8601v = next.getValue().iterator();
            }
            K k10 = this.f8600u;
            Objects.requireNonNull(k10);
            return I.d(k10, this.f8601v.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8601v.hasNext() || this.f8599q.hasNext();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    class b extends e0<V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Iterator<? extends AbstractC1091w<V>> f8603q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Iterator<V> f8604u = E.f();

        b() {
            this.f8603q = B.this.f8597x.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8604u.hasNext() || this.f8603q.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f8604u.hasNext()) {
                this.f8604u = this.f8603q.next().iterator();
            }
            return this.f8604u.next();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    public static class c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map<K, AbstractC1091w.b<V>> f8606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Comparator<? super K> f8607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Comparator<? super V> f8608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8609d = 4;

        public B<K, V> a() {
            Map<K, AbstractC1091w.b<V>> map = this.f8606a;
            if (map == null) {
                return C1094z.x();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.f8607b;
            if (comparator != null) {
                collectionEntrySet = Q.b(comparator).e().c(collectionEntrySet);
            }
            return C1094z.v(collectionEntrySet, this.f8608c);
        }

        Map<K, AbstractC1091w.b<V>> b() {
            Map<K, AbstractC1091w.b<V>> map = this.f8606a;
            if (map != null) {
                return map;
            }
            Map<K, AbstractC1091w.b<V>> mapD = S.d();
            this.f8606a = mapD;
            return mapD;
        }

        AbstractC1091w.b<V> c(int i10) {
            return AbstractC1093y.t(i10);
        }

        public c<K, V> d(K k10, V v10) {
            C1080k.a(k10, v10);
            AbstractC1091w.b<V> bVarC = b().get(k10);
            if (bVarC == null) {
                bVarC = c(this.f8609d);
                b().put(k10, bVarC);
            }
            bVarC.a(v10);
            return this;
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    private static class d<K, V> extends AbstractC1091w<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final B<K, V> f8610u;

        d(B<K, V> b10) {
            this.f8610u = b10;
        }

        @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f8610u.b(entry.getKey(), entry.getValue());
        }

        @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: p */
        public e0<Map.Entry<K, V>> iterator() {
            return this.f8610u.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f8610u.size();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    private static final class e<K, V> extends AbstractC1091w<V> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final transient B<K, V> f8611u;

        e(B<K, V> b10) {
            this.f8611u = b10;
        }

        @Override // T8.AbstractC1091w
        int c(Object[] objArr, int i10) {
            e0<? extends AbstractC1091w<V>> it = this.f8611u.f8597x.values().iterator();
            while (it.hasNext()) {
                i10 = it.next().c(objArr, i10);
            }
            return i10;
        }

        @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f8611u.c(obj);
        }

        @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: p */
        public e0<V> iterator() {
            return this.f8611u.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f8611u.size();
        }
    }

    B(A<K, ? extends AbstractC1091w<V>> a10, int i10) {
        this.f8597x = a10;
        this.f8598y = i10;
    }

    @Override // T8.AbstractC1075f, T8.J
    public /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        return super.b(obj, obj2);
    }

    @Override // T8.AbstractC1075f
    public boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // T8.J
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // T8.AbstractC1075f
    Map<K, Collection<V>> d() {
        throw new AssertionError("should never be called");
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // T8.AbstractC1075f
    Set<K> f() {
        throw new AssertionError("unreachable");
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // T8.AbstractC1075f, T8.J
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public A<K, Collection<V>> asMap() {
        return this.f8597x;
    }

    public boolean m(Object obj) {
        return this.f8597x.containsKey(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // T8.AbstractC1075f
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1091w<Map.Entry<K, V>> e() {
        return new d(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // T8.AbstractC1075f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC1091w<V> g() {
        return new e(this);
    }

    @Override // T8.AbstractC1075f, T8.J
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC1091w<Map.Entry<K, V>> a() {
        return (AbstractC1091w) super.a();
    }

    @Override // T8.J
    @Deprecated
    public final boolean put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // T8.AbstractC1075f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public e0<Map.Entry<K, V>> h() {
        return new a();
    }

    public C<K> r() {
        return this.f8597x.keySet();
    }

    @Override // T8.AbstractC1075f, T8.J
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // T8.AbstractC1075f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e0<V> k() {
        return new b();
    }

    @Override // T8.J
    public int size() {
        return this.f8598y;
    }

    @Override // T8.AbstractC1075f, T8.J
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public AbstractC1091w<V> values() {
        return (AbstractC1091w) super.values();
    }

    @Override // T8.AbstractC1075f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
