package De;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: EventBusBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ExecutorService f1706m = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f1711e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f1713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1714h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List<Fe.b> f1716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    g f1717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    h f1718l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f1707a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1708b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f1709c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f1710d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f1712f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f1715i = f1706m;

    d() {
    }

    public c a() {
        return new c(this);
    }

    g b() {
        g gVar = this.f1717k;
        return gVar != null ? gVar : g.a.a();
    }

    h c() {
        h hVar = this.f1718l;
        if (hVar != null) {
            return hVar;
        }
        if (Ee.a.a()) {
            return Ee.a.b().f2105b;
        }
        return null;
    }
}
