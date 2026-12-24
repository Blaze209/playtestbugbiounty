package T8;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: T8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractListMultimap.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1072c<K, V> extends AbstractC1073d<K, V> implements F<K, V> {
    protected AbstractC1072c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // T8.AbstractC1073d, T8.J
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<V> get(K k10) {
        return (List) super.get(k10);
    }

    @Override // T8.AbstractC1075f, T8.J
    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    @Override // T8.AbstractC1075f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // T8.AbstractC1073d, T8.J
    public boolean put(K k10, V v10) {
        return super.put(k10, v10);
    }

    @Override // T8.AbstractC1073d
    <E> Collection<E> y(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // T8.AbstractC1073d
    Collection<V> z(K k10, Collection<V> collection) {
        return A(k10, (List) collection, null);
    }
}
