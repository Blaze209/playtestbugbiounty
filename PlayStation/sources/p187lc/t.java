package p187lc;

/* JADX INFO: compiled from: Defines.java */
/* JADX INFO: loaded from: classes2.dex */
public enum t {
    RequestId("X-Branch-Request-Id"),
    SendCloseRequest("X-Branch-Send-Close-Request");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39518q;

    t(String str) {
        this.f39518q = str;
    }

    public String d() {
        return this.f39518q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39518q;
    }
}
