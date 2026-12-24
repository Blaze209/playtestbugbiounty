package T8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Multimaps.java */
/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: compiled from: Multimaps.java */
    private static class a<K, V> extends AbstractC1072c<K, V> {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        transient S8.s<? extends List<V>> f8641z;

        a(Map<K, Collection<V>> map, S8.s<? extends List<V>> sVar) {
            super(map);
            this.f8641z = (S8.s) S8.n.j(sVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // T8.AbstractC1073d
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public List<V> s() {
            return this.f8641z.get();
        }

        @Override // T8.AbstractC1073d, T8.AbstractC1075f
        Map<K, Collection<V>> d() {
            return u();
        }

        @Override // T8.AbstractC1073d, T8.AbstractC1075f
        Set<K> f() {
            return v();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        b() {
        }

        abstract J<K, V> b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b().b(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return b().size();
        }
    }

    static boolean a(J<?, ?> j10, Object obj) {
        if (obj == j10) {
            return true;
        }
        if (obj instanceof J) {
            return j10.asMap().equals(((J) obj).asMap());
        }
        return false;
    }

    public static <K, V> F<K, V> b(Map<K, Collection<V>> map, S8.s<? extends List<V>> sVar) {
        return new a(map, sVar);
    }
}
