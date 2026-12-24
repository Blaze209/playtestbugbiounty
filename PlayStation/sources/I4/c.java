package I4;

/* JADX INFO: compiled from: NoOpDiskTrimmableRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f3704a;

    private c() {
    }

    public static synchronized c b() {
        try {
            if (f3704a == null) {
                f3704a = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3704a;
    }

    @Override // I4.b
    public void a(a aVar) {
    }
}
