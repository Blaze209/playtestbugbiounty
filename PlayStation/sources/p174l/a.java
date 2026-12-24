package p174l;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f38663x = new HashMap<>();

    @Override // p174l.b
    protected b.c<K, V> c(K k10) {
        return this.f38663x.get(k10);
    }

    public boolean contains(K k10) {
        return this.f38663x.containsKey(k10);
    }

    @Override // p174l.b
    public V o(K k10, V v10) {
        b.c<K, V> cVarC = c(k10);
        if (cVarC != null) {
            return cVarC.f38669u;
        }
        this.f38663x.put(k10, n(k10, v10));
        return null;
    }

    @Override // p174l.b
    public V p(K k10) {
        V v10 = (V) super.p(k10);
        this.f38663x.remove(k10);
        return v10;
    }

    public Map.Entry<K, V> q(K k10) {
        if (contains(k10)) {
            return this.f38663x.get(k10).f38671w;
        }
        return null;
    }
}
