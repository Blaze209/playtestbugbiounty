package Kb;

/* JADX INFO: compiled from: AccountWebAppException.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5070q;

    public a(int i10) {
        this.f5070q = i10;
    }

    public int a() {
        return this.f5070q;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        sb2.append(",");
        sb2.append("pdr_error_code=");
        sb2.append(this.f5070q);
        Throwable cause = getCause();
        if (cause != null) {
            sb2.append(",");
            sb2.append("cause=[");
            sb2.append(cause.toString());
            sb2.append("]");
        }
        return sb2.toString();
    }

    public a(int i10, Throwable th) {
        super(th);
        this.f5070q = i10;
    }
}
