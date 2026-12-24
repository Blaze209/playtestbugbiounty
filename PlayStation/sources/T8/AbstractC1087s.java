package T8;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: T8.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingMap.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1087s<K, V> extends AbstractC1088t implements Map<K, V> {
    protected AbstractC1087s() {
    }

    @Override // java.util.Map
    public void clear() {
        e().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return e().containsKey(obj);
    }

    protected abstract Map<K, V> e();

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return e().entrySet();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return e().get(obj);
    }

    protected boolean h(Object obj) {
        return I.b(this, obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return e().isEmpty();
    }

    protected boolean j(Object obj) {
        return I.c(this, obj);
    }

    protected int k() {
        return a0.d(entrySet());
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return e().keySet();
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        return e().put(k10, v10);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        e().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return e().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return e().size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return e().values();
    }
}
