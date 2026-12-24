package p187lc;

/* JADX INFO: compiled from: Defines.java */
/* JADX INFO: loaded from: classes2.dex */
public enum w {
    Tags("tags"),
    Alias("alias"),
    Type("type"),
    Duration("duration"),
    Channel("channel"),
    Feature("feature"),
    Stage("stage"),
    Campaign("campaign"),
    Data("data"),
    URL("url");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39741q;

    w(String str) {
        this.f39741q = str;
    }

    public String d() {
        return this.f39741q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39741q;
    }
}
