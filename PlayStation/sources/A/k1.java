package A;

/* JADX INFO: compiled from: TimeoutRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements p354x.u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p354x.u0 f273e;

    public k1(long j10, p354x.u0 u0Var) {
        p340w0.f.b(j10 >= 0, "Timeout must be non-negative.");
        this.f272d = j10;
        this.f273e = u0Var;
    }

    @Override // p354x.u0
    public long c() {
        return this.f272d;
    }

    @Override // p354x.u0
    public x.u0.c e(x.u0.b bVar) {
        x.u0.c cVarE = this.f273e.e(bVar);
        return (c() <= 0 || bVar.c() < c() - cVarE.b()) ? cVarE : x.u0.c.f48660d;
    }
}
