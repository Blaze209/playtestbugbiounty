package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d5 f32968a;

    public static synchronized T4 a(N4 n10) {
        try {
            if (f32968a == null) {
                f32968a = new d5(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (T4) f32968a.b(n10);
    }

    public static synchronized T4 b(String str) {
        return a(N4.d(str).c());
    }
}
