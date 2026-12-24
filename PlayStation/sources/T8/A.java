package T8;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: compiled from: ImmutableMap.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class A<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Map.Entry<?, ?>[] f8585w = new Map.Entry[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient C<Map.Entry<K, V>> f8586q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient C<K> f8587u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private transient AbstractC1091w<V> f8588v;

    /* JADX INFO: compiled from: ImmutableMap.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator<? super V> f8589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f8590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f8592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C0122a f8593e;

        /* JADX INFO: renamed from: T8.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableMap.java */
        static final class C0122a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f8594a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f8595b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f8596c;

            C0122a(Object obj, Object obj2, Object obj3) {
                this.f8594a = obj;
                this.f8595b = obj2;
                this.f8596c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f8594a + "=" + this.f8595b + " and " + this.f8594a + "=" + this.f8596c);
            }
        }

        public a() {
            this(4);
        }

        private A<K, V> b(boolean z10) {
            Object[] objArrE;
            C0122a c0122a;
            C0122a c0122a2;
            if (z10 && (c0122a2 = this.f8593e) != null) {
                throw c0122a2.a();
            }
            int length = this.f8591c;
            if (this.f8589a == null) {
                objArrE = this.f8590b;
            } else {
                if (this.f8592d) {
                    this.f8590b = Arrays.copyOf(this.f8590b, length * 2);
                }
                objArrE = this.f8590b;
                if (!z10) {
                    objArrE = e(objArrE, this.f8591c);
                    if (objArrE.length < this.f8590b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                i(objArrE, length, this.f8589a);
            }
            this.f8592d = true;
            V vM = V.m(length, objArrE, this);
            if (!z10 || (c0122a = this.f8593e) == null) {
                return vM;
            }
            throw c0122a.a();
        }

        private void d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f8590b;
            if (i11 > objArr.length) {
                this.f8590b = Arrays.copyOf(objArr, AbstractC1091w.b.c(objArr.length, i11));
                this.f8592d = false;
            }
        }

        private Object[] e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static <V> void i(Object[] objArr, int i10, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, Q.b(comparator).f(I.l()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public A<K, V> a() {
            return c();
        }

        public A<K, V> c() {
            return b(true);
        }

        public a<K, V> f(K k10, V v10) {
            d(this.f8591c + 1);
            C1080k.a(k10, v10);
            Object[] objArr = this.f8590b;
            int i10 = this.f8591c;
            objArr[i10 * 2] = k10;
            objArr[(i10 * 2) + 1] = v10;
            this.f8591c = i10 + 1;
            return this;
        }

        public a<K, V> g(Map.Entry<? extends K, ? extends V> entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a<K, V> h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                d(this.f8591c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
            return this;
        }

        a(int i10) {
            this.f8590b = new Object[i10 * 2];
            this.f8591c = 0;
            this.f8592d = false;
        }
    }

    A() {
    }

    public static <K, V> a<K, V> a() {
        return new a<>();
    }

    public static <K, V> A<K, V> b(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static <K, V> A<K, V> c(Map<? extends K, ? extends V> map) {
        if ((map instanceof A) && !(map instanceof SortedMap)) {
            A<K, V> a10 = (A) map;
            if (!a10.i()) {
                return a10;
            }
        }
        return b(map.entrySet());
    }

    public static <K, V> A<K, V> k() {
        return (A<K, V>) V.f8652A;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract C<Map.Entry<K, V>> d();

    abstract C<K> e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return I.c(this, obj);
    }

    abstract AbstractC1091w<V> g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C<Map.Entry<K, V>> entrySet() {
        C<Map.Entry<K, V>> c10 = this.f8586q;
        if (c10 != null) {
            return c10;
        }
        C<Map.Entry<K, V>> cD = d();
        this.f8586q = cD;
        return cD;
    }

    @Override // java.util.Map
    public int hashCode() {
        return a0.d(entrySet());
    }

    abstract boolean i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C<K> keySet() {
        C<K> c10 = this.f8587u;
        if (c10 != null) {
            return c10;
        }
        C<K> cE = e();
        this.f8587u = cE;
        return cE;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC1091w<V> values() {
        AbstractC1091w<V> abstractC1091w = this.f8588v;
        if (abstractC1091w != null) {
            return abstractC1091w;
        }
        AbstractC1091w<V> abstractC1091wG = g();
        this.f8588v = abstractC1091wG;
        return abstractC1091wG;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return I.k(this);
    }
}
