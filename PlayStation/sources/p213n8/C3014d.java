package p213n8;

/* JADX INFO: renamed from: n8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3014d extends IllegalStateException {
    private C3014d(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC3022l<?> abstractC3022l) {
        String strConcat;
        if (!abstractC3022l.n()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excJ = abstractC3022l.j();
        if (excJ != null) {
            strConcat = "failure";
        } else if (abstractC3022l.o()) {
            strConcat = "result ".concat(String.valueOf(abstractC3022l.k()));
        } else {
            strConcat = abstractC3022l.m() ? "cancellation" : "unknown issue";
        }
        return new C3014d("Complete with: ".concat(strConcat), excJ);
    }
}
