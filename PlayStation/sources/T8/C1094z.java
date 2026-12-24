package T8;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: T8.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableListMultimap.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1094z<K, V> extends B<K, V> implements F<K, V> {

    /* JADX INFO: renamed from: T8.z$a */
    /* JADX INFO: compiled from: ImmutableListMultimap.java */
    public static final class a<K, V> extends B.c<K, V> {
        public C1094z<K, V> e() {
            return (C1094z) super.a();
        }

        public a<K, V> f(K k10, V v10) {
            super.d(k10, v10);
            return this;
        }
    }

    C1094z(A<K, AbstractC1093y<V>> a10, int i10) {
        super(a10, i10);
    }

    public static <K, V> a<K, V> u() {
        return new a<>();
    }

    static <K, V> C1094z<K, V> v(Collection<? extends Map.Entry<K, AbstractC1091w.b<V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return x();
        }
        A.a aVar = new A.a(collection.size());
        int size = 0;
        for (Map.Entry<K, AbstractC1091w.b<V>> entry : collection) {
            K key = entry.getKey();
            AbstractC1093y.a aVar2 = (AbstractC1093y.a) entry.getValue();
            AbstractC1093y abstractC1093yK = comparator == null ? aVar2.k() : aVar2.l(comparator);
            aVar.f(key, abstractC1093yK);
            size += abstractC1093yK.size();
        }
        return new C1094z<>(aVar.c(), size);
    }

    public static <K, V> C1094z<K, V> x() {
        return r.f8765z;
    }

    @Override // T8.J
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC1093y<V> get(K k10) {
        AbstractC1093y<V> abstractC1093y = (AbstractC1093y) this.f8597x.get(k10);
        return abstractC1093y == null ? AbstractC1093y.z() : abstractC1093y;
    }
}
