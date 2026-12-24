package p081ed;

import Sc.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p323ud.b;
import p323ud.c;
import p323ud.d;
import p323ud.f;

/* JADX INFO: renamed from: ed.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2146j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2146j f32244a = new C2146j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<c, f> f32245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<f, List<f>> f32246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<c> f32247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<c> f32248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<f> f32249f;

    static {
        d dVar = p.a.f8394s;
        n nVarA = t.a(C2147k.d(dVar, "name"), p.f8303m);
        n nVarA2 = t.a(C2147k.d(dVar, "ordinal"), f.j("ordinal"));
        n nVarA3 = t.a(C2147k.c(p.a.f8355X, "size"), f.j("size"));
        c cVar = p.a.f8361b0;
        Map<c, f> mapL = I.l(nVarA, nVarA2, nVarA3, t.a(C2147k.c(cVar, "size"), f.j("size")), t.a(C2147k.d(p.a.f8370g, "length"), f.j("length")), t.a(C2147k.c(cVar, "keys"), f.j("keySet")), t.a(C2147k.c(cVar, "values"), f.j("values")), t.a(C2147k.c(cVar, "entries"), f.j("entrySet")));
        f32245b = mapL;
        Set<Map.Entry<c, f>> setEntrySet = mapL.entrySet();
        ArrayList<n> arrayList = new ArrayList(C3181o.w(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new n(((c) entry.getKey()).g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (n nVar : arrayList) {
            f fVar = (f) nVar.d();
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((f) nVar.c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(I.d(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), C3181o.Z((Iterable) entry2.getValue()));
        }
        f32246c = linkedHashMap2;
        Map<c, f> map = f32245b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<c, f> entry3 : map.entrySet()) {
            Uc.c cVar2 = Uc.c.f9571a;
            d dVarJ = entry3.getKey().e().j();
            l.f(dVarJ, "toUnsafe(...)");
            b bVarN = cVar2.n(dVarJ);
            l.d(bVarN);
            linkedHashSet.add(bVarN.a().c(entry3.getValue()));
        }
        f32247d = linkedHashSet;
        Set<c> setKeySet = f32245b.keySet();
        f32248e = setKeySet;
        ArrayList arrayList3 = new ArrayList(C3181o.w(setKeySet, 10));
        Iterator<T> it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((c) it2.next()).g());
        }
        f32249f = C3181o.T0(arrayList3);
    }

    private C2146j() {
    }

    public final Map<c, f> a() {
        return f32245b;
    }

    public final List<f> b(f name1) {
        l.g(name1, "name1");
        List<f> list = f32246c.get(name1);
        return list == null ? C3181o.l() : list;
    }

    public final Set<c> c() {
        return f32248e;
    }

    public final Set<f> d() {
        return f32249f;
    }
}
