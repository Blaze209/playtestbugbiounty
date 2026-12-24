package F4;

/* JADX INFO: compiled from: NoOpCacheEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f2516a;

    private h() {
    }

    public static synchronized h i() {
        try {
            if (f2516a == null) {
                f2516a = new h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2516a;
    }

    @Override // F4.c
    public void d() {
    }

    @Override // F4.c
    public void a(b bVar) {
    }

    @Override // F4.c
    public void b(b bVar) {
    }

    @Override // F4.c
    public void c(b bVar) {
    }

    @Override // F4.c
    public void e(b bVar) {
    }

    @Override // F4.c
    public void f(b bVar) {
    }

    @Override // F4.c
    public void g(b bVar) {
    }

    @Override // F4.c
    public void h(b bVar) {
    }
}
