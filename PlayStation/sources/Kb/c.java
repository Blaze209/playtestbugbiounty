package Kb;

/* JADX INFO: compiled from: NpamInternalException.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5071q;

    public c(int i10, Throwable th) {
        super(th);
        this.f5071q = i10;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ",primitive_code=" + this.f5071q;
    }
}
