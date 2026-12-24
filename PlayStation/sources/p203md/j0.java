package p203md;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import p277rc.I;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, C2993h> f40382a;

    public j0(Map<Integer, C2993h> map) {
        l.g(map, "map");
        this.f40382a = map;
    }

    public final j0 a() {
        Map<Integer, C2993h> map = this.f40382a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(I.d(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C2993h.c((C2993h) entry.getValue(), null, null, false, true, 7, null));
        }
        return new j0(linkedHashMap);
    }

    public final Map<Integer, C2993h> b() {
        return this.f40382a;
    }
}
