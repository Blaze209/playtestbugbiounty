package C7;

import android.util.SparseArray;
import java.util.HashMap;
import p242p7.e;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<e> f1341a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<e, Integer> f1342b;

    static {
        HashMap<e, Integer> map = new HashMap<>();
        f1342b = map;
        map.put(e.DEFAULT, 0);
        f1342b.put(e.VERY_LOW, 1);
        f1342b.put(e.HIGHEST, 2);
        for (e eVar : f1342b.keySet()) {
            f1341a.append(f1342b.get(eVar).intValue(), eVar);
        }
    }

    public static int a(e eVar) {
        Integer num = f1342b.get(eVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + eVar);
    }

    public static e b(int i10) {
        e eVar = f1341a.get(i10);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
