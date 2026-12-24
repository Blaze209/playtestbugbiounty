package p123h8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class K5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static K5 f35913a;

    private K5() {
    }

    public static synchronized K5 a() {
        try {
            if (f35913a == null) {
                f35913a = new K5();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35913a;
    }

    public static final boolean b() {
        return J5.a("mlkit-dev-profiling");
    }
}
