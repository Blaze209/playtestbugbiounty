package Z3;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<X3.f, l<?>> f12678a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<X3.f, l<?>> f12679b = new HashMap();

    s() {
    }

    private Map<X3.f, l<?>> b(boolean z10) {
        return z10 ? this.f12679b : this.f12678a;
    }

    l<?> a(X3.f fVar, boolean z10) {
        return b(z10).get(fVar);
    }

    void c(X3.f fVar, l<?> lVar) {
        b(lVar.p()).put(fVar, lVar);
    }

    void d(X3.f fVar, l<?> lVar) {
        Map<X3.f, l<?>> mapB = b(lVar.p());
        if (lVar.equals(mapB.get(fVar))) {
            mapB.remove(fVar);
        }
    }
}
