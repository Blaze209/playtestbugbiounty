package Kb;

/* JADX INFO: compiled from: VersaProtocolException.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f5075u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f5076v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f5077w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f5078x;

    public h(int i10, int i11) {
        this.f5075u = i10;
        this.f5078x = i11;
        this.f5076v = null;
        this.f5077w = null;
    }

    public String b() {
        return this.f5076v;
    }

    public String c() {
        return this.f5077w;
    }

    public int d() {
        return this.f5078x;
    }

    public int e() {
        return this.f5075u;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ",http_status_code=" + this.f5075u + ",primitive_code=" + this.f5078x;
    }

    public h(int i10, int i11, Throwable th) {
        super(th);
        this.f5075u = i10;
        this.f5078x = i11;
        this.f5076v = null;
        this.f5077w = null;
    }

    public h(int i10, int i11, String str) {
        super(null, null, str);
        this.f5075u = i10;
        this.f5078x = i11;
        this.f5076v = null;
        this.f5077w = null;
    }

    public h(int i10, int i11, Throwable th, String str) {
        super(null, th, str);
        this.f5075u = i10;
        this.f5078x = i11;
        this.f5076v = null;
        this.f5077w = null;
    }

    public h(int i10, String str, String str2, int i11, String str3) {
        super(null, null, str3);
        this.f5075u = i10;
        this.f5078x = i11;
        this.f5076v = str;
        this.f5077w = str2;
    }
}
