package p187lc;

/* JADX INFO: compiled from: Defines.java */
/* JADX INFO: loaded from: classes2.dex */
public enum x {
    campaign("preinstall_campaign"),
    partner("preinstall_partner");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39745q;

    x(String str) {
        this.f39745q = str;
    }

    public String d() {
        return this.f39745q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39745q;
    }
}
