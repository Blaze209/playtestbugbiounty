package T8;

import java.util.Map;

/* JADX INFO: renamed from: T8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapEntry.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1074e<K, V> implements Map.Entry<K, V> {
    AbstractC1074e() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return S8.j.a(getKey(), entry.getKey()) && S8.j.a(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public abstract K getKey();

    @Override // java.util.Map.Entry
    public abstract V getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
