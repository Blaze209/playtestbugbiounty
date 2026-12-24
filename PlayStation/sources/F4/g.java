package F4;

/* JADX INFO: compiled from: NoOpCacheErrorLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f2515a;

    private g() {
    }

    public static synchronized g b() {
        try {
            if (f2515a == null) {
                f2515a = new g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2515a;
    }

    @Override // F4.a
    public void a(a.EnumC0035a enumC0035a, Class<?> cls, String str, Throwable th) {
    }
}
