package R5;

/* JADX INFO: compiled from: NoOpPoolStatsTracker.java */
/* JADX INFO: loaded from: classes2.dex */
public class z implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z f7804a;

    private z() {
    }

    public static synchronized z h() {
        try {
            if (f7804a == null) {
                f7804a = new z();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7804a;
    }

    @Override // R5.F
    public void d() {
    }

    @Override // R5.F
    public void f() {
    }

    @Override // R5.F
    public void a(int i10) {
    }

    @Override // R5.F
    public void b(int i10) {
    }

    @Override // R5.F
    public void c(com.facebook.imagepipeline.memory.a aVar) {
    }

    @Override // R5.F
    public void e(int i10) {
    }

    @Override // R5.F
    public void g(int i10) {
    }
}
