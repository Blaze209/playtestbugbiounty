package Ya;

/* JADX INFO: compiled from: LandspeederErrorInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f11360q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f11361u;

    public b(String str, String str2) {
        this.f11360q = str;
        this.f11361u = str2;
    }

    public String a() {
        return this.f11360q;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f11361u;
    }
}
