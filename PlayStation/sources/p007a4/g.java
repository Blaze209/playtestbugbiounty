package p007a4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p007a4.l;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: classes.dex */
class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f13344a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f13345b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f13346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f13347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f13348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f13349d;

        a() {
            this(null);
        }

        public void a(V v10) {
            if (this.f13347b == null) {
                this.f13347b = new ArrayList();
            }
            this.f13347b.add(v10);
        }

        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f13347b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f13347b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k10) {
            this.f13349d = this;
            this.f13348c = this;
            this.f13346a = k10;
        }
    }

    g() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f13344a;
        aVar.f13349d = aVar2;
        aVar.f13348c = aVar2.f13348c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f13344a;
        aVar.f13349d = aVar2.f13349d;
        aVar.f13348c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f13349d;
        aVar2.f13348c = aVar.f13348c;
        aVar.f13348c.f13349d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f13348c.f13349d = aVar;
        aVar.f13349d.f13348c = aVar;
    }

    public V a(K k10) {
        a<K, V> aVar = this.f13345b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            this.f13345b.put(k10, aVar);
        } else {
            k10.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k10, V v10) {
        a<K, V> aVar = this.f13345b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            c(aVar);
            this.f13345b.put(k10, aVar);
        } else {
            k10.a();
        }
        aVar.a(v10);
    }

    public V f() {
        for (a aVar = this.f13344a.f13349d; !aVar.equals(this.f13344a); aVar = aVar.f13349d) {
            V v10 = (V) aVar.b();
            if (v10 != null) {
                return v10;
            }
            e(aVar);
            this.f13345b.remove(aVar.f13346a);
            ((l) aVar.f13346a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f13344a.f13348c;
        boolean z10 = false;
        while (!aVar.equals(this.f13344a)) {
            sb2.append('{');
            sb2.append(aVar.f13346a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f13348c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
