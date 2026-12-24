package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class W9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static W9 f34870a;

    private W9() {
    }

    public static synchronized W9 a() {
        try {
            if (f34870a == null) {
                f34870a = new W9();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34870a;
    }
}
