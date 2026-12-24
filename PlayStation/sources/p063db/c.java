package p063db;

/* JADX INFO: compiled from: PsnWebApiException.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31088q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f31089u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f31090v;

    c(String str, int i10, long j10, String str2) {
        super(str);
        this.f31088q = i10;
        this.f31089u = j10;
        this.f31090v = str2;
    }

    public long a() {
        return this.f31089u;
    }

    public int b() {
        return this.f31088q;
    }
}
