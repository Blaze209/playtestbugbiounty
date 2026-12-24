package Z3;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: classes.dex */
final class u<Z> implements v<Z>, t4.a.f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final p340w0.d<u<?>> f12684x = p299t4.a.d(20, new a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p299t4.c f12685q = p299t4.c.a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v<Z> f12686u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12687v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12688w;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements t4.a.d<u<?>> {
        a() {
        }

        @Override // t4.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u<?> create() {
            return new u<>();
        }
    }

    u() {
    }

    private void c(v<Z> vVar) {
        this.f12688w = false;
        this.f12687v = true;
        this.f12686u = vVar;
    }

    static <Z> u<Z> d(v<Z> vVar) {
        u<Z> uVar = (u) p284s4.j.d(f12684x.b());
        uVar.c(vVar);
        return uVar;
    }

    private void e() {
        this.f12686u = null;
        f12684x.a(this);
    }

    @Override // Z3.v
    public int a() {
        return this.f12686u.a();
    }

    @Override // Z3.v
    public Class<Z> b() {
        return this.f12686u.b();
    }

    @Override // t4.a.f
    public p299t4.c f() {
        return this.f12685q;
    }

    synchronized void g() {
        this.f12685q.c();
        if (!this.f12687v) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f12687v = false;
        if (this.f12688w) {
            recycle();
        }
    }

    @Override // Z3.v
    public Z get() {
        return this.f12686u.get();
    }

    @Override // Z3.v
    public synchronized void recycle() {
        this.f12685q.c();
        this.f12688w = true;
        if (!this.f12687v) {
            this.f12686u.recycle();
            e();
        }
    }
}
