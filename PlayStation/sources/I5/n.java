package I5;

/* JADX INFO: compiled from: CountingMemoryCache.java */
/* JADX INFO: loaded from: classes2.dex */
public interface n<K, V> extends x<K, V>, O4.c {

    /* JADX INFO: compiled from: CountingMemoryCache.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f3748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final P4.a<V> f3749b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b<K> f3752e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3754g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3750c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3751d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3753f = 0;

        private a(K k10, P4.a<V> aVar, b<K> bVar, int i10) {
            this.f3748a = (K) L4.k.g(k10);
            this.f3749b = (P4.a) L4.k.g(P4.a.b0(aVar));
            this.f3752e = bVar;
            this.f3754g = i10;
        }

        public static <K, V> a<K, V> a(K k10, P4.a<V> aVar, int i10, b<K> bVar) {
            return new a<>(k10, aVar, bVar, i10);
        }

        public static <K, V> a<K, V> b(K k10, P4.a<V> aVar, b<K> bVar) {
            return a(k10, aVar, -1, bVar);
        }
    }

    /* JADX INFO: compiled from: CountingMemoryCache.java */
    public interface b<K> {
        void a(K k10, boolean z10);
    }

    P4.a<V> d(K k10);

    P4.a<V> e(K k10, P4.a<V> aVar, b<K> bVar);
}
