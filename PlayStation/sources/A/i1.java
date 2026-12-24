package A;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i1 f248b = new i1(new ArrayMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<String, Object> f249a;

    protected i1(Map<String, Object> map) {
        this.f249a = map;
    }

    public static i1 a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new i1(arrayMap);
    }

    public static i1 b() {
        return f248b;
    }

    public static i1 c(i1 i1Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : i1Var.e()) {
            arrayMap.put(str, i1Var.d(str));
        }
        return new i1(arrayMap);
    }

    public Object d(String str) {
        return this.f249a.get(str);
    }

    public Set<String> e() {
        return this.f249a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
