package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f5 f32995a;

    private f5() {
    }

    public static synchronized f5 a() {
        try {
            if (f32995a == null) {
                f32995a = new f5();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f32995a;
    }
}
