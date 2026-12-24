package p079eb;

/* JADX INFO: compiled from: MalformedApkException.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f32047q;

    /* JADX INFO: compiled from: MalformedApkException.java */
    public enum a {
        CompromisedAPK,
        CompromisedAuthenticator,
        NotActiveAuthenticator,
        Unknown
    }

    public i(String str, a aVar) {
        super(str);
        this.f32047q = aVar;
    }

    public a a() {
        return this.f32047q;
    }

    public i(Throwable th, a aVar) {
        super(th);
        this.f32047q = aVar;
    }
}
