package O4;

/* JADX INFO: compiled from: NoOpMemoryTrimmableRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f6567a;

    public static synchronized e b() {
        try {
            if (f6567a == null) {
                f6567a = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6567a;
    }

    @Override // O4.d
    public void a(c cVar) {
    }
}
