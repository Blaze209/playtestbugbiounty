package I5;

/* JADX INFO: compiled from: InstrumentedMemoryCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class u<K, V> implements x<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x<K, V> f3761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f3762b;

    public u(x<K, V> xVar, z zVar) {
        this.f3761a = xVar;
        this.f3762b = zVar;
    }

    @Override // I5.x
    public boolean b(L4.l<K> lVar) {
        return this.f3761a.b(lVar);
    }

    @Override // I5.x
    public void c(K k10) {
        this.f3761a.c(k10);
    }

    @Override // I5.x
    public P4.a<V> f(K k10, P4.a<V> aVar) {
        this.f3762b.c(k10);
        return this.f3761a.f(k10, aVar);
    }

    @Override // I5.x
    public int g(L4.l<K> lVar) {
        return this.f3761a.g(lVar);
    }

    @Override // I5.x
    public P4.a<V> get(K k10) {
        P4.a<V> aVar = this.f3761a.get(k10);
        if (aVar == null) {
            this.f3762b.b(k10);
        } else {
            this.f3762b.a(k10);
        }
        return aVar;
    }
}
