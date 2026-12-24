package A;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: MutableOptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public final class G0 extends L0 implements F0 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Z.c f28N = Z.c.OPTIONAL;

    private G0(TreeMap<Z.a<?>, Map<Z.c, Object>> treeMap) {
        super(treeMap);
    }

    public static G0 f0() {
        return new G0(new TreeMap(L0.f43L));
    }

    public static G0 g0(Z z10) {
        TreeMap treeMap = new TreeMap(L0.f43L);
        for (Z.a<?> aVar : z10.c()) {
            Set<Z.c> setD = z10.d(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Z.c cVar : setD) {
                arrayMap.put(cVar, z10.e(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new G0(treeMap);
    }

    @Override // A.F0
    public <ValueT> void D(Z.a<ValueT> aVar, Z.c cVar, ValueT valuet) {
        Map<Z.c, Object> map = this.f45K.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f45K.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        Z.c cVar2 = (Z.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !Z.O(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
    }

    @Override // A.F0
    public <ValueT> void W(Z.a<ValueT> aVar, ValueT valuet) {
        D(aVar, f28N, valuet);
    }

    public <ValueT> ValueT h0(Z.a<ValueT> aVar) {
        return (ValueT) this.f45K.remove(aVar);
    }
}
