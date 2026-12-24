package p123h8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class G5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static F5 f35844a;

    public static synchronized C2804x5 a(AbstractC2769s5 abstractC2769s5) {
        try {
            if (f35844a == null) {
                f35844a = new F5(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C2804x5) f35844a.b(abstractC2769s5);
    }

    public static synchronized C2804x5 b(String str) {
        return a(AbstractC2769s5.d("vision-common").c());
    }
}
