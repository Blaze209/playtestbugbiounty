package Kb;

/* JADX INFO: compiled from: NpamReasonCodeException.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5072q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f5073u;

    public d(int i10) {
        this.f5072q = i10;
    }

    public String a() {
        return this.f5073u;
    }

    public int b() {
        return this.f5072q;
    }

    public void c(String str) {
        this.f5073u = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        sb2.append(",");
        sb2.append("reason_code=");
        sb2.append(this.f5072q);
        if (this.f5073u != null) {
            sb2.append(",");
            sb2.append("error_query=");
            sb2.append(this.f5073u);
        }
        return sb2.toString();
    }

    public d(int i10, String str) {
        super(str);
        this.f5072q = i10;
    }

    public d(int i10, Throwable th) {
        super(th);
        this.f5072q = i10;
    }

    public d(int i10, String str, Throwable th) {
        super(str, th);
        this.f5072q = i10;
    }
}
