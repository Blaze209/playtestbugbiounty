package p235p0;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f42217m;

    public g(m mVar) {
        super(mVar);
        if (mVar instanceof j) {
            this.f42200e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f42200e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p235p0.f
    public void d(int i10) {
        if (this.f42205j) {
            return;
        }
        this.f42205j = true;
        this.f42202g = i10;
        for (d dVar : this.f42206k) {
            dVar.a(dVar);
        }
    }
}
