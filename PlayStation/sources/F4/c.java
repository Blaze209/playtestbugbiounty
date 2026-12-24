package F4;

/* JADX INFO: compiled from: CacheEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: compiled from: CacheEventListener.java */
    public enum a {
        CACHE_FULL,
        CONTENT_STALE,
        USER_FORCED,
        CACHE_MANAGER_TRIMMED,
        TRIM_EXPIRED
    }

    void a(b bVar);

    void b(b bVar);

    void c(b bVar);

    void d();

    void e(b bVar);

    void f(b bVar);

    void g(b bVar);

    void h(b bVar);
}
