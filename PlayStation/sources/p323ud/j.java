package p323ud;

import Lc.g;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    /* JADX INFO: Access modifiers changed from: private */
    public static final b k(String str) {
        c cVarB = i.f47617a.b();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarB, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b l(String str) {
        c cVarF = i.f47617a.f();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarF, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b m(String str) {
        c cVarC = i.f47617a.c();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarC, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n(String str) {
        c cVarD = i.f47617a.d();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarD, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b o(String str) {
        c cVarE = i.f47617a.e();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarE, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<V, K> p(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.d(I.d(C3181o.w(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            n nVarA = t.a(entry.getValue(), entry.getKey());
            linkedHashMap.put(nVarA.c(), nVarA.d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b q(f fVar) {
        i iVar = i.f47617a;
        c cVarF = iVar.a().f();
        f fVarJ = f.j(fVar.f() + iVar.a().h().f());
        l.f(fVarJ, "identifier(...)");
        return new b(cVarF, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b r(String str) {
        c cVarG = i.f47617a.g();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarG, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b s(String str) {
        c cVarH = i.f47617a.h();
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        return new b(cVarH, fVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b t(b bVar) {
        c cVarF = i.f47617a.f();
        f fVarJ = f.j('U' + bVar.h().f());
        l.f(fVarJ, "identifier(...)");
        return new b(cVarF, fVarJ);
    }
}
