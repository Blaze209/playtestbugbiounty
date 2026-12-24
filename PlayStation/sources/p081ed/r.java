package p081ed;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p262qc.t;
import p277rc.I;
import p323ud.b;
import p323ud.c;
import p323ud.i;

/* JADX INFO: compiled from: FakePureImplementationsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f32255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<b, b> f32256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<c, c> f32257c;

    static {
        r rVar = new r();
        f32255a = rVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f32256b = linkedHashMap;
        i iVar = i.f47617a;
        rVar.c(iVar.l(), rVar.a("java.util.ArrayList", "java.util.LinkedList"));
        rVar.c(iVar.n(), rVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        rVar.c(iVar.m(), rVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        b.a aVar = b.f47541d;
        rVar.c(aVar.c(new c("java.util.function.Function")), rVar.a("java.util.function.UnaryOperator"));
        rVar.c(aVar.c(new c("java.util.function.BiFunction")), rVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(t.a(((b) entry.getKey()).a(), ((b) entry.getValue()).a()));
        }
        f32257c = I.s(arrayList);
    }

    private r() {
    }

    private final List<b> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(b.f47541d.c(new c(str)));
        }
        return arrayList;
    }

    private final void c(b bVar, List<b> list) {
        Map<b, b> map = f32256b;
        for (Object obj : list) {
            map.put((b) obj, bVar);
        }
    }

    public final c b(c classFqName) {
        l.g(classFqName, "classFqName");
        return f32257c.get(classFqName);
    }
}
