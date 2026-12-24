package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class V9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static T9 f34847a;

    public static synchronized J9 a(B9 b10) {
        try {
            if (f34847a == null) {
                f34847a = new T9(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (J9) f34847a.b(b10);
    }

    public static synchronized J9 b(String str) {
        return a(B9.d(str).c());
    }
}
