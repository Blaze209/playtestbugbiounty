package H3;

/* JADX INFO: compiled from: FileExtension.java */
/* JADX INFO: loaded from: classes.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f3499q;

    c(String str) {
        this.f3499q = str;
    }

    public String d() {
        return ".temp" + this.f3499q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f3499q;
    }
}
