package Kb;

/* JADX INFO: compiled from: VersaException.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f5074q;

    public f() {
    }

    public String a() {
        return this.f5074q;
    }

    public f(Throwable th) {
        super(th);
    }

    public f(String str, Throwable th, String str2) {
        super(str, th);
        this.f5074q = str2;
    }
}
