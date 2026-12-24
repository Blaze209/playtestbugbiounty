package Md;

/* JADX INFO: renamed from: Md.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0881g implements Fc.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x0 f6140q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Qd.o f6141u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Qd.j f6142v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Qd.j f6143w;

    public C0881g(x0 x0Var, Qd.o oVar, Qd.j jVar, Qd.j jVar2) {
        this.f6140q = x0Var;
        this.f6141u = oVar;
        this.f6142v = jVar;
        this.f6143w = jVar2;
    }

    @Override // Fc.a
    public Object invoke() {
        return Boolean.valueOf(C0883h.y(this.f6140q, this.f6141u, this.f6142v, this.f6143w));
    }
}
