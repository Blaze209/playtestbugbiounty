package p060d8;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static U f31042a;

    public static synchronized M a(I i10) {
        try {
            if (f31042a == null) {
                f31042a = new U(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (M) f31042a.b(i10);
    }

    public static synchronized M b(String str) {
        return a(I.d("common").c());
    }
}
