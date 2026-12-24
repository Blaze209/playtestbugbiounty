package A;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableTagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class I0 extends i1 {
    private I0(Map<String, Object> map) {
        super(map);
    }

    public static I0 g() {
        return new I0(new ArrayMap());
    }

    public static I0 h(i1 i1Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : i1Var.e()) {
            arrayMap.put(str, i1Var.d(str));
        }
        return new I0(arrayMap);
    }

    public void f(i1 i1Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f249a;
        if (map2 == null || (map = i1Var.f249a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void i(String str, Object obj) {
        this.f249a.put(str, obj);
    }
}
