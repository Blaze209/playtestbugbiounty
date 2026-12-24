package Kb;

/* JADX INFO: compiled from: VersaServerException.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f5079u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f5080v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f5081w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f5082x;

    public i(int i10, int i11, String str, String str2, String str3) {
        super(null, null, str3);
        this.f5079u = i10;
        this.f5080v = i11;
        this.f5081w = str;
        this.f5082x = str2;
    }

    public String b() {
        return this.f5081w;
    }

    public int c() {
        return this.f5080v;
    }

    public String d() {
        return this.f5082x;
    }

    public int e() {
        return this.f5079u;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ",http_status_code=" + this.f5079u + ",error_code=" + this.f5080v + ",error=" + this.f5081w + ",error_description=" + this.f5082x;
    }
}
