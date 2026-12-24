package L7;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends UnsupportedOperationException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.gms.common.c f5627q;

    public o(com.google.android.gms.common.c cVar) {
        this.f5627q = cVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f5627q));
    }
}
