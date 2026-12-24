package p029b9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CycleDetector.java */
/* JADX INFO: loaded from: classes2.dex */
class p {

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1738c<?> f22012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<b> f22013b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<b> f22014c = new HashSet();

        b(C1738c<?> c1738c) {
            this.f22012a = c1738c;
        }

        void a(b bVar) {
            this.f22013b.add(bVar);
        }

        void b(b bVar) {
            this.f22014c.add(bVar);
        }

        C1738c<?> c() {
            return this.f22012a;
        }

        Set<b> d() {
            return this.f22013b;
        }

        boolean e() {
            return this.f22013b.isEmpty();
        }

        boolean f() {
            return this.f22014c.isEmpty();
        }

        void g(b bVar) {
            this.f22014c.remove(bVar);
        }
    }

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D<?> f22015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f22016b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f22015a.equals(this.f22015a) && cVar.f22016b == this.f22016b;
        }

        public int hashCode() {
            return ((this.f22015a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f22016b).hashCode();
        }

        private c(D<?> d10, boolean z10) {
            this.f22015a = d10;
            this.f22016b = z10;
        }
    }

    static void a(List<C1738c<?>> list) {
        Set<b> setC = c(list);
        Set<b> setB = b(setC);
        int i10 = 0;
        while (!setB.isEmpty()) {
            b next = setB.iterator().next();
            setB.remove(next);
            i10++;
            for (b bVar : next.d()) {
                bVar.g(next);
                if (bVar.f()) {
                    setB.add(bVar);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : setC) {
            if (!bVar2.f() && !bVar2.e()) {
                arrayList.add(bVar2.c());
            }
        }
        throw new r(arrayList);
    }

    private static Set<b> b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> c(List<C1738c<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<C1738c<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (q qVar : bVar.c().g()) {
                            if (qVar.d() && (set = (Set) map.get(new c(qVar.b(), qVar.f()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C1738c<?> next = it.next();
            b bVar3 = new b(next);
            for (D<? super Object> d10 : next.j()) {
                c cVar = new c(d10, !next.p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f22016b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", d10));
                }
                set2.add(bVar3);
            }
        }
    }
}
