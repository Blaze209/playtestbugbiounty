package I5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: CountingLruMap.java */
/* JADX INFO: loaded from: classes2.dex */
public class m<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D<V> f3745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<K, V> f3746b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3747c = 0;

    public m(D<V> d10) {
        this.f3745a = d10;
    }

    private int g(V v10) {
        if (v10 == null) {
            return 0;
        }
        return this.f3745a.a(v10);
    }

    public synchronized boolean a(K k10) {
        return this.f3746b.containsKey(k10);
    }

    public synchronized V b(K k10) {
        return this.f3746b.get(k10);
    }

    public synchronized int c() {
        return this.f3746b.size();
    }

    public synchronized K d() {
        return this.f3746b.isEmpty() ? null : this.f3746b.keySet().iterator().next();
    }

    public synchronized ArrayList<Map.Entry<K, V>> e(L4.l<K> lVar) {
        ArrayList<Map.Entry<K, V>> arrayList;
        try {
            arrayList = new ArrayList<>(this.f3746b.entrySet().size());
            for (Map.Entry<K, V> entry : this.f3746b.entrySet()) {
                if (lVar == null || lVar.apply(entry.getKey())) {
                    arrayList.add(entry);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized int f() {
        return this.f3747c;
    }

    public synchronized V h(K k10, V v10) {
        V vRemove;
        vRemove = this.f3746b.remove(k10);
        this.f3747c -= g(vRemove);
        this.f3746b.put(k10, v10);
        this.f3747c += g(v10);
        return vRemove;
    }

    public synchronized V i(K k10) {
        V vRemove;
        vRemove = this.f3746b.remove(k10);
        this.f3747c -= g(vRemove);
        return vRemove;
    }

    public synchronized ArrayList<V> j(L4.l<K> lVar) {
        ArrayList<V> arrayList;
        try {
            arrayList = new ArrayList<>();
            Iterator<Map.Entry<K, V>> it = this.f3746b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (lVar == null || lVar.apply(next.getKey())) {
                    arrayList.add(next.getValue());
                    this.f3747c -= g(next.getValue());
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void k() {
        if (this.f3746b.isEmpty()) {
            this.f3747c = 0;
        }
    }
}
