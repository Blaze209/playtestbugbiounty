package Z3;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: classes.dex */
class p<Z> implements v<Z> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12662q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f12663u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final v<Z> f12664v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a f12665w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final X3.f f12666x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f12667y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12668z;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void a(X3.f fVar, p<?> pVar);
    }

    p(v<Z> vVar, boolean z10, boolean z11, X3.f fVar, a aVar) {
        this.f12664v = (v) p284s4.j.d(vVar);
        this.f12662q = z10;
        this.f12663u = z11;
        this.f12666x = fVar;
        this.f12665w = (a) p284s4.j.d(aVar);
    }

    @Override // Z3.v
    public int a() {
        return this.f12664v.a();
    }

    @Override // Z3.v
    public Class<Z> b() {
        return this.f12664v.b();
    }

    synchronized void c() {
        if (this.f12668z) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f12667y++;
    }

    v<Z> d() {
        return this.f12664v;
    }

    boolean e() {
        return this.f12662q;
    }

    void f() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f12667y;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f12667y = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f12665w.a(this.f12666x, this);
        }
    }

    @Override // Z3.v
    public Z get() {
        return this.f12664v.get();
    }

    @Override // Z3.v
    public synchronized void recycle() {
        if (this.f12667y > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f12668z) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f12668z = true;
        if (this.f12663u) {
            this.f12664v.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f12662q + ", listener=" + this.f12665w + ", key=" + this.f12666x + ", acquired=" + this.f12667y + ", isRecycled=" + this.f12668z + ", resource=" + this.f12664v + '}';
    }
}
