package p060d8;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static X f31044a;

    private X() {
    }

    public static synchronized X a() {
        try {
            if (f31044a == null) {
                f31044a = new X();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31044a;
    }

    public static void b() {
        W.a();
    }
}
