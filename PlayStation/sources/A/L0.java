package A;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: OptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class L0 implements Z {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    protected static final Comparator<Z.a<?>> f43L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final L0 f44M;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    protected final TreeMap<Z.a<?>, Map<Z.c, Object>> f45K;

    static {
        Comparator<Z.a<?>> comparator = new Comparator() { // from class: A.K0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return L0.e0((Z.a) obj, (Z.a) obj2);
            }
        };
        f43L = comparator;
        f44M = new L0(new TreeMap(comparator));
    }

    L0(TreeMap<Z.a<?>, Map<Z.c, Object>> treeMap) {
        this.f45K = treeMap;
    }

    public static L0 c0() {
        return f44M;
    }

    public static L0 d0(Z z10) {
        if (L0.class.equals(z10.getClass())) {
            return (L0) z10;
        }
        TreeMap treeMap = new TreeMap(f43L);
        for (Z.a<?> aVar : z10.c()) {
            Set<Z.c> setD = z10.d(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Z.c cVar : setD) {
                arrayMap.put(cVar, z10.e(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new L0(treeMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int e0(Z.a aVar, Z.a aVar2) {
        return aVar.c().compareTo(aVar2.c());
    }

    @Override // A.Z
    public void a(String str, Z.b bVar) {
        for (Map.Entry<Z.a<?>, Map<Z.c, Object>> entry : this.f45K.tailMap(Z.a.a(str, Void.class)).entrySet()) {
            if (!entry.getKey().c().startsWith(str) || !bVar.a(entry.getKey())) {
                return;
            }
        }
    }

    @Override // A.Z
    public boolean b(Z.a<?> aVar) {
        return this.f45K.containsKey(aVar);
    }

    @Override // A.Z
    public Set<Z.a<?>> c() {
        return Collections.unmodifiableSet(this.f45K.keySet());
    }

    @Override // A.Z
    public Set<Z.c> d(Z.a<?> aVar) {
        Map<Z.c, Object> map = this.f45K.get(aVar);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // A.Z
    public <ValueT> ValueT e(Z.a<ValueT> aVar, Z.c cVar) {
        Map<Z.c, Object> map = this.f45K.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
    }

    @Override // A.Z
    public <ValueT> ValueT f(Z.a<ValueT> aVar) {
        Map<Z.c, Object> map = this.f45K.get(aVar);
        if (map != null) {
            return (ValueT) map.get((Z.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // A.Z
    public Z.c g(Z.a<?> aVar) {
        Map<Z.c, Object> map = this.f45K.get(aVar);
        if (map != null) {
            return (Z.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // A.Z
    public <ValueT> ValueT h(Z.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) f(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }
}
